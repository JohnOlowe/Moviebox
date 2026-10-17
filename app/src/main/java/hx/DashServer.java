package hx;

import android.util.Log;

import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.Okio;

public final class DashServer {

    private static final String TAG = "MovieBoxPatch";
    private static final int DEFAULT_PORT = 47291;
    private static final int MAX_CACHED_SESSIONS = 16;
    private static final int MAX_HEADER_BYTES = 8192;
    private static final int PROBE_TIMEOUT_MS = 8_000;
    private static final int COPY_BUF_SIZE = 256 * 1024;
    private static final long MIN_VALID_VIDEO_BYTES = 5_000_000L;
    private static final byte[] HEAD_END = "\r\n\r\n".getBytes(StandardCharsets.ISO_8859_1);

    private static final Map<String, DashFile> sessions = Collections.synchronizedMap(
            new LinkedHashMap<String, DashFile>(MAX_CACHED_SESSIONS, 0.75f, true) {
                @Override
                protected boolean removeEldestEntry(Map.Entry<String, DashFile> eldest) {
                    return size() > MAX_CACHED_SESSIONS;
                }
            });
    private static final ConcurrentHashMap<String, Object> locks = new ConcurrentHashMap<>();
    private static final AtomicBoolean DOWNLOAD_CLIENT_INSTALLED = new AtomicBoolean(false);
    private static volatile boolean running;
    private static volatile int activePort = DEFAULT_PORT;

    private DashServer() {}

    public static synchronized void ensureStarted() {
        if (running) return;
        ServerSocket bound = null;
        try {
            bound = new ServerSocket();
            bound.setReuseAddress(true);
            bound.bind(new java.net.InetSocketAddress(InetAddress.getByName("127.0.0.1"), DEFAULT_PORT), 256);
        } catch (IOException bindErr) {
            try {
                bound = new ServerSocket(0, 256, InetAddress.getByName("127.0.0.1"));
            } catch (IOException fatalErr) {
                logE("DashServer failed to bind", fatalErr);
                return;
            }
        }
        activePort = bound.getLocalPort();
        running = true;
        final ServerSocket server = bound;
        final ExecutorService pool = Executors.newCachedThreadPool(new ThreadFactory() {
            @Override
            public Thread newThread(Runnable r) {
                Thread t = new Thread(r, "dash-worker");
                t.setDaemon(true);
                return t;
            }
        });
        Thread accept = new Thread(new Runnable() {
            @Override
            public void run() {
                acceptLoop(server, pool);
            }
        }, "dash-accept");
        accept.setDaemon(true);
        accept.start();
    }

    public static String buildUrl(
            String subjectId, int se, int ep, int resolution, long size, String originUrl) {
        ensureStarted();
        ensureDownloadClientInstalled();
        return "http://127.0.0.1:" + activePort + "/stream.mp4"
                + "?subjectId=" + encode(subjectId)
                + "&se=" + se
                + "&ep=" + ep
                + "&res=" + resolution
                + "&size=" + size
                + "&origin=" + encode(originUrl);
    }

    public static long probeExactLength(String subjectId, int se, int ep, int resolution) {
        try {
            String cleanSid = CloudFrontPlayInfoClient.stripRankSuffix(subjectId);
            if (cleanSid == null || cleanSid.isEmpty() || cleanSid.startsWith("ported_")) {
                return 0L;
            }
            DashFile file = getOrOpen(cleanSid, se, ep, resolution > 0 ? resolution : 720);
            return file != null && file.length > 0 ? file.length : 0L;
        } catch (Throwable t) {
            return 0L;
        }
    }

    public static boolean isPlaceholderUrl(String url) {
        if (url == null || url.isEmpty()) return true;
        return url.contains("b164fbfb4347792950bdfbfb563d39d9")
                || url.contains("1c7de0bd3393702d9191801f15f88f8d")
                || url.contains("9a0461bc39da389663bf3dbb17091d3f")
                || url.contains("212233d712018a07a031e19e25fb51ef")
                || url.contains("notice.mp4")
                || url.contains("/other/");
    }

