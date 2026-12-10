package hx;

import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * Route F: the two calls the official app makes before it downloads anything.
 *
 * Recovered from the old APK (classes8.dex, still readable) and confirmed against the phone's
 * own HTTP log:
 *
 *   GET  /wefeed-mobile-bff/subject-api/resource/v2?subjectId=..&page=1&perPage=10&all=0
 *        &startPosition=1&endPosition=1&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true
 *   POST /wefeed-mobile-bff/subject-api/start-download-resource
 *        {"items":[{"subjectId":"..","resourceId":"..","episode":N}]}
 *
 * Three differences from what this client does today: the endpoint is v2 and not v1, the
 * query says resolution=0 and isVip=true, and the claim is never made at all. Both calls
 * answer 200 in the log within 30 ms of a download task being created.
 *
 * This class only asks the questions and reports the answers; it never decides that a URL is
 * good on the strength of a heuristic. looksLikeNotice() exists to make a log line readable,
 * not to gate behaviour.
 */
final class DownloadResourceDoor {

    static final String PATH_V2 = "/wefeed-mobile-bff/subject-api/resource/v2";
    static final String PATH_START = "/wefeed-mobile-bff/subject-api/start-download-resource";

    /** Same shape as the official call, with its own numbers. */
    static String resourceQuery(String subjectId, int resolution, int se, int ep) {
        return "subjectId=" + subjectId
                + "&page=1&perPage=10&all=0&startPosition=1&endPosition=1&pagerMode=0"
                + "&resolution=" + resolution
                + "&se=" + se
                + "&epFrom=" + ep + "&epTo=" + ep
                + "&isVip=true";
    }

    /**
     * Exactly the three fields the app's StartlDownloadBean carries - no more, no less - in the
     * order it declares them. Built by hand rather than with a JSONObject so the bytes are the
     * same on every run.
     */
    static String claimBody(String subjectId, String resourceId, int episode) {
        if (subjectId == null || resourceId == null) return null;
        return "{\"items\":[{\"subjectId\":\"" + escape(subjectId)
                + "\",\"resourceId\":\"" + escape(resourceId)
                + "\",\"episode\":" + episode + "}]}";
    }

