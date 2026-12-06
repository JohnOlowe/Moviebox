package hx;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/** Catalog identities, not invented download IDs. No Android/UI or network dependencies. */
public final class HistoryResources {
    public static final int SCHEMA_VERSION = 1;
    private HistoryResources() {}

    public static final class Resource {
        public String subjectId = "";
        public String resourceId = "";
        public String postId = "";
        public String title = "";
        public String url = "";
        public String sourceUrl = "";
        public String uploadBy = "";
        public String releaseDate = "";
        public int se;
        public int ep;
        public int resolution;
        public int position;
        public int totalEpisode = 1;
        public int multiresolution;
        public long size;
        public long duration;

        public boolean isUsable() {
            return !subjectId.isEmpty() && !resourceId.isEmpty()
                    && !resourceId.startsWith("ported_") && !postId.isEmpty()
                    && !postId.startsWith("ported_") && resolution > 0 && size > 0
                    && se >= 0 && ep >= 0;
        }

        /**
         * The catalog named a real, downloadable file for this exact episode and quality, but
         * the byte count is not known yet. That is a different thing from "no file", and it is
         * the state a size probe leaves behind when it runs out of time. Callers must not treat
         * it as zero bytes.
         */
        public boolean isResolvedWithoutSize() {
            return size <= 0 && !subjectId.isEmpty() && !resourceId.isEmpty()
                    && !resourceId.startsWith("ported_") && !postId.isEmpty()
                    && !postId.startsWith("ported_") && resolution > 0
                    && se >= 0 && ep >= 0;
        }

        public String episodeKey() { return key(se, ep); }

        public JSONObject toJson() {
            JSONObject o = new JSONObject();
            try {
                o.put("subjectId", subjectId);
                o.put("resourceId", resourceId);
                o.put("postId", postId);
                o.put("title", title);
                o.put("resourceLink", url);
                o.put("sourceUrl", sourceUrl);
                o.put("uploadBy", uploadBy);
                o.put("releaseDate", releaseDate);
                o.put("se", se);
                o.put("ep", ep);
                o.put("resolution", resolution);
                o.put("position", position);
                o.put("totalEpisode", totalEpisode);
                o.put("multiresolution", multiresolution);
                o.put("size", size);
                o.put("duration", duration);
            } catch (Exception e) {
                throw new IllegalArgumentException("Invalid catalog resource", e);
            }
            return o;
        }
    }

    public static final class Page {
        public final List<Resource> resources = new ArrayList<Resource>();
        public final Set<Integer> qualities = new TreeSet<Integer>(Collections.reverseOrder());
        public boolean valid;
        public boolean qualitiesKnown;
        /** Successful response that positively declares no files (hasResource:false or empty list). */
        public boolean catalogEmpty;
        public boolean malformedResources;
        public boolean hasMore;
        public boolean pagingKnown;
        public String nextPage = "";
        public int totalCount;
    }

    /** Compare persisted catalog fields without allocating two serialized response copies. */
    static boolean sameResource(Resource a, Resource b) {
        if (a == b) return true;
        if (a == null || b == null) return false;
        return a.se == b.se && a.ep == b.ep && a.resolution == b.resolution && a.position == b.position
                && a.totalEpisode == b.totalEpisode && a.multiresolution == b.multiresolution
                && a.size == b.size && a.duration == b.duration
                && java.util.Objects.equals(a.subjectId, b.subjectId) && java.util.Objects.equals(a.resourceId, b.resourceId)
                && java.util.Objects.equals(a.postId, b.postId) && java.util.Objects.equals(a.title, b.title)
                && java.util.Objects.equals(a.url, b.url) && java.util.Objects.equals(a.sourceUrl, b.sourceUrl)
                && java.util.Objects.equals(a.uploadBy, b.uploadBy) && java.util.Objects.equals(a.releaseDate, b.releaseDate);
    }

    public static String key(int se, int ep) { return se + ":" + ep; }

