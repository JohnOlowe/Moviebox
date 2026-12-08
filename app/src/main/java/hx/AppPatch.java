package hx;

import android.util.Base64;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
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
    private static final Set<String> CLEAN_DEVICE_IDS = Collections.newSetFromMap(new ConcurrentHashMap<String, Boolean>());
    private static volatile String activeCleanDeviceId;
    private static volatile String fallbackRawDeviceSeed;
    static final int RESOURCE_PROBE_POOL_SIZE = 4;
    /** One retry for a file that lost the previous size race; two is enough and stays bounded. */
    static final int RESOURCE_PROBE_RETRY_ATTEMPTS = 2;
    private static final ExecutorService RESOURCE_PROBE_POOL =
            Executors.newFixedThreadPool(RESOURCE_PROBE_POOL_SIZE, new ThreadFactory() {
        @Override public Thread newThread(Runnable r) {
            Thread t = new Thread(r, "mb-res-probe");
            t.setDaemon(true);
            return t;
        }
    });

    private static final DownloadResourceMetadata.Routes DOWNLOAD_ROUTES = new DownloadResourceMetadata.Routes() {
        @Override public long knownLength(String sid, int se, int ep, int quality) {
            return DashServer.knownLength(sid, se, ep, quality);
        }
        @Override public String url(String sid, int se, int ep, int quality, long size, String origin) {
            return DashServer.buildUrl(sid, se, ep, quality, size, origin);
        }
    };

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
            installInterceptorsOnList(cleanBuilder.interceptors());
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

    static void installInterceptorsOnList(List<Interceptor> interceptors) {
        for (int i = interceptors.size() - 1; i >= 0; i--) {
            Interceptor it = interceptors.get(i);
            if (it == null) continue;
            String clsName = it.getClass().getName().toLowerCase(Locale.US);
            if (clsName.contains("cronet") || clsName.contains("applifestatusinterceptor")) {
                interceptors.remove(i);
            }
        }
        Interceptor patchInterceptor = new Interceptor() {
            @Override
            public Response intercept(Chain chain) {
                return AppPatch.intercept(chain);
            }
        };
        // Placed AFTER yg.c (HeaderInterceptor) and TokenInterceptor so StartupManager's async
        // BuildInfo check or a previously tainted MMKV apkdeviceid can never leak onto the wire.
        Interceptor clientIdentityInterceptor = new Interceptor() {
            @Override
            public Response intercept(Chain chain) {
                try {
                    return chain.proceed(sanitizeClientRequest(chain.request()));
                } catch (Throwable t) {
                    throw sneakyThrow(t);
                }
            }
        };
        interceptors.add(0, patchInterceptor);
        interceptors.add(clientIdentityInterceptor);
    }

    public static void applyClientBuildAndVersion(ClassLoader cl) {
        if (cl == null) {
            cl = AppPatch.class.getClassLoader();
        }
        try {
            Class<?> pgAClass = Class.forName("pg.a", true, cl);
            Field aField = pgAClass.getDeclaredField("a");
            aField.setAccessible(true);
            Object companion = aField.get(null);
            if (companion != null) {
                Method getB = companion.getClass().getDeclaredMethod("b");
                getB.setAccessible(true);
                Object pgB = getB.invoke(companion);
                if (pgB != null) {
                    Method setVer = pgB.getClass().getDeclaredMethod("h", String.class);
                    setVer.setAccessible(true);
                    setVer.invoke(pgB, CloudFrontPlayInfoClient.CLIENT_VERSION_NAME);
                }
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

    public static String deriveCleanDeviceId(String rawDeviceId) {
        String raw = rawDeviceId != null ? rawDeviceId.trim() : "";
        boolean explicitRaw = !raw.isEmpty() && !"null".equalsIgnoreCase(raw);
        if (!explicitRaw) {
            String active = activeCleanDeviceId;
            if (active != null) return active;
            String seed = fallbackRawDeviceSeed;
            if (seed == null) {
                seed = UUID.randomUUID().toString().replace("-", "");
                fallbackRawDeviceSeed = seed;
            }
            raw = seed;
        }
        if (CLEAN_DEVICE_IDS.contains(raw)) {
            if (explicitRaw) activeCleanDeviceId = raw;
            return raw;
        }
        String clean = md5HexUtf8("hx-mb-clean-dev-v2:" + raw);
        if (CLEAN_DEVICE_IDS.size() > 64) {
            CLEAN_DEVICE_IDS.clear();
        }
        CLEAN_DEVICE_IDS.add(clean);
        if (explicitRaw) {
            activeCleanDeviceId = clean;
        }
        return clean;
    }

    public static String deriveGaid(String cleanDeviceId) {
        byte[] digest = md5BytesUtf8("hx-mb-gaid-v2:" + (cleanDeviceId != null ? cleanDeviceId : ""));
        if (digest.length < 16) {
            return "00000000-0000-4000-8000-000000000000";
        }
        digest[6] = (byte) ((digest[6] & 0x0f) | 0x40);
        digest[8] = (byte) ((digest[8] & 0x3f) | 0x80);
        String hex = bytesToHex(digest);
        return hex.substring(0, 8) + "-" + hex.substring(8, 12) + "-"
                + hex.substring(12, 16) + "-" + hex.substring(16, 20) + "-" + hex.substring(20, 32);
    }

    public static String buildCleanClientInfo(String fallbackDeviceId, String existingClientInfoJson) {
        try {
            JSONObject obj = (existingClientInfoJson != null && !existingClientInfoJson.trim().isEmpty())
                    ? new JSONObject(existingClientInfoJson)
                    : new JSONObject();
            String rawDev = obj.optString("device_id", fallbackDeviceId != null ? fallbackDeviceId : "");
            String cleanDev = deriveCleanDeviceId(rawDev);
            String osVer = obj.optString("os_version", "");
            if (osVer.isEmpty()) {
                osVer = safeAndroidRelease();
            }
            obj.put("package_name", "com.community.oneroom");
            obj.put("version_name", CloudFrontPlayInfoClient.CLIENT_VERSION_NAME);
            obj.put("version_code", CloudFrontPlayInfoClient.CLIENT_VERSION_CODE);
            if (obj.optString("os", "").isEmpty()) {
                obj.put("os", "android");
            }
            obj.put("os_version", osVer);
            obj.put("device_id", cleanDev);
            String store = obj.optString("install_store", "");
            if (store.isEmpty() || store.contains(" ")) {
                obj.put("install_store", "gp");
            }
            obj.put("gaid", deriveGaid(cleanDev));
            obj.put("X-Client-Build", CloudFrontPlayInfoClient.CLIENT_BUILD);
            return obj.toString();
        } catch (Throwable t) {
            String cleanDev = deriveCleanDeviceId(fallbackDeviceId);
            return "{\"package_name\":\"com.community.oneroom\",\"version_name\":\""
                    + CloudFrontPlayInfoClient.CLIENT_VERSION_NAME + "\",\"version_code\":"
                    + CloudFrontPlayInfoClient.CLIENT_VERSION_CODE + ",\"os\":\"android\",\"os_version\":\"14\""
                    + ",\"device_id\":\"" + cleanDev + "\",\"install_store\":\"gp\",\"gaid\":\""
                    + deriveGaid(cleanDev) + "\",\"X-Client-Build\":\""
                    + CloudFrontPlayInfoClient.CLIENT_BUILD + "\"}";
        }
    }

    static Request sanitizeClientRequest(Request req) {
        if (req == null) return null;
        HttpUrl url = req.url();
        String path = url != null ? url.encodedPath() : "";
        String host = url != null ? url.host().toLowerCase(Locale.US) : "";
        String existingInfo = req.header("X-Client-Info");
        String existingBuild = req.header("X-Client-Build");
        boolean isApi = existingInfo != null || existingBuild != null
                || path.startsWith("/wefeed-") || path.startsWith("/gateway/")
                || (host.endsWith(".aoneroom.com") && !host.startsWith("macdn."))
                || host.endsWith(".inmoviebox.com");
        if (!isApi) return req;
        return req.newBuilder()
                .header("X-Client-Build", CloudFrontPlayInfoClient.CLIENT_BUILD)
                .header("X-Client-Info", buildCleanClientInfo(null, existingInfo))
                .build();
    }

    private static String safeAndroidRelease() {
        try {
            String r = android.os.Build.VERSION.RELEASE;
            if (r != null && !r.isEmpty()) return r;
        } catch (Throwable ignored) {}
        return "14";
    }

    private static byte[] md5BytesUtf8(String s) {
        try {
            return MessageDigest.getInstance("MD5").digest(s.getBytes(StandardCharsets.UTF_8));
        } catch (Throwable t) {
            return new byte[16];
        }
    }

    private static String md5HexUtf8(String s) {
        return bytesToHex(md5BytesUtf8(s));
    }

    private static String bytesToHex(byte[] bytes) {
        char[] hex = "0123456789abcdef".toCharArray();
        char[] out = new char[bytes.length * 2];
        for (int i = 0; i < bytes.length; i++) {
            int v = bytes[i] & 0xff;
            out[i * 2] = hex[v >>> 4];
            out[i * 2 + 1] = hex[v & 0x0f];
        }
        return new String(out);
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
            Request req = sanitizeClientRequest(chain.request());
            // Internal fetchRawV2/executeGet calls use this same client. Rewriting their responses
            // would recursively fetch play-info again (moviebox_log2.txt: 512-frame SIGSEGV traces).
            // The scope also protects against middleware that drops the request's tag.
            if (PlayInfoRequestGuard.shouldBypass(req.tag()) || HistoryMatcherRequests.isMetadata(req)) {
                return chain.proceed(req);
            }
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
            if (HomePromoFilter.isKidsConsumeJudgeRequest(req)) {
                return syntheticJsonResponse(req, HomePromoFilter.emptyKidsConsumeJudgeJson());
            }
            if (HomePromoFilter.isDeviceSessionsPath(path)) {
                try {
                    Response devResp = chain.proceed(req);
                    if (devResp != null && devResp.isSuccessful() && devResp.body() != null) {
                        MediaType ct = devResp.body().contentType();
                        String rawDev = devResp.body().string();
                        if (rawDev.contains("\"code\":0") || rawDev.contains("\"code\": 0")) {
                            return devResp.newBuilder()
                                    .removeHeader("Content-Length")
                                    .body(ResponseBody.create(ct, rawDev))
                                    .build();
                        }
                    } else if (devResp != null && devResp.body() != null) {
                        devResp.close();
                    }
                } catch (Throwable ignored) {}
                return syntheticJsonResponse(req, HomePromoFilter.emptyDeviceSessionsJson());
            }
            if (HomePromoFilter.isOperatingPath(path)) {
                Response opResp = chain.proceed(req);
                ResponseBody opBody = opResp.body();
                if (opBody == null) return opResp;
                MediaType ct = opBody.contentType();
                String rawOp = opBody.string();
                String filteredOp = HomePromoFilter.filterOperatingJson(rawOp);
                return opResp.newBuilder()
                        .removeHeader("Content-Length")
                        .body(ResponseBody.create(ct, filteredOp != null ? filteredOp : rawOp))
                        .build();
            }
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
                String out = rewriteSubjectResponse(req, raw, false);
                try {
                    logI("search " + req.url().encodedPath() + " -> " + searchOutcome(resp.code(), raw));
                } catch (Throwable ignored) {}
                try {
                    DownloadHistoryManager.recordLiveSearchResponse(raw);
                } catch (Throwable ignored) {}
                return resp.newBuilder()
                        .removeHeader("Content-Length")
                        .body(ResponseBody.create(contentType, out != null ? out : raw))
                        .build();
            }
            String out;
            if (isPlayInfo) {
                out = rewritePlayInfo(req, raw);
            } else if (isResource) {
                out = rewriteResourceList(req, raw);
                if (req.tag() != CloudFrontPlayInfoClient.HISTORY_RESOURCE_REQUEST) {
                    try {
                        DownloadHistoryManager.observeCatalogResources(req.url().queryParameter("subjectId"), out != null ? out : raw);
                    } catch (Throwable t) {
                        logE("Could not reconcile history with native resource response", t);
                    }
                }
            } else {
                if (path.endsWith("/subject-api/get")) {
                    try {
                        SynopsisManager.captureSubjectGetResponse(raw);
                    } catch (Throwable ignored) {}
                }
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

    private static Response syntheticJsonResponse(Request req, String json) {
        return new Response.Builder()
                .request(req)
                .protocol(okhttp3.Protocol.valueOf("HTTP_1_1"))
                .code(200)
                .message("OK")
                .header("Content-Type", "application/json; charset=utf-8")
                .body(ResponseBody.create(MediaType.parse("application/json; charset=utf-8"), json))
                .build();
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
            int quality = req != null ? parseIntOr(req.url().queryParameter("resolution"), 0) : 0;
            int season = req != null ? parseIntOr(req.url().queryParameter("se"), -1) : -1;
            int episode = req != null ? parseIntOr(req.url().queryParameter("ep"), -1) : -1;
            if (req != null && episode < 0) {
                int from = parseIntOr(req.url().queryParameter("epFrom"), -1);
                int to = parseIntOr(req.url().queryParameter("epTo"), -1);
                if (from >= 0 && from == to) episode = from;
            }
            int routed = subjectId.isEmpty() ? 0 : DownloadResourceMetadata.rewriteResources(
                    data, subjectId, quality, season, episode, DOWNLOAD_ROUTES);
            routed += rewriteSubjectDetectorsObject(data, subjectId, season, episode, true);
            if (!subjectId.isEmpty() && req != null
                    && req.tag() != CloudFrontPlayInfoClient.HISTORY_RESOURCE_REQUEST
                    && !HistoryMatcherRequests.isMetadata(req)) {
                routed += probeMissingResourceListSizes(data, subjectId, quality);
            }
            logI("resource list " + subjectId + ": routed " + routed + " items"
                    + traceZeroSeriesSizes(req, data, subjectId));
        logAdvertisedVsServed(subjectId, data);
            try {
                NoticeSignature.Verdict verdict = NoticeSignature.inspect(data);
                logI("resource shape " + describeResourceShape(req, body, data, routed)
                        + " " + verdict.describe());
                if (verdict.notice) {
                    // Every coordinate resolves to one file: the catalog is serving the
                    // notice, not the title. Say so once, plainly, instead of letting a
                    // 23-second clip become a "completed" episode at 824 KB.
                    logE("catalog is serving one file for every item (notice), subject " + subjectId, null);
                }
            } catch (Throwable ignored) {}
            if (routed == 0 && !subjectId.isEmpty()) {
                // Answer the earlier open question in the field log without dumping a body:
                // a successful response with an empty list means the subject is trailer-only.
                try {
                    DownloadHistoryManager.observeCatalogResources(subjectId, body);
                } catch (Throwable ignored) {}
            }
            return routed > 0 ? root.toString() : body;
        } catch (Throwable t) {
            logE("rewriteResourceList failed", t);
            return body;
        }
    }

    /**
     * Opening one episode's DASH manifest costs a play-info round trip plus a manifest fetch.
     * The device log measures 1.3–3.5 s per episode when the network is healthy. A flat deadline
     * for the whole batch therefore resolved only the first few probes, and every episode that
     * lost that race was stored as an unknown size — the "0.0B" rows. Size the deadline from the
     * work: full waves through {@link #RESOURCE_PROBE_POOL}, plus slack.
     */
    static long resourceProbeDeadlineMs(int targets, int poolSize) {
        long perItem = 20_000L; // DashServer.PROBE_TIMEOUT_MS is 8 s twice over; this is generous.
        long waves = (Math.max(1, targets) + Math.max(1, poolSize) - 1L) / Math.max(1, poolSize);
        return waves * perItem + 5_000L;
    }

    private static int probeMissingResourceListSizes(JSONObject data, final String subjectId, int fallbackQuality) {
        int updated = probeMissingResourceListSizesOnce(data, subjectId, fallbackQuality);
        // A file the catalog named but could not be sized yet is retried once, in a fresh batch.
        // Losing one race must not leave the row showing 0 B until the user Syncs by hand.
        for (int attempt = 0; attempt < RESOURCE_PROBE_RETRY_ATTEMPTS; attempt++) {
            if (countUnsizedResourceRows(data) == 0) break;
            updated += probeMissingResourceListSizesOnce(data, subjectId, fallbackQuality);
        }
        return updated;
    }

    private static int countUnsizedResourceRows(JSONObject data) {
        JSONArray list = data == null ? null : data.optJSONArray("list");
        if (list == null) return 0;
        int n = 0;
        for (int i = 0; i < list.length(); i++) {
            JSONObject item = list.optJSONObject(i);
            if (item != null && item.optLong("size", 0L) <= 1L
                    && !item.optString("resourceLink", "").isEmpty()) n++;
        }
        return n;
    }

    private static int probeMissingResourceListSizesOnce(JSONObject data, final String subjectId, int fallbackQuality) {
        JSONArray list = data.optJSONArray("list");
        if (list == null || list.length() == 0 || list.length() > 16) return 0;
        final List<JSONObject> targets = new ArrayList<JSONObject>();
        final List<int[]> coords = new ArrayList<int[]>();
        final List<String> origins = new ArrayList<String>();
        for (int i = 0; i < list.length(); i++) {
            JSONObject item = list.optJSONObject(i);
            if (item == null || item.optLong("size", 0L) > 1L) continue;
            int res = item.optInt("resolution", fallbackQuality);
            int se = item.optInt("se", -1);
            int ep = item.optInt("ep", -1);
            if (res <= 0 || se < 0 || ep < 0) continue;
            targets.add(item);
            coords.add(new int[]{se, ep, res});
            origins.add(DashServer.unwrapOrigin(item.optString("resourceLink", "")));
        }
        if (targets.isEmpty()) return 0;

        long[] probedSizes = new long[targets.size()];
        long[] probedMs = new long[targets.size()];
        if (targets.size() == 1) {
            int[] c = coords.get(0);
            long t0 = System.nanoTime();
            probedSizes[0] = DashServer.probeExactLength(subjectId, c[0], c[1], c[2], origins.get(0), 0L);
            probedMs[0] = (System.nanoTime() - t0) / 1_000_000L;
        } else {
            List<Future<Long>> futures = new ArrayList<Future<Long>>(targets.size());
            for (int i = 0; i < targets.size(); i++) {
                final int[] c = coords.get(i);
                final String origin = origins.get(i);
                final int slot = i;
                futures.add(RESOURCE_PROBE_POOL.submit(new Callable<Long>() {
                    @Override public Long call() {
                        long t0 = System.nanoTime();
                        try {
                            return Long.valueOf(DashServer.probeExactLength(subjectId, c[0], c[1], c[2], origin, 0L));
                        } finally {
                            probedMs[slot] = (System.nanoTime() - t0) / 1_000_000L;
                        }
                    }
                }));
            }
            long deadlineNs = System.nanoTime()
                    + TimeUnit.MILLISECONDS.toNanos(resourceProbeDeadlineMs(targets.size(), RESOURCE_PROBE_POOL_SIZE));
            for (int i = 0; i < futures.size(); i++) {
                long remMs = Math.max(50L, TimeUnit.NANOSECONDS.toMillis(deadlineNs - System.nanoTime()));
                try {
                    Long val = futures.get(i).get(remMs, TimeUnit.MILLISECONDS);
                    probedSizes[i] = val != null ? val.longValue() : 0L;
                } catch (Throwable ignored) {
                    futures.get(i).cancel(true);
                }
            }
        }

        int updated = 0;
        for (int i = 0; i < targets.size(); i++) {
            long sz = probedSizes[i];
            if (sz <= 1L) continue;
            JSONObject item = targets.get(i);
            int[] c = coords.get(i);
            try {
                item.put("size", sz);
                item.put("resourceLink", DashServer.buildUrl(subjectId, c[0], c[1], c[2], sz, origins.get(i)));
                updated++;
                if (list.length() == 1 && c[0] == 0 && c[1] == 0) {
                    JSONArray choices = data.optJSONArray("collectionResolutions");
                    if (choices != null) {
                        for (int j = 0; j < choices.length(); j++) {
                            JSONObject ch = choices.optJSONObject(j);
                            if (ch != null && ch.optInt("resolution", 0) == c[2] && ch.optLong("averageSize", 0L) <= 1L) {
                                ch.put("averageSize", sz);
                            }
                        }
                    }
                }
            } catch (Throwable ignored) {}
        }
        logResourceProbeResult(subjectId, targets.size(), probedSizes, probedMs);
        return updated;
    }

    /**
     * One line that makes the cause of an unsized episode self-evident: did a size arrive at all,
     * how long the probe actually took, and whether it landed instantly (placeholder path, where
     * no manifest is fetched) or after real network work (DASH path). Without this, "0 B" can be
     * blamed on the deadline or on the notice and nobody can tell which.
     */
    /**
     * Which path a batch took, from its timings alone. A placeholder link resolves without
     * fetching a manifest, so it returns in milliseconds; a real DASH manifest costs seconds.
     */
    static String describeProbePath(long[] ms) {
        if (ms == null || ms.length == 0) return "placeholder";
        long slowest = 0L;
        for (long v : ms) if (v > slowest) slowest = v;
        return slowest < 250L ? "placeholder" : "dash";
    }

    /**
     * Why a batch of probes returned nothing, when nothing is what came back.
     *
     * "path=placeholder" is a lie for a refusal: 1080p and 2160p on 2845168888013275776 reported
     * "0/4 sized (none, path=placeholder, slowest=67ms)" because no rendition in the manifest
     * matched and DashFile threw immediately. Fast is not the same as absent-a-manifest, so an
     * unsized batch that never waited on the network is reported as a refusal, not as a
     * placeholder. A batch that did wait keeps "dash" and is a deadline or CDN problem instead.
     */
    static String describeUnsizedCause(String path, int sized, int items) {
        if (sized > 0 || items <= 0) return "";
        if ("placeholder".equals(path)) {
            return " | cause=quality-not-offered-or-refused"
                 + " (no rendition matched; refusing to substitute a lower one)";
        }
        return " | cause=probe-no-size (manifest fetched, no length returned)";
    }

    static void logResourceProbeResult(String subjectId, int items, long[] sizes, long[] ms) {
        try {
            int sized = 0;
            long totalMs = 0L, slowestMs = 0L;
            for (int i = 0; i < sizes.length; i++) {
                totalMs += ms[i];
                if (ms[i] > slowestMs) slowestMs = ms[i];
                if (sizes[i] > 1L) sized++;
            }
            String shape = sized == 0 ? "none"
                    : (sized == items ? "all" : "partial");
            String path = describeProbePath(ms);
            logI("resource sizes " + subjectId + ": " + sized + "/" + items + " sized"
                    + " (" + shape + ", path=" + path + ", slowest=" + slowestMs
                    + "ms, total=" + totalMs + "ms)"
                    + describeUnsizedCause(path, sized, items));
        } catch (Throwable ignored) {}
    }

    /**
     * Report, per quality, what the catalog advertised next to what the source serves.
     *
     * The popup has one size slot per quality, so the app cannot show a pair. The log can, and the
     * two numbers disagreeing by 6x is the single most confusing thing about downloading from this
     * source: 3.7 GB advertised at 2160p and the same ~660 MB delivered for 2160p, 1080p and 480p
     * alike. Printed once per response so the mismatch is never a mystery again.
     */
    static void logAdvertisedVsServed(String subjectId, JSONObject data) {
        try {
            if (data == null) return;
            JSONArray choices = data.optJSONArray("collectionResolutions");
            if (choices == null || choices.length() == 0) return;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < choices.length(); i++) {
                JSONObject choice = choices.optJSONObject(i);
                if (choice == null) continue;
                int q = choice.optInt("resolution", 0);
                if (q <= 0) continue;
                long served = choice.optLong("averageSize", 0L);
                long advertised = choice.optLong(DownloadResourceMetadata.ADVERTISED_SIZE, 0L);
                if (sb.length() > 0) sb.append(" | ");
                sb.append(q).append("p served=").append(human(served));
                if (advertised > 1) sb.append(" advertised=").append(human(advertised));
            }
            if (sb.length() > 0) logI("sizes " + subjectId + ": " + sb);
        } catch (Throwable ignored) {}
    }

    static String human(long bytes) {
        if (bytes <= 0) return "unknown";
        if (bytes >= 1L << 30) return String.format(java.util.Locale.ROOT, "%.1f GB", bytes / (double) (1L << 30));
        if (bytes >= 1L << 20) return String.format(java.util.Locale.ROOT, "%.1f MB", bytes / (double) (1L << 20));
        if (bytes >= 1L << 10) return String.format(java.util.Locale.ROOT, "%.1f KB", bytes / (double) (1L << 10));
        return bytes + " B";
    }

    static void logResourceProbeResultForTest(int items, long[] sizes, long[] ms) {
        logResourceProbeResult("subject", items, sizes, ms);
    }

    public static String rewriteSubjectResponse(String body) {
        return rewriteSubjectResponse(null, body);
    }

    public static String rewriteSubjectResponse(Request req, String body) {
        return rewriteSubjectResponse(req, body, true);
    }

    private static String rewriteSubjectResponse(Request req, String body, boolean rewriteTrailers) {
        try {
            String defaultSubjectId = req != null ? req.url().queryParameter("subjectId") : "";
            DownloadResourceMetadata.observeSubject(body, defaultSubjectId);
            FileNameHelper.inspectJson(body, defaultSubjectId);
            if (body == null || (!body.contains("resourceDetectors") && (!rewriteTrailers || !body.contains("trailer")))) {
                return body;
            }
            JSONObject root = new JSONObject(body);
            Object data = root.opt("data");
            if (data == null) return body;
            int season = req != null ? parseIntOr(req.url().queryParameter("se"), -1) : -1;
            int episode = req != null ? parseIntOr(req.url().queryParameter("ep"), -1) : -1;
            int routed = rewriteDetectorsAny(data, defaultSubjectId != null ? defaultSubjectId : "", season, episode, rewriteTrailers);
            return routed > 0 ? root.toString() : body;
        } catch (Throwable t) {
            return body;
        }
    }

    private static int rewriteDetectorsAny(Object node, String fallbackSubjectId, int inheritedSe, int inheritedEp,
                                           boolean rewriteTrailers) throws Exception {
        if (node instanceof JSONObject) {
            return rewriteSubjectDetectorsObject((JSONObject) node, fallbackSubjectId, inheritedSe, inheritedEp, rewriteTrailers);
        } else if (node instanceof JSONArray) {
            JSONArray arr = (JSONArray) node;
            int total = 0;
            for (int i = 0; i < arr.length(); i++) {
                total += rewriteDetectorsAny(arr.opt(i), fallbackSubjectId, inheritedSe, inheritedEp, rewriteTrailers);
            }
            return total;
        }
        return 0;
    }

    private static int rewriteSubjectDetectorsObject(JSONObject obj, String fallbackSubjectId,
                                                      int inheritedSe, int inheritedEp, boolean rewriteTrailers) throws Exception {
        int total = 0;
        String subjectId = obj.optString("subjectId", fallbackSubjectId);
        int objectSe = obj.has("se") ? obj.optInt("se", inheritedSe) : inheritedSe;
        int objectEp = obj.has("ep") ? obj.optInt("ep", inheritedEp) : inheritedEp;

        JSONObject trailer = rewriteTrailers ? obj.optJSONObject("trailer") : null;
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
                int defaultRes = det.optInt("resolution", 0);
                long defaultSize = det.optLong("firstSize", 0L);
                String selectedId = det.optString("resourceId", "");
                int kind = obj.optInt("subjectType", DownloadResourceMetadata.subjectType(subjectId));
                int fallbackSe = objectSe >= 0 ? objectSe : kind == 1 || det.optInt("type", -1) == 0 ? 0 : -1;
                int fallbackEp = objectEp >= 0 ? objectEp : kind == 1 || det.optInt("type", -1) == 0 ? 0 : -1;
                int se = det.optInt("se", fallbackSe);
                int ep = det.optInt("ep", fallbackEp);
                if (resList != null) {
                    for (int j = 0; j < resList.length(); j++) {
                        JSONObject r = resList.optJSONObject(j);
                        if (r == null) continue;
                        total += DownloadResourceMetadata.routeItem(subjectId, r, defaultRes, se, ep, DOWNLOAD_ROUTES);
                        // A detector must follow its own selected resource, not the last variant in the list.
                        boolean selected = !selectedId.isEmpty() && selectedId.equals(r.optString("resourceId", ""));
                        if (selected || (selectedId.isEmpty() && defaultRes > 0 && defaultRes == r.optInt("resolution", 0))
                                || (selectedId.isEmpty() && defaultRes <= 0 && resList.length() == 1)) {
                            defaultRes = r.optInt("resolution", 0);
                            defaultSize = r.optLong("size", 0L);
                            det.put("resourceLink", r.optString("resourceLink", ""));
                            det.put("firstSize", defaultSize);
                            if (kind == 1) det.put("totalSize", defaultSize);
                        }
                    }
                } else if (!DownloadResourceMetadata.link(det).isEmpty()) {
                    // Native search sometimes sends one selected episode detector directly rather
                    // than a resolutionList. Route and repair its firstSize as the displayed file size.
                    total += DownloadResourceMetadata.routeItem(subjectId, det, defaultRes, se, ep, DOWNLOAD_ROUTES);
                    defaultSize = det.optLong("size", defaultSize);
                    if (defaultSize > 0) det.put("firstSize", defaultSize);
                }
                String link = det.optString("resourceLink", "");
                if (!link.isEmpty() && defaultRes > 0 && se >= 0 && ep >= 0) {
                    det.put("resourceLink", DashServer.buildUrl(subjectId, se, ep, defaultRes, defaultSize, link));
                    total++;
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
                    total += rewriteDetectorsAny(child, subjectId, objectSe, objectEp, rewriteTrailers);
                }
            }
        }
        return total;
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

    /**
     * A failed search was indistinguishable from an empty one in the field logs. Report only the
     * HTTP status, the API code, and the number of result items actually returned - never request
     * text, keywords, titles, hosts or the response body itself.
     */
    static String searchOutcome(int httpCode, String body) {
        int code = 0;
        int items = 0;
        boolean codeKnown = false;
        try {
            if (body != null && !body.isEmpty()) {
                JSONObject root = new JSONObject(body);
                String rawCode = root.optString("code", "");
                if (!rawCode.isEmpty()) {
                    codeKnown = true;
                    try { code = Integer.parseInt(rawCode.trim()); } catch (NumberFormatException ignored) {}
                }
                items = countSubjects(root.opt("data")) + countSubjects(root.opt("items"));
                if (items == 0) items = countSubjects(root.opt("result"));
            }
        } catch (Throwable ignored) {}
        return "HTTP " + httpCode + " code=" + (codeKnown ? String.valueOf(code) : "none")
                + " items=" + items;
    }

    private static int countSubjects(Object node) {
        if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            int n = 0;
            for (int i = 0; i < array.length(); i++) {
                JSONObject item = array.optJSONObject(i);
                if (item != null && !item.optString("subjectId", "").isEmpty()) n++;
            }
            return n;
        }
        if (!(node instanceof JSONObject)) return 0;
        JSONObject object = (JSONObject) node;
        int n = 0;
        for (String name : new String[]{"list", "items", "subjects", "subjectList", "result"}) {
            JSONArray array = object.optJSONArray(name);
            if (array == null) continue;
            for (int i = 0; i < array.length(); i++) {
                JSONObject item = array.optJSONObject(i);
                if (item != null && (!item.optString("subjectId", "").isEmpty()
                        || !item.optString("subjectName", "").isEmpty())) n++;
            }
        }
        if (n == 0 && !object.optString("subjectId", "").isEmpty()) n = 1;
        return n;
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

    /**
     * One line that answers "what did the server actually send?" without dumping the body.
     * Keys and counts only: no titles, no URLs, no identifiers beyond the requested subject.
     * This is what tells us whether the endpoint renamed a field or now nests the list.
     */
    /**
     * Names, in one line, why every item came back at size 0. A series popup answers with a
     * placeholder link per episode; the router blanks those sizes rather than certify a
     * 23-second clip. That is correct, but the field log never said so, which left "0.0 B"
     * looking like a routing bug. This prints the chain: what size the catalog claimed, what
     * the link looked like, and what replaced it.
     */
    static String traceZeroSeriesSizesForTest(Request req, JSONObject data, String subjectId) {
        return traceZeroSeriesSizes(req, data, subjectId);
    }

    /**
     * The single reason {@link #probeMissingResourceListSizes} could have left these rows at 0.
     * Ordered from "the catalog sent nothing usable" to "we ran out of time".
     */
    static String zeroSizeCause(JSONArray list, JSONObject first, boolean placeholder) {
        if (list == null || first == null) return "no-rows";
        if (placeholder) return "notice";
        String link = first.optString("resourceLink", "");
        if (link.isEmpty()) return "no-link";
        if (first.optInt("resolution", 0) <= 0) return "no-quality";
        if (first.optInt("se", -1) < 0 || first.optInt("ep", -1) < 0) return "no-coordinates";
        for (int i = 0; i < list.length(); i++) {
            JSONObject item = list.optJSONObject(i);
            if (item != null && item.optLong("size", 0L) > 1L) return "partial-probe-timeout";
        }
        return "probe-timeout";
    }

    private static String traceZeroSeriesSizes(Request req, JSONObject data, String subjectId) {
        try {
            JSONArray list = data.optJSONArray("list");
            if (list == null || list.length() == 0) return "";
            int zero = 0, blankLink = 0;
            for (int i = 0; i < list.length(); i++) {
                JSONObject item = list.optJSONObject(i);
                if (item == null) continue;
                if (item.optLong("size", 0) <= 1) zero++;
                if (item.optString("resourceLink", "").isEmpty()) blankLink++;
            }
            if (zero == 0) return "";
            JSONObject first = list.optJSONObject(0);
            int type = data.optInt("subjectType", 0);
            String requestedSe = req != null ? req.url().queryParameter("se") : null;
            String requestedEp = req != null ? req.url().queryParameter("ep") : null;
            StringBuilder sb = new StringBuilder();
            sb.append(" | zeroSizes ").append(zero).append('/').append(list.length())
              .append(" type=").append(type)
              .append(" req=").append(requestedSe).append(':').append(requestedEp)
              .append(" parentSe=").append(data.has("se") ? data.optString("se") : "absent")
              .append(" parentEp=").append(data.has("ep") ? data.optString("ep") : "absent");
            if (first != null) {
                String link = first.optString("resourceLink", "");
                boolean placeholder = DashServer.isPlaceholderUrl(link);
                sb.append(" item0Size=").append(first.optLong("size", -1))
                  .append(" item0Res=").append(first.optInt("resolution", -1))
                  .append(" placeholder=").append(placeholder)
                  .append(" blanked=").append(blankLink);
                // One word for the cause, so "0.0 B" is never left unexplained.
                sb.append(" cause=").append(zeroSizeCause(list, first, placeholder));
                // Path only: enough to tell "other/" from a CDN path, no token or hash.
                int slash = link.indexOf('/', link.indexOf("//") + 2);
                if (slash > 0) {
                    int end = link.indexOf('/', slash + 1);
                    sb.append(" linkPath=").append(end > 0 ? link.substring(slash, end) : "/");
                }
            }
            return sb.toString();
        } catch (Throwable ignored) {
            return "";
        }
    }

    static String describeResourceShape(Request req, String body, JSONObject data, int routed) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("query{");
            if (req != null) {
                for (String name : req.url().queryParameterNames()) {
                    String v = req.url().queryParameter(name);
                    sb.append(name).append('=');
                    // Coordinates and paging are safe to print; free-text values are not.
                    if (v != null && (v.length() <= 12 || name.equalsIgnoreCase("subjectId"))) {
                        sb.append(v);
                    } else {
                        sb.append("len").append(v == null ? 0 : v.length());
                    }
                    sb.append(',');
                }
            }
            sb.append("} code=").append(req == null ? "?" : "ok");
            sb.append(" keys{");
            java.util.Iterator<String> it = data.keys();
            int n = 0;
            while (it.hasNext() && n < 18) {
                String key = it.next();
                Object v = data.opt(key);
                sb.append(key).append(':');
                if (v instanceof JSONArray) {
                    sb.append("arr").append(((JSONArray) v).length());
                } else if (v instanceof JSONObject) {
                    sb.append("obj").append(((JSONObject) v).length());
                } else if (v == null) {
                    sb.append("null");
                } else {
                    String text = String.valueOf(v);
                    sb.append(text.length() <= 10 ? text : "s").append(text.length() <= 10 ? "" : text.length());
                }
                sb.append(' ');
                n++;
            }
            sb.append("} routed=").append(routed);
            JSONArray list = data.optJSONArray("list");
            if (list != null && list.length() > 0) {
                JSONObject first = list.optJSONObject(0);
                if (first != null) {
                    sb.append(" item0{");
                    java.util.Iterator<String> fi = first.keys();
                    while (fi.hasNext()) {
                        String key = fi.next();
                        Object v = first.opt(key);
                        sb.append(key).append(':');
                        if (v instanceof JSONArray) sb.append("arr").append(((JSONArray) v).length());
                        else if (v instanceof JSONObject) sb.append("obj");
                        else if (v == null) sb.append("null");
                        else { String t = String.valueOf(v); sb.append(t.length() <= 8 ? t : "s" + t.length()); }
                        sb.append(' ');
                    }
                    sb.append('}');
                }
            }
        } catch (Throwable t) {
            sb.append(" shape-error");
        }
        return sb.toString();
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