    public static void ensureDownloadClientInstalled() {
        if (DOWNLOAD_CLIENT_INSTALLED.get()) {
            return;
        }
        try {
            ClassLoader cl = DashServer.class.getClassLoader();
            Class<?> bClass = Class.forName("com.transsnet.downloader.core.b", true, cl);
            Field cField = bClass.getDeclaredField("c");
            cField.setAccessible(true);
            Object companion = cField.get(null);
            if (companion == null) {
                return;
            }
            Method aMethod = companion.getClass().getDeclaredMethod("a");
            aMethod.setAccessible(true);
            Object bInstance = aMethod.invoke(companion);
            if (bInstance == null) {
                return;
            }
            synchronized (bInstance) {
                if (DOWNLOAD_CLIENT_INSTALLED.get()) {
                    return;
                }
                Method cMethod = bClass.getDeclaredMethod("c");
                cMethod.setAccessible(true);
                OkHttpClient client = (OkHttpClient) cMethod.invoke(bInstance);
                if (client == null) {
                    return;
                }
                OkHttpClient.Builder builder = client.newBuilder();
                configureDownloadClient(builder);
                Field aField = bClass.getDeclaredField("a");
                aField.setAccessible(true);
                aField.set(bInstance, builder.build());
                DOWNLOAD_CLIENT_INSTALLED.set(true);
                logI("DashServer installed direct interceptor on com.transsnet.downloader.core.b");
            }
        } catch (Throwable ignored) {
        }
    }

    public static void configureDownloadClient(OkHttpClient.Builder builder) {
        if (builder == null) return;
        try {
            builder.addInterceptor(new Interceptor() {
                @Override
                public Response intercept(Chain chain) {
                    Request req = chain.request();
                    try {
                        HttpUrl url = req.url();
                        if (url != null && "127.0.0.1".equals(url.host())) {
                            String path = url.encodedPath();
                            if ("/stream.mp4".equals(path) || "/dash".equals(path)) {
                                return interceptDirect(chain, req, url);
                            }
                        }
                    } catch (Throwable t) {
                        logE("DashServer direct interceptor error", t);
                    }
                    return chain.proceed(req);
                }
            });
            logI("DashServer registered direct in-memory interceptor on downloader OkHttpClient");
        } catch (Throwable t) {
            logE("Failed to configure downloader OkHttpClient", t);
        }
    }

    private static Response interceptDirect(Interceptor.Chain chain, final Request req, HttpUrl url) {
        String rawQuery = url.encodedQuery();
        Map<String, String> q = parseQuery(rawQuery != null ? rawQuery : "");
        String subjectId = CloudFrontPlayInfoClient.stripRankSuffix(q.get("subjectId"));
        int se = parseIntOr(q.get("se"), 0);
        int ep = parseIntOr(q.get("ep"), 0);
        int res = parseIntOr(q.get("res"), 0);
        if (res <= 0) res = 720;
        long originSize = parseLongOr(q.get("size"), 0);
        String origin = q.get("origin");
        if (subjectId == null || subjectId.isEmpty()) {
            return createEmptyResponse(req, 400, "Bad Request", 0L);
        }

        String rangeHeader = req.header("Range");
        boolean isHead = "HEAD".equalsIgnoreCase(req.method());

        DashFile file;
        try {
            file = getOrOpen(subjectId, se, ep, res);
        } catch (Throwable dashErr) {
            long probed = probeOriginSize(origin, originSize);
            if (probed > 0) {
                return chain.proceed(req);
            }
            logE("DashServer direct open failed for " + subjectId, dashErr);
            return createEmptyResponse(req, 503, "Service Unavailable", 0L);
        }

        long total = file.length;
        if (total <= 0) {
            return createEmptyResponse(req, 502, "Empty DASH stream", 0L);
        }

        long start = 0;
        long end = total - 1;
        if (rangeHeader != null && rangeHeader.startsWith("bytes=")) {
            String spec = rangeHeader.substring("bytes=".length()).trim();
            int dash = spec.indexOf('-');
            if (dash > 0) {
                start = parseLongOr(spec.substring(0, dash).trim(), 0L);
                String endStr = spec.substring(dash + 1).trim();
                if (!endStr.isEmpty()) {
                    end = Math.min(parseLongOr(endStr, total - 1), total - 1);
                }
            }
        }
        if (start < 0 || start >= total || end < start) {
            return createEmptyResponse(req, 416, "Range Not Satisfiable", 0L);
        }

        final long length = end - start + 1;
        boolean isSizeProbe = isHead || (rangeHeader != null && "bytes=0-".equalsIgnoreCase(rangeHeader.trim()));
        final InputStream stream = isSizeProbe
                ? new ByteArrayInputStream(new byte[0])
                : file.openRangeStream(start, end);
        return createStreamResponse(req, start, end, total, length, stream);
    }