    /** A resource ID can be shared by quality variants; identity for downloads also includes coordinates and quality. */
    public static boolean sameDownloadSelection(String subjectA, int seA, int epA, int qualityA,
                                                String subjectB, int seB, int epB, int qualityB) {
        return subjectA != null && subjectA.equals(subjectB) && seA == seB && epA == epB
                && qualityA > 0 && qualityA == qualityB;
    }

    public static String episodeCacheKey(String subjectId, int se, int ep) {
        // Match DownloadEsHelper.K's existing bytecode exactly.
        return subjectId + se + ep;
    }

    /** SQLite LIKE treats '_' as a wildcard. GLOB treats it as the literal rank separator. */
    public static String rankPredicate(int rank) {
        if (rank <= 0) throw new IllegalArgumentException("Invalid history rank");
        String prefix = "ported_res_" + rank + "_*";
        String marker = "&histRank=" + rank;
        return "(resourceId GLOB '" + prefix + "' OR taskId GLOB '" + prefix
                + "' OR instr(url, '" + marker + "&') > 0 OR substr(url, -"
                + marker.length() + ") = '" + marker + "')";
    }

    public static String ownedPredicate() {
        return "(coalesce(resourceId, '') GLOB 'ported_res_*' OR coalesce(taskId, '') GLOB 'ported_res_*'"
                + " OR instr(coalesce(url, ''), '&histRank=') > 0)";
    }

    public static String quote(String value) {
        return "'" + (value == null ? "" : value.replace("'", "''")) + "'";
    }

    public static boolean protectsFileOrTask(int status, long progress, boolean fileExists) {
        return fileExists || (status >= 1 && status <= 4) || (status != 5 && progress > 0);
    }

    /** A duplicate is the same resource/quality, not just the same episode. */
    public static String duplicateKey(String resourceId, int se, int ep, int resolution) {
        if (resourceId != null && !resourceId.isEmpty() && !resourceId.startsWith("ported_")) {
            return "resource:" + resourceId + ":" + resolution;
        }
        return "history:" + key(se, ep) + ":" + resolution;
    }

