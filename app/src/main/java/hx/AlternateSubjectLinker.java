package hx;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Finds a door that still serves the actual file when the catalogue refuses ours.
 *
 * The anti-mod gate answers /subject-api/resource and /subject-api/play-info with a
 * notice clip (macdn.aoneroom.com/other/...) or with nothing at all, so the download
 * sheet gets size = 0 and the transfer is never even created. Relabelling that row is
 * not a fix; the row needs a URL that serves bytes.
 *
 * Two things are tried, cheapest first:
 *
 *   1. "detail" - the same subject, but read off /subject-api/get (host-rotated). A
 *      subject can hand back a signed progressive MP4 in resourceDetectors[].downloadUrl
 *      even when the per-episode resource list is poisoned.
 *   2. "twin"   - a different subject that owns the same title. The catalogue often
 *      carries "X" and "Trailer-X": same title, year and poster, but only one owns
 *      files. Re-keying to the resource-bearing twin makes the row downloadable.
 *
 * Everything is behind {@link Fetcher} so it is testable without a network.
 */
final class AlternateSubjectLinker {

    static final String PATH_DETAIL = "/wefeed-mobile-bff/subject-api/get";
    static final String PATH_RESOURCE = "/wefeed-mobile-bff/subject-api/resource";

    /** How many search hits to probe before giving up. Each one costs a round trip. */
    static final int MAX_TWIN_PROBES = 6;

    /** Positive and negative results both expire: the catalogue changes per region/hour. */
    private static final long TTL_MS = 6 * 60 * 1000L;

    interface Fetcher {
        String search(String keyword, int subjectType);
        String detail(String subjectId);
        String resource(String subjectId, int se, int ep, int resolution);
    }

    static final class Link {
        final String subjectId;
        final String origin;
        final long size;
        final int se, ep, resolution;
        /** "detail" | "twin" - carried into the log so a field log names the door used. */
        final String how;

        Link(String subjectId, String origin, long size, int se, int ep, int resolution, String how) {
            this.subjectId = subjectId;
            this.origin = origin;
            this.size = size;
            this.se = se;
            this.ep = ep;
            this.resolution = resolution;
            this.how = how;
        }

        boolean usable() {
            return origin != null && !origin.isEmpty()
                    && !DashServer.isPlaceholderUrl(origin) && size > 1L;
        }

        @Override public String toString() {
            // Exact bytes, not rounded MB: eight episodes that all read "215MB" may be eight
            // different sizes, or one size repeated. Rounded output cannot tell them apart.
            return how + ":" + subjectId + ":" + se + ":" + ep + ":" + resolution
                    + ":" + size + "B(" + String.format(java.util.Locale.ROOT, "%.1f", size / 1048576.0d) + "MB)";
        }
    }

    private static final class Cached {
        final Link link;
        final long time = System.currentTimeMillis();
        Cached(Link link) { this.link = link; }
        boolean fresh() { return System.currentTimeMillis() - time < TTL_MS; }
    }

    private static final Map<String, Cached> CACHE =
            new LinkedHashMap<String, Cached>(32, 0.75f, true) {
                @Override protected boolean removeEldestEntry(Map.Entry<String, Cached> e) {
                    return size() > 256;
                }
            };

    /**
     * Off only in unit fixtures that measure exact transport attempts (DownloadTransportTest):
     * the alternate route is an extra round trip by design, and those fixtures assert the exact
     * number of calls the play-info/resource paths make. Production never turns this off.
     */
    private static volatile boolean NETWORK_ENABLED = true;

    static void setNetworkEnabled(boolean enabled) { NETWORK_ENABLED = enabled; }

    static boolean networkEnabled() { return NETWORK_ENABLED; }

