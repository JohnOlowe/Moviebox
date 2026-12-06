package hx;

import org.json.JSONObject;

/**
 * Whether a catalog subject actually owns downloadable files.
 *
 * A MovieBox title often exists twice: the real series/movie, and a bare "Trailer-&lt;title&gt;"
 * subject that carries a poster and a trailer but no episode files. Only the `hasResource`
 * flag distinguishes them. Auto-matching uses title/year/type and cannot see that difference,
 * so a History rank can be linked to the trailer-only subject; the catalog then answers every
 * resource request with `seasons: []`, every episode stays unknown and shows 0 B, and the
 * download never starts.
 *
 * The decision is deliberately three-valued: only an explicit JSON boolean is treated as
 * evidence. A missing field, a string, a redirect page or a region error must never be
 * reported as "this title has no files".
 */
final class CatalogSubjectCapability {
    static final int UNKNOWN = 0;
    static final int HAS_RESOURCES = 1;
    static final int NO_RESOURCES = -1;

    private CatalogSubjectCapability() {}

    /**
     * Reads `data.subject.hasResource` (or a root-level `hasResource` / `subject.hasResource`)
     * from a subject/get, subject detail or season-info response. Anything that is not a
     * well-formed, successful catalog response is UNKNOWN.
     */
    static int parseHasResource(String raw) {
        if (raw == null || raw.isEmpty()) return UNKNOWN;
        String trimmed = raw.trim();
        if (!trimmed.startsWith("{")) return UNKNOWN; // HTML notice page, empty body, proxy error
        try {
            JSONObject root = new JSONObject(trimmed);
            if (root.has("code")) {
                String code = root.optString("code", "");
                if (!code.isEmpty() && !"0".equals(code.trim())) return UNKNOWN;
            }
            Object dataNode = root.opt("data");
            JSONObject data = dataNode instanceof JSONObject ? (JSONObject) dataNode : null;
            JSONObject subject = data != null ? data.optJSONObject("subject") : null;
            int state = read(subject);
            if (state != UNKNOWN) return state;
            state = read(data);
            if (state != UNKNOWN) return state;
            return read(root);
        } catch (Exception e) {
            return UNKNOWN;
        }
    }

    private static int read(JSONObject node) {
        if (node == null) return UNKNOWN;
        Object value = node.opt("hasResource");
        if (value instanceof Boolean) return ((Boolean) value).booleanValue() ? HAS_RESOURCES : NO_RESOURCES;
        return UNKNOWN;
    }

    /**
     * A verified match is only usable when the catalog has not positively said it is empty.
     * Unknown stays usable: an unrelated request failure must not break existing downloads.
     */
    static boolean blocksDownloads(int capability) {
        return capability == NO_RESOURCES;
    }
}