    public static Page parse(String raw, String subjectId) {
        Page page = new Page();
        if (raw == null || raw.isEmpty() || subjectId == null || subjectId.isEmpty()) return page;
        try {
            JSONObject root = new JSONObject(raw);
            if (root.has("code") && !"0".equals(root.optString("code", ""))) return page;
            JSONObject data = root.optJSONObject("data");
            if (data == null) data = root;
            String sid = text(data, "subjectId", subjectId);
            if (!subjectId.equals(sid)) return page;
            Resource base = new Resource();
            base.subjectId = subjectId;
            base.resolution = data.optInt("resolution", 0);
            base.se = data.optInt("se", 0);
            base.ep = data.optInt("ep", 0);
            base.totalEpisode = Math.max(1, data.optInt("totalEpisode", 1));
            base.releaseDate = text(data, "releaseDate", "");
            JSONObject subject = data.optJSONObject("subject");
            Set<Integer> declaredQualities = new TreeSet<Integer>();
            readQualities(data.optJSONArray("collectionResolutions"), declaredQualities);
            readQualities(data.optJSONArray("resolutions"), declaredQualities);
            if (subject != null && subjectId.equals(text(subject, "subjectId", subjectId))) {
                readQualities(subject.optJSONArray("collectionResolutions"), declaredQualities);
                readQualities(subject.optJSONArray("resolutions"), declaredQualities);
            }
            int subjectType = data.optInt("subjectType", subject != null ? subject.optInt("subjectType", 0) : 0);
            if (base.resolution <= 0 && subjectType == 1 && declaredQualities.size() == 1) {
                JSONArray topDetectors = data.optJSONArray("resourceDetectors");
                if (topDetectors != null && topDetectors.length() == 1) {
                    JSONObject onlyDet = topDetectors.optJSONObject(0);
                    JSONArray rl = onlyDet != null ? onlyDet.optJSONArray("resolutionList") : null;
                    if (onlyDet != null && onlyDet.optInt("resolution", 0) <= 0
                            && (rl == null || rl.length() == 0) && onlyDet.optInt("totalEpisode", 1) <= 1) {
                        base.resolution = declaredQualities.iterator().next().intValue();
                    }
                }
            }
            LinkedHashMap<String, Resource> unique = new LinkedHashMap<String, Resource>();
            for (String name : new String[]{"list", "items", "downloads", "resourceDetectors", "resolutionList"}) {
                JSONArray arr = data.optJSONArray(name);
                if (arr != null) {
                    page.valid = true;
                    readArray(arr, base, unique, 0, page);
                }
            }
            if (subject != null && subjectId.equals(text(subject, "subjectId", subjectId))) {
                JSONArray detectors = subject.optJSONArray("resourceDetectors");
                if (detectors != null) {
                    page.valid = true;
                    readArray(detectors, base, unique, 0, page);
                }
            }
            page.resources.addAll(unique.values());
            for (Resource r : page.resources) page.qualities.add(Integer.valueOf(r.resolution));
            JSONArray declared = data.optJSONArray("collectionResolutions");
            Set<Integer> collectionQualities = new TreeSet<Integer>();
            readQualities(declared, collectionQualities);
            page.qualitiesKnown = declared != null && declared.length() > 0;
            if (declared != null) for (int i = 0; i < declared.length(); i++) {
                JSONObject quality = declared.optJSONObject(i);
                if ((quality == null ? declared.optInt(i, 0) : quality.optInt("resolution", 0)) <= 0) page.qualitiesKnown = false;
            }
            page.qualities.addAll(collectionQualities);
            // Only a successful, subject-scoped response can testify that a title owns no files.
            // A resource list that exists but is empty, or an explicit hasResource:false, is a
            // trailer-only catalog entry: no episode can ever have a real size.
            boolean hasResource = CatalogSubjectCapability.parseHasResource(raw) == CatalogSubjectCapability.NO_RESOURCES;
            boolean sawListField = data.has("list") || data.has("items") || data.has("downloads")
                    || data.has("resourceDetectors");
            // An empty list with no declared qualities is only proof when the response also
            // carries no total/paging volume; an empty first page of a real catalog is not.
            int declaredCount = data.optInt("totalEpisode", data.optInt("totalCount", 0));
            page.catalogEmpty = page.resources.isEmpty() && (hasResource
                    || (sawListField && declaredQualities.size() == 0 && declaredCount <= 0
                        && !page.malformedResources));
            JSONObject pager = data.optJSONObject("pager");
            if (pager != null) {
                page.pagingKnown = pager.opt("hasMore") instanceof Boolean;
                page.hasMore = pager.optBoolean("hasMore", false);
                page.nextPage = text(pager, "nextPage", "");
                page.totalCount = pager.optInt("totalCount", 0);
            }
        } catch (Exception ignored) {
            // A failed/partial response must never replace a previously resolved resource.
            page.valid = false;
        }
        return page;
    }

    public static Resource fromJson(JSONObject o) {
        if (o == null) return null;
        Resource r = readResource(o, new Resource());
        if (r.isUsable()) return r;
        return o.has("size") && r.isResolvedWithoutSize() ? r : null;
    }

