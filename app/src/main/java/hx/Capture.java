package hx;

import okhttp3.HttpUrl;
import okhttp3.Request;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A proxy inside the app.
 *
 * The question was how to see every request the official app makes. A PC-side proxy (mitmproxy,
 * HTTP Toolkit) works on this build - it is debuggable, and its network security config trusts user
 * certificates through `debug-overrides` - but a proxy sees one request at a time and needs a
 * laptop on the same Wi-Fi. This class is the same thing from inside the process, where the body is
 * already decrypted, and it costs one line per request:
 *
 *   capture path /wefeed-mobile-bff/subject-api/resource/v2
 *   capture body /wefeed-mobile-bff/subject-api/resource/v2 {"code":0,"data":{"pager":…}}
 *
 * The path inventory is the useful part: it lists every endpoint the app talks to, deduplicated, so
 * "what does the app actually ask for" becomes a list instead of a guess. Bodies are captured only
 * for the four endpoints that decide what a download is, and only a few times each, because a
 * logcat dump is the deliverable and nobody wants 10158 lines of them.
 */
final class Capture {

    /** Endpoints whose bodies decide what a download is. */
    private static final String[] BODY_PATHS = new String[]{
            "/subject-api/resource",     // includes /resource/v2 - the download list
            "/subject-api/play-info",    // the manifest / play ladder
            "/subject-api/get",          // the subject detail with resourceDetectors
            "/subject-api/season-info",  // episode counts
            "/subject-api/search",       // the search answer: 0 results and a 406 look identical
    };

    private static final int MAX_PATHS = 120;
    private static final int MAX_BODY_CAPTURES = 14;
    private static final int BODY_CHARS = 2400;
    private static final int BODIES_PER_PATH = 3;

    /** Paths whose answer status is worth one line each. */
    private static final String[] STATUS_PATHS = new String[]{
            "/subject-api/search",
            "/subject-api/get",
            "/subject-api/resource",
    };

    private static final Map<String, Integer> PATHS = new LinkedHashMap<String, Integer>();
    private static final Map<String, Integer> STATUSES = new LinkedHashMap<String, Integer>();
    private static final int MAX_STATUS_PATHS = 40;
    private static final Map<String, Integer> BODIES = new LinkedHashMap<String, Integer>();
    private static int bodiesCaptured;
    private static volatile boolean enabled = true;

    private Capture() {}

    static void setEnabled(boolean on) { enabled = on; }

    /** Call for every intercepted request. Bounded and deduplicated. */
    static void note(Request req) {
        if (!enabled || req == null || req.url() == null) return;
        try {
            String path = req.url().encodedPath();
            if (path == null || !path.contains("/wefeed-mobile-bff/")) return;
            synchronized (PATHS) {
                Integer seen = PATHS.get(path);
                if (seen != null) {
                    PATHS.put(path, seen + 1);
                    return;
                }
                if (PATHS.size() >= MAX_PATHS) return;
                PATHS.put(path, 1);
            }
            DashServer.logI("capture path " + req.method() + " " + path
                    + (req.url().query() != null ? "  [" + briefQuery(req.url().query()) + "]" : ""));
        } catch (Throwable ignored) {
        }
    }

    /** Call with the raw body of an intercepted response, before it is rewritten. */
    static void body(String path, String raw) {
        if (!enabled || raw == null || raw.isEmpty() || path == null) return;
        String bucket = "";
        for (String candidate : BODY_PATHS) {
            if (path.contains(candidate)) { bucket = candidate; break; }
        }
        if (bucket.isEmpty()) return;
        synchronized (BODIES) {
            int already = BODIES.containsKey(bucket) ? BODIES.get(bucket) : 0;
            if (already >= BODIES_PER_PATH || bodiesCaptured >= MAX_BODY_CAPTURES) return;
            BODIES.put(bucket, already + 1);
            bodiesCaptured++;
        }
        try {
            DashServer.logI("capture body " + path + " " + truncate(raw));
        } catch (Throwable ignored) {
        }
    }

    /**
     * One line per list-ish path: the HTTP status, the body's own `code`, and its size.
     *
     * A search that answers `code:0` with an empty list and a search refused with `code:406` look
     * the same on screen ("nothing found") and cannot be told apart from row counts alone. Three
     * numbers settle it, and they cost one line each.
     */
    static void status(String path, int httpCode, String raw) {
        if (!enabled || path == null) return;
        String bucket = "";
        for (String candidate : STATUS_PATHS) {
            if (path.contains(candidate)) { bucket = candidate; break; }
        }
        if (bucket.isEmpty()) return;
        synchronized (STATUSES) {
            Integer already = STATUSES.get(bucket);
            if (already != null) {
                STATUSES.put(bucket, already + 1);
                return;
            }
            if (STATUSES.size() >= MAX_STATUS_PATHS) return;
            STATUSES.put(bucket, 1);
        }
        String bodyCode = "?";
        String reason = "";
        try {
            int at = raw.indexOf("\"code\"");
            if (at >= 0) {
                int colon = raw.indexOf(':', at);
                int end = colon + 1;
                while (end < raw.length() && end < colon + 12
                        && (Character.isDigit(raw.charAt(end)) || raw.charAt(end) == ' '
                        || raw.charAt(end) == '-')) {
                    end++;
                }
                bodyCode = raw.substring(colon + 1, end).trim();
            }
            int reasonAt = raw.indexOf("\"reason\"");
            if (reasonAt < 0) reasonAt = raw.indexOf("\"message\"");
            if (reasonAt >= 0) {
                int first = raw.indexOf('"', raw.indexOf(':', reasonAt) + 1);
                int second = first < 0 ? -1 : raw.indexOf('"', first + 1);
                if (second > first) reason = " reason=" + raw.substring(first + 1, second);
            }
        } catch (Throwable ignored) {
        }
        try {
            DashServer.logI("capture status " + path + " http=" + httpCode + " code=" + bodyCode
                    + reason + " bytes=" + (raw == null ? 0 : raw.length()));
        } catch (Throwable ignored) {
        }
    }

    /** The parameters, without the noise ones every call repeats. */
    static String briefQuery(String query) {
        if (query == null) return "";
        StringBuilder out = new StringBuilder();
        for (String pair : query.split("&")) {
            if (pair.isEmpty()) continue;
            if (pair.startsWith("host=") || pair.startsWith("deviceId=") || pair.startsWith("nonce=")
                    || pair.startsWith("sign=") || pair.startsWith("ts=") || pair.startsWith("traceId=")) {
                continue;
            }
            if (out.length() > 0) out.append('&');
            out.append(pair);
        }
        return out.toString();
    }

    static String truncate(String raw) {
        String oneLine = raw.replace('\n', ' ').replace('\r', ' ');
        return oneLine.length() <= BODY_CHARS ? oneLine : oneLine.substring(0, BODY_CHARS) + "…";
    }

    /** Used by tests. */
    static void reset() {
        synchronized (PATHS) { PATHS.clear(); }
        synchronized (BODIES) { BODIES.clear(); }
        synchronized (STATUSES) { STATUSES.clear(); }
        bodiesCaptured = 0;
    }
}
