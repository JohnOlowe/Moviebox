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
    private static final ExecutorService RESOURCE_PROBE_POOL = Executors.newFixedThreadPool(4, new ThreadFactory() {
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
            // Rows built here are ones we synthesised, so the quality is the catalogue's claim,
            // not a ladder the app verified. Let DashServer serve what the manifest holds rather
            // than failing the download: "manifest has no usable track (video=none ...
            // heights=video:480,audio:0)" was a 1080p row meeting a 480p-only manifest.
            return DashServer.buildUrl(sid, se, ep, quality, size, origin, true);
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
            // No apkdeviceid from the app: use a seed that survives a restart. A per-process
            // random here would present the backend with a brand-new device on every launch,
            // which looks like abuse and makes a taint impossible to reason about.
            String seed = fallbackRawDeviceSeed;
            if (seed == null) {
                seed = DeviceIdentity.seed(null);
                fallbackRawDeviceSeed = seed;
            }
            raw = seed;
        }
        if (CLEAN_DEVICE_IDS.contains(raw)) {
            if (explicitRaw) activeCleanDeviceId = raw;
            return raw;
        }
        String clean = md5HexUtf8(DeviceIdentity.SALT + raw);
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
            Capture.note(req);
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
            // The app's own membership answer, read on the way past: it decides the isVip flag on
            // every list call we make, and a log that cannot say "this account is free" cannot
            // explain a thin catalogue either.
            if (VipState.isMembershipPath(path)) {
                Response vResp = chain.proceed(req);
                ResponseBody vBody = vResp.body();
                if (vBody == null) return vResp;
                MediaType vType = vBody.contentType();
                String vRaw = vBody.string();
                try {
                    VipState.observeBody(path, vRaw);
                } catch (Throwable ignored) {}
                return vResp.newBuilder()
                        .removeHeader("Content-Length")
                        .body(ResponseBody.create(vType, vRaw))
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
            Capture.body(path, raw);
            Capture.status(path, resp.code(), raw);
            if (isSearch) {
                String out = rewriteSubjectResponse(req, raw, false);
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
                if (AlternateSubjectLinker.networkEnabled()) {
                    // Also for a downloads-page refresh, not just the sheet: that is exactly where
                    // a failed task is retried from (Land Shark, 2026-12-10 10:38-10:46), and a
                    // row still showing a notice clip there has no other door. The linker caches
                    // hits and misses for six minutes, so a refresh does not re-ask every time.
                    routed += routeThroughAlternateSubject(data, subjectId, season, episode, quality);
                }
            }
            logI("resource list " + subjectId + asked(req) + ": routed " + routed + " items");
            return routed > 0 ? root.toString() : body;
        } catch (Throwable t) {
            logE("rewriteResourceList failed", t);
            return body;
        }
    }

    /**
     * The query the app itself sent, because that is the specification.
     *
     * We have been calling /resource/v2 with our own fixed set of parameters (`resolution=0`,
     * `all=0`, `perPage=10`) and wondering why the answer has two rows. The app sends this call
     * too - once per quality chip, as it turns out - so its own parameters are the thing to copy.
     * Printing them costs one short line and turns the next log into an answer.
     */
    private static String asked(Request req) {
        if (req == null) return "";
        StringBuilder out = new StringBuilder(" [");
        String[] names = new String[]{"resolution", "all", "perPage", "page", "se", "ep", "epFrom", "epTo", "isVip"};
        for (int i = 0; i < names.length; i++) {
            String value = req.url().queryParameter(names[i]);
            if (value == null) continue;
            if (out.length() > 2) out.append(' ');
            out.append(names[i]).append('=').append(value);
        }
        return out.append(']').toString();
    }

    /**
     * Last resort before a row is shown as unsized: ask another door for the same file.
     *
     * A row that still has no usable link after routing and probing is exactly the row the
     * user sees as "0.0 B" / "0.0 B" and which never starts downloading. AlternateSubjectLinker
     * either reads a signed progressive MP4 off the subject's own detail, or re-keys to the
     * same-title subject that actually owns files.
     *
     * Runs on the interceptor thread, so it is bounded: only rows that are still unresolved are
     * probed, and the linker caches both hits and misses for six minutes.
     */
    private static int countRowsAt(JSONArray list, int se, int ep) {
        int count = 0;
        for (int i = 0; i < list.length(); i++) {
            JSONObject row = list.optJSONObject(i);
            if (row == null) continue;
            if (row.optInt("se", se) == se && row.optInt("ep", ep) == ep) count++;
        }
        return count;
    }

    private static int routeThroughAlternateSubject(JSONObject data, String subjectId,
                                                    int season, int episode, int fallbackQuality) {
        if (subjectId == null || subjectId.isEmpty()) return 0;
        JSONArray list = data.optJSONArray("list");
        if (list == null || list.length() == 0 || list.length() > 16) return 0;
        int updated = 0;
        for (int i = 0; i < list.length(); i++) {
            JSONObject item = list.optJSONObject(i);
            if (item == null) continue;
            long size = item.optLong("size", 0L);
            String link = item.optString("resourceLink", "");
            if (size > 1L && !DashServer.isPlaceholderUrl(link)) continue;
            int se = item.optInt("se", season);
            int ep = item.optInt("ep", episode);
            int res = item.optInt("resolution", fallbackQuality);
            if (res <= 0) res = fallbackQuality;
            try {
                boolean aloneAtItsEpisode = countRowsAt(list, se, ep) <= 1;
                AlternateSubjectLinker.Link found =
                        AlternateSubjectLinker.resolve(subjectId, se, ep, res, aloneAtItsEpisode);
                if (found == null || !found.usable()) continue;
                item.put("size", found.size);
                item.put("resolution", found.resolution);
                // A row we had to improvise for carries a quality taken from whichever detector
                // the catalogue exposed, not one the app's own ladder confirmed, so let DashServer
                // serve what the manifest actually holds rather than failing the download again.
                item.put("resourceLink", DashServer.buildUrl(found.subjectId, found.se, found.ep,
                        found.resolution, found.size, found.origin, true));
                updated++;
                logI("alternate " + found.how + " " + subjectId + " -> " + found);
            } catch (Throwable ignored) {
                // A door that does not open must not take the response down with it.
            }
        }
        return updated;
    }

    private static int probeMissingResourceListSizes(JSONObject data, final String subjectId, int fallbackQuality) {
        JSONArray list = data.optJSONArray("list");
        if (list == null || list.length() == 0 || list.length() > 16) return 0;
        final List<JSONObject> targets = new ArrayList<JSONObject>();
        final List<int[]> coords = new ArrayList<int[]>();
        final List<String> origins = new ArrayList<String>();
        for (int i = 0; i < list.length(); i++) {
            JSONObject item = list.optJSONObject(i);
            if (item == null) continue;
            long claimed = item.optLong("size", 0L);
            // 824720 B is the notice clip that every user-uploaded row is seeded with, and a row
            // pointing into `/other/` is that clip. The device log shows it on two different
            // films at two different qualities (2026-12-10 12:43:14-15), so a row carrying it
            // has no known length yet and still needs a real measurement.
            if (claimed > 1L && claimed != DownloadResourceDoor.PLACEHOLDER_BYTES) continue;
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
        if (targets.size() == 1) {
            int[] c = coords.get(0);
            probedSizes[0] = DashServer.probeExactLength(subjectId, c[0], c[1], c[2], origins.get(0), 0L);
        } else {
            List<Future<Long>> futures = new ArrayList<Future<Long>>(targets.size());
            for (int i = 0; i < targets.size(); i++) {
                final int[] c = coords.get(i);
                final String origin = origins.get(i);
                futures.add(RESOURCE_PROBE_POOL.submit(new Callable<Long>() {
                    @Override public Long call() {
                        return Long.valueOf(DashServer.probeExactLength(subjectId, c[0], c[1], c[2], origin, 0L));
                    }
                }));
            }
            long deadlineNs = System.nanoTime() + TimeUnit.SECONDS.toNanos(12);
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
            boolean inferredQuality = item.optInt("resolution", 0) <= 0;
            try {
                item.put("size", sz);
                item.put("resourceLink", DashServer.buildUrl(subjectId, c[0], c[1], c[2], sz,
                        origins.get(i), inferredQuality));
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
        return updated;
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
                    det.put("resourceLink", DashServer.buildUrl(subjectId, se, ep, defaultRes, defaultSize, link, true));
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
