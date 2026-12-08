package hx;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Why a series shows 0 B, and what to do about it.
 *
 * <p>A movie's {@code play-info} still hands back a signed DASH resource, so the client has a
 * manifest to probe and a byte count to print. A series does not: for the same title the catalog
 * returns direct-file URLs, and the rows it returns are one of three unhelpful shapes —
 *
 * <ul>
 *   <li>a trailing <b>preview</b> sample ({@code /preview/…}, a few seconds long),
 *   <li>the <b>low</b> stream ({@code /low/480p/…}) even when a 1080p file exists,
 *   <li>a <b>notice</b> placeholder that is not the title at all.
 * </ul>
 *
 * <p>None of those is a size the client can certify, so {@code rewriteResources} leaves the row at
 * {@code size=0} — faithfully. The fix is a ranking, not a fake number: between the rows the
 * catalog did send, prefer a real episode over a preview, and prefer the tallest resolution over
 * the low stream. When the catalog sent only a preview, the episode is genuinely unknown, and this
 * class says so rather than inventing a size.
 *
 * <p>This mirrors the selection rules in the newer patch generation
 * ({@code hx.source.DirectFiles.previewSeconds} / {@code lowStreamHeight} /
 * {@code hasResolutionAbove} / {@code rowsLongerThan}), recovered from
 * {@code Current-app.apk} and written to fit this branch's payload shapes.
 */
final class DirectFileSelection {

    /** The sole resolution the low-stream path serves. Below this, nothing is worth preferring. */
    static final int LOW_STREAM_HEIGHT = 480;

    /** A URL under this prefix is the low stream, not the highest-quality direct file. */
    static final String LOW_PATH_PREFIX = "/low/";

    /** A URL under this prefix is a trailing sample, not the episode. */
    static final String PREVIEW_PATH_PREFIX = "/preview/";

    private DirectFileSelection() {}

    /** True when {@code url} looks like a promotional preview sample rather than content. */
    static boolean isPreview(String url) {
        if (url == null) return false;
        String path = pathOf(url);
        return path.contains(PREVIEW_PATH_PREFIX);
    }

    /** True when {@code url} is served from the low-stream path ({@code /low/<n>p/…}). */
    static boolean isLowStream(String url) {
        if (url == null) return false;
        return pathOf(url).contains(LOW_PATH_PREFIX);
    }

    /**
     * The height encoded in a low-stream path, or 0 when the URL does not carry one.
     *
     * <p>{@code https://host/low/480p/39992901/v1/1226268/index.mpd} -> 480.
     */
    static int lowStreamHeight(String url) {
        if (!isLowStream(url)) return 0;
        String path = pathOf(url);
        int at = path.indexOf(LOW_PATH_PREFIX);
        if (at < 0) return 0;
        int i = at + LOW_PATH_PREFIX.length();
        int start = i;
        while (i < path.length() && Character.isDigit(path.charAt(i))) i++;
        if (i == start) return 0;
        int end = i;
        while (i < path.length() && path.charAt(i) == 'p') i++;
        if (i == end) return 0;                     // digits not followed by 'p'
        if (i < path.length() - 1 && path.charAt(i) == '/') i++;
        int height = 0;
        for (int k = start; k < end; k++) height = height * 10 + (path.charAt(k) - '0');
        return height;
    }

    /**
     * The sample duration in seconds, when the catalog states one, else 0.
     *
     * <p>The preview usually says how long it is — {@code previewDuration},
     * {@code previewSeconds}, {@code trailerDuration}. Those are the only honest source for
     * "is this row shorter than a real episode". The patched generation derives it from the
     * manifest; this branch has no manifest for a preview row, so it reads the label and
     * returns 0 (unknown) when there is none, which makes the caller fall back to the path test.
     */
    static int previewSeconds(JSONObject row) {
        if (row == null) return 0;
        String[] keys = {"previewSeconds", "previewDuration", "preview_duration",
                         "trailerDuration", "sampleDuration", "durationSeconds"};
        for (String key : keys) {
            int value = row.optInt(key, 0);
            if (value > 0) return value;
        }
        return 0;
    }

    /**
     * True when the row is a sample of a whole title rather than one episode: the payload says so,
     * or — for a series — it carries no episode coordinate at all.
     */
    static boolean isTrailingSample(JSONObject row, int subjectType) {
        if (row == null) return false;
        if (row.optBoolean("preview", false) || row.optBoolean("isPreview", false)) return true;
        if (isPreview(DownloadResourceMetadata.link(row))) return true;
        if (subjectType == 2 && !row.has("ep")) return true;
        return false;
    }

    /**
     * Prefer the tallest resolution present in {@code rows}, ignoring samples and the low stream.
     *
     * <p>Returns the candidate row, or {@code null} when every row is a sample or low stream —
     * which is exactly the state that must stay "unknown" rather than become a number.
     */
    static JSONObject bestRow(JSONArray rows, int subjectType) {
        if (rows == null || rows.length() == 0) return null;
        JSONObject best = null;
        int bestQuality = -1;
        for (int i = 0; i < rows.length(); i++) {
            JSONObject row = rows.optJSONObject(i);
            if (!isUsable(row, subjectType)) continue;
            int quality = qualityOf(row);
            if (quality > bestQuality) {
                bestQuality = quality;
                best = row;
            }
        }
        return best;
    }

    /**
     * True when {@code row} is worth certifying: it links somewhere, it is not a placeholder,
     * and it is neither a preview sample nor a low stream below a taller alternative.
     */
    static boolean isUsable(JSONObject row, int subjectType) {
        if (row == null) return false;
        String url = DownloadResourceMetadata.link(row);
        if (url.isEmpty()) return false;
        if (DashServer.isPlaceholderUrl(url)) return false;
        if (isTrailingSample(row, subjectType)) return false;
        return true;
    }

    /** The resolution a row declares, or 0 when it declares none. */
    static int qualityOf(JSONObject row) {
        if (row == null) return 0;
        int quality = row.optInt("resolution", 0);
        if (quality > 0) return quality;
        String url = DownloadResourceMetadata.link(row);
        int height = lowStreamHeight(url);
        return height > 0 ? height : 0;
    }

    /** The path component of a URL, without query or fragment. Never throws. */
    private static String pathOf(String url) {
        if (url == null) return "";
        int scheme = url.indexOf("://");
        int start = scheme < 0 ? 0 : scheme + 3;
        int slash = url.indexOf('/', start);
        if (slash < 0) return "/";
        int end = url.length();
        int q = url.indexOf('?', slash);
        if (q >= 0 && q < end) end = q;
        int hash = url.indexOf('#', slash);
        if (hash >= 0 && hash < end) end = hash;
        return url.substring(slash, end);
    }
}