    private static final Fetcher NET = new Fetcher() {
        @Override public String search(String keyword, int subjectType) {
            return CloudFrontPlayInfoClient.searchSubjectsV2Json(keyword, subjectType, 1, 20);
        }
        @Override public String detail(String subjectId) {
            return CloudFrontPlayInfoClient.fetchSignedPath(PATH_DETAIL + "?subjectId=" + subjectId);
        }
        @Override public String resource(String subjectId, int se, int ep, int resolution) {
            String q = PATH_RESOURCE + "?subjectId=" + subjectId + "&se=" + se + "&ep=" + ep;
            if (resolution > 0) q += "&resolution=" + resolution;
            return CloudFrontPlayInfoClient.fetchSignedPath(q);
        }
    };

    private AlternateSubjectLinker() {}

    static Link resolve(String subjectId, int se, int ep, int resolution) {
        return resolve(subjectId, se, ep, resolution, true);
    }

    /**
     * @param allowUnqualified true for a row that is alone at its (se, ep) - an episode row. A
     *     detector that names no resolution can still size it correctly, because nothing else
     *     shares that coordinate. False for a quality chip (several rows, same se/ep, different
     *     resolution), where an unqualified detector must never size anything: that is what
     *     stamped one number onto every chip.
     */
    static Link resolve(String subjectId, int se, int ep, int resolution, boolean allowUnqualified) {
        if (!NETWORK_ENABLED) return null;
        return resolve(NET, subjectId, se, ep, resolution, allowUnqualified);
    }

    static Link resolve(Fetcher fetcher, String subjectId, int se, int ep, int resolution) {
        return resolve(fetcher, subjectId, se, ep, resolution, true);
    }

    static Link resolve(Fetcher fetcher, String subjectId, int se, int ep, int resolution,
                        boolean allowUnqualified) {
        if (fetcher == null || subjectId == null || subjectId.isEmpty()) return null;
        String key = subjectId + ":" + se + ":" + ep + ":" + resolution;
        synchronized (CACHE) {
            Cached hit = CACHE.get(key);
            if (hit != null && hit.fresh()) return hit.link;
        }
        Link found = null;
        try {
            JSONObject detail = parseObject(fetcher.detail(subjectId));
            JSONObject data = dataOf(detail);
            found = fromDetail(subjectId, data, se, ep, resolution, allowUnqualified);
            if (found == null) {
                String title = data.optString("title", "");
                int type = data.optInt("subjectType", 0);
                found = fromTwin(fetcher, subjectId, title, type, se, ep, resolution);
            }
        } catch (Throwable ignored) {
            found = null;
        }
        synchronized (CACHE) { CACHE.put(key, new Cached(found)); }
        return found;
    }

    /**
     * Route "detail": a progressive MP4 in resourceDetectors, for this very subject.
     * This is the cheapest real answer - no second subject, no re-key.
     */
    static Link fromDetail(String subjectId, JSONObject data, int se, int ep, int resolution) {
        return fromDetail(subjectId, data, se, ep, resolution, true);
    }

    static Link fromDetail(String subjectId, JSONObject data, int se, int ep, int resolution,
                           boolean allowUnqualified) {
        if (data == null) return null;
        JSONArray detectors = data.optJSONArray("resourceDetectors");
        if (detectors == null) return null;
        // One detector describes the only file there is; several detectors must say which episode
        // each one belongs to, otherwise every episode would borrow the first one's size.
        boolean strictEpisode = detectors.length() > 1;
        Link best = null;
        for (int i = 0; i < detectors.length(); i++) {
            JSONObject det = detectors.optJSONObject(i);
            if (det == null || !matches(det, se, ep, strictEpisode)) continue;
            String url = firstUsable(det, "downloadUrl", "resourceLink", "url");
            if (url == null) continue;
            long size = firstSize(det);
            int declared = declaredResolution(det, resolution);
            // A detector that names no resolution cannot size a per-quality row: using it would
            // stamp one number onto every quality in the sheet, which is exactly the bug where
            // the first row's size appeared on all the others. Only a per-file detector sizes
            // a row; anything vaguer is left for the twin probe to answer per resolution.
            if (resolution > 0 && declared <= 0 && !allowUnqualified) continue;
            if (declared > 0 && resolution > 0 && !plausibleResolutionMatch(declared, resolution)) continue;
            Link candidate = new Link(subjectId, url, size, se, ep, declared > 0 ? declared : resolution, "detail");
            if (!candidate.usable()) continue;
            if (best == null || betterFor(candidate, best, resolution)) best = candidate;
        }
        return best;
    }

