package hx;

import android.os.Build;
import android.util.Base64;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public final class CloudFrontPlayInfoClient {

    private static final String TAG = "MovieBoxPatch";
    private static final String PATH_V2 = "/wefeed-mobile-bff/subject-api/play-info/v2";
    private static final String PATH_V1 = "/wefeed-mobile-bff/subject-api/play-info";
    /**
     * The TV BFF answers the same question on a different service, and it is the one surface that
     * still documents signed DASH for series ("TV playback uses signed DASH streams" in the newer
     * patch generation). Nothing in this branch ever called it. Tried after the mobile paths and
     * only kept when it actually carries a signed manifest.
     */
    private static final String PATH_TV_V2 = "/wefeed-tv-bff/subject/play-info/v2";
    private static final String PATH_SUBJECT_GET = "/wefeed-mobile-bff/subject-api/get";
    private static final String VISITOR_LOGIN = "/wefeed-mobile-bff/user-api/visitor-login";
    public static final String CLIENT_BUILD = "1790144723381916466.632cf3fe507b339bc757f117f85b4c4a";
    public static final String CLIENT_VERSION_NAME = "4.0.03.0922.03";
    public static final int CLIENT_VERSION_CODE = 50020131;
    private static final String FALLBACK_SIGNING_KEY = "76iRl07s0xSN9jqmEWAt79EBJZulIQIsV64FZr2O";
    private static final String[] API_HOSTS = {
            "api6.aoneroom.com", "api4sg.aoneroom.com", "api5.aoneroom.com", "api4.aoneroom.com", "api3.aoneroom.com"
    };
    private static final String[] H5_HOSTS = {
            "h5-api.aoneroom.com", "fmoviesunblocked.net", "lok-lok.cc"
    };

    private static volatile OkHttpClient httpClient;
    private static volatile HttpUrl apiBaseUrl;
    private static volatile Object signerInstance;
    private static volatile Method signMethod;
    private static volatile boolean signerProbed;
    private static final Map<String, String> hostTokens = new ConcurrentHashMap<String, String>();
    private static final Map<String, String> trailerCache = new ConcurrentHashMap<String, String>();
    private static final Map<String, String> rawPlayInfoCache = new ConcurrentHashMap<String, String>();
    private static final Map<String, Long> rawPlayInfoTime = new ConcurrentHashMap<String, Long>();
    private static final long PLAY_INFO_TTL_MS = 10 * 60 * 1000L;
    private static volatile String cachedClientInfo;

    public static final class PlayInfo {
        public final String mpdUrl;
        public final String cookie;
        public final int resolution;
        public final long durationSeconds;

        PlayInfo(String mpdUrl, String cookie, int resolution, long durationSeconds) {
            this.mpdUrl = mpdUrl;
            this.cookie = cookie;
            this.resolution = resolution;
            this.durationSeconds = durationSeconds;
        }
    }

    private CloudFrontPlayInfoClient() {}

    public static void init(OkHttpClient client, HttpUrl baseUrl) {
        if (client != null) httpClient = client;
        if (baseUrl != null) apiBaseUrl = baseUrl;
    }

    public static OkHttpClient getOrResolveHttpClient() {
        OkHttpClient c = httpClient;
        if (c != null) return c;
        try {
            AppPatch.install(CloudFrontPlayInfoClient.class.getClassLoader());
            c = httpClient;
            if (c != null) return c;
        } catch (Throwable ignored) {}
        try {
            Class<?> zgClass = Class.forName("zg.c");
            Field fField = zgClass.getDeclaredField("f");
            fField.setAccessible(true);
            Object lazy = fField.get(null);
            Method getVal = lazy.getClass().getMethod("getValue");
            getVal.setAccessible(true);
            Object netMgr = getVal.invoke(lazy);
            Field bField = zgClass.getDeclaredField("b");
            bField.setAccessible(true);
            Object ok = bField.get(netMgr);
            if (ok instanceof OkHttpClient) {
                httpClient = (OkHttpClient) ok;
                return httpClient;
            }
        } catch (Throwable ignored) {}
        return null;
    }

    public static HttpUrl getOrResolveBaseUrl() {
        HttpUrl b = apiBaseUrl;
        if (b != null) return b;
        try {
            Class<?> poolClass = Class.forName("com.tn.lib.net.dns.or.CacheIpPool");
            Field aField = poolClass.getDeclaredField("a");
            aField.setAccessible(true);
            Object pool = aField.get(null);
            Method gMethod = poolClass.getDeclaredMethod("g");
            gMethod.setAccessible(true);
            Object urlStr = gMethod.invoke(pool);
            if (urlStr instanceof String && !((String) urlStr).isEmpty()) {
                HttpUrl parsed = HttpUrl.parse((String) urlStr);
                if (parsed != null) {
                    apiBaseUrl = parsed;
                    return parsed;
                }
            }
        } catch (Throwable ignored) {}
        try {
            HttpUrl fallback = HttpUrl.parse("https://api6.aoneroom.com/");
            if (fallback != null) {
                apiBaseUrl = fallback;
                return fallback;
            }
        } catch (Throwable ignored) {}
        return null;
    }

    public static String getActiveHost() {
        try {
            Class<?> poolClass = Class.forName("com.tn.lib.net.dns.or.CacheIpPool");
            Field aField = poolClass.getDeclaredField("a");
            aField.setAccessible(true);
            Object pool = aField.get(null);
            Method lMethod = poolClass.getDeclaredMethod("l");
            lMethod.setAccessible(true);
            Object hostStr = lMethod.invoke(pool);
            if (hostStr instanceof String && !((String) hostStr).isEmpty()) {
                return (String) hostStr;
            }
        } catch (Throwable ignored) {}
        HttpUrl base = getOrResolveBaseUrl();
        if (base != null && base.host() != null && !base.host().isEmpty()) {
            return base.host();
        }
        return "api6.aoneroom.com";
    }

    public static String getActiveBaseUrlString() {
        try {
            Class<?> poolClass = Class.forName("com.tn.lib.net.dns.or.CacheIpPool");
            Field aField = poolClass.getDeclaredField("a");
            aField.setAccessible(true);
            Object pool = aField.get(null);
            Method gMethod = poolClass.getDeclaredMethod("g");
            gMethod.setAccessible(true);
            Object urlStr = gMethod.invoke(pool);
            if (urlStr instanceof String && !((String) urlStr).isEmpty()) {
                return (String) urlStr;
            }
        } catch (Throwable ignored) {}
        HttpUrl base = getOrResolveBaseUrl();
        if (base != null) {
            return base.toString();
        }
        return "https://api6.aoneroom.com/";
    }

    public static String stripRankSuffix(String subjectId) {
        if (subjectId == null) return null;
        String clean = subjectId.trim();
        int hash = clean.indexOf('#');
        if (hash > 0) {
            clean = clean.substring(0, hash);
        }
        if (clean.startsWith("ported_")) {
            String resolved = DownloadHistoryManager.resolveOrAutoMatchSubjectId(clean);
            if (resolved != null && !resolved.isEmpty()) {
                return resolved;
            }
        }
        return clean;
    }

    public static void invalidateCache(String subjectId, int se, int ep) {
        subjectId = stripRankSuffix(subjectId);
        String key = subjectId + ":" + se + ":" + ep;
        rawPlayInfoCache.remove(key);
        rawPlayInfoTime.remove(key);
    }

    public static PlayInfo fetch(String subjectId, int se, int ep, int targetResolution) {
        subjectId = stripRankSuffix(subjectId);
        // Coordinates come from the selected catalog resource. A failed episode is not the
        // movie, pilot, or another season; silently substituting one downloads the wrong file.
        return fetchOnce(subjectId, se, ep, targetResolution);
    }

    private static PlayInfo fetchOnce(String subjectId, int se, int ep, int targetResolution) {
        String key = subjectId + ":" + se + ":" + ep;
        String cachedRaw = getCachedRaw(key);
        if (cachedRaw != null) {
            try {
                PlayInfo info = parsePlayInfo(cachedRaw, targetResolution);
                if (info != null) return info;
            } catch (Throwable ignored) {}
        }
        String rawV2 = executeGet(PATH_V2, subjectId, se, ep);
        PlayInfo v2 = null;
        if (rawV2 != null && !rawV2.isEmpty()) {
            try {
                v2 = parsePlayInfo(rawV2, targetResolution);
            } catch (Throwable ignored) {}
        }
        if (v2 != null && DashFile.isUnpacedCdn(v2.mpdUrl)) {
            putCachedRaw(key, rawV2);
            return v2;
        }
        String altRaw = fetchFromFallbackHosts(subjectId, se, ep);
        if (altRaw != null) {
            try {
                PlayInfo alt = parsePlayInfo(altRaw, targetResolution);
                if (alt != null && (v2 == null || DashFile.isUnpacedCdn(alt.mpdUrl))) {
                    putCachedRaw(key, altRaw);
                    return alt;
                }
            } catch (Throwable ignored) {}
        }
        if (v2 != null) {
            putCachedRaw(key, rawV2);
            return v2;
        }
        PlayInfo v1 = fetchFromPath(PATH_V1, subjectId, se, ep, targetResolution);
        if (v1 != null) return v1;
        // Both mobile paths are exhausted. The TV BFF is the last surface known to hand out
        // signed DASH for a series; it is asked only now, so a movie never pays for the extra hop.
        PlayInfo tv = fetchFromTvGateway(key, subjectId, se, ep, targetResolution);
        if (tv != null) return tv;
        return null;
    }

    public static String fetchRawV2(String subjectId, int se, int ep) {
        return fetchRawV2Once(stripRankSuffix(subjectId), se, ep);
    }

    private static String fetchRawV2Once(String subjectId, int se, int ep) {
        String key = subjectId + ":" + se + ":" + ep;
        String cached = getCachedRaw(key);
        if (cached != null) return cached;
        String raw = executeGet(PATH_V2, subjectId, se, ep);
        if (raw != null && raw.contains("signCookie") && raw.contains("sacdn.hakunaymatata.com")) {
            putCachedRaw(key, raw);
            return raw;
        }
        String alt = fetchFromFallbackHosts(subjectId, se, ep);
        if (alt != null && alt.contains("signCookie")) {
            putCachedRaw(key, alt);
            return alt;
        }
        if (raw != null && raw.contains("signCookie")) {
            putCachedRaw(key, raw);
        }
        return raw;
    }

    private static String getCachedRaw(String key) {
        String val = rawPlayInfoCache.get(key);
        if (val == null) return null;
        Long ts = rawPlayInfoTime.get(key);
        if (ts == null || System.currentTimeMillis() - ts.longValue() > PLAY_INFO_TTL_MS) {
            rawPlayInfoCache.remove(key);
            rawPlayInfoTime.remove(key);
            return null;
        }
        return val;
    }

    private static void putCachedRaw(String key, String raw) {
        if (key == null || raw == null || raw.isEmpty()) return;
        rawPlayInfoCache.put(key, raw);
        rawPlayInfoTime.put(key, Long.valueOf(System.currentTimeMillis()));
    }

    public static JSONObject fetchTrailerVideoAddress(String subjectId) {
        subjectId = stripRankSuffix(subjectId);
        if (subjectId == null || subjectId.isEmpty()) return null;
        String cached = trailerCache.get(subjectId);
        if (cached != null) {
            try {
                return cached.isEmpty() ? null : new JSONObject(cached);
            } catch (Throwable ignored) {}
        }

        // 1. Try H5 detail endpoint (returns un-poisoned macdn.aoneroom.com trailer URLs)
        for (int i = 0; i < H5_HOSTS.length; i++) {
            String host = H5_HOSTS[i];
            HttpURLConnection conn = null;
            try {
                URL url = new URL("https://" + host + "/wefeed-h5api-bff/detail?subjectId=" + subjectId);
                conn = (HttpURLConnection) url.openConnection();
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);
                conn.setRequestMethod("GET");
                conn.setRequestProperty("Accept", "application/json");
                conn.setRequestProperty("Referer", "https://fmoviesunblocked.net/");
                conn.setRequestProperty("Origin", "https://fmoviesunblocked.net");
                conn.setRequestProperty("X-Client-Info", "{\"timezone\":\"Africa/Lagos\"}");
                conn.setRequestProperty("User-Agent",
                        "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                int code = conn.getResponseCode();
                if (code >= 200 && code < 300) {
                    InputStream in = conn.getInputStream();
                    try {
                        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                        byte[] buf = new byte[8192];
                        int n;
                        while ((n = in.read(buf)) > 0) {
                            bytes.write(buf, 0, n);
                        }
                        String body = new String(bytes.toByteArray(), StandardCharsets.UTF_8);
                        DownloadResourceMetadata.observeSubject(body, subjectId);
                        FileNameHelper.inspectJson(body, subjectId);
                        JSONObject va = extractCleanTrailerAddress(body);
                        if (va != null) {
                            trailerCache.put(subjectId, va.toString());
                            return va;
                        }
                    } finally {
                        in.close();
                    }
                }
            } catch (Throwable ignored) {
            } finally {
                if (conn != null) conn.disconnect();
            }
        }

        // 2. Fallback to signed mobile subject-api/get with updated client build/version headers
        String pathAndQuery = PATH_SUBJECT_GET + "?subjectId=" + subjectId;
        for (int i = 0; i < API_HOSTS.length; i++) {
            String host = API_HOSTS[i];
            try {
                String token = getVisitorToken(host);
                String body = sendSignedRequest("GET", host, pathAndQuery, null, token);
                DownloadResourceMetadata.observeSubject(body, subjectId);
                FileNameHelper.inspectJson(body, subjectId);
                JSONObject va = extractCleanTrailerAddress(body);
                if (va != null) {
                    trailerCache.put(subjectId, va.toString());
                    return va;
                }
            } catch (Throwable ignored) {}
        }

        return null;
    }

    public static void ensureSubjectMetadata(final String subjectId) {
        if (subjectId == null || subjectId.isEmpty()) return;
        if (FileNameHelper.resolveYear(subjectId, null, null, null, 0, 0) != null) {
            return;
        }
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    fetchTrailerVideoAddress(subjectId);
                } catch (Throwable ignored) {}
            }
        }, "mb-meta-prefetch");
        t.setDaemon(true);
        t.start();
    }

    static JSONObject extractCleanTrailerAddress(String rawJson) {
        if (rawJson == null || rawJson.isEmpty()) return null;
        try {
            JSONObject root = new JSONObject(rawJson);
            JSONObject data = root.optJSONObject("data");
            if (data == null) data = root;
            JSONObject subject = data.optJSONObject("subject");
            if (subject == null) subject = data;
            JSONObject trailer = subject.optJSONObject("trailer");
            if (trailer == null) return null;
            JSONObject va = trailer.optJSONObject("VideoAddress");
            if (va == null) va = trailer.optJSONObject("videoAddress");
            if (va == null) return null;
            String url = va.optString("url", "");
            if (url == null || url.isEmpty() || DashServer.isPlaceholderUrl(url)) {
                return null;
            }
            return va;
        } catch (Throwable t) {
            return null;
        }
    }

    /**
     * Ask the TV BFF for a signed manifest after the mobile paths came back empty.
     *
     * <p>Deliberately strict: the answer is only used when it carries a signed DASH stream. A
     * structurally valid but empty payload is what made the mobile route look healthy while a
     * series still showed 0 B, and treating that as an answer would repeat the mistake.
     */
    private static PlayInfo fetchFromTvGateway(String cacheKey, String subjectId, int se, int ep,
                                               int targetResolution) {
        if (subjectId == null || subjectId.isEmpty()) return null;
        try {
            String raw = fetchTvPlayInfo(subjectId, se, ep);
            if (raw == null || raw.isEmpty()) return null;
            if (!raw.contains("signCookie") && !raw.contains("/index.mpd")
                    && !raw.contains("CloudFront-Policy=")) {
                try {
                    android.util.Log.i(TAG, "tv play-info " + subjectId + ":" + se + ":" + ep
                            + " has no signed DASH resource");
                } catch (Throwable ignored) {}
                return null;
            }
            PlayInfo info = parsePlayInfo(raw, targetResolution);
            if (info != null && info.mpdUrl != null && !info.mpdUrl.isEmpty()) {
                try {
                    putCachedRaw(cacheKey, raw);
                    android.util.Log.i(TAG, "tv play-info " + subjectId + ":" + se + ":" + ep
                            + " -> signed DASH");
                } catch (Throwable ignored) {}
                return info;
            }
        } catch (Throwable t) {
            logE("tv play-info failed for " + subjectId, t);
        }
        return null;
    }

    /**
     * The TV BFF is served by the mobile hosts but has no {@code isVip} parameter and a different
     * path shape, so it cannot reuse {@link #executeGet} unchanged.
     */
    private static String fetchTvPlayInfo(String subjectId, int se, int ep) {
        OkHttpClient client = getOrResolveHttpClient();
        HttpUrl base = getOrResolveBaseUrl();
        if (client == null || base == null) return null;
        PlayInfoRequestGuard.Scope rawRequest = PlayInfoRequestGuard.enter();
        try {
            HttpUrl url = base.newBuilder()
                    .encodedPath(PATH_TV_V2)
                    .addQueryParameter("subjectId", subjectId)
                    .addQueryParameter("se", String.valueOf(se))
                    .addQueryParameter("ep", String.valueOf(ep))
                    .build();
            Request req = new Request.Builder()
                    .url(url)
                    .header("Accept", "application/json")
                    .header("X-Client-Build", CLIENT_BUILD)
                    .get()
                    .build();
            req = signIfAvailable(req).newBuilder().tag(PlayInfoRequestGuard.RAW_REQUEST).build();
            Response resp = client.newCall(req).execute();
            try {
                ResponseBody body = resp.body();
                if (!resp.isSuccessful() || body == null) return null;
                return body.string();
            } finally {
                resp.close();
            }
        } catch (Throwable t) {
            logE("executeGet failed for " + PATH_TV_V2, t);
            return null;
        } finally {
            rawRequest.close();
        }
    }

    private static PlayInfo fetchFromPath(
            String path, String subjectId, int se, int ep, int targetResolution) {
        try {
            String raw = executeGet(path, subjectId, se, ep);
            if (raw == null || raw.isEmpty()) return null;
            return parsePlayInfo(raw, targetResolution);
        } catch (Throwable t) {
            logE("PlayInfoClient.fetch failed for " + path, t);
            return null;
        }
    }

    private static String executeGet(String path, String subjectId, int se, int ep) {
        OkHttpClient client = getOrResolveHttpClient();
        HttpUrl base = getOrResolveBaseUrl();
        if (client == null || base == null || subjectId == null || subjectId.isEmpty()) {
            return null;
        }
        PlayInfoRequestGuard.Scope rawRequest = PlayInfoRequestGuard.enter();
        try {
            HttpUrl url = base.newBuilder()
                    .encodedPath(path)
                    .addQueryParameter("subjectId", subjectId)
                    .addQueryParameter("se", String.valueOf(se))
                    .addQueryParameter("ep", String.valueOf(ep))
                    .addQueryParameter("isVip", "true")
                    .build();

            Request req = new Request.Builder()
                    .url(url)
                    .header("Accept", "application/json")
                    .header("X-Client-Build", CLIENT_BUILD)
                    .get()
                    .build();
            // Apply the marker AFTER signing, since a signer may build a replacement request.
            // This is an in-process tag, not an HTTP header or a change to the signed URL.
            req = signIfAvailable(req).newBuilder().tag(PlayInfoRequestGuard.RAW_REQUEST).build();

            Response resp = client.newCall(req).execute();
            try {
                ResponseBody body = resp.body();
                if (!resp.isSuccessful() || body == null) {
                    return null;
                }
                return body.string();
            } finally {
                resp.close();
            }
        } catch (Throwable t) {
            logE("executeGet failed for " + path, t);
            return null;
        } finally {
            rawRequest.close();
        }
    }

    private static String fetchFromFallbackHosts(String subjectId, int se, int ep) {
        if (subjectId == null || subjectId.isEmpty()) return null;
        String pathAndQuery = PATH_V2 + "?subjectId=" + subjectId + "&se=" + se + "&ep=" + ep + "&isVip=true";
        String firstSigned = null;
        for (int i = 0; i < API_HOSTS.length; i++) {
            String host = API_HOSTS[i];
            String token = null;
            try {
                token = getVisitorToken(host);
                String body = sendSignedRequest("GET", host, pathAndQuery, null, token);
                if (body != null && body.contains("signCookie")) {
                    if (body.contains("sacdn.hakunaymatata.com") || body.contains("CloudFront-Policy=")) {
                        return body;
                    }
                    if (firstSigned == null) {
                        firstSigned = body;
                    }
                }
            } catch (Throwable e) {
                if (token != null) {
                    hostTokens.remove(host);
                }
            }
        }
        return firstSigned;
    }

    private static String getVisitorToken(String host) throws Exception {
        String existing = hostTokens.get(host);
        if (existing != null) return existing;
        String resp = sendSignedRequest("POST", host, VISITOR_LOGIN, "{}", null);
        String token = new JSONObject(resp).getJSONObject("data").getString("token");
        hostTokens.put(host, token);
        return token;
    }

    private static String sendSignedRequest(
            String method, String host, String pathAndQuery, String body, String token) throws IOException {
        if (body != null && "POST".equalsIgnoreCase(method)
                && pathAndQuery != null && pathAndQuery.contains("/gateway/metric/add")) {
            try {
                return sendSignedRequestInternal(method, host, pathAndQuery, body, token, true);
            } catch (Throwable ignored) {}
        }
        return sendSignedRequestInternal(method, host, pathAndQuery, body, token, false);
    }

    private static String sendSignedRequestInternal(
            String method, String host, String pathAndQuery, String body, String token, boolean gzipBody)
            throws IOException {
        long timestamp = System.currentTimeMillis();
        HttpURLConnection conn = (HttpURLConnection) new URL("https://" + host + pathAndQuery).openConnection();
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);
        conn.setRequestMethod(method);
        String contentType = gzipBody ? "application/json; charset=utf-8" : "application/json";
        conn.setRequestProperty("Accept", "application/json");
        conn.setRequestProperty("Content-Type", contentType);
        if (gzipBody) {
            conn.setRequestProperty("Content-Encoding", "gzip");
        }
        String revTs = new StringBuilder(String.valueOf(timestamp)).reverse().toString();
        conn.setRequestProperty("x-client-token", timestamp + "," + md5Hex(revTs.getBytes(StandardCharsets.UTF_8)));
        conn.setRequestProperty("x-tr-signature",
                createSignatureWithContentType(method, pathAndQuery, body, timestamp, contentType));
        conn.setRequestProperty("x-client-info", getClientInfo());
        conn.setRequestProperty("x-client-build", CLIENT_BUILD);
        conn.setRequestProperty("x-forwarded-for", "unknown");
        if (token != null) {
            conn.setRequestProperty("Authorization", "Bearer " + token);
        }
        try {
            if (body != null) {
                byte[] rawBytes = body.getBytes(StandardCharsets.UTF_8);
                byte[] wireBytes = rawBytes;
                if (gzipBody) {
                    ByteArrayOutputStream bos = new ByteArrayOutputStream();
                    java.util.zip.GZIPOutputStream gos = new java.util.zip.GZIPOutputStream(bos);
                    gos.write(rawBytes);
                    gos.close();
                    wireBytes = bos.toByteArray();
                }
                conn.setDoOutput(true);
                OutputStream out = conn.getOutputStream();
                try {
                    out.write(wireBytes);
                } finally {
                    out.close();
                }
            }
            int code = conn.getResponseCode();
            if (code < 200 || code >= 300) {
                throw new IOException("HTTP " + code + " from " + host);
            }
            InputStream in = conn.getInputStream();
            try {
                ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                byte[] buf = new byte[8192];
                int n;
                while ((n = in.read(buf)) > 0) {
                    bytes.write(buf, 0, n);
                }
                return new String(bytes.toByteArray(), StandardCharsets.UTF_8);
            } finally {
                in.close();
            }
        } finally {
            conn.disconnect();
        }
    }

    static String buildClientInfo() {
        return AppPatch.buildCleanClientInfo(null, null);
    }

    private static String getClientInfo() {
        String info = cachedClientInfo;
        if (info != null) return info;
        info = buildClientInfo();
        cachedClientInfo = info;
        return info;
    }

    private static String createSignature(String method, String pathAndQuery, String body, long timestamp)
            throws IOException {
        return createSignatureWithContentType(method, pathAndQuery, body, timestamp, "application/json");
    }

    private static String createSignatureWithContentType(
            String method, String pathAndQuery, String body, long timestamp, String contentType)
            throws IOException {
        byte[] bodyBytes = body == null ? null : body.getBytes(StandardCharsets.UTF_8);
        String ct = (contentType == null || contentType.isEmpty()) ? "application/json" : contentType;
        String canonical = method + "\napplication/json\n" + ct + "\n"
                + (bodyBytes == null ? "" : String.valueOf(bodyBytes.length)) + "\n"
                + timestamp + "\n"
                + (bodyBytes == null ? "" : md5Hex(bodyBytes)) + "\n"
                + canonicalPath(pathAndQuery);
        try {
            String secret = FALLBACK_SIGNING_KEY;
            try {
                Class<?> gwClass = Class.forName("com.transsion.api.gateway.GateWaySdk");
                Method getSecret = gwClass.getDeclaredMethod("getSecret");
                getSecret.setAccessible(true);
                Object s = getSecret.invoke(null);
                if (s instanceof String && !((String) s).isEmpty()) {
                    secret = (String) s;
                }
            } catch (Throwable ignored) {}
            byte[] keyBytes = Base64.decode(secret, Base64.DEFAULT);
            Mac mac = Mac.getInstance("HmacMD5");
            mac.init(new SecretKeySpec(keyBytes, "HmacMD5"));
            byte[] digest = mac.doFinal(canonical.getBytes(StandardCharsets.UTF_8));
            return timestamp + "|2|" + Base64.encodeToString(digest, Base64.NO_WRAP);
        } catch (Throwable e) {
            throw new IOException(e);
        }
    }

    private static String canonicalPath(String pathAndQuery) throws IOException {
        int q = pathAndQuery.indexOf('?');
        if (q < 0) return pathAndQuery;
        List<String> pairs = new ArrayList<String>();
        String[] parts = pathAndQuery.substring(q + 1).split("&");
        for (int i = 0; i < parts.length; i++) {
            if (!parts[i].isEmpty()) {
                pairs.add(decodePair(parts[i]));
            }
        }
        Collections.sort(pairs, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return queryKey(a).compareTo(queryKey(b));
            }
        });
        StringBuilder sb = new StringBuilder(pathAndQuery.substring(0, q + 1));
        for (int i = 0; i < pairs.size(); i++) {
            if (i > 0) sb.append('&');
            sb.append(pairs.get(i));
        }
        return sb.toString();
    }

    private static String decodePair(String pair) throws IOException {
        int eq = pair.indexOf('=');
        if (eq < 0) return URLDecoder.decode(pair, "UTF-8");
        return URLDecoder.decode(pair.substring(0, eq), "UTF-8") + "="
                + URLDecoder.decode(pair.substring(eq + 1), "UTF-8");
    }

    private static String queryKey(String pair) {
        int eq = pair.indexOf('=');
        return eq < 0 ? pair : pair.substring(0, eq);
    }

    private static String md5Hex(byte[] bytes) throws IOException {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(bytes);
            StringBuilder hex = new StringBuilder(digest.length * 2);
            for (int i = 0; i < digest.length; i++) {
                hex.append(String.format("%02x", digest[i] & 0xff));
            }
            return hex.toString();
        } catch (Throwable e) {
            throw new IOException(e);
        }
    }

    private static Request signIfAvailable(Request req) {
        try {
            if (!signerProbed) {
                synchronized (CloudFrontPlayInfoClient.class) {
                    if (!signerProbed) {
                        try {
                            ClassLoader cl = req.getClass().getClassLoader();
                            Class<?> holder = Class.forName("fh.b", true, cl);
                            Field inst = holder.getDeclaredField("a");
                            inst.setAccessible(true);
                            Object s = inst.get(null);
                            Method m = s.getClass().getDeclaredMethod("d", Request.class);
                            m.setAccessible(true);
                            signerInstance = s;
                            signMethod = m;
                        } catch (Throwable ignored) {
                            // In v4.0.01 (zg.c), GatewayInterceptor + HeaderInterceptor + TokenInterceptor
                            // are registered directly in httpClient.interceptors().
                        }
                        signerProbed = true;
                    }
                }
            }
            if (signMethod != null && signerInstance != null) {
                return (Request) signMethod.invoke(signerInstance, req);
            }
        } catch (Throwable ignored) {}
        return req;
    }

    static PlayInfo parsePlayInfo(String body, int targetResolution) throws Exception {
        JSONObject root = new JSONObject(body);
        JSONObject data = root.optJSONObject("data");
        if (data == null) return null;
        JSONArray streams = data.optJSONArray("streams");
        if (streams == null || streams.length() == 0) return null;

        JSONObject chosen = null;
        int bestDiff = Integer.MAX_VALUE;
        int chosenRes = 0;
        for (int i = 0; i < streams.length(); i++) {
            JSONObject s = streams.optJSONObject(i);
            if (s == null) continue;
            String cookie = s.optString("signCookie", "");
            if (AppPatch.extractCookiePrefixUrl(cookie) == null) continue;
            int res = parseBestResolution(s.optString("resolutions", ""), targetResolution);
            int diff = res <= 0 ? Integer.MAX_VALUE / 2 : targetResolution > 0 ? Math.abs(res - targetResolution) : 0;
            if (diff < bestDiff) {
                bestDiff = diff;
                chosen = s;
                chosenRes = res;
                if (diff == 0) break;
            }
        }
        if (chosen == null) return null;

        String cookie = chosen.optString("signCookie", "");
        String mpdUrl = AppPatch.extractCookiePrefixUrl(cookie);
        if (mpdUrl == null) return null;

        int res = chosenRes > 0 ? chosenRes : parseBestResolution(chosen.optString("resolutions", ""), targetResolution);
        long duration = parseLongOr(chosen.optString("duration", "0"), 0L);
        return new PlayInfo(mpdUrl, cookie, res, duration);
    }

    static int parseBestResolution(String s, int targetResolution) {
        if (s == null || s.isEmpty()) return 0;
        String[] parts = s.split(",");
        int best = 0;
        int bestDiff = Integer.MAX_VALUE;
        for (int i = 0; i < parts.length; i++) {
            String p = parts[i].trim();
            if (p.isEmpty()) continue;
            try {
                int val = Integer.parseInt(p);
                if (val <= 0) continue;
                if (targetResolution <= 0) {
                    if (val > best) best = val;
                } else {
                    int diff = Math.abs(val - targetResolution);
                    if (diff < bestDiff || (diff == bestDiff && val > best)) {
                        bestDiff = diff;
                        best = val;
                    }
                }
            } catch (NumberFormatException ignored) {}
        }
        return best;
    }

    private static int parseResolution(String s) {
        return parseBestResolution(s, 0);
    }

    private static long parseLongOr(String s, long def) {
        try {
            return Long.parseLong(s.trim());
        } catch (Throwable t) {
            return def;
        }
    }

    public static boolean hasSearchSubjectsInJson(String raw) {
        if (raw == null || raw.isEmpty() || !raw.contains("\"subjectId\"")) return false;
        return raw.contains("\"title\"") || raw.contains("\"postTitle\"") || raw.contains("\"name\"");
    }

    private static String executeSearchPost(
            OkHttpClient client,
            HttpUrl base,
            String encodedPath,
            String jsonBody,
            String hostQueryValue) {
        return executeSearchPost(client, base, encodedPath, jsonBody, hostQueryValue, false);
    }

    private static String executeSearchPost(OkHttpClient client, HttpUrl base, String encodedPath,
            String jsonBody, String hostQueryValue, boolean acceptEmptyPage) {
        try {
            HttpUrl.Builder ub = base.newBuilder().encodedPath(encodedPath);
            if (hostQueryValue != null && !hostQueryValue.isEmpty()) {
                ub.addQueryParameter("host", hostQueryValue);
            }
            HttpUrl url = ub.build();
            okhttp3.RequestBody reqBody = okhttp3.RequestBody.create(
                    okhttp3.MediaType.parse("application/json"), jsonBody);
            Request req = new Request.Builder()
                    .url(url)
                    .header("X-Client-Build", CLIENT_BUILD)
                    .post(reqBody)
                    .build();
            Response resp = client.newCall(req).execute();
            try {
                ResponseBody body = resp.body();
                if (resp.isSuccessful() && body != null) {
                    String str = body.string();
                    if (hasSearchSubjectsInJson(str) || (acceptEmptyPage && HistoryMatchPolicy.pageState(str) >= 0)) {
                        return str;
                    }
                }
            } finally {
                resp.close();
            }
        } catch (Throwable ignored) {}
        return null;
    }

    /** Exhaustive history checks must retain empty terminal pages and must be cancellable between bounded requests. */
    public static String fetchHistorySearchPage(String keyword, int subjectType, int page, int perPage, boolean v2) {
        OkHttpClient client = getOrResolveHttpClient();
        HttpUrl base = getOrResolveBaseUrl();
        if (client == null || base == null || keyword == null || keyword.trim().isEmpty()) return null;
        try {
            JSONObject body = new JSONObject();
            body.put("keyword", keyword.trim());
            body.put("page", page);
            body.put("perPage", perPage);
            if (!v2) {
                body.put("subjectType", subjectType);
                body.put("resultMode", 1);
            } // Default V2 All tab deliberately has no tabId.
            OkHttpClient bounded = client.newBuilder()
                    .connectTimeout(15L, java.util.concurrent.TimeUnit.SECONDS)
                    .readTimeout(20L, java.util.concurrent.TimeUnit.SECONDS)
                    .callTimeout(30L, java.util.concurrent.TimeUnit.SECONDS).build();
            return executeSearchPost(bounded, base,
                    v2 ? "/wefeed-mobile-bff/subject-api/search/v2" : "/wefeed-mobile-bff/subject-api/search",
                    body.toString(), v2 ? getActiveHost() : getActiveBaseUrlString(), true);
        } catch (Exception e) { return null; }
    }

    /**
     * Queries MovieBox's primary normal search endpoint:
     * POST /wefeed-mobile-bff/subject-api/search/v2?host=<activeHost>
     * (exact match to SearchResultViewModel$requestSearchResult$1 / Lyq/g;->c,
     * which omits tabId when searching the default All tab and uses perPage=10).
     */
    public static String searchSubjectsV2Json(String keyword, int subjectType, int page, int perPage) {
        if (keyword == null || keyword.trim().isEmpty()) return null;
        String cleanKeyword = keyword.trim();
        int effPage = page > 0 ? page : 1;
        int effPerPage = perPage > 0 ? perPage : 10;
        String jsonBodyNoTab;
        try {
            JSONObject reqJson = new JSONObject();
            reqJson.put("page", effPage);
            reqJson.put("perPage", effPerPage);
            reqJson.put("keyword", cleanKeyword);
            jsonBodyNoTab = reqJson.toString();
        } catch (Throwable t) {
            jsonBodyNoTab = "{\"page\":" + effPage
                    + ",\"perPage\":" + effPerPage
                    + ",\"keyword\":" + quoteJson(cleanKeyword) + "}";
        }
        OkHttpClient client = getOrResolveHttpClient();
        HttpUrl base = getOrResolveBaseUrl();
        if (client != null && base != null) {
            String activeHost = getActiveHost();
            String res = executeSearchPost(client, base, "/wefeed-mobile-bff/subject-api/search/v2", jsonBodyNoTab, activeHost);
            if (res != null) return res;
            res = executeSearchPost(client, base, "/wefeed-mobile-bff/subject-api/search/v2", jsonBodyNoTab, getActiveBaseUrlString());
            if (res != null) return res;
            res = executeSearchPost(client, base, "/wefeed-mobile-bff/subject-api/search/v2", jsonBodyNoTab, null);
            if (res != null) return res;
        }
        return null;
    }

    /**
     * Queries MovieBox's work search endpoint:
     * POST /wefeed-mobile-bff/subject-api/search?host=<baseUrl>
     * with resultMode=1 (exact match to SearchNetManager.i / Lyq/g;->e).
     */
    public static String searchSubjectsV1Json(String keyword, int subjectType, int page, int perPage) {
        if (keyword == null || keyword.trim().isEmpty()) return null;
        String cleanKeyword = keyword.trim();
        String jsonBody;
        try {
            JSONObject reqJson = new JSONObject();
            reqJson.put("page", page > 0 ? page : 1);
            reqJson.put("perPage", perPage > 0 ? perPage : 24);
            reqJson.put("keyword", cleanKeyword);
            reqJson.put("subjectType", subjectType >= 0 ? subjectType : 0);
            reqJson.put("resultMode", 1);
            jsonBody = reqJson.toString();
        } catch (Throwable t) {
            jsonBody = "{\"page\":" + (page > 0 ? page : 1)
                    + ",\"perPage\":" + (perPage > 0 ? perPage : 24)
                    + ",\"keyword\":" + quoteJson(cleanKeyword)
                    + ",\"subjectType\":" + (subjectType >= 0 ? subjectType : 0)
                    + ",\"resultMode\":1}";
        }
        OkHttpClient client = getOrResolveHttpClient();
        HttpUrl base = getOrResolveBaseUrl();
        if (client != null && base != null) {
            String res = executeSearchPost(client, base, "/wefeed-mobile-bff/subject-api/search", jsonBody, getActiveBaseUrlString());
            if (res != null) return res;
            res = executeSearchPost(client, base, "/wefeed-mobile-bff/subject-api/search", jsonBody, getActiveHost());
            if (res != null) return res;
            res = executeSearchPost(client, base, "/wefeed-mobile-bff/subject-api/search", jsonBody, null);
            if (res != null) return res;
        }
        return null;
    }

    /**
     * Queries MovieBox's search-suggest endpoint:
     * GET /wefeed-mobile-bff/subject-api/search-suggest?keyword=...&perPage=...&resultMode=1
     * (exact match to SearchNetManager.h / Lyq/g;->d).
     */
    public static String searchSuggestJson(String keyword, int perPage) {
        if (keyword == null || keyword.trim().isEmpty()) return null;
        String cleanKeyword = keyword.trim();
        OkHttpClient client = getOrResolveHttpClient();
        HttpUrl base = getOrResolveBaseUrl();
        if (client != null && base != null) {
            try {
                HttpUrl url = base.newBuilder()
                        .encodedPath("/wefeed-mobile-bff/subject-api/search-suggest")
                        .addQueryParameter("keyword", cleanKeyword)
                        .addQueryParameter("perPage", String.valueOf(perPage > 0 ? perPage : 24))
                        .addQueryParameter("resultMode", "1")
                        .build();
                Request req = new Request.Builder()
                        .url(url)
                        .header("X-Client-Build", CLIENT_BUILD)
                        .get()
                        .build();
                Response resp = client.newCall(req).execute();
                try {
                    ResponseBody body = resp.body();
                    if (resp.isSuccessful() && body != null) {
                        String str = body.string();
                        if (hasSearchSubjectsInJson(str)) {
                            return str;
                        }
                    }
                } finally {
                    resp.close();
                }
            } catch (Throwable ignored) {}
        }
        return null;
    }

    /**
     * Queries MovieBox's PUGC search endpoint:
     * POST /wefeed-mobile-bff/ugc/search/result?host=<baseUrl>
     * (exact match to SearchResultViewModel$requestUGCSearchResult$1 / Lfr/a;->b).
     */
    public static String searchUgcJson(String keyword, int page, int perPage) {
        if (keyword == null || keyword.trim().isEmpty()) return null;
        String cleanKeyword = keyword.trim();
        String jsonBody;
        try {
            JSONObject reqJson = new JSONObject();
            reqJson.put("page", page > 0 ? page : 1);
            reqJson.put("perPage", perPage > 0 ? perPage : 24);
            reqJson.put("keyword", cleanKeyword);
            reqJson.put("pageFrom", "search");
            reqJson.put("tabId", "");
            jsonBody = reqJson.toString();
        } catch (Throwable t) {
            jsonBody = "{\"page\":" + (page > 0 ? page : 1)
                    + ",\"perPage\":" + (perPage > 0 ? perPage : 24)
                    + ",\"keyword\":" + quoteJson(cleanKeyword)
                    + ",\"pageFrom\":\"search\",\"tabId\":\"\"}";
        }
        OkHttpClient client = getOrResolveHttpClient();
        HttpUrl base = getOrResolveBaseUrl();
        if (client != null && base != null) {
            String res = executeSearchPost(client, base, "/wefeed-mobile-bff/ugc/search/result", jsonBody, getActiveBaseUrlString());
            if (res != null) return res;
            res = executeSearchPost(client, base, "/wefeed-mobile-bff/ugc/search/result", jsonBody, getActiveHost());
            if (res != null) return res;
            res = executeSearchPost(client, base, "/wefeed-mobile-bff/ugc/search/result", jsonBody, null);
            if (res != null) return res;
        }
        return null;
    }

    /**
     * Fallback search across signed API_HOSTS and H5_HOSTS when OkHttpClient is unavailable.
     */
    public static String searchFallbackJson(String keyword, int subjectType, int page, int perPage) {
        if (keyword == null || keyword.trim().isEmpty()) return null;
        String cleanKeyword = keyword.trim();
        String v2Body = "{\"page\":" + (page > 0 ? page : 1)
                + ",\"perPage\":" + (perPage > 0 ? perPage : 10)
                + ",\"keyword\":" + quoteJson(cleanKeyword) + "}";
        String v1Body = "{\"page\":" + (page > 0 ? page : 1)
                + ",\"perPage\":" + (perPage > 0 ? perPage : 24)
                + ",\"keyword\":" + quoteJson(cleanKeyword)
                + ",\"subjectType\":" + (subjectType >= 0 ? subjectType : 0)
                + ",\"resultMode\":1}";

        // 1. Signed mobile BFF hosts (/search/v2, /search, /search-suggest)
        for (int i = 0; i < API_HOSTS.length; i++) {
            String host = API_HOSTS[i];
            String token = null;
            try {
                token = getVisitorToken(host);
                try {
                    String b2 = sendSignedRequest("POST", host, "/wefeed-mobile-bff/subject-api/search/v2", v2Body, token);
                    if (hasSearchSubjectsInJson(b2)) return b2;
                } catch (Throwable ignored) {}
                try {
                    String b1 = sendSignedRequest("POST", host, "/wefeed-mobile-bff/subject-api/search", v1Body, token);
                    if (hasSearchSubjectsInJson(b1)) return b1;
                } catch (Throwable ignored) {}
                try {
                    String encoded = java.net.URLEncoder.encode(cleanKeyword, "UTF-8");
                    String bs = sendSignedRequest("GET", host,
                            "/wefeed-mobile-bff/subject-api/search-suggest?keyword=" + encoded
                                    + "&perPage=" + (perPage > 0 ? perPage : 24) + "&resultMode=1",
                            null, token);
                    if (hasSearchSubjectsInJson(bs)) return bs;
                } catch (Throwable ignored) {}
            } catch (Throwable e) {
                if (token != null) hostTokens.remove(host);
            }
        }

        // 2. H5 search endpoints
        String[] h5Paths = new String[]{
                "/wefeed-h5-bff/web/subject/search",
                "/wefeed-h5api-bff/subject/search"
        };
        for (int i = 0; i < H5_HOSTS.length; i++) {
            String host = H5_HOSTS[i];
            for (int pIdx = 0; pIdx < h5Paths.length; pIdx++) {
                HttpURLConnection conn = null;
                try {
                    URL url = new URL("https://" + host + h5Paths[pIdx]);
                    conn = (HttpURLConnection) url.openConnection();
                    conn.setConnectTimeout(5000);
                    conn.setReadTimeout(5000);
                    conn.setRequestMethod("POST");
                    conn.setRequestProperty("Accept", "application/json");
                    conn.setRequestProperty("Content-Type", "application/json");
                    conn.setRequestProperty("Referer", "https://fmoviesunblocked.net/");
                    conn.setRequestProperty("Origin", "https://fmoviesunblocked.net");
                    conn.setRequestProperty("X-Client-Info", "{\"timezone\":\"Africa/Lagos\"}");
                    conn.setRequestProperty("User-Agent",
                            "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                    conn.setDoOutput(true);
                    OutputStream out = conn.getOutputStream();
                    try {
                        out.write(v1Body.getBytes(StandardCharsets.UTF_8));
                    } finally {
                        out.close();
                    }
                    int code = conn.getResponseCode();
                    if (code >= 200 && code < 300) {
                        InputStream in = conn.getInputStream();
                        try {
                            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                            byte[] buf = new byte[8192];
                            int n;
                            while ((n = in.read(buf)) > 0) {
                                bytes.write(buf, 0, n);
                            }
                            String str = new String(bytes.toByteArray(), StandardCharsets.UTF_8);
                            if (hasSearchSubjectsInJson(str)) {
                                return str;
                            }
                        } finally {
                            in.close();
                        }
                    }
                } catch (Throwable ignored) {
                } finally {
                    if (conn != null) conn.disconnect();
                }
            }
        }
        return null;
    }

    private static String quoteJson(String s) {
        if (s == null) return "\"\"";
        return "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }

    public static String searchSubjectsJson(String keyword, int subjectType, int page, int perPage) {
        if (keyword == null || keyword.trim().isEmpty()) return null;
        String v2 = searchSubjectsV2Json(keyword, subjectType, page, perPage);
        if (v2 != null) return v2;
        String v1 = searchSubjectsV1Json(keyword, subjectType, page, perPage);
        if (v1 != null) return v1;
        String sug = searchSuggestJson(keyword, perPage);
        if (sug != null) return sug;
        String ugc = searchUgcJson(keyword, page, perPage);
        if (ugc != null) return ugc;
        return searchFallbackJson(keyword, subjectType, page, perPage);
    }

    public static String fetchSubjectDetailJson(String subjectId) {
        return fetchSubjectDetailJson(subjectId, true);
    }

    public static String fetchSubjectDetailJson(String subjectId, boolean allowSlowFallbacks) {
        subjectId = stripRankSuffix(subjectId);
        if (subjectId == null || subjectId.isEmpty()) return null;

        // 1. Try app's active OkHttpClient against /wefeed-mobile-bff/subject-api/get
        OkHttpClient client = getOrResolveHttpClient();
        HttpUrl base = getOrResolveBaseUrl();
        if (client != null && base != null) {
            try {
                HttpUrl url = base.newBuilder()
                        .encodedPath(PATH_SUBJECT_GET)
                        .addQueryParameter("subjectId", subjectId)
                        .build();
                Request req = new Request.Builder()
                        .url(url)
                        .header("X-Client-Build", CLIENT_BUILD)
                        .get()
                        .build();
                Response resp = client.newCall(req).execute();
                try {
                    ResponseBody rb = resp.body();
                    if (resp.isSuccessful() && rb != null) {
                        String body = rb.string();
                        DownloadResourceMetadata.observeSubject(body, subjectId);
                        FileNameHelper.inspectJson(body, subjectId);
                        JSONObject va = extractCleanTrailerAddress(body);
                        if (va != null) {
                            trailerCache.put(subjectId, va.toString());
                        }
                        if (body != null && body.contains("subjectId")) {
                            return body;
                        }
                    }
                } finally {
                    resp.close();
                }
            } catch (Throwable ignored) {}
        }

        if (!allowSlowFallbacks) {
            return null;
        }

        // 2. Try H5 detail endpoint (includes full subject, stills, trailer, stars)
        for (int i = 0; i < H5_HOSTS.length; i++) {
            String host = H5_HOSTS[i];
            HttpURLConnection conn = null;
            try {
                URL url = new URL("https://" + host + "/wefeed-h5api-bff/detail?subjectId=" + subjectId);
                conn = (HttpURLConnection) url.openConnection();
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);
                conn.setRequestMethod("GET");
                conn.setRequestProperty("Accept", "application/json");
                conn.setRequestProperty("Referer", "https://fmoviesunblocked.net/");
                conn.setRequestProperty("Origin", "https://fmoviesunblocked.net");
                conn.setRequestProperty("X-Client-Info", "{\"timezone\":\"Africa/Lagos\"}");
                conn.setRequestProperty("User-Agent",
                        "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
                int code = conn.getResponseCode();
                if (code >= 200 && code < 300) {
                    InputStream in = conn.getInputStream();
                    try {
                        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                        byte[] buf = new byte[8192];
                        int n;
                        while ((n = in.read(buf)) > 0) {
                            bytes.write(buf, 0, n);
                        }
                        String body = new String(bytes.toByteArray(), StandardCharsets.UTF_8);
                        DownloadResourceMetadata.observeSubject(body, subjectId);
                        FileNameHelper.inspectJson(body, subjectId);
                        JSONObject va = extractCleanTrailerAddress(body);
                        if (va != null) {
                            trailerCache.put(subjectId, va.toString());
                        }
                        if (body.contains("subjectId")) {
                            return body;
                        }
                    } finally {
                        in.close();
                    }
                }
            } catch (Throwable ignored) {
            } finally {
                if (conn != null) conn.disconnect();
            }
        }

        // 3. Fallback to signed mobile subject-api/get
        String pathAndQuery = PATH_SUBJECT_GET + "?subjectId=" + subjectId;
        for (int i = 0; i < API_HOSTS.length; i++) {
            String host = API_HOSTS[i];
            try {
                String token = getVisitorToken(host);
                String body = sendSignedRequest("GET", host, pathAndQuery, null, token);
                DownloadResourceMetadata.observeSubject(body, subjectId);
                FileNameHelper.inspectJson(body, subjectId);
                JSONObject va = extractCleanTrailerAddress(body);
                if (va != null) {
                    trailerCache.put(subjectId, va.toString());
                }
                if (body != null && body.contains("subjectId")) {
                    return body;
                }
            } catch (Throwable ignored) {}
        }
        return null;
    }

    private static boolean hasResourceInfoInJson(String str) {
        if (str == null || str.isEmpty()) return false;
        return str.contains("\"list\"") || str.contains("\"resolutions\"")
                || str.contains("\"resourceDetectors\"") || str.contains("\"downloads\"");
    }

    public static String fetchSubjectResourceJson(String subjectId, int se, int ep) {
        return fetchSubjectResourceJson(subjectId, se, ep, true);
    }

    public static String fetchSubjectResourceJson(String subjectId, int se, int ep, boolean allowSlowFallbacks) {
        subjectId = stripRankSuffix(subjectId);
        if (subjectId == null || subjectId.isEmpty()) return null;
        String pathAndQuery = "/wefeed-mobile-bff/subject-api/resource?subjectId=" + subjectId
                + "&se=" + se + "&ep=" + ep;
        OkHttpClient client = getOrResolveHttpClient();
        HttpUrl base = getOrResolveBaseUrl();
        if (client != null && base != null) {
            try {
                HttpUrl url = base.newBuilder()
                        .encodedPath("/wefeed-mobile-bff/subject-api/resource")
                        .addQueryParameter("subjectId", subjectId)
                        .addQueryParameter("se", String.valueOf(se))
                        .addQueryParameter("ep", String.valueOf(ep))
                        .build();
                Request req = new Request.Builder()
                        .url(url)
                        .header("X-Client-Build", CLIENT_BUILD)
                        .get()
                        .build();
                Response resp = client.newCall(req).execute();
                try {
                    ResponseBody body = resp.body();
                    if (resp.isSuccessful() && body != null) {
                        String str = body.string();
                        DownloadResourceMetadata.observeSubject(str, subjectId);
                        FileNameHelper.inspectJson(str, subjectId);
                        if (hasResourceInfoInJson(str)) {
                            return str;
                        }
                    }
                } finally {
                    resp.close();
                }
            } catch (Throwable ignored) {}
        }
        if (!allowSlowFallbacks) {
            return null;
        }
        for (int i = 0; i < API_HOSTS.length; i++) {
            String host = API_HOSTS[i];
            try {
                String token = getVisitorToken(host);
                String body = sendSignedRequest("GET", host, pathAndQuery, null, token);
                DownloadResourceMetadata.observeSubject(body, subjectId);
                FileNameHelper.inspectJson(body, subjectId);
                if (hasResourceInfoInJson(body)) {
                    return body;
                }
            } catch (Throwable ignored) {}
        }
        return null;
    }

    /** Internal request tag: do not recursively reconcile while fetching reconciliation metadata. */
    public static final Object HISTORY_RESOURCE_REQUEST = new Object();

    /** Same positional resource API as qy.a.g / DownloadMultiListFragment, including quality. */
    public static String fetchHistoryResourcePage(String subjectId, int resolution, String page,
                                                 int startPosition) {
        return fetchHistoryResourcePage(subjectId, resolution, page, startPosition, true);
    }

    public static String fetchHistoryResourcePage(String subjectId, int resolution, String page,
                                                 int startPosition, boolean series) {
        subjectId = stripRankSuffix(subjectId);
        if (subjectId == null || subjectId.isEmpty() || subjectId.startsWith("ported_")) return null;
        OkHttpClient client = getOrResolveHttpClient();
        HttpUrl base = getOrResolveBaseUrl();
        if (client == null || base == null) return null;
        try {
            HttpUrl url = base.newBuilder()
                    .encodedPath("/wefeed-mobile-bff/subject-api/resource")
                    .query(null)
                    .addQueryParameter("host", getActiveHost())
                    .addQueryParameter("subjectId", subjectId)
                    .addQueryParameter("page", page)
                    .addQueryParameter("perPage", String.valueOf(HistoryResourceResolver.PAGE_SIZE))
                    .addQueryParameter("all", "0")
                    .addQueryParameter("startPosition", String.valueOf(startPosition))
                    .addQueryParameter("endPosition", String.valueOf(startPosition + HistoryResourceResolver.PAGE_SIZE - 1))
                    .addQueryParameter("pagerMode", "1")
                    .addQueryParameter("resolution", String.valueOf(resolution))
                    .addQueryParameter("se", series ? "1" : "0")
                    .addQueryParameter("epFrom", series ? "1" : "0")
                    .addQueryParameter("epTo", series ? "1" : "0")
                    .build();
            Request req = new Request.Builder().url(url).tag(HISTORY_RESOURCE_REQUEST)
                    .header("X-Client-Build", CLIENT_BUILD).get().build();
            OkHttpClient bounded = client.newBuilder()
                    .connectTimeout(15L, java.util.concurrent.TimeUnit.SECONDS)
                    .readTimeout(20L, java.util.concurrent.TimeUnit.SECONDS)
                    .callTimeout(30L, java.util.concurrent.TimeUnit.SECONDS).build();
            Response response = bounded.newCall(req).execute();
            try {
                ResponseBody body = response.body();
                return response.isSuccessful() && body != null ? body.string() : null;
            } finally {
                response.close();
            }
        } catch (Exception e) {
            logE("History resource metadata request failed", e);
            return null;
        }
    }

    public static String fetchSubjectSeasonInfoJson(String subjectId) {
        subjectId = stripRankSuffix(subjectId);
        if (subjectId == null || subjectId.isEmpty()) return null;
        String pathAndQuery = "/wefeed-mobile-bff/subject-api/season-info?subjectId=" + subjectId;
        OkHttpClient client = getOrResolveHttpClient();
        HttpUrl base = getOrResolveBaseUrl();
        if (client != null && base != null) {
            try {
                HttpUrl url = base.newBuilder()
                        .encodedPath("/wefeed-mobile-bff/subject-api/season-info")
                        .addQueryParameter("subjectId", subjectId)
                        .build();
                Request req = new Request.Builder()
                        .url(url)
                        .header("X-Client-Build", CLIENT_BUILD)
                        .get()
                        .build();
                req = signIfAvailable(req);
                Response resp = client.newCall(req).execute();
                try {
                    ResponseBody body = resp.body();
                    if (resp.isSuccessful() && body != null) {
                        String str = body.string();
                        if (str != null && str.contains("seasons")) {
                            return str;
                        }
                    }
                } finally {
                    resp.close();
                }
            } catch (Throwable ignored) {}
        }
        for (int i = 0; i < API_HOSTS.length; i++) {
            String host = API_HOSTS[i];
            try {
                String token = getVisitorToken(host);
                String body = sendSignedRequest("GET", host, pathAndQuery, null, token);
                if (body != null && body.contains("seasons")) {
                    return body;
                }
            } catch (Throwable ignored) {}
        }
        return fetchSubjectDetailJson(subjectId);
    }

    private static void logE(String msg, Throwable t) {
        try {
            Log.e(TAG, msg, t);
        } catch (Throwable ignored) {}
    }
}