    private static void readArray(JSONArray arr, Resource parent, Map<String, Resource> out, int depth, Page page) {
        if (depth > 6) { page.malformedResources = true; return; }
        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.optJSONObject(i);
            if (o == null) continue;
            if (!parent.subjectId.equals(text(o, "subjectId", parent.subjectId))) continue;
            Resource r = readResource(o, parent);
            r.position = o.optInt("position", i + 1);
            boolean nested = false;
            for (String key : new String[]{"resolutions", "resolutionList"}) {
                JSONArray variants = o.optJSONArray(key);
                if (variants != null && variants.length() > 0) {
                    nested = true;
                    readArray(variants, r, out, depth + 1, page);
                }
            }
            if (!nested) {
                if (r.resolution > 0) page.qualities.add(Integer.valueOf(r.resolution));
                if (r.isUsable()) out.put(r.resourceId + ":" + r.resolution + ":" + r.episodeKey(), r);
                else if (o.has("size") && r.isResolvedWithoutSize()) {
                    // The router stamped size=0 on a file the catalog named: the byte count is
                    // unknown, not absent. Keep the identity a retry needs.
                    // (An item that omits "size" entirely is malformed and still dropped.)
                    out.put(r.resourceId + ":" + r.resolution + ":" + r.episodeKey(), r);
                }
                else if (o.has("resourceId") || o.has("size")) page.malformedResources = true;
            }
        }
    }

    private static Resource readResource(JSONObject o, Resource p) {
        Resource r = new Resource();
        r.subjectId = text(o, "subjectId", p.subjectId);
        r.se = o.optInt("se", p.se);
        r.ep = o.optInt("ep", p.ep);
        r.resolution = o.optInt("resolution", p.resolution);
        // A parent ID or size belongs to that quality only; never invent an ID for a variant.
        boolean sameQuality = r.resolution == p.resolution;
        r.resourceId = text(o, "resourceId", sameQuality ? p.resourceId : "");
        r.postId = text(o, "postId", p.postId);
        r.title = text(o, "title", text(o, "name", p.title));
        String dlUrl = text(o, "downloadUrl", "");
        String resLink = text(o, "resourceLink", "");
        if (!dlUrl.isEmpty()) {
            r.url = dlUrl;
            r.sourceUrl = text(o, "sourceUrl", !resLink.isEmpty() ? resLink : p.sourceUrl);
        } else {
            r.url = !resLink.isEmpty() ? resLink : text(o, "url", p.url);
            r.sourceUrl = text(o, "sourceUrl", p.sourceUrl);
        }
        r.uploadBy = text(o, "uploadBy", p.uploadBy);
        r.releaseDate = text(o, "releaseDate", p.releaseDate);
        long ownSize = o.optLong("size", 0L);
        if (ownSize <= 0 && o.optInt("totalEpisode", p.totalEpisode) <= 1) {
            ownSize = o.optLong("firstSize", 0L);
            if (ownSize <= 0 && o.has("firstSize")) ownSize = o.optLong("totalSize", 0L);
        }
        r.size = ownSize > 0 ? ownSize : (sameQuality ? p.size : 0L);
        r.duration = o.optLong("duration", p.duration);
        r.totalEpisode = Math.max(1, o.optInt("totalEpisode", p.totalEpisode));
        r.multiresolution = o.optInt("multiresolution", r.se == 0 && r.ep == 0 ? 1 : 0);
        r.position = o.optInt("position", p.position);
        return r;
    }

    private static String text(JSONObject o, String key, String fallback) {
        if (!o.has(key) || o.isNull(key)) return fallback == null ? "" : fallback;
        return o.optString(key, fallback == null ? "" : fallback).trim();
    }

    public static void readQualities(JSONArray arr, Set<Integer> out) {
        if (arr == null) return;
        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.optJSONObject(i);
            int q = o == null ? arr.optInt(i, 0) : o.optInt("resolution", 0);
            if (q > 0) out.add(Integer.valueOf(q));
        }
    }

    /** Series: highest available per episode. Movies: preserve the historical quality if known. */
    public static Resource choose(List<Resource> candidates, String subjectId, int se, int ep,
                                  int historicalQuality, boolean series) {
        Resource best = null;
        if (candidates == null) return null;
        for (Resource r : candidates) {
            if (r == null || !r.isUsable() || !subjectId.equals(r.subjectId) || r.se != se || r.ep != ep) continue;
            if (!series && historicalQuality > 0 && r.resolution != historicalQuality) continue;
            if (best == null || r.resolution > best.resolution) best = r;
        }
        return best;
    }

    public static long totalSize(Map<String, Resource> resources) {
        long sum = 0;
        if (resources != null) for (Resource r : resources.values()) {
            if (r != null && r.size > 0 && Long.MAX_VALUE - sum >= r.size) sum += r.size;
        }
        return sum;
    }
}
