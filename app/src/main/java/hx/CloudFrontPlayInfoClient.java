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
        httpClient = client;
        apiBaseUrl = baseUrl;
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
        PlayInfo info = fetchOnce(subjectId, se, ep, targetResolution);
        if (info != null) return info;
        if (se > 0 || ep > 0) {
            // Fallback if a multi-file entry was matched to a standalone Movie (se=0, ep=0)
            info = fetchOnce(subjectId, 0, 0, targetResolution);
            if (info != null) return info;
            if (se == 1 && ep > 1) {
                info = fetchOnce(subjectId, 1, 1, targetResolution);
                if (info != null) return info;
            }
            if (se == 1) {
                info = fetchOnce(subjectId, 2, ep > 0 ? ep : 1, targetResolution);
                if (info != null) return info;
            }
        } else {
            // Fallback if a single-file entry (se=0, ep=0) was matched to a TV Series (se=1, ep=1)
            info = fetchOnce(subjectId, 1, 1, targetResolution);
            if (info != null) return info;
        }
        return null;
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
        return fetchFromPath(PATH_V1, subjectId, se, ep, targetResolution);
    }

    public static String fetchRawV2(String subjectId, int se, int ep) {
        subjectId = stripRankSuffix(subjectId);
        String raw = fetchRawV2Once(subjectId, se, ep);
        if (raw != null && raw.contains("signCookie")) return raw;
        if (se > 0 || ep > 0) {
            String fb = fetchRawV2Once(subjectId, 0, 0);
            if (fb != null && fb.contains("signCookie")) return fb;
        } else {
            String fb = fetchRawV2Once(subjectId, 1, 1);
            if (fb != null && fb.contains("signCookie")) return fb;
        }
        return raw;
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
        OkHttpClient client = httpClient;
        HttpUrl base = apiBaseUrl;
        if (client == null || base == null || subjectId == null || subjectId.isEmpty()) {
            return null;
        }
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
                    .get()
                    .build();
            req = signIfAvailable(req);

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
        long timestamp = System.currentTimeMillis();
        HttpURLConnection conn = (HttpURLConnection) new URL("https://" + host + pathAndQuery).openConnection();
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);
        conn.setRequestMethod(method);
        conn.setRequestProperty("Accept", "application/json");
        conn.setRequestProperty("Content-Type", "application/json");
        String revTs = new StringBuilder(String.valueOf(timestamp)).reverse().toString();
        conn.setRequestProperty("x-client-token", timestamp + "," + md5Hex(revTs.getBytes(StandardCharsets.UTF_8)));
        conn.setRequestProperty("x-tr-signature", createSignature(method, pathAndQuery, body, timestamp));
        conn.setRequestProperty("x-client-info", getClientInfo());
        conn.setRequestProperty("x-client-build", CLIENT_BUILD);
        conn.setRequestProperty("x-forwarded-for", "unknown");
        if (token != null) {
            conn.setRequestProperty("Authorization", "Bearer " + token);
        }
        try {
            if (body != null) {
                conn.setDoOutput(true);
                OutputStream out = conn.getOutputStream();
                try {
                    out.write(body.getBytes(StandardCharsets.UTF_8));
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

    private static String getClientInfo() {
        String info = cachedClientInfo;
        if (info != null) return info;
        try {
            info = new JSONObject()
                    .put("package_name", "com.community.oneroom")
                    .put("version_name", CLIENT_VERSION_NAME)
                    .put("version_code", CLIENT_VERSION_CODE)
                    .put("app_id", "moviebox")
                    .put("device_id", UUID.randomUUID().toString().replace("-", ""))
                    .put("os_version", Build.VERSION.RELEASE != null ? Build.VERSION.RELEASE : "14")
                    .toString();
        } catch (Throwable t) {
            info = "{\"package_name\":\"com.community.oneroom\",\"version_name\":\""
                    + CLIENT_VERSION_NAME + "\",\"version_code\":" + CLIENT_VERSION_CODE
                    + ",\"app_id\":\"moviebox\"}";
        }
        cachedClientInfo = info;
        return info;
    }

    private static String createSignature(String method, String pathAndQuery, String body, long timestamp)
            throws IOException {
        byte[] bodyBytes = body == null ? null : body.getBytes(StandardCharsets.UTF_8);
        String canonical = method + "\napplication/json\napplication/json\n"
                + (bodyBytes == null ? "" : String.valueOf(bodyBytes.length)) + "\n"
                + timestamp + "\n"
                + (bodyBytes == null ? "" : md5Hex(bodyBytes)) + "\n"
                + canonicalPath(pathAndQuery);
        try {
            byte[] keyBytes = Base64.decode(FALLBACK_SIGNING_KEY, Base64.DEFAULT);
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
            if (res <= 0) continue;
            int diff = targetResolution > 0 ? Math.abs(res - targetResolution) : 0;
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
        if (targetResolution > 0 && res <= 0) {
            res = targetResolution;
        }
        long duration = parseLongOr(chosen.optString("duration", "0"), 0L);
        return new PlayInfo(mpdUrl, cookie, res, duration);
    }

    static int parseBestResolution(String s, int targetResolution) {
        if (s == null || s.isEmpty()) return targetResolution > 0 ? targetResolution : 0;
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
        return best > 0 ? best : (targetResolution > 0 ? targetResolution : 0);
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

    public static String searchSubjectsJson(String keyword, int subjectType, int page, int perPage) {
        if (keyword == null || keyword.trim().isEmpty()) return null;
        String cleanKeyword = keyword.trim();
        String jsonBody;
        try {
            JSONObject reqJson = new JSONObject();
            reqJson.put("keyword", cleanKeyword);
            reqJson.put("page", page > 0 ? page : 1);
            reqJson.put("perPage", perPage > 0 ? perPage : 24);
            reqJson.put("subjectType", subjectType >= 0 ? subjectType : 0);
            jsonBody = reqJson.toString();
        } catch (Throwable t) {
            return null;
        }

        // 1. Try app's active OkHttpClient against /wefeed-mobile-bff/subject-api/search
        OkHttpClient client = httpClient;
        HttpUrl base = apiBaseUrl;
        if (client != null && base != null) {
            try {
                HttpUrl url = base.newBuilder()
                        .encodedPath("/wefeed-mobile-bff/subject-api/search")
                        .build();
                okhttp3.RequestBody reqBody = okhttp3.RequestBody.create(
                        okhttp3.MediaType.parse("application/json; charset=utf-8"), jsonBody);
                Request req = new Request.Builder()
                        .url(url)
                        .header("Accept", "application/json")
                        .post(reqBody)
                        .build();
                req = signIfAvailable(req);
                Response resp = client.newCall(req).execute();
                try {
                    ResponseBody body = resp.body();
                    if (resp.isSuccessful() && body != null) {
                        String str = body.string();
                        if (str != null && str.contains("items")) {
                            return str;
                        }
                    }
                } finally {
                    resp.close();
                }
            } catch (Throwable ignored) {}
        }

        // 2. Fallback to signed mobile BFF hosts
        for (int i = 0; i < API_HOSTS.length; i++) {
            String host = API_HOSTS[i];
            String token = null;
            try {
                token = getVisitorToken(host);
                String body = sendSignedRequest("POST", host, "/wefeed-mobile-bff/subject-api/search", jsonBody, token);
                if (body != null && body.contains("items")) {
                    return body;
                }
            } catch (Throwable e) {
                if (token != null) hostTokens.remove(host);
            }
        }

        // 3. Fallback to H5 search endpoint
        for (int i = 0; i < H5_HOSTS.length; i++) {
            String host = H5_HOSTS[i];
            HttpURLConnection conn = null;
            try {
                URL url = new URL("https://" + host + "/wefeed-h5api-bff/subject/search");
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
                    out.write(jsonBody.getBytes(StandardCharsets.UTF_8));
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
                        if (str.contains("items")) {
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
        return null;
    }

    public static String fetchSubjectDetailJson(String subjectId) {
        subjectId = stripRankSuffix(subjectId);
        if (subjectId == null || subjectId.isEmpty()) return null;

        // 1. Try H5 detail endpoint (includes full subject, stills, trailer, stars)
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

        // 2. Fallback to signed mobile subject-api/get
        String pathAndQuery = PATH_SUBJECT_GET + "?subjectId=" + subjectId;
        for (int i = 0; i < API_HOSTS.length; i++) {
            String host = API_HOSTS[i];
            try {
                String token = getVisitorToken(host);
                String body = sendSignedRequest("GET", host, pathAndQuery, null, token);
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

    public static String fetchSubjectResourceJson(String subjectId, int se, int ep) {
        subjectId = stripRankSuffix(subjectId);
        if (subjectId == null || subjectId.isEmpty()) return null;
        String pathAndQuery = "/wefeed-mobile-bff/subject-api/resource?subjectId=" + subjectId
                + "&se=" + se + "&ep=" + ep;
        OkHttpClient client = httpClient;
        HttpUrl base = apiBaseUrl;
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
                        .header("Accept", "application/json")
                        .get()
                        .build();
                req = signIfAvailable(req);
                Response resp = client.newCall(req).execute();
                try {
                    ResponseBody body = resp.body();
                    if (resp.isSuccessful() && body != null) {
                        String str = body.string();
                        FileNameHelper.inspectJson(str, subjectId);
                        if (str != null && str.contains("downloads")) {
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
                FileNameHelper.inspectJson(body, subjectId);
                if (body != null && body.contains("downloads")) {
                    return body;
                }
            } catch (Throwable ignored) {}
        }
        return null;
    }

    public static String fetchSubjectSeasonInfoJson(String subjectId) {
        subjectId = stripRankSuffix(subjectId);
        if (subjectId == null || subjectId.isEmpty()) return null;
        String pathAndQuery = "/wefeed-mobile-bff/subject-api/season-info?subjectId=" + subjectId;
        OkHttpClient client = httpClient;
        HttpUrl base = apiBaseUrl;
        if (client != null && base != null) {
            try {
                HttpUrl url = base.newBuilder()
                        .encodedPath("/wefeed-mobile-bff/subject-api/season-info")
                        .addQueryParameter("subjectId", subjectId)
                        .build();
                Request req = new Request.Builder()
                        .url(url)
                        .header("Accept", "application/json")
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