    /** The resolution a detector describes: explicit field, else the best of its resolutions list. */
    static int declaredResolution(JSONObject node, int requested) {
        int direct = node.optInt("resolution", 0);
        if (direct > 0) return direct;
        String list = node.optString("resolutions", "");
        if (list != null && !list.isEmpty()) {
            return CloudFrontPlayInfoClient.parseBestResolution(list, requested);
        }
        return 0;
    }

    /** Exact ladder entries only; the sheet shows one row per quality and they must differ. */
    static boolean plausibleResolutionMatch(int declared, int requested) {
        if (declared <= 0 || requested <= 0) return false;
        return Math.abs(declared - requested) <= Math.max(8, requested / 100);
    }

    private static boolean betterFor(Link candidate, Link incumbent, int requested) {
        int candidateGap = Math.abs(candidate.resolution - requested);
        int incumbentGap = Math.abs(incumbent.resolution - requested);
        if (candidateGap != incumbentGap) return candidateGap < incumbentGap;
        return candidate.size > incumbent.size;
    }

    /**
     * Route "twin": search the exact title, then probe each same-title subject's resource
     * list until one hands back a real file. Trailer-only twins fail the probe and are
     * skipped, which is the whole point.
     */
    static Link fromTwin(Fetcher fetcher, String subjectId, String title, int subjectType,
                         int se, int ep, int resolution) {
        String wanted = normalize(title);
        if (wanted.isEmpty()) return null;
        List<String[]> candidates = candidates(fetcher.search(title, subjectType), wanted, subjectType, subjectId);
        int probes = 0;
        for (int i = 0; i < candidates.size() && probes < MAX_TWIN_PROBES; i++) {
            String cand = candidates.get(i)[0];
            probes++;
            Link link = fromResourceJson(fetcher.resource(cand, se, ep, resolution), cand, se, ep, resolution);
            if (link != null && link.usable()) return link;
        }
        return null;
    }

    /** Reads one /resource body and returns the first real file in it. */
    static Link fromResourceJson(String raw, String subjectId, int se, int ep, int resolution) {
        JSONObject data = dataOf(parseObject(raw));
        if (data == null) return null;
        JSONArray list = data.optJSONArray("list");
        if (list == null) list = data.optJSONArray("resourceList");
        if (list == null) return null;
        Link best = null;
        boolean strictEpisode = list.length() > 1;
        for (int i = 0; i < list.length(); i++) {
            JSONObject item = list.optJSONObject(i);
            if (item == null || !matches(item, se, ep, strictEpisode)) continue;
            String url = firstUsable(item, "downloadUrl", "resourceLink");
            long size = firstSize(item);
            int res = item.optInt("resolution", resolution);
            if (res <= 0) res = resolution;
            Link candidate = new Link(subjectId, url != null ? url : "", size, se, ep, res, "twin");
            if (candidate.usable() && (best == null || candidate.size > best.size)) best = candidate;
        }
        return best;
    }

    /** subjectId/title pairs from a search body, exact-title and same-type only. */
    static List<String[]> candidates(String raw, String wantedNormalized, int subjectType, String excludeId) {
        List<String[]> out = new ArrayList<String[]>();
        if (raw == null || raw.isEmpty()) return out;
        try {
            List<DownloadHistoryManager.CandidateSubject> parsed =
                    new ArrayList<DownloadHistoryManager.CandidateSubject>();
            DownloadHistoryManager.parseSearchResponseInto(raw, parsed, null);
            for (DownloadHistoryManager.CandidateSubject c : parsed) {
                if (c == null || c.subjectId == null || c.subjectId.isEmpty()) continue;
                if (c.subjectId.equals(excludeId) || c.subjectId.startsWith("ported_")) continue;
                if (subjectType > 0 && c.subjectTypeKnown && c.subjectType != subjectType) continue;
                if (!wantedNormalized.equals(normalize(c.title))) continue;
                out.add(new String[]{c.subjectId, c.title});
            }
        } catch (Throwable ignored) {
            return out;
        }
        return out;
    }