    private static Response createEmptyResponse(Request req, int code, String message, final long contentLength) {
        final MediaType videoMp4 = MediaType.parse("video/mp4");
        final BufferedSource emptySource = Okio.buffer(Okio.source(new ByteArrayInputStream(new byte[0])));
        ResponseBody body = new ResponseBody() {
            @Override
            public MediaType contentType() {
                return videoMp4;
            }

            @Override
            public long contentLength() {
                return contentLength;
            }

            @Override
            public BufferedSource source() {
                return emptySource;
            }
        };
        return new Response.Builder()
                .request(req)
                .protocol(Protocol.HTTP_1_1)
                .code(code)
                .message(message)
                .header("Content-Length", String.valueOf(contentLength))
                .body(body)
                .build();
    }

    private static Response createStreamResponse(
            Request req, long start, long end, long total, final long length, final InputStream stream) {
        final MediaType videoMp4 = MediaType.parse("video/mp4");
        final BufferedSource directSource = wrapDirectSource(stream);
        ResponseBody body = new ResponseBody() {
            @Override
            public MediaType contentType() {
                return videoMp4;
            }

            @Override
            public long contentLength() {
                return length;
            }

            @Override
            public BufferedSource source() {
                return directSource;
            }
        };
        return new Response.Builder()
                .request(req)
                .protocol(Protocol.HTTP_1_1)
                .code(206)
                .message("Partial Content")
                .header("Content-Type", "video/mp4")
                .header("Accept-Ranges", "bytes")
                .header("Content-Length", String.valueOf(length))
                .header("Content-Range", "bytes " + start + "-" + end + "/" + total)
                .body(body)
                .build();
    }

