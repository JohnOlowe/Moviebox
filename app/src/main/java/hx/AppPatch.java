package hx;

import android.util.Base64;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public final class AppPatch {

    private static final String TAG = "MovieBoxPatch";
    private static final String CF_POLICY = "CloudFront-Policy=";
    private static final String EDGE_COOKIE = "Edge-Cache-Cookie=";
    private static final String URL_PREFIX = "URLPrefix=";
    private static final AtomicBoolean INSTALLED = new AtomicBoolean(false);

    private interface BodyRewriter {
        String rewrite(String body);
    }

    private AppPatch() {}

    public static void install(ClassLoader cl) {
        FileNameHelper.install();
        DashServer.ensureStarted();
        DownloadHistoryManager.ensureInitializedAsync();
        if (cl == null) {
            cl = AppPatch.class.getClassLoader();
        }
        if (!INSTALLED.compareAndSet(false, true)) {
            return;
        }
        try {
            applyClientBuildAndVersion(cl);
            Class<?> netMgrClass = findNetManagerClass(cl);
            if (netMgrClass == null) {
                INSTALLED.set(false);
                logE("NetServiceGenerator class (zg.c / fh.c) not found", null);
                return;
            }
            Field fField = netMgrClass.getDeclaredField("f");
            fField.setAccessible(true);
            Object lazy = fField.get(null);
            Method getValue = lazy.getClass().getMethod("getValue");
            getValue.setAccessible(true);
            Object netMgr = getValue.invoke(lazy);

            Field bField = netMgrClass.getDeclaredField("b");
            bField.setAccessible(true);
            OkHttpClient client = (OkHttpClient) bField.get(netMgr);

            Field cField = netMgrClass.getDeclaredField("c");
            cField.setAccessible(true);
            Object retrofit = cField.get(netMgr);

            Field cRetrofitField = retrofit.getClass().getDeclaredField("c");
            cRetrofitField.setAccessible(true);
            HttpUrl baseUrl = (HttpUrl) cRetrofitField.get(retrofit);

            OkHttpClient.Builder cleanBuilder = client.newBuilder();
            java.util.List<Interceptor> cleanInterceptors = cleanBuilder.interceptors();
            for (int i = cleanInterceptors.size() - 1; i >= 0; i--) {
                Interceptor it = cleanInterceptors.get(i);
                if (it != null && it.getClass().getName().toLowerCase().contains("cronet")) {
                    cleanInterceptors.remove(i);
                }
            }
            Interceptor patchInterceptor = new Interceptor() {
                @Override
                public Response intercept(Chain chain) {
                    return AppPatch.intercept(chain);
                }
            };
            cleanInterceptors.add(0, patchInterceptor);
            OkHttpClient patched = cleanBuilder.build();
            CloudFrontPlayInfoClient.init(patched, baseUrl);

            bField.set(netMgr, patched);

            Field bRetrofitField = retrofit.getClass().getDeclaredField("b");
            bRetrofitField.setAccessible(true);
            bRetrofitField.set(retrofit, patched);

            Field aRetrofitField = retrofit.getClass().getDeclaredField("a");
            aRetrofitField.setAccessible(true);
            ((Map<?, ?>) aRetrofitField.get(retrofit)).clear();

            logI("AppPatch installed on " + netMgrClass.getName());
        } catch (Throwable t) {
            INSTALLED.set(false);
            logE("AppPatch.install failed", t);
        }
    }

    public static void applyClientBuildAndVersion(ClassLoader cl) {
        if (cl == null) {
            cl = AppPatch.class.getClassLoader();
        }
        try {
            Class<?> pgAClass = Class.forName("pg.a", true, cl);
            Method getB = pgAClass.getDeclaredMethod("b");
            getB.setAccessible(true);
            Object pgB = getB.invoke(null);
            if (pgB != null) {
                Method setVer = pgB.getClass().getDeclaredMethod("h", String.class);
                setVer.setAccessible(true);
                setVer.invoke(pgB, CloudFrontPlayInfoClient.CLIENT_VERSION_NAME);
            }
        } catch (Throwable ignored) {}
        try {
            Class<?> ygBClass = Class.forName("yg.b", true, cl);
            Field aField = ygBClass.getDeclaredField("a");
            aField.setAccessible(true);
            Object companion = aField.get(null);
            if (companion != null) {
                Method setHeader = companion.getClass().getDeclaredMethod("b", String.class, String.class);
                setHeader.setAccessible(true);
                setHeader.invoke(companion, "X-Client-Build", CloudFrontPlayInfoClient.CLIENT_BUILD);
            }
        } catch (Throwable ignored) {}
    }

    private static Class<?> findNetManagerClass(ClassLoader cl) {
        for (String name : new String[]{"zg.c", "fh.c"}) {
            try {
                return Class.forName(name, true, cl);
            } catch (ClassNotFoundException ignored) {}
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException sneakyThrow(Throwable t) throws E {
        throw (E) t;
    }

    private static Response intercept(Interceptor.Chain chain) {
        try {
            Request req = chain.request();
            // Internal fetchRawV2/executeGet calls use this same client. Rewriting their responses
            // would recursively fetch play-info again (moviebox_log2.txt: 512-frame SIGSEGV traces).
            // The scope also protects against middleware that drops the request's tag.
            if (PlayInfoRequestGuard.shouldBypass(req.tag())) return chain.proceed(req);
            HttpUrl origUrl = req.url();
            String rawSid = origUrl != null ? origUrl.queryParameter("subjectId") : null;
            Request.Builder reqBuilder = req.newBuilder()
                    .header("X-Client-Build", CloudFrontPlayInfoClient.CLIENT_BUILD);
            if (rawSid != null && (rawSid.indexOf('#') >= 0 || rawSid.startsWith("ported_"))) {
                String cleanSid = CloudFrontPlayInfoClient.stripRankSuffix(rawSid);
                if (cleanSid != null && !cleanSid.isEmpty() && !cleanSid.equals(rawSid)) {
                    HttpUrl newUrl = origUrl.newBuilder()
                            .setQueryParameter("subjectId", cleanSid)
                            .build();
                    reqBuilder.url(newUrl);
                }
            }
            req = reqBuilder.build();
            String path = req.url().encodedPath();
            boolean isPlayInfo = path.contains("/subject-api/play-info");
            boolean isResource = !isPlayInfo && path.contains("/subject-api/resource");
            boolean isSearch = !isPlayInfo && !isResource
                    && (path.contains("/subject-api/search") || path.contains("/ugc/search"));
            boolean isSubject = !isPlayInfo && !isResource && !isSearch && path.contains("/subject-api/");
            if (!isPlayInfo && !isResource && !isSearch && !isSubject) {
                return chain.proceed(req);
            }
            Response resp = chain.proceed(req);
            ResponseBody body = resp.body();
            if (body == null) return resp;
            MediaType contentType = body.contentType();
            String raw = body.string();
            if (isSearch) {
                try {
                    DownloadHistoryManager.recordLiveSearchResponse(raw);
                } catch (Throwable ignored) {}
                return resp.newBuilder()
                        .removeHeader("Content-Length")
                        .body(ResponseBody.create(contentType, raw))
                        .build();
            }
            String out;
            if (isPlayInfo) {
                out = rewritePlayInfo(req, raw);
            } else if (isResource) {
                out = rewriteResourceList(req, raw);
                if (req.tag() != CloudFrontPlayInfoClient.HISTORY_RESOURCE_REQUEST) {
                    try {
                        DownloadHistoryManager.observeCatalogResources(req.url().queryParameter("subjectId"), raw);
                    } catch (Throwable t) {
                        logE("Could not reconcile history with native resource response", t);
                    }
                }
            } else {
                out = rewriteSubjectResponse(req, raw);
            }
            return resp.newBuilder()
                    .removeHeader("Content-Length")
                    .body(ResponseBody.create(contentType, out != null ? out : raw))
                    .build();
        } catch (Throwable t) {
            throw sneakyThrow(t);
        }
    }

    public static String rewritePlayInfo(String body) {
        return rewritePlayInfo(null, body);
    }

    public static String rewritePlayInfo(Request req, String body) {
        try {
            String subjectId = req != null ? req.url().queryParameter("subjectId") : null;
            int se = req != null ? parseIntOr(req.url().queryParameter("se"), 0) : 0;
            int ep = req != null ? parseIntOr(req.url().queryParameter("ep"), 0) : 0;
            int count = countMpdStreams(body);
            if ((count == 0 || (body != null && body.contains("Edge-Cache-Cookie=")))
                    && subjectId != null && !subjectId.isEmpty()) {
                String v2Body = CloudFrontPlayInfoClient.fetchRawV2(subjectId, se, ep);
                if (v2Body != null && countMpdStreams(v2Body) > 0
                        && (count == 0 || v2Body.contains("sacdn.hakunaymatata.com") || v2Body.contains("CloudFront-Policy="))) {
                    body = v2Body;
                }
            }
            JSONObject root = new JSONObject(body);
            JSONObject data = root.optJSONObject("data");
            JSONArray streams = data == null ? null : data.optJSONArray("streams");
            if (streams == null || streams.length() == 0) return body;

            int rewritten = 0;
            for (int i = 0; i < streams.length(); i++) {
                JSONObject s = streams.optJSONObject(i);
                if (s == null) continue;
                String signCookie = s.optString("signCookie", "");
                String mpdUrl = extractCookiePrefixUrl(signCookie);
                if (mpdUrl != null) {
                    s.put("url", mpdUrl);
                    s.put("format", "DASH");
                    rewritten++;
                } else if (subjectId != null && !subjectId.isEmpty()) {
                    String origin = s.optString("url", "");
                    int res = parseFirstRes(s.optString("resolutions", "720"));
                    if (!origin.isEmpty() && res > 0) {
                        s.put("url", DashServer.buildUrl(
                                subjectId, se, ep, res, s.optLong("size", 0L), origin));
                        rewritten++;
                    }
                }
            }
            logI("play-info: rewrote " + rewritten + " of " + streams.length() + " streams");
            return rewritten > 0 ? root.toString() : body;
        } catch (Throwable t) {
            logE("rewritePlayInfo failed", t);
            return body;
        }
    }

    private static int parseFirstRes(String s) {
        if (s == null || s.isEmpty()) return 720;
        int comma = s.indexOf(',');
        String first = (comma >= 0 ? s.substring(0, comma) : s).trim();
        try {
            return Integer.parseInt(first);
        } catch (NumberFormatException e) {
            return 720;
        }
    }

    private static int countMpdStreams(String body) {
        if (body == null || body.isEmpty()) return 0;
        try {
            JSONObject root = new JSONObject(body);
            JSONObject data = root.optJSONObject("data");
            JSONArray streams = data == null ? null : data.optJSONArray("streams");
            if (streams == null) return 0;
            int count = 0;
            for (int i = 0; i < streams.length(); i++) {
                JSONObject s = streams.optJSONObject(i);
                if (s != null && extractCookiePrefixUrl(s.optString("signCookie", "")) != null) {
                    count++;
                }
            }
            return count;
        } catch (Throwable ignored) {
            return 0;
        }
    }

    public static String rewriteResourceList(String body) {
        return rewriteResourceList(null, body);
    }

    public static String rewriteResourceList(Request req, String body) {
        try {
            String reqSubjectId = req != null ? req.url().queryParameter("subjectId") : "";
            FileNameHelper.inspectJson(body, reqSubjectId);
            JSONObject root = new JSONObject(body);
            JSONObject data = root.optJSONObject("data");
            if (data == null) return body;
            String subjectId = data.optString("subjectId", "");
            if (subjectId.isEmpty() && reqSubjectId != null) {
                subjectId = reqSubjectId;
            }
            if (!subjectId.isEmpty()) {
                FileNameHelper.inspectJson(body, subjectId);
                CloudFrontPlayInfoClient.ensureSubjectMetadata(subjectId);
            }
            JSONArray list = data.optJSONArray("list");
            int routed = 0;
            if (!subjectId.isEmpty() && list != null) {
                for (int i = 0; i < list.length(); i++) {
                    JSONObject item = list.optJSONObject(i);
                    if (item != null && route(subjectId, item)) routed++;
                }
            }
            routed += rewriteSubjectDetectorsObject(data, subjectId);
            logI("resource list " + subjectId + ": routed " + routed + " items");
            return routed > 0 ? root.toString() : body;
        } catch (Throwable t) {
            logE("rewriteResourceList failed", t);
            return body;
        }
    }

    public static String rewriteSubjectResponse(String body) {
        return rewriteSubjectResponse(null, body);
    }

    public static String rewriteSubjectResponse(Request req, String body) {
        try {
            String defaultSubjectId = req != null ? req.url().queryParameter("subjectId") : "";
            FileNameHelper.inspectJson(body, defaultSubjectId);
            if (body == null || (!body.contains("resourceDetectors") && !body.contains("trailer"))) {
                return body;
            }
            JSONObject root = new JSONObject(body);
            Object data = root.opt("data");
            if (data == null) return body;
            int routed = rewriteDetectorsAny(data, defaultSubjectId != null ? defaultSubjectId : "");
            return routed > 0 ? root.toString() : body;
        } catch (Throwable t) {
            return body;
        }
    }

    private static int rewriteDetectorsAny(Object node, String fallbackSubjectId) throws Exception {
        if (node instanceof JSONObject) {
            return rewriteSubjectDetectorsObject((JSONObject) node, fallbackSubjectId);
        } else if (node instanceof JSONArray) {
            JSONArray arr = (JSONArray) node;
            int total = 0;
            for (int i = 0; i < arr.length(); i++) {
                total += rewriteDetectorsAny(arr.opt(i), fallbackSubjectId);
            }
            return total;
        }
        return 0;
    }

    private static int rewriteSubjectDetectorsObject(JSONObject obj, String fallbackSubjectId) throws Exception {
        int total = 0;
        String subjectId = obj.optString("subjectId", fallbackSubjectId);

        JSONObject trailer = obj.optJSONObject("trailer");
        if (trailer != null) {
            JSONObject va = trailer.optJSONObject("VideoAddress");
            if (va == null) va = trailer.optJSONObject("videoAddress");
            String url = va != null ? va.optString("url", "") : "";
            if (va != null && DashServer.isPlaceholderUrl(url)) {
                JSONObject cleanVa = !subjectId.isEmpty()
                        ? CloudFrontPlayInfoClient.fetchTrailerVideoAddress(subjectId)
                        : null;
                if (cleanVa != null) {
                    trailer.put("VideoAddress", cleanVa);
                    trailer.put("videoAddress", cleanVa);
                    total++;
                } else if (va != null && DashServer.isPlaceholderUrl(url)) {
                    va.put("url", "");
                    trailer.remove("VideoAddress");
                    trailer.remove("videoAddress");
                    obj.remove("trailer");
                    total++;
                }
            }
        }

        JSONArray detectors = obj.optJSONArray("resourceDetectors");
        if (detectors != null && !subjectId.isEmpty()) {
            for (int i = 0; i < detectors.length(); i++) {
                JSONObject det = detectors.optJSONObject(i);
                if (det == null) continue;
                JSONArray resList = det.optJSONArray("resolutionList");
                int defaultRes = det.optInt("resolution", 720);
                if (defaultRes <= 0) defaultRes = 720;
                long defaultSize = det.optLong("totalSize", det.optLong("firstSize", 0L));
                if (resList != null) {
                    for (int j = 0; j < resList.length(); j++) {
                        JSONObject r = resList.optJSONObject(j);
                        if (r == null) continue;
                        if (route(subjectId, r)) {
                            total++;
                            int rRes = r.optInt("resolution", 0);
                            if (rRes > 0) defaultRes = rRes;
                            long rSize = r.optLong("size", 0L);
                            if (rSize > 0) defaultSize = rSize;
                        }
                    }
                }
                String link = det.optString("resourceLink", "");
                if (!link.isEmpty() && !link.startsWith("http://127.0.0.1:")) {
                    try {
                        det.put("resourceLink",
                                DashServer.buildUrl(subjectId, 0, 0, defaultRes, defaultSize, link));
                        total++;
                    } catch (Throwable ignored) {}
                }
            }
        }
        JSONArray names = obj.names();
        if (names != null) {
            for (int i = 0; i < names.length(); i++) {
                String key = names.optString(i, "");
                if ("resourceDetectors".equals(key)) continue;
                Object child = obj.opt(key);
                if (child instanceof JSONObject || child instanceof JSONArray) {
                    total += rewriteDetectorsAny(child, subjectId);
                }
            }
        }
        return total;
    }

    private static boolean route(String subjectId, JSONObject item) throws Exception {
        int se = item.optInt("se", 0);
        int ep = item.optInt("ep", 0);
        boolean any = false;

        JSONArray resolutions = item.optJSONArray("resolutions");
        if (resolutions != null) {
            for (int j = 0; j < resolutions.length(); j++) {
                JSONObject r = resolutions.optJSONObject(j);
                if (r == null) continue;
                int res = r.optInt("resolution", 0);
                long size = r.optLong("size", 0);
                String link = r.optString("resourceLink", "");
                if (res > 0 && !link.isEmpty() && !link.startsWith("http://127.0.0.1:")) {
                    r.put("resourceLink", DashServer.buildUrl(subjectId, se, ep, res, size, link));
                    any = true;
                }
            }
        }

        int res = item.optInt("resolution", 0);
        String link = item.optString("resourceLink", "");
        if (res > 0 && !link.isEmpty() && !link.startsWith("http://127.0.0.1:")) {
            long size = item.optLong("size", 0);
            item.put("resourceLink", DashServer.buildUrl(subjectId, se, ep, res, size, link));
            any = true;
        }
        return any;
    }

    public static String extractCookiePrefixUrl(String signCookie) {
        if (signCookie == null || signCookie.isEmpty()) return null;

        int cfStart = signCookie.indexOf(CF_POLICY);
        if (cfStart >= 0) {
            cfStart += CF_POLICY.length();
            int cfEnd = signCookie.indexOf(';', cfStart);
            String encoded = (cfEnd >= 0 ? signCookie.substring(cfStart, cfEnd) : signCookie.substring(cfStart)).trim();
            String standard = encoded.replace('-', '+').replace('_', '=').replace('~', '/');
            try {
                String json = new String(decodeBase64(standard, false), StandardCharsets.UTF_8);
                String resource = "";
                try {
                    JSONObject policy = new JSONObject(json);
                    JSONArray stmt = policy.optJSONArray("Statement");
                    if (stmt != null && stmt.length() > 0) {
                        resource = stmt.getJSONObject(0).optString("Resource", "");
                    }
                } catch (Throwable stubErr) {
                    int rIdx = json.indexOf("\"Resource\"");
                    if (rIdx >= 0) {
                        int q1 = json.indexOf("\"http", rIdx);
                        int q2 = q1 >= 0 ? json.indexOf('"', q1 + 1) : -1;
                        if (q1 >= 0 && q2 > q1) {
                            resource = json.substring(q1 + 1, q2);
                        }
                    }
                }
                if (resource.endsWith("/*")) {
                    return resource.substring(0, resource.length() - 1) + "index.mpd";
                }
            } catch (Throwable ignored) {}
            return null;
        }

        int ecStart = signCookie.indexOf(EDGE_COOKIE);
        if (ecStart >= 0) {
            int upIdx = indexOfIgnoreCase(signCookie, URL_PREFIX, ecStart);
            if (upIdx >= 0) {
                int start = upIdx + URL_PREFIX.length();
                int end = signCookie.length();
                for (char delim : new char[]{':', '&', ';'}) {
                    int d = signCookie.indexOf(delim, start);
                    if (d >= 0 && d < end) {
                        end = d;
                    }
                }
                String prefixEncoded = signCookie.substring(start, end).trim();
                try {
                    String urlPrefix = new String(decodeBase64(prefixEncoded, true), StandardCharsets.UTF_8);
                    if (urlPrefix.startsWith("http")) {
                        return urlPrefix.endsWith("/") ? urlPrefix + "index.mpd" : urlPrefix + "/index.mpd";
                    }
                } catch (Throwable ignored) {}
            }
        }
        return null;
    }

    private static byte[] decodeBase64(String input, boolean urlSafe) {
        try {
            return Base64.decode(input, urlSafe ? Base64.URL_SAFE : Base64.DEFAULT);
        } catch (Throwable ignored) {
            return urlSafe
                    ? java.util.Base64.getUrlDecoder().decode(input)
                    : java.util.Base64.getDecoder().decode(input);
        }
    }

    private static void logI(String msg) {
        try {
            Log.i(TAG, msg);
        } catch (Throwable ignored) {}
    }

    private static void logE(String msg, Throwable t) {
        try {
            if (t != null) {
                Log.e(TAG, msg, t);
            } else {
                Log.e(TAG, msg);
            }
        } catch (Throwable ignored) {}
    }

    private static int indexOfIgnoreCase(String str, String target, int fromIndex) {
        int max = str.length() - target.length();
        for (int i = Math.max(0, fromIndex); i <= max; i++) {
            if (str.regionMatches(true, i, target, 0, target.length())) {
                return i;
            }
        }
        return -1;
    }

    private static int parseIntOr(String s, int def) {
        if (s == null) return def;
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return def;
        }
    }
}
