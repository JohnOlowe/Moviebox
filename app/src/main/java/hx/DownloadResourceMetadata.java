package hx;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;

/** Carries exact per-file catalog metadata across the detail -> download-popup API boundary. */
final class DownloadResourceMetadata {
    interface Routes {
        long knownLength(String subjectId, int se, int ep, int quality);
        String url(String subjectId, int se, int ep, int quality, long size, String origin);
    }

    /**
     * The size the catalog claimed, kept next to the size we actually measured.
     *
     * Field observation: a title advertised 3.7 GB at 2160p, 1.4 GB at 1080p and 312.7 MB at 480p,
     * and all three delivered the same ~660 MB. The source serves one file per episode regardless
     * of the quality asked for, so the advertised figure is not a promise about the download. These
     * two numbers are therefore reported together rather than one replacing the other.
     */
    static final String ADVERTISED_SIZE = "advertisedSize";

    private static final long TTL_MS = 10 * 60 * 1000L;
    private static final Map<String, Entry> FILES = new LinkedHashMap<String, Entry>(128, 0.75f, true) {
        @Override protected boolean removeEldestEntry(Map.Entry<String, DownloadResourceMetadata.Entry> e) { return size() > 2048; }
    };
    private static final Map<String, Subject> SUBJECTS = new LinkedHashMap<String, Subject>(64, 0.75f, true) {
        @Override protected boolean removeEldestEntry(Map.Entry<String, Subject> e) { return size() > 256; }
    };

    private static final class Subject {
        int type;
        long duration;
        long time = System.currentTimeMillis();
    }
    private static final class Entry {
        String id, origin;
        int se, ep, quality;
        long size, time = System.currentTimeMillis();
        boolean ambiguous;
    }

    private DownloadResourceMetadata() {}

    static void observeSubject(String raw, String fallbackSubjectId) {
        if (raw == null || !raw.contains("resourceDetectors")) return;
        try {
            JSONObject root = new JSONObject(raw);
            if (root.has("code") && !"0".equals(root.optString("code", ""))) return;
            observe(root.opt("data") == null ? root : root.opt("data"), text(fallbackSubjectId), 0, -1, -1, 0, new int[]{2048});
        } catch (Exception ignored) { /* Incomplete catalog data is not evidence. */ }
    }