    private static BufferedSource wrapDirectSource(final InputStream stream) {
        final BufferedSource fallback = Okio.buffer(Okio.source(stream));
        try {
            return (BufferedSource) Proxy.newProxyInstance(
                    BufferedSource.class.getClassLoader(),
                    new Class<?>[]{BufferedSource.class},
                    new InvocationHandler() {
                        @Override
                        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                            String name = method.getName();
                            if ("inputStream".equals(name) && (args == null || args.length == 0)) {
                                return stream;
                            }
                            if ("close".equals(name) && (args == null || args.length == 0)) {
                                try {
                                    stream.close();
                                } catch (Throwable ignored) {
                                }
                                try {
                                    fallback.close();
                                } catch (Throwable ignored) {
                                }
                                return null;
                            }
                            try {
                                return method.invoke(fallback, args);
                            } catch (InvocationTargetException e) {
                                throw e.getTargetException();
                            }
                        }
                    });
        } catch (Throwable t) {
            return fallback;
        }
    }

    private static void acceptLoop(ServerSocket server, ExecutorService pool) {
        try {
            logI("DashServer listening on 127.0.0.1:" + activePort);
            while (true) {
                final Socket client = server.accept();
                pool.execute(new Runnable() {
                    @Override
                    public void run() {
                        handleClient(client);
                    }
                });
            }
        } catch (Throwable t) {
            logE("DashServer accept loop died", t);
            running = false;
        } finally {
            if (server != null) {
                try {
                    server.close();
                } catch (IOException ignored) {}
            }
        }
    }

    private static void handleClient(Socket sock) {
        try (Socket s = sock) {
            s.setSoTimeout(120_000);
            try {
                s.setTcpNoDelay(true);
                s.setSendBufferSize(1024 * 1024);
            } catch (Throwable ignored) {}
            InputStream in = s.getInputStream();
            OutputStream out = new BufferedOutputStream(s.getOutputStream(), COPY_BUF_SIZE);

            String head = readHeaderBlock(in);
            if (head == null || head.isEmpty()) return;

            String[] lines = head.split("\r\n");
            String reqLine = lines[0];
            boolean isGet = reqLine.startsWith("GET ");
            boolean isHead = reqLine.startsWith("HEAD ");
            if (!isGet && !isHead) {
                sendStatus(out, 405, "Method Not Allowed");
                return;
            }
            int sp1 = reqLine.indexOf(' ');
            int sp2 = reqLine.indexOf(' ', sp1 + 1);
            if (sp2 < 0) return;
            String rawTarget = reqLine.substring(sp1 + 1, sp2);

            String rangeHeader = null;
            String userAgent = null;
            for (int i = 1; i < lines.length; i++) {
                String line = lines[i];
                if (line.regionMatches(true, 0, "Range:", 0, 6)) {
                    rangeHeader = line.substring(6).trim();
                } else if (line.regionMatches(true, 0, "User-Agent:", 0, 11)) {
                    userAgent = line.substring(11).trim();
                }
            }

            if (!rawTarget.startsWith("/stream.mp4?") && !rawTarget.startsWith("/dash?")) {
                sendStatus(out, 404, "Not Found");
                return;
            }
            int qIdx = rawTarget.indexOf('?');
            Map<String, String> q = parseQuery(rawTarget.substring(qIdx + 1));
            String subjectId = CloudFrontPlayInfoClient.stripRankSuffix(q.get("subjectId"));
            int se = parseIntOr(q.get("se"), 0);
            int ep = parseIntOr(q.get("ep"), 0);
            int res = parseIntOr(q.get("res"), 0);
            if (res <= 0) res = 720;
            long originSize = parseLongOr(q.get("size"), 0);
            String origin = q.get("origin");
            if (subjectId == null || subjectId.isEmpty()) {
                sendStatus(out, 400, "Bad Request");
                return;
            }

            DashFile file = null;
            try {
                file = getOrOpen(subjectId, se, ep, res);
            } catch (Throwable dashErr) {
                long probed = probeOriginSize(origin, originSize);
                if (probed > 0) {
                    if (rangeHeader == null || rangeHeader.startsWith("bytes=0-0")) {
                        logI("DashServer passthrough " + subjectId + " " + res + "p -> " + probed + "B");
                    }
                    proxyOrigin(origin, rangeHeader, probed, out, isHead);
                    return;
                }
                sendStatus(out, 503, "Service Unavailable");
                throw dashErr;
            }
            long total = file.length;
            if (total <= 0) {
                sendStatus(out, 502, "Empty DASH stream");
                return;
            }

            long start = 0;
            long end = total - 1;
            if (rangeHeader != null && rangeHeader.startsWith("bytes=")) {
                String spec = rangeHeader.substring("bytes=".length()).trim();
                int dash = spec.indexOf('-');
                if (dash > 0) {
                    start = Long.parseLong(spec.substring(0, dash).trim());
                    String endStr = spec.substring(dash + 1).trim();
                    if (!endStr.isEmpty()) {
                        end = Math.min(Long.parseLong(endStr), total - 1);
                    }
                }
            }
            if (start < 0 || start >= total || end < start) {
                sendHeaders(out, "416 Range Not Satisfiable",
                        "Content-Range: bytes */" + total,
                        "Content-Length: 0",
                        "Connection: close");
                return;
            }
            long length = end - start + 1;
            sendHeaders(out, "206 Partial Content",
                    "Content-Type: video/mp4",
                    "Accept-Ranges: bytes",
                    "Content-Length: " + length,
                    "Content-Range: bytes " + start + "-" + end + "/" + total,
                    "Connection: close");
            boolean isSizeProbe = "bytes=0-".equalsIgnoreCase(rangeHeader)
                    && userAgent != null && userAgent.startsWith("okhttp/");
            if (!isHead && !isSizeProbe) {
                file.write(out, start, end);
            }
            out.flush();
        } catch (SocketException ignored) {
            // Peer closed the socket (pause, seek, range split).
        } catch (Throwable t) {
            logE("DashServer request failed", t);
        }
    }

    private static String readHeaderBlock(InputStream in) throws IOException {
        ByteArrayOutputStream buf = new ByteArrayOutputStream(256);
        int matched = 0;
        while (buf.size() < MAX_HEADER_BYTES) {
            int b = in.read();
            if (b < 0) return null;
            buf.write(b);
            if ((byte) b == HEAD_END[matched]) {
                if (++matched == HEAD_END.length) {
                    byte[] head = buf.toByteArray();
                    return new String(head, 0, head.length - HEAD_END.length, StandardCharsets.ISO_8859_1);
                }
            } else {
                matched = ((byte) b == HEAD_END[0]) ? 1 : 0;
            }
        }
        return null;
    }

    private static DashFile getOrOpen(final String subjectId, final int se, final int ep, final int resolution)
            throws Exception {
        String key = subjectId + ":" + se + ":" + ep + ":" + resolution;
        DashFile cached = sessions.get(key);
        if (cached != null) return cached;

        Object newLock = new Object();
        Object existing = locks.putIfAbsent(key, newLock);
        Object lock = existing != null ? existing : newLock;
        try {
            synchronized (lock) {
                cached = sessions.get(key);
                if (cached != null) return cached;

                final CloudFrontPlayInfoClient.PlayInfo info =
                        CloudFrontPlayInfoClient.fetch(subjectId, se, ep, resolution);
                if (info == null) {
                    throw new IOException("No DASH play-info for " + key);
                }
                final int targetHeight = resolution > 0 ? resolution : info.resolution;
                logI("DashServer opening " + key + " (height=" + targetHeight + ") -> " + info.mpdUrl);
                DashFile opened = DashFile.open(info.mpdUrl, targetHeight, new DashFile.CookieProvider() {
                    private String currentCookie = info.cookie;

                    @Override
                    public synchronized String current() {
                        return currentCookie;
                    }

                    @Override
                    public synchronized String refresh(String rejected) throws IOException {
                        if (currentCookie != null && !currentCookie.equals(rejected)) {
                            return currentCookie;
                        }
                        CloudFrontPlayInfoClient.invalidateCache(subjectId, se, ep);
                        CloudFrontPlayInfoClient.PlayInfo fresh =
                                CloudFrontPlayInfoClient.fetch(subjectId, se, ep, resolution);
                        if (fresh == null || fresh.cookie == null || fresh.cookie.isEmpty()) {
                            throw new IOException("Failed to refresh DASH cookie for " + subjectId);
                        }
                        currentCookie = fresh.cookie;
                        return currentCookie;
                    }
                });
                sessions.put(key, opened);
                return opened;
            }
        } finally {
            locks.remove(key, lock);
        }
    }

    private static void logI(String msg) {
        try {
            Log.i(TAG, msg);
        } catch (Throwable ignored) {}
    }

    private static void logE(String msg, Throwable t) {
        try {
            Log.e(TAG, msg, t);
        } catch (Throwable ignored) {}
    }

    private static long probeOriginSize(String origin, long originSize) {
        if (isPlaceholderUrl(origin)) return -1;
        HttpURLConnection conn = null;
        try {
            conn = (HttpURLConnection) new URL(origin).openConnection();
            conn.setInstanceFollowRedirects(true);
            conn.setConnectTimeout(PROBE_TIMEOUT_MS);
            conn.setReadTimeout(PROBE_TIMEOUT_MS);
            conn.setRequestProperty("Range", "bytes=0-0");
            int code = conn.getResponseCode();
            if (code != 200 && code != 206) return -1;
            String cr = conn.getHeaderField("Content-Range");
            if (cr == null) return -1;
            int slash = cr.lastIndexOf('/');
            if (slash < 0) return -1;
            long actual = Long.parseLong(cr.substring(slash + 1).trim());
            if (actual < MIN_VALID_VIDEO_BYTES) return -1;
            return (originSize <= 0 || actual * 2 >= originSize) ? actual : -1;
        } catch (Throwable t) {
            return -1;
        } finally {
            if (conn != null) conn.disconnect();
        }
    }

    private static void proxyOrigin(
            String origin, String rangeHeader, long total, OutputStream out, boolean isHead) throws IOException {
        HttpURLConnection conn = (HttpURLConnection) new URL(origin).openConnection();
        conn.setInstanceFollowRedirects(true);
        conn.setConnectTimeout(15_000);
        conn.setReadTimeout(30_000);
        if (rangeHeader != null) conn.setRequestProperty("Range", rangeHeader);
        try {
            int code = conn.getResponseCode();
            if (code != 200 && code != 206) {
                sendStatus(out, code > 0 ? code : 502, "Origin error");
                return;
            }
            long len = conn.getContentLengthLong();
            String cr = conn.getHeaderField("Content-Range");
            StringBuilder sb = new StringBuilder(192);
            sb.append("HTTP/1.1 ").append(code == 206 ? "206 Partial Content" : "200 OK").append("\r\n");
            sb.append("Content-Type: video/mp4\r\n");
            sb.append("Accept-Ranges: bytes\r\n");
            if (len >= 0) sb.append("Content-Length: ").append(len).append("\r\n");
            if (cr != null) sb.append("Content-Range: ").append(cr).append("\r\n");
            else if (code == 200 && total > 0) {
                sb.append("Content-Range: bytes 0-").append(total - 1).append('/').append(total).append("\r\n");
            }
            sb.append("Connection: close\r\n\r\n");
            out.write(sb.toString().getBytes(StandardCharsets.ISO_8859_1));
            out.flush();
            if (!isHead) {
                try (InputStream in = conn.getInputStream()) {
                    byte[] buf = new byte[COPY_BUF_SIZE];
                    int n;
                    while ((n = in.read(buf)) > 0) {
                        out.write(buf, 0, n);
                    }
                }
            }
            out.flush();
        } finally {
            conn.disconnect();
        }
    }

    private static Map<String, String> parseQuery(String qs) {
        Map<String, String> out = new LinkedHashMap<>();
        for (String pair : qs.split("&")) {
            int eq = pair.indexOf('=');
            if (eq <= 0) continue;
            String k = pair.substring(0, eq);
            String v = pair.substring(eq + 1);
            try {
                out.put(k, URLDecoder.decode(v, "UTF-8"));
            } catch (UnsupportedEncodingException e) {
                out.put(k, v);
            }
        }
        return out;
    }

    private static String encode(String s) {
        try {
            return URLEncoder.encode(s == null ? "" : s, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            return s == null ? "" : s;
        }
    }

    private static int parseIntOr(String s, int def) {
        if (s == null) return def;
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return def;
        }
    }

    private static long parseLongOr(String s, long def) {
        if (s == null) return def;
        try {
            return Long.parseLong(s);
        } catch (NumberFormatException e) {
            return def;
        }
    }

    private static void sendHeaders(OutputStream out, String status, String... headers)
            throws IOException {
        StringBuilder sb = new StringBuilder(160);
        sb.append("HTTP/1.1 ").append(status).append("\r\n");
        for (String h : headers) sb.append(h).append("\r\n");
        sb.append("\r\n");
        out.write(sb.toString().getBytes(StandardCharsets.ISO_8859_1));
        out.flush();
    }

    private static void sendStatus(OutputStream out, int code, String reason) throws IOException {
        String line = String.format(Locale.US, "HTTP/1.1 %d %s\r\nContent-Length: 0\r\nConnection: close\r\n\r\n", code, reason);
        out.write(line.getBytes(StandardCharsets.ISO_8859_1));
        out.flush();
    }
}