    private static String escape(String value) {
        StringBuilder out = new StringBuilder(value.length() + 8);
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '"' || c == '\\') out.append('\\').append(c);
            else if (c < 0x20) out.append(' ');
            else out.append(c);
        }
        return out.toString();
    }

    /** First media URL anywhere in a resource response, preferring the shape the app uses. */
    static String firstMediaUrl(String json) {
        if (json == null || json.isEmpty()) return null;
        String[] preferred = {"downloadUrl", "resourceUrl", "playUrl", "playUrls", "mp4Url", "url"};
        for (String key : preferred) {
            String v = firstStringAfter(json, key);
            if (v != null && v.startsWith("http")) return v;
        }
        return firstStringAfter(json, ".mp4");
    }

    /** resourceId of the first resource row, which the claim call needs. */
    static String firstResourceId(String json) {
        if (json == null) return null;
        String v = firstStringAfter(json, "resourceId");
        return v != null && !v.isEmpty() ? v : null;
    }

    /**
     * Reads `"key":"value"` without a JSON parser, so it also works on the trimmed bodies we get
     * to log. Returns null when the key is absent.
     */
    private static String firstStringAfter(String json, String key) {
        if (json == null) return null;
        if (key.startsWith(".")) return firstLinkEndingIn(json, key);
        int i = json.indexOf("\"" + key + "\"");
        if (i < 0) return null;
        int colon = json.indexOf(':', i);
        if (colon < 0) return null;
        int q = json.indexOf('"', colon);
        if (q < 0) return null;
        int end = json.indexOf('"', q + 1);
        if (end < 0) return null;
        return json.substring(q + 1, end);
    }

    /** Url characters, so a link is not cut short by an 'n' in the middle of a filename. */
    private static final String URL_CHARS =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-._~:/?#[]@!$&()*+,;=%";

    private static String firstLinkEndingIn(String json, String suffix) {
        int at = json.indexOf("http");
        while (at >= 0) {
            int end = at;
            while (end < json.length() && URL_CHARS.indexOf(json.charAt(end)) >= 0) end++;
            String candidate = json.substring(at, end);
            if (candidate.endsWith(suffix)) return candidate;
            at = json.indexOf("http", end);
        }
        return null;
    }

    /**
     * A notice clip, for readability in logs only. The gate serves short clips from the
     * `other/` folder; real downloads in the log come from
     * `bcdn.hakunaymatata.com/resource/h265/<md5>.mp4`. Nothing is decided on this.
     */
    static boolean looksLikeNotice(String url) {
        if (url == null) return false;
        String lower = url.toLowerCase();
        return lower.contains("/other/") || lower.contains("notice") || lower.contains("placeholder");
    }

    /** "host/…last-segment" - enough to recognise the answer without pasting a signed URL. */
    static String describe(String url) {
        if (url == null) return "none";
        try {
            HttpUrl parsed = HttpUrl.parse(url);
            if (parsed == null) return url.length() > 60 ? url.substring(0, 60) + "…" : url;
            String path = parsed.encodedPath();
            String tail = path.substring(path.lastIndexOf('/') + 1);
            return parsed.host() + "/" + tail;
        } catch (Throwable t) {
            return "unparseable";
        }
    }

    /** What one probe found. Every field is already a log-ready string. */
    static final class Result {
        String v2Log = "not tried";
        String url;
        String urlLog;
        String resourceId;
        String claimLog = "not tried";
        String v2AfterClaimLog = "not tried";
    }

    interface Transport {
        /** @return "status body" or null */
        String get(String pathAndQuery);
        /** @return "status body" or null */
        String post(String path, String jsonBody);
    }

    static Result probe(Transport transport, String subjectId, int se, int ep) {
        Result result = new Result();
        if (transport == null || subjectId == null || subjectId.isEmpty()) return result;

        String first = transport.get(PATH_V2 + "?" + resourceQuery(subjectId, 0, se, ep));
        String firstBody = bodyOf(first);
        result.v2Log = statusOf(first) + " " + describe(firstMediaUrl(firstBody))
                + (looksLikeNotice(firstMediaUrl(firstBody)) ? " (notice)" : "");
        result.url = firstMediaUrl(firstBody);
        result.urlLog = describe(result.url);
        result.resourceId = firstResourceId(firstBody);
        if (result.resourceId == null) {
            result.claimLog = "skipped, no resourceId in the v2 body";
            return result;
        }

        String claim = transport.post(PATH_START, claimBody(subjectId, result.resourceId, ep));
        result.claimLog = statusOf(claim) + " " + oneLine(bodyOf(claim));

        String again = transport.get(PATH_V2 + "?" + resourceQuery(subjectId, 0, se, ep));
        String againBody = bodyOf(again);
        String againUrl = firstMediaUrl(againBody);
        result.v2AfterClaimLog = statusOf(again) + " " + describe(againUrl)
                + (looksLikeNotice(againUrl) ? " (notice)" : "");
        if (againUrl != null && !againUrl.equals(result.url)) {
            result.url = againUrl;
            result.urlLog = describe(againUrl);
        }
        return result;
    }

    /** Live transport built on the client this app already uses. */
    static Transport httpTransport() {
        return new Transport() {
            @Override public String get(String pathAndQuery) {
                return call("GET", pathAndQuery, null);
            }

            @Override public String post(String path, String jsonBody) {
                return call("POST", path, jsonBody);
            }

            private String call(String method, String pathAndQuery, String jsonBody) {
                OkHttpClient client = CloudFrontPlayInfoClient.getOrResolveHttpClient();
                HttpUrl base = CloudFrontPlayInfoClient.getOrResolveBaseUrl();
                if (client == null || base == null) return null;
                PlayInfoRequestGuard.Scope scope = PlayInfoRequestGuard.enter();
                try {
                    int q = pathAndQuery.indexOf('?');
                    String path = q < 0 ? pathAndQuery : pathAndQuery.substring(0, q);
                    String query = q < 0 ? null : pathAndQuery.substring(q + 1);
                    HttpUrl url = base.newBuilder().encodedPath(path).query(null)
                            .encodedQuery(query).build();
                    Request.Builder builder = new Request.Builder().url(url)
                            .header("Accept", "application/json")
                            .header("X-Client-Build", CloudFrontPlayInfoClient.CLIENT_BUILD);
                    if ("POST".equals(method)) {
                        builder.post(RequestBody.create(MediaType.parse("application/json"), jsonBody));
                    } else {
                        builder.get();
                    }
                    // The app's gateway signs its own bff calls; tag afterwards so an in-process
                    // signer that rebuilds the request still carries the raw-request marker.
                    Request request = CloudFrontPlayInfoClient.signIfAvailable(builder.build())
                            .newBuilder().tag(PlayInfoRequestGuard.RAW_REQUEST).build();
                    OkHttpClient bounded = client.newBuilder()
                            .connectTimeout(10L, java.util.concurrent.TimeUnit.SECONDS)
                            .readTimeout(10L, java.util.concurrent.TimeUnit.SECONDS)
                            .callTimeout(12L, java.util.concurrent.TimeUnit.SECONDS).build();
                    Response response = bounded.newCall(request).execute();
                    try {
                        ResponseBody body = response.body();
                        return response.code() + " " + (body == null ? "" : body.string());
                    } finally {
                        response.close();
                    }
                } catch (Throwable t) {
                    return "error " + t.getClass().getSimpleName();
                } finally {
                    scope.close();
                }
            }
        };
    }

    private static String bodyOf(String statusAndBody) {
        if (statusAndBody == null) return null;
        int space = statusAndBody.indexOf(' ');
        return space < 0 ? "" : statusAndBody.substring(space + 1);
    }

    private static String statusOf(String statusAndBody) {
        if (statusAndBody == null) return "no answer";
        int space = statusAndBody.indexOf(' ');
        return space < 0 ? statusAndBody : statusAndBody.substring(0, space);
    }

    private static String oneLine(String body) {
        if (body == null) return "";
        String flat = body.replace('\n', ' ').replace('\r', ' ').trim();
        return flat.length() > 160 ? flat.substring(0, 160) + "…" : flat;
    }

    private DownloadResourceDoor() {}
}
