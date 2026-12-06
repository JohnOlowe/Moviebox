package hx;

import java.text.Normalizer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Conservative exact-title classification, separate from fuzzy suggestions and total hit count. */
public final class HistoryMatchPolicy {
    private HistoryMatchPolicy() {}

    public static final class Assessment {
        public int exactCount;
        public boolean complete;
        public boolean safe;
        public DownloadHistoryManager.CandidateSubject unique;
    }

    public static String normalize(String title) {
        if (title == null) return "";
        return Normalizer.normalize(title.trim(), Normalizer.Form.NFKC)
                .replace('\u2019', '\'').replace('_', ' ')
                .replaceAll("(?i)^\\s*(?:2160|1440|1080|720|480|360|240)p\\s+", "")
                .replaceAll("(?i)\\.(?:mp4|mkv|avi|webm|mov)$", "")
                .trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }

    /** 1 = exhausted, 0 = another page, -1 = insufficient evidence (e.g. a truncated v2 group). */
    public static int pageState(String raw) {
        try {
            org.json.JSONObject root = new org.json.JSONObject(raw);
            if (root.has("code") && !"0".equals(root.optString("code", ""))) return -1;
            org.json.JSONObject data = root.optJSONObject("data");
            if (data == null) data = root;
            org.json.JSONArray groups = data.optJSONArray("results");
            if (groups != null) for (int i = 0; i < groups.length(); i++) {
                org.json.JSONObject group = groups.optJSONObject(i);
                if (group != null) {
                    if (group.has("showMore") && !Boolean.FALSE.equals(group.opt("showMore"))) return -1;
                    if (!group.has("showMore") && (group.has("subjects") || !group.optString("moreTabId", "").isEmpty())) return -1;
                }
            }
            org.json.JSONObject pager = data.optJSONObject("pager");
            if (pager != null && pager.has("hasMore")) return booleanPageState(pager.opt("hasMore"));
            if (data.has("hasMore")) return booleanPageState(data.opt("hasMore"));
        } catch (Exception ignored) {}
        return -1;
    }

    private static int booleanPageState(Object value) {
        if (Boolean.TRUE.equals(value)) return 0;
        if (Boolean.FALSE.equals(value)) return 1;
        return -1;
    }

    public static Assessment assess(String title, int subjectType, String hintYear,
                                    List<DownloadHistoryManager.CandidateSubject> candidates,
                                    boolean complete) {
        Assessment out = new Assessment();
        out.complete = complete;
        String target = normalize(title);
        Map<String, DownloadHistoryManager.CandidateSubject> exact =
                new LinkedHashMap<String, DownloadHistoryManager.CandidateSubject>();
        java.util.Set<String> untypedExact = new java.util.HashSet<String>();
        if (!target.isEmpty() && candidates != null) {
            for (DownloadHistoryManager.CandidateSubject c : candidates) {
                if (c == null || c.subjectId == null || c.subjectId.isEmpty()
                        || c.subjectId.startsWith("ported_") || !target.equals(normalize(c.title))) continue;
                if (!c.subjectTypeKnown) untypedExact.add(c.subjectId);
                else if (c.subjectType == subjectType) exact.put(c.subjectId, c);
            }
        }
        // A trailer-only twin is the same title, year and type, so it counts as an exact hit
        // unless one of the hits is positively known to own files. In that case the resource-
        // bearing subject is the only acceptable unique match.
        boolean anyHasResources = false;
        for (DownloadHistoryManager.CandidateSubject c : exact.values()) {
            if (c.catalogCapability == CatalogSubjectCapability.HAS_RESOURCES) { anyHasResources = true; break; }
        }
        if (anyHasResources) {
            java.util.Iterator<Map.Entry<String, DownloadHistoryManager.CandidateSubject>> it =
                    exact.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().catalogCapability == CatalogSubjectCapability.NO_RESOURCES) it.remove();
            }
            untypedExact.clear();
        }
        out.exactCount = exact.size();
        if (out.exactCount == 1) {
            out.unique = exact.values().iterator().next();
            boolean yearAgrees = hintYear == null || hintYear.isEmpty() || hintYear.equals(out.unique.getYear());
            untypedExact.removeAll(exact.keySet());
            out.safe = complete && yearAgrees && untypedExact.isEmpty()
                    && !CatalogSubjectCapability.blocksDownloads(out.unique.catalogCapability);
        }
        return out;
    }
}