    private static void observe(Object node, String parentId, int parentType, int parentSe, int parentEp,
                                int depth, int[] budget) throws Exception {
        if (depth > 12 || --budget[0] < 0) return;
        if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length() && budget[0] > 0; i++)
                observe(array.opt(i), parentId, parentType, parentSe, parentEp, depth + 1, budget);
            return;
        }
        if (!(node instanceof JSONObject)) return;
        JSONObject object = (JSONObject) node;
        String sid = object.optString("subjectId", parentId);
        int type = object.optInt("subjectType", parentType);
        JSONObject nestedSubject = object.optJSONObject("subject");
        if (sid.isEmpty() && nestedSubject != null) sid = nestedSubject.optString("subjectId", "");
        if (type <= 0 && nestedSubject != null) type = nestedSubject.optInt("subjectType", 0);
        int singleMovieQuality = (type == 1 || (nestedSubject != null && nestedSubject.optInt("subjectType", 0) == 1))
                ? singleDeclaredQuality(object, nestedSubject) : 0;
        int se = object.has("se") ? object.optInt("se", parentSe) : parentSe;
        int ep = object.has("ep") ? object.optInt("ep", parentEp) : parentEp;
        JSONArray detectors = object.optJSONArray("resourceDetectors");
        if (!sid.isEmpty() && detectors != null) {
            Subject info = new Subject();
            info.type = type;
            if (info.type <= 0 && detectors.length() > 0 && detectors.optJSONObject(0) != null) {
                int detectorType = detectors.optJSONObject(0).optInt("type", -1);
                if (detectorType == 0 || detectorType == 1) info.type = detectorType + 1;
            }
            info.duration = object.optLong("durationSeconds", nestedSubject != null ? nestedSubject.optLong("duration", 0) : 0);
            synchronized (DownloadResourceMetadata.class) {
                Subject previous = SUBJECTS.get(sid);
                if (info.type <= 0 && previous != null) info.type = previous.type;
                if (info.duration <= 0 && previous != null) info.duration = previous.duration;
                SUBJECTS.put(sid, info);
            }
            for (int i = 0; i < detectors.length(); i++) {
                JSONObject detector = detectors.optJSONObject(i);
                if (detector == null) continue;
                // Detector type is 0=movie / 1=series, unlike subjectType's 1 / 2.
                int kind = info.type > 0 ? info.type : detector.has("type") ? detector.optInt("type", -2) + 1 : 0;
                int detectorSe = detector.has("se") ? detector.optInt("se", se) : se;
                int detectorEp = detector.has("ep") ? detector.optInt("ep", ep) : ep;
                // Some normal search/detail responses expose only the selected detector, with
                // firstSize/resourceId/downloadUrl instead of resolutionList[]. Cache it as the
                // exact file when its enclosing season/episode or single-quality movie supplies coordinates.
                JSONObject direct = new JSONObject(detector.toString());
                if (!direct.has("size")) {
                    long sz = direct.optLong("firstSize", 0);
                    if (sz <= 1 && direct.optInt("totalEpisode", 0) == 1) sz = direct.optLong("totalSize", 0);
                    if (sz > 0) direct.put("size", sz);
                }
                JSONArray variants = detector.optJSONArray("resolutionList");
                if (direct.optInt("resolution", 0) <= 0 && kind == 1 && singleMovieQuality > 0
                        && detectors.length() == 1 && (variants == null || variants.length() == 0)) {
                    direct.put("resolution", singleMovieQuality);
                }

                remember(sid, kind, direct, detectorSe, detectorEp);
                if (variants != null) for (int j = 0; j < variants.length(); j++) {
                    remember(sid, kind, variants.optJSONObject(j), detectorSe, detectorEp);
                }
            }
        }
        JSONArray names = object.names();
        if (names == null) return;
        for (int i = 0; i < names.length() && budget[0] > 0; i++) {
            String name = names.optString(i, "");
            if (!"resourceDetectors".equals(name))
                observe(object.opt(name), sid, type, se, ep, depth + 1, budget);
        }
    }

    private static synchronized void remember(String sid, int type, JSONObject item, int inheritedSe, int inheritedEp) {
        if (item == null || !sid.equals(item.optString("subjectId", sid))) return;
        Entry entry = new Entry();
        entry.quality = item.optInt("resolution", 0);
        entry.size = item.optLong("size", 0);
        entry.se = item.has("se") ? item.optInt("se", inheritedSe) : inheritedSe >= 0 ? inheritedSe : type == 1 ? 0 : -1;
        entry.ep = item.has("ep") ? item.optInt("ep", inheritedEp) : inheritedEp >= 0 ? inheritedEp : type == 1 ? 0 : -1;
        entry.id = item.optString("resourceId", "");
        entry.origin = DashServer.unwrapOrigin(link(item));
        if (entry.quality <= 0 || entry.size <= 1 || entry.se < 0 || entry.ep < 0
                || (type == 2 && (entry.se <= 0 || entry.ep <= 0))) return;
        if (!entry.id.isEmpty()) {
            String key = idKey(sid, entry.id, entry.quality);
            Entry old = fresh(FILES.get(key));
            if (old != null && (old.ambiguous || old.se != entry.se || old.ep != entry.ep)) {
                Entry ambiguous = new Entry(); ambiguous.ambiguous = true; FILES.put(key, ambiguous);
            } else FILES.put(key, entry);
            String identity = sid + ":identity:" + entry.id;
            Entry previous = fresh(FILES.get(identity));
            if (previous != null && (previous.ambiguous || previous.quality != entry.quality
                    || previous.se != entry.se || previous.ep != entry.ep)) {
                Entry ambiguous = new Entry(); ambiguous.ambiguous = true; FILES.put(identity, ambiguous);
            } else FILES.put(identity, entry);
        }
        if (entry.se >= 0 && entry.ep >= 0) {
            String key = fileKey(sid, entry.se, entry.ep, entry.quality);
            Entry old = fresh(FILES.get(key));
            if (old != null && (old.ambiguous || (!old.id.equals(entry.id) && old.size != entry.size))) {
                Entry ambiguous = new Entry();
                ambiguous.ambiguous = true;
                FILES.put(key, ambiguous);
            } else FILES.put(key, entry);
        }
    }

    private static Entry fresh(Entry entry) {
        return entry != null && System.currentTimeMillis() - entry.time < TTL_MS ? entry : null;
    }
    private static synchronized Entry lookup(String sid, String id, int se, int ep, int quality) {
        Entry entry = id.isEmpty() ? null : fresh(FILES.get(idKey(sid, id, quality)));
        if (entry != null && ((se >= 0 && entry.se != se) || (ep >= 0 && entry.ep != ep))) entry = null;
        if (entry == null && se >= 0 && ep >= 0) entry = fresh(FILES.get(fileKey(sid, se, ep, quality)));
        return entry == null || entry.ambiguous ? null : entry;
    }
    private static synchronized Entry identity(String sid, String id) {
        Entry entry = fresh(FILES.get(sid + ":identity:" + id));
        return entry != null && !entry.ambiguous ? entry : null;
    }
    private static String idKey(String sid, String id, int quality) { return sid + ":id:" + id + ":" + quality; }
    private static String fileKey(String sid, int se, int ep, int quality) { return sid + ":file:" + se + ":" + ep + ":" + quality; }
    private static String text(String s) { return s == null ? "" : s; }

    static synchronized int subjectType(String sid) {
        Subject subject = SUBJECTS.get(sid);
        return subject != null && System.currentTimeMillis() - subject.time < TTL_MS ? subject.type : 0;
    }
    static synchronized long expectedDuration(String sid) {
        Subject subject = SUBJECTS.get(sid);
        // A series' aggregate duration is not an individual episode's duration.
        return subject != null && subject.type == 1 && System.currentTimeMillis() - subject.time < TTL_MS ? subject.duration : 0;
    }

    static int rewriteResources(JSONObject data, String sid, int requestedQuality, int requestedSe,
                                int requestedEp, Routes routes) throws Exception {
        int type = data.optInt("subjectType", subjectType(sid));
        if (type <= 0) type = subjectType(sid);
        int quality = data.optInt("resolution", requestedQuality);
        if (quality <= 0) quality = requestedQuality;
        int se = data.optInt("se", type == 1 ? 0 : requestedSe);
        int ep = data.optInt("ep", type == 1 ? 0 : requestedEp);
        int changed = 0;
        JSONArray list = data.optJSONArray("list");
        // A series row the catalog served as a /preview/ sample or the /low/480p stream is not
        // the episode, so routeItem declines to certify it and the popup prints 0 B. Promote the
        // real episode out of the same payload before routing, not after.
        if (list != null && list.length() > 0) {
            try {
                changed += preferRealEpisodes(data, sid, type);
            } catch (Throwable t) {
                android.util.Log.e("MovieBoxPatch", "direct file selection failed: " + sid, t);
            }
        }
        // Why did a series popup show 0 B? Distinguish a real zero-byte catalog file from a
        // notice/placeholder link, an unknown quality, or coordinates we never learned.
        int[] reason = new int[1];
        if (list != null) for (int i = 0; i < list.length(); i++) {
            JSONObject row = list.optJSONObject(i);
            if (row != null) {
                int rowChanged = routeItem(sid, row, quality, se, ep, routes);
                if (rowChanged == 0 && row.optLong("size", 0) <= 1) reason[0]++;
                changed += rowChanged;
            }
        }
        if (list != null && changed == 0) {
            int rows = list.length();
            try {
                android.util.Log.i("MovieBoxPatch", "resource sizes " + sid + ": type=" + type
                        + " res=" + quality + " " + se + "x" + ep + " rows=" + rows
                        + " unplaced=" + reason[0] + " qualities=" + declaredQualities(data));
            } catch (Throwable ignored) {}
        }
        if (type == 1 && list != null && list.length() == 1 && data.optInt("totalEpisode", 1) <= 1) {
            JSONObject single = list.optJSONObject(0);
            long singleTotal = data.optLong("totalSize", 0);
            if (single != null && single.optLong("size", 0) <= 1 && singleTotal > 1
                    && single.optInt("se", 0) == 0 && single.optInt("ep", 0) == 0
                    && single.optInt("resolution", 0) > 0) {
                int sq = single.optInt("resolution", 0);
                String origin = DashServer.unwrapOrigin(single.optString("resourceLink", ""));
                single.put("size", singleTotal);
                single.put("resourceLink", routes.url(sid, 0, 0, sq, singleTotal, origin));
                changed++;
            }
        }
        // The popup uses collectionResolutions.averageSize, not just list[].size.
        // Only a standalone movie has a per-quality single-file size. Never divide series totals.
        if (type == 1) {
            JSONArray choices = data.optJSONArray("collectionResolutions");
            if (choices != null) for (int i = 0; i < choices.length(); i++) {
                JSONObject choice = choices.optJSONObject(i);
                if (choice == null) continue;
                int q = choice.optInt("resolution", 0);
                Entry known = lookup(sid, "", 0, 0, q);
                long size = routes.knownLength(sid, 0, 0, q);
                if (size <= 1 && known != null) size = known.size;
                // What the source serves wins over what the catalog advertises. On every title
                // checked, each advertised quality resolved to one and the same file, so the
                // average the popup shows has to describe that file or it is misleading.
                long served = size;
                if (served <= 1) served = servedSizeForQuality(list, q);
                if (served > 1) {
                    long advertised = choice.optLong("averageSize", 0L);
                    if (advertised > 1 && advertised != served) choice.put(ADVERTISED_SIZE, advertised);
                    choice.put("averageSize", served);
                    changed++;
                }
                else if (hasUnresolvedNotice(list)) { choice.put("averageSize", 0); changed++; }
            }
        }
        return changed;
    }

    /**
     * The measured size of the file a given quality would actually download.
     *
     * Rows carry the quality the catalog asked for; when no rendition matched, the row's link is
     * the substituted track and its size is that track's. Taking the row whose size is largest at
     * this quality keeps the choice stable across the repeated passes the popup makes.
     */
    static long servedSizeForQuality(JSONArray list, int quality) {
        if (list == null) return 0L;
        long best = 0L;
        for (int i = 0; i < list.length(); i++) {
            JSONObject row = list.optJSONObject(i);
            if (row == null) continue;
            if (row.optInt("resolution", 0) != quality) continue;
            long sz = row.optLong("size", 0L);
            if (sz > best) best = sz;
        }
        return best;
    }

    static int routeItem(String sid, JSONObject item, int parentQuality, int parentSe,
                         int parentEp, Routes routes) throws Exception {
        if (!sid.equals(item.optString("subjectId", sid))) return 0;
        Entry identity = identity(sid, item.optString("resourceId", ""));
        int quality = item.optInt("resolution", 0);
        if (quality <= 0) quality = identity != null ? identity.quality : parentQuality;
        int se = item.optInt("se", parentSe), ep = item.optInt("ep", parentEp);
        int changed = 0;
        for (String key : new String[]{"resolutions", "resolutionList"}) {
            JSONArray variants = item.optJSONArray(key);
            if (variants != null) for (int i = 0; i < variants.length(); i++) {
                JSONObject child = variants.optJSONObject(i);
                if (child != null) changed += routeItem(sid, child, quality, se, ep, routes);
            }
        }
        String original = link(item);
        if (original.isEmpty()) return changed;
        Entry known = lookup(sid, item.optString("resourceId", ""), se, ep, quality);
        if (known != null) {
            if (se < 0) se = known.se;
            if (ep < 0) ep = known.ep;
        }
        if (quality <= 0 || se < 0 || ep < 0) {
            // Do not relabel an unknown episode/quality as movie 0:0 / 720p.
            if (DashServer.isPlaceholderUrl(original)) {
                item.put("resourceLink", ""); item.put("size", 0); return changed + 1;
            }
            return changed;
        }
        long size = item.optLong("size", 0);
        original = DashServer.unwrapOrigin(original);
        boolean placeholder = DashServer.isPlaceholderUrl(original);
        // An opaque new notice URL may not match the known notice hashes. A drastic size
        // collapse against this exact catalog file is not evidence of a real smaller movie.
        boolean collapsed = known != null && size > 1 && size < known.size / 8;
        if (known != null && (placeholder || size <= 1 || collapsed)) {
            size = known.size;
            if (!known.origin.isEmpty() && !DashServer.isPlaceholderUrl(known.origin)) original = known.origin;
        } else if (placeholder) size = 0; // Unknown is safer than a notice clip's byte count.
        // The catalog's advertised size for this quality, before anything we measured replaces it.
        // Kept because the two numbers routinely disagree by a large factor, and the popup can only
        // show one of them. See recordServedSizes().
        long advertised = size;
        long exact = routes.knownLength(sid, se, ep, quality);
        if (exact > 1) size = exact;
        if (size <= 1) size = 0;
        item.put("resolution", quality);
        item.put("se", se); item.put("ep", ep);
        item.put("size", size);
        if (advertised > 1 && size > 1 && advertised != size) {
            item.put(ADVERTISED_SIZE, advertised);
        }
        item.put("resourceLink", routes.url(sid, se, ep, quality, size, original));
        return changed + 1;
    }

    /**
     * Prefer a real episode over a preview sample, and the tallest resolution over the low stream.
     *
     * <p>Why a series showed 0 B: the catalog answered with direct-file rows, and every one of them
     * was either a {@code /preview/} sample or the {@code /low/480p/} stream while a 1080p file
     * existed. {@link #routeItem} refuses to certify those — correctly, they are not the episode —
     * so the row stayed unknown. Nothing here invents a size. It promotes the row that <em>is</em>
     * the episode and leaves the rest untouched.
     *
     * @return how many rows changed
     */
    static int preferRealEpisodes(JSONObject data, String sid, int subjectType) throws Exception {
        JSONArray list = data.optJSONArray("list");
        if (list == null || list.length() == 0) return 0;
        JSONObject best = DirectFileSelection.bestRow(list, subjectType);
        int changed = 0;
        int bestQuality = DirectFileSelection.qualityOf(best);
        String bestUrl = best == null ? "" : DashServer.unwrapOrigin(link(best));
        int previews = 0, lows = 0;
        // Neutralise the samples and the low stream first. This runs whether or not a real
        // episode was found: a payload where every row is a preview must not keep certifying a
        // 824,720-byte clip as episode 1. That is precisely the 0 B -> fake-bytes failure.
        for (int i = 0; i < list.length(); i++) {
            JSONObject row = list.optJSONObject(i);
            if (row == null || row == best) continue;
            String url = link(row);
            if (DirectFileSelection.isPreview(url)) {
                // A preview is never the episode. Drop the link so nothing can download it,
                // and let the size stay unknown.
                row.put("resourceLink", "");
                row.put("size", 0);
                row.put("previewOnly", true);
                previews++;
                changed++;
                continue;
            }
            if (DirectFileSelection.isLowStream(url) && bestQuality > 0
                    && DirectFileSelection.lowStreamHeight(url) < bestQuality) {
                // Adopt the taller file for this coordinate rather than downloading 480p
                // while a 1080p copy of the same episode is in the same payload.
                row.put("resourceLink", bestUrl);
                row.put("resolution", bestQuality);
                changed++;
                continue;
            }
            if (DirectFileSelection.isLowStream(url)) lows++;
        }
        if (best == null) {
            // Nothing in this payload is an episode. Name the shape once so a field log explains
            // the zero instead of leaving it to be re-investigated.
            try {
                android.util.Log.i("MovieBoxPatch", "direct files " + sid + ": no episode row"
                        + " (rows=" + list.length() + " previews=" + previews
                        + " lowStreamOnly=" + lows + " type=" + subjectType + ")");
            } catch (Throwable ignored) {}
        }
        return changed;
    }

    private static String declaredQualities(JSONObject data) {
        JSONArray choices = data.optJSONArray("collectionResolutions");
        if (choices == null || choices.length() == 0) return "none";
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < choices.length(); i++) {
            JSONObject choice = choices.optJSONObject(i);
            if (choice == null) continue;
            if (out.length() > 0) out.append(',');
            out.append(choice.optInt("resolution", 0));
        }
        return out.length() == 0 ? "none" : out.toString();
    }

    private static boolean hasUnresolvedNotice(JSONArray list) {
        if (list == null) return false;
        for (int i = 0; i < list.length(); i++) {
            JSONObject item = list.optJSONObject(i);
            if (item != null && item.optLong("size", 0) <= 1 && DashServer.isPlaceholderUrl(link(item))) return true;
        }
        return false;
    }

    private static int singleDeclaredQuality(JSONObject data, JSONObject subject) {
        int found = 0;
        JSONArray[] arrays = new JSONArray[]{
                data != null ? data.optJSONArray("collectionResolutions") : null,
                data != null ? data.optJSONArray("resolutions") : null,
                subject != null ? subject.optJSONArray("collectionResolutions") : null,
                subject != null ? subject.optJSONArray("resolutions") : null
        };
        for (JSONArray arr : arrays) {
            if (arr == null) continue;
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.optJSONObject(i);
                int q = o != null ? o.optInt("resolution", 0) : arr.optInt(i, 0);
                if (q <= 0) continue;
                if (found == 0) found = q;
                else if (found != q) return 0;
            }
        }
        return found;
    }

    static String link(JSONObject item) {
        String dl = item.optString("downloadUrl", "");
        if (!dl.isEmpty() && !DashServer.isPlaceholderUrl(dl)) return dl;
        for (String name : new String[]{"resourceLink", "downloadUrl", "url"}) {
            String link = item.optString(name, "");
            if (!link.isEmpty()) return link;
        }
        return "";
    }

    static synchronized void clear() { FILES.clear(); SUBJECTS.clear(); }
}