    // ------------------------------------------------------------------ helpers

    static JSONObject parseObject(String raw) {
        if (raw == null || raw.isEmpty()) return null;
        try {
            JSONObject root = new JSONObject(raw);
            if (root.has("code") && !"0".equals(root.optString("code", ""))) return null;
            return root;
        } catch (Throwable t) {
            return null;
        }
    }

    static JSONObject dataOf(JSONObject root) {
        if (root == null) return null;
        JSONObject data = root.optJSONObject("data");
        return data != null ? data : root;
    }

    /** se/ep are optional in most bodies: a missing pair means "the only file here". */
    /**
     * @param strictEpisode when true (a subject whose detail lists several detectors), a row for
     *     a specific episode may only be matched by a detector that names that episode. Without
     *     this, a single unqualified detector matched every episode in the sheet and the field log
     *     showed all of them at 205 MB - the same broadcast bug as before, one level up.
     */
    private static boolean matches(JSONObject node, int se, int ep, boolean strictEpisode) {
        boolean declaresSeason = node.has("se") || node.has("resolveSe");
        boolean declaresEpisode = node.has("ep");
        if (se >= 0 && declaresSeason && node.optInt(node.has("se") ? "se" : "resolveSe", se) != se) return false;
        if (ep >= 0 && declaresEpisode && node.optInt("ep", ep) != ep) return false;
        if (strictEpisode && ep > 0 && !declaresEpisode) return false;
        if (strictEpisode && se > 0 && !declaresSeason) return false;
        return true;
    }

    private static String firstUsable(JSONObject node, String... keys) {
        for (String key : keys) {
            String value = node.optString(key, "");
            if (value == null || value.isEmpty()) continue;
            if (DashServer.isPlaceholderUrl(value)) continue;
            return value;
        }
        return null;
    }

    private static long firstSize(JSONObject node) {
        long size = node.optLong("size", 0L);
        if (size > 1L) return size;
        long first = node.optLong("firstSize", 0L);
        if (first > 1L) return first;
        long total = node.optLong("totalSize", 0L);
        if (total > 1L && node.optInt("totalEpisode", 1) <= 1) return total;
        long avg = node.optLong("averageSize", 0L);
        if (avg > 1L) return avg;
        return 0L;
    }

    /** Case, spacing and punctuation insensitive: "Trailer - Big Little Lies" == "Big Little Lies". */
    static String normalize(String title) {
        if (title == null) return "";
        String lower = title.toLowerCase(java.util.Locale.ROOT);
        StringBuilder sb = new StringBuilder(lower.length());
        boolean space = true;
        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                sb.append(ch);
                space = false;
            } else if (!space) {
                sb.append(' ');
                space = true;
            }
        }
        String cleaned = sb.toString().trim();
        // "Big Little Lies 2017" and "Big Little Lies" are the same subject to a user.
        if (cleaned.length() > 5) {
            String tail = cleaned.substring(cleaned.length() - 4);
            if (tail.matches("(19|20)\\d\\d") && cleaned.charAt(cleaned.length() - 5) == ' ') {
                cleaned = cleaned.substring(0, cleaned.length() - 5).trim();
            }
        }
        if (cleaned.startsWith("trailer ")) cleaned = cleaned.substring(8).trim();
        if (cleaned.endsWith(" trailer")) cleaned = cleaned.substring(0, cleaned.length() - 8).trim();
        // A subject whose whole title is "Trailer" has no title worth matching on.
        if (cleaned.equals("trailer")) cleaned = "";
        return cleaned;
    }

    static void clearCache() {
        synchronized (CACHE) { CACHE.clear(); }
    }
}
