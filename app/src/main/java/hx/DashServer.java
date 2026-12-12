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
        return buildUrl(subjectId, se, ep, resolution, size, originUrl, false);
    }

    /**
     * @param qualityFallback true only when the resolution was inferred by us (the catalogue gave
     *     no per-file quality), never when the user picked a chip. It lets DashServer serve the
     *     best rendition the manifest actually carries instead of failing the download outright,
     *     while a user-chosen quality keeps failing loudly.
     */
    public static String buildUrl(String subjectId, int se, int ep, int resolution, long size,
                                  String originUrl, boolean qualityFallback) {
        ensureStarted();
        ensureDownloadClientInstalled();
        return "http://127.0.0.1:" + activePort + "/stream.mp4"
                + "?subjectId=" + encode(subjectId)
                + "&se=" + se
                + "&ep=" + ep
                + "&res=" + resolution
                + "&size=" + size
                + "&origin=" + encode(unwrapOrigin(originUrl))
                + (qualityFallback ? "&fallback=1" : "");
    }

    /**
     * The length the download sheet should print for one row.
     *
     * A DASH session is one answer; the catalogue's own download list is the other, and it is the
     * one that decides what will actually be served - so it is asked second and wins whenever
     * there is no session. That is what stops a series episode reporting 0 B: the list carries a
     * per-episode size even when the manifest for that episode never opens.
     */
    public static long knownLength(String subjectId, int se, int ep, int resolution) {
        DashFile cached = sessions.get(subjectId + ":" + se + ":" + ep + ":" + resolution);
        if (cached != null && cached.length > 1 && matchesExpectedDuration(subjectId, cached)) {
            return cached.length;
        }
        return DownloadResourceDoor.knownSize(subjectId, se, ep, resolution);
    }

    /** Never nest a loopback URL as another loopback server's fallback origin. */
    static String unwrapOrigin(String origin) {
        String value = origin == null ? "" : origin;
        for (int i = 0; i < 5; i++) {
            try {
                java.net.URI uri = new java.net.URI(value);
                if (!"127.0.0.1".equals(uri.getHost()) && !"localhost".equals(uri.getHost()) && !"::1".equals(uri.getHost())) return value;
                String next = parseQuery(uri.getRawQuery() == null ? "" : uri.getRawQuery()).get("origin");
                if (next == null || next.equals(value)) return "";
                value = next;
            } catch (Exception e) { return value; }
        }
        return "";
    }

    public static long probeExactLength(String subjectId, int se, int ep, int resolution) {
        return probeExactLength(subjectId, se, ep, resolution, null, 0L);
    }

    public static long probeExactLength(String subjectId, int se, int ep, int resolution,
                                        String origin, long originSize) {
        try {
            String cleanSid = CloudFrontPlayInfoClient.stripRankSuffix(subjectId);
            if (cleanSid == null || cleanSid.isEmpty() || cleanSid.startsWith("ported_")) {
                return 0L;
            }
            if (resolution <= 0 || se < 0 || ep < 0) return 0L;
            long known = knownLength(cleanSid, se, ep, resolution);
            if (known > 1) return known;
            long listed = DownloadResourceDoor.knownSize(cleanSid, se, ep, resolution);
            if (listed > 1) return listed;
            try {
                DashFile file = getOrOpen(cleanSid, se, ep, resolution);
                if (file != null && file.length > 1) return file.length;
            } catch (Throwable dashErr) {
                String unwrapped = unwrapOrigin(origin);
                if (unwrapped != null && !unwrapped.isEmpty() && !isPlaceholderUrl(unwrapped)) {
                    long probed = probeOriginSize(unwrapped, originSize);
                    if (probed > 1) return probed;
                }
            }
            return 0L;
        } catch (Throwable t) {
            return 0L;
        }
    }

    public static boolean isPlaceholderUrl(String url) {
        url = unwrapOrigin(url).toLowerCase(Locale.ROOT);
        if (url.isEmpty()) return true;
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
                    if ("HEAD".equalsIgnoreCase(req.method())) return probeRemote(chain, req);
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
        boolean qualityFallback = "1".equals(q.get("fallback"));

        long originSize = parseLongOr(q.get("size"), 0);
        String origin = unwrapOrigin(q.get("origin"));
        if (subjectId == null || subjectId.isEmpty() || res <= 0 || se < 0 || ep < 0) {
            return createEmptyResponse(req, 400, "Bad Request", 0L);
        }

        String rangeHeader = req.header("Range");
        boolean isHead = "HEAD".equalsIgnoreCase(req.method());
        if (!isHead && !"GET".equalsIgnoreCase(req.method())) return createEmptyResponse(req, 405, "Method Not Allowed", 0L);

        DashFile file;
        try {
            file = getOrOpen(subjectId, se, ep, res, qualityFallback);
        } catch (Throwable dashErr) {
            // Before conceding: the catalogue's own download list names the whole file, and that
            // link answers 206 video/mp4 (field log 2026-12-10 09:25: bcdn.../21e5938...mp4,
            // 227,102,823 B, 360p, for a title whose every manifest 404s). Serving those bytes is
            // the difference between a dead manifest and a film.
            Response served = serveRouteF(chain, req, subjectId, se, ep, res, rangeHeader, isHead);
            if (served != null) return served;
            long probed = probeOriginSizeViaChain(chain, origin, originSize);
            if (probed > 1) {
                if (isHead) return createEmptyResponse(req, 200, "OK", probed);
                HttpByteRange wanted = HttpByteRange.parse(rangeHeader, probed, false);
                if (wanted == null) return unsatisfied(req, probed);
                // Same rule as Route F: ask for the exact window, so an origin that ignores Range
                // (or answers an open-ended range with the whole file) cannot be spliced in.
                Request.Builder originRequest = new Request.Builder().url(origin)
                        .header("Accept-Encoding", "identity")
                        .header("Range", "bytes=" + wanted.start + "-" + wanted.end);
                Response response = chain.proceed(originRequest.build());
                if (validOriginResponse(response, wanted)) {
                    return guardLength(response, wanted).newBuilder().request(req).build();
                }
                response.close();
                return createEmptyResponse(req, 502, "Invalid origin range", 0L);
            }
            logE("DashServer direct open failed for " + subjectId, dashErr);
            return createEmptyResponse(req, 503, "Service Unavailable", 0L);
        }

        // The manifest opened, but not at the height that was asked for ("served 480p instead of
        // 1080p"). If the catalogue's own list carries that height, serve it instead: that is the
        // quality the row advertised and its size is the size the row printed.
        Response atRequestedHeight = serveRouteFWhenTaller(chain, req, subjectId, se, ep, res,
                rangeHeader, isHead);
        if (atRequestedHeight != null) return atRequestedHeight;

        long total = file.length;
        if (total <= 1) return createEmptyResponse(req, 502, "Empty DASH stream", 0L);
        HttpByteRange range = HttpByteRange.parse(rangeHeader, total, isHead);
        if (range == null) return unsatisfied(req, total);
        // Only HEAD is bodyless. GET bytes=0- must work for both players and download workers.
        InputStream stream = isHead ? new ByteArrayInputStream(new byte[0]) : lazyRange(file, range.start, range.end);
        return createStreamResponse(req, range, stream);
    }

    /**
     * What the manifest actually served for a coordinate, when it was less than was asked for.
     * Recorded by getOrOpen; absent means no substitution happened.
     */
    private static final java.util.Map<String, Integer> SERVED_HEIGHTS =
            new java.util.concurrent.ConcurrentHashMap<String, Integer>();

    /** One decision per coordinate, so a download never switches source between ranges. */
    private static final java.util.Map<String, Boolean> ROUTE_F_CHOSEN =
            new java.util.concurrent.ConcurrentHashMap<String, Boolean>();

    private static Response serveRouteFWhenTaller(Interceptor.Chain chain, Request req,
                                                  String subjectId, int se, int ep, int res,
                                                  String rangeHeader, boolean isHead) {
        if (res <= 0) return null;
        String key = subjectId + ":" + se + ":" + ep + ":" + res;
        Boolean chosen = ROUTE_F_CHOSEN.get(key);
        if (Boolean.FALSE.equals(chosen)) return null;
        Integer served = SERVED_HEIGHTS.get(key);
        if (chosen == null) {
            if (served == null || served <= 0 || served >= res) return null;   // nothing substituted
            DownloadResourceDoor.Row row = DownloadResourceDoor.resolve(subjectId, se, ep, res);
            if (row == null || row.resolution < served) {
                ROUTE_F_CHOSEN.put(key, Boolean.FALSE);   // the list is no better: keep the manifest
                return null;
            }
        }
        Response response = serveRouteF(chain, req, subjectId, se, ep, res, rangeHeader, isHead);
        if (response != null) {
            ROUTE_F_CHOSEN.put(key, Boolean.TRUE);
            return response;
        }
        return null;
    }

    /** How many times one range is asked of one URL before that source is declared unavailable. */
    private static final int RANGE_ATTEMPTS = 3;
    /** Small pause between those attempts; the origin is usually busy, not broken. */
    private static final long RANGE_RETRY_BACKOFF_MS = 150L;
    /**
     * How long a worker waits for another worker that is choosing this coordinate's source.
     *
     * The wait ends as soon as the chooser pins a URL, which happens when the origin's response
     * headers arrive - not when the body has been transferred - so this is a time-to-first-byte
     * budget, not a download budget.
     */
    private static final long FIRST_RESOLVE_WAIT_MS = 8_000L;

    /** Logged once per coordinate so a fifty-range download does not print fifty lines. */
    private static final java.util.Set<String> ROUTE_F_ANNOUNCED = java.util.Collections.newSetFromMap(
            new java.util.concurrent.ConcurrentHashMap<String, Boolean>());

    /** One place Route F could take this coordinate's bytes from, and how to describe it. */
    static final class Source {
        final String url;
        final long total;
        final String announce;

        Source(String url, long total, String announce) {
            this.url = url;
            this.total = total;
            this.announce = announce;
        }
    }

    /**
     * Answer one range request for a coordinate, from one file.
     *
     * Two things must hold for every range of a download:
     *
     *   1. all of them come from the same object, and
     *   2. the length the downloader was promised is the length it gets.
     *
     * The pin in {@link DownloadPins} is (1). It is taken by exactly one worker - the first range
     * of a download arrives as eight concurrent requests, and if eight of them resolved
     * independently they could pick eight different renditions - and once taken it is the only
     * source this coordinate may use. A pinned source that stops answering produces a retryable
     * 503, never bytes from the second door Route F would otherwise fall through to. Only after
     * {@link DownloadPins#MISS_LIMIT} misses in a row is the pin dropped, and even then a
     * replacement must be the same length as the file already being written.
     */
    private static Response serveRouteF(Interceptor.Chain chain, Request req, String subjectId,
                                        int se, int ep, int res, String rangeHeader, boolean isHead) {
        if (chain == null) return null;
        String key = subjectId + ":" + se + ":" + ep;
        String pinKey = DownloadPins.key(subjectId, se, ep, res);

        long sameLengthOnly = 0L;
        for (int pass = 0; pass < 2; pass++) {
            DownloadPins.Pin pinned = DownloadPins.get(pinKey);
            if (pinned == null && !DownloadPins.claim(pinKey)) {
                pinned = DownloadPins.awaitPin(pinKey, FIRST_RESOLVE_WAIT_MS);
                if (pinned == null) {
                    if (ROUTE_F_ANNOUNCED.add("choosing:" + key + ":" + res)) {
                        logI("DashServer still choosing a source for " + key
                                + "; this range is refused rather than answered from a second file");
                    }
                    return retryable(req, "Pinned source unavailable");
                }
            }
            if (pinned != null) {
                Response held = serveUrl(chain, req, pinned.url, pinned.total, rangeHeader, isHead,
                        "DashServer keeping " + key + " on the source that started this download: "
                                + pinned.describe(), key);
                if (held != null) {
                    DownloadPins.hit(pinKey);
                    return held;
                }
                boolean released = DownloadPins.miss(pinKey);
                if (ROUTE_F_ANNOUNCED.add("pinned-miss:" + key + ":" + (released ? "released" : "held"))) {
                    logI("DashServer pinned source missed a range for " + key + " (" + pinned.describe()
                            + ")" + (released
                            ? "; dropped the pin after " + DownloadPins.MISS_LIMIT
                              + " misses - the next range may resolve this coordinate again, but only"
                              + " to a file of the same " + pinned.total + "B length"
                            : "; refusing to answer this range from a different file"));
                }
                if (!released) return retryable(req, "Pinned source unavailable");
                sameLengthOnly = pinned.total;
                continue;   // the pin is gone: choose a new source, of that length only
            }
            try {
                Response served = serveFromDoors(chain, req, subjectId, se, ep, res, rangeHeader,
                        isHead, key, pinKey, sameLengthOnly);
                if (served != null) return served;
            } finally {
                DownloadPins.unclaim(pinKey);
            }
            if (sameLengthOnly > 1) {
                // Bytes of this file have already been written: an unanswered range here must not
                // fall through to a different rendition further up the chain.
                return retryable(req, "Pinned source unavailable");
            }
            break;
        }
        String missing = key + ":" + res;
        if (ROUTE_F_ANNOUNCED.add("none:" + missing)) {
            logI("DashServer routeF nothing for " + missing
                    + " (no door served bytes: the list, the same-title twin and the links the app"
                    + " learned earlier were all asked)");
        }
        return null;
    }

    /** The doors Route F tries, in order, for one coordinate. Rebuilt per download, not cached. */
    private static java.util.List<Source> sourcesFor(String subjectId, int se, int ep, int res, String key) {
        java.util.List<Source> sources = new java.util.ArrayList<Source>(3);
        String quality = res > 0 ? res + "p" : "no height";
        try {
            DownloadResourceDoor.Row row = DownloadResourceDoor.resolve(subjectId, se, ep, res);
            if (row != null) {
                sources.add(new Source(row.url, row.size,
                        "DashServer serving " + key + " from Route F: " + row.describe()
                                + " (asked " + quality + ")"));
            }
        } catch (Throwable unavailable) {
            // Door one is a network call; a failure here is a reason to try door two, not to fail.
        }
        // A link the app itself received earlier and still has on disk - an OkHttp cache entry, a
        // downloader row, a prefs blob. Only for this subject, only at this height.
        try {
            LearnedLinks.harvestAsync(DownloadHistoryManager.getAppContext());
            LearnedLinks.Found stored = res > 0 ? LearnedLinks.best(subjectId, res) : null;
            if (stored != null) {
                sources.add(new Source(stored.url, 0L,
                        "DashServer serving " + key + " from storage: 1080p-equivalent link the app"
                                + " received earlier (" + stored.brief() + ")"));
            }
        } catch (Throwable ignored) {
            // No app context (a test) or nothing learned yet: that door simply is not there.
        }
        // And the same-title subject that owns files, from the detail's resourceDetectors.
        try {
            AlternateSubjectLinker.Link alternate = AlternateSubjectLinker.resolve(subjectId, se, ep, res);
            if (alternate != null && alternate.usable()) {
                sources.add(new Source(alternate.origin, alternate.size,
                        "DashServer serving " + key + " from " + alternate.how + ": "
                                + alternate.resolution + "p " + alternate.size + "B"));
            }
        } catch (Throwable ignored) {
            // Same idea: this door exists only for titles the list does not name.
        }
        return sources;
    }

    /**
     * Serve one range from the first door that can, and pin whatever answered.
     *
     * When a download is already in progress ({@code sameLengthOnly > 0}) a door is skipped unless
     * it names the same length - and a door that does not name a length is judged by that length,
     * so an origin holding a different file fails its own Content-Range check instead of being
     * written into the middle of this one.
     */
    private static Response serveFromDoors(Interceptor.Chain chain, Request req, String subjectId,
                                           int se, int ep, int res, String rangeHeader, boolean isHead,
                                           String key, String pinKey, long sameLengthOnly) {
        return serveSources(chain, req, sourcesFor(subjectId, se, ep, res, key), res, rangeHeader,
                isHead, key, pinKey, sameLengthOnly);
    }

    /** The body of {@link #serveFromDoors} over an explicit list of doors, so it can be tested. */
    static Response serveSources(Interceptor.Chain chain, Request req,
                                 java.util.List<Source> sources, int res, String rangeHeader,
                                 boolean isHead, String key, String pinKey, long sameLengthOnly) {
        if (sources == null) return null;
        for (Source source : sources) {
            long total = source.total > 1 ? source.total : sameLengthOnly;
            if (sameLengthOnly > 1 && total > 1 && total != sameLengthOnly) {
                if (ROUTE_F_ANNOUNCED.add("length:" + key + ":" + total)) {
                    logI("DashServer refusing " + key + " from a different file: " + source.announce
                            + " is " + total + "B, this download already has " + sameLengthOnly + "B");
                }
                continue;
            }
            Response served = serveUrl(chain, req, source.url, total, rangeHeader, isHead,
                    source.announce, key);
            if (served != null) {
                DownloadPins.pin(pinKey, source.url, total, res);
                return served;
            }
        }
        return null;
    }

    /** A range that could not be answered safely. Retryable, so the worker asks again. */
    private static Response retryable(Request req, String message) {
        return createEmptyResponse(req, 503, message, 0L).newBuilder()
                .header("Retry-After", "1").build();
    }

    /**
     * Answer one range from a plain URL.
     *
     * The length comes from whatever named the URL (a list row's size, or a detector's), so the
     * answer is complete without a probe; the range is forwarded as the client asked for it, and
     * the answer is only passed on when its Content-Range and length actually match - a 200 that
     * ignores Range is not an acceptable substitute for the middle of a film.
     */
    private static Response serveUrl(Interceptor.Chain chain, Request req, String url, long total,
                                     String rangeHeader, boolean isHead, String announce,
                                     String announceKey) {
        if (url == null || url.isEmpty()) return null;
        if (total <= 1) total = probeOriginSizeViaChain(chain, url, 0);
        if (total <= 1) return null;
        if (isHead) return createEmptyResponse(req, 200, "OK", total);
        HttpByteRange wanted = HttpByteRange.parse(rangeHeader, total, false);
        if (wanted == null) return unsatisfied(req, total);
        // Ask for the window explicitly, even when the client wrote an open-ended "bytes=0-":
        // a worker's chunk must arrive as that chunk, and an origin that answers 200 for the whole
        // object is a wrong-offset write waiting to happen. The range is bounded against the known
        // total, so the answer can be checked byte for byte.
        Request.Builder forward = new Request.Builder().url(url)
                .header("Accept-Encoding", "identity")
                .header("Range", wanted.partial ? "bytes=" + wanted.start + "-" + wanted.end
                        : "bytes=0-" + (total - 1));
        Response response = null;
        for (int attempt = 1; attempt <= RANGE_ATTEMPTS; attempt++) {
            response = null;
            try {
                response = chain.proceed(forward.build());
                if (validOriginResponse(response, wanted)) {
                    if (ROUTE_F_ANNOUNCED.add(announceKey)) logI(announce);
                    return guardLength(response, wanted).newBuilder().request(req).build();
                }
                String why = response.code() + " "
                        + (response.header("Content-Range") == null ? "no Content-Range"
                        : response.header("Content-Range"))
                        + " / body " + (response.body() == null ? -1 : response.body().contentLength())
                        + " for " + wanted.contentRange();
                if (attempt < RANGE_ATTEMPTS) {
                    logI("DashServer range " + attempt + " bad from " + announceKey + ": " + why);
                } else {
                    logI("DashServer range gave up for " + announceKey + ": " + why);
                }
            } catch (Throwable failed) {
                if (attempt < RANGE_ATTEMPTS) {
                    logI("DashServer range " + attempt + " failed for " + announceKey + ": " + failed);
                } else {
                    logI("DashServer range gave up for " + announceKey + ": " + failed);
                }
            }
            if (response != null) {
                try { response.close(); } catch (Throwable ignored) {}
                response = null;
            }
            if (attempt < RANGE_ATTEMPTS) {
                try { Thread.sleep(RANGE_RETRY_BACKOFF_MS); } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        return null;
    }

    /**
     * Give the answer the length the worker asked for.
     *
     * An origin that streams a range chunked declares no length, and a body that stops early then
     * looks like a successful short range - which the worker writes into the middle of the file
     * and nobody notices until the player reaches it. Declaring the length makes that a failed
     * response instead of a quiet short write.
     */
    private static Response guardLength(Response response, final HttpByteRange wanted) {
        final ResponseBody original = response.body();
        if (original == null || !wanted.partial) return response;
        if (original.contentLength() == wanted.length()) return response;
        ResponseBody exact = new ResponseBody() {
            @Override public MediaType contentType() { return original.contentType(); }
            @Override public long contentLength() { return wanted.length(); }
            @Override public BufferedSource source() { return original.source(); }
        };
        return response.newBuilder()
                .header("Content-Length", String.valueOf(wanted.length()))
                .body(exact)
                .build();
    }

    private static InputStream lazyRange(final DashFile file, final long start, final long end) {
        return new InputStream() {
            private InputStream opened;
            private boolean closed;
            private InputStream stream() throws IOException {
                if (closed) throw new IOException("stream closed");
                if (opened == null) opened = file.openRangeStream(start, end);
                return opened;
            }
            @Override public int read() throws IOException { return stream().read(); }
            @Override public int read(byte[] b, int off, int len) throws IOException { return stream().read(b, off, len); }
            @Override public void close() throws IOException { closed = true; if (opened != null) opened.close(); }
        };
    }

    private static Response unsatisfied(Request req, long total) {
        return createEmptyResponse(req, 416, "Range Not Satisfiable", 0L).newBuilder()
                .header("Content-Range", "bytes */" + total).build();
    }

    /** DownloadFileInfoTask reads body.contentLength(), even on HEAD, instead of the header. */
    private static Response probeRemote(Interceptor.Chain chain, Request req) {
        Response response = null;
        try {
            response = chain.proceed(req);
            long total = parseLongOr(response.header("Content-Length"), -1);
            int code = response.code();
            if (code >= 200 && code < 300 && total > 1) {
                return createEmptyResponse(req, 200, "OK", total);
            }
            if (code != 403 && code != 405 && code != 501 && (code < 200 || code >= 300)) {
                return createEmptyResponse(req, code, "Size probe failed", 0L);
            }
            response.close();
            response = chain.proceed(req.newBuilder().get().header("Range", "bytes=0-0")
                    .header("Accept-Encoding", "identity").header("Cache-Control", "no-cache").build());
            // A one-byte 206 is not a one-byte movie. Require its complete-object Content-Range.
            total = response.code() == 206 ? HttpByteRange.totalFromContentRange(response.header("Content-Range"))
                    : response.code() == 200 ? parseLongOr(response.header("Content-Length"), -1) : -1;
            return total > 1 ? createEmptyResponse(req, 200, "OK", total)
                    : createEmptyResponse(req, 502, "Unknown file size", 0L);
        } catch (Throwable e) {
            return createEmptyResponse(req, 503, "Size probe unavailable", 0L);
        } finally { if (response != null) response.close(); }
    }

    private static boolean validOriginResponse(Response response, HttpByteRange wanted) {
        if (response.body() == null) return false;
        long length = response.body().contentLength();
        if (length >= 0 && length != wanted.length()) return false;
        return wanted.partial ? response.code() == 206 && wanted.matchesContentRange(response.header("Content-Range"))
                : response.code() == 200 || response.code() == 206 && wanted.matchesContentRange(response.header("Content-Range"));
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
            Request req, final HttpByteRange range, final InputStream stream) {
        final MediaType videoMp4 = MediaType.parse("video/mp4");
        final BufferedSource directSource = wrapDirectSource(stream);
        ResponseBody body = new ResponseBody() {
            @Override
            public MediaType contentType() {
                return videoMp4;
            }

            @Override
            public long contentLength() {
                return range.length();
            }

            @Override
            public BufferedSource source() {
                return directSource;
            }
        };
        Response.Builder builder = new Response.Builder()
                .request(req)
                .protocol(Protocol.HTTP_1_1)
                .code(range.partial ? 206 : 200)
                .message(range.partial ? "Partial Content" : "OK")
                .header("Content-Type", "video/mp4")
                .header("Accept-Ranges", "bytes")
                .header("Content-Length", String.valueOf(range.length()))
                .body(body);
        if (range.partial) builder.header("Content-Range", range.contentRange());
        return builder.build();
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
            for (int i = 1; i < lines.length; i++) {
                String line = lines[i];
                if (line.regionMatches(true, 0, "Range:", 0, 6)) {
                    rangeHeader = line.substring(6).trim();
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

            long originSize = parseLongOr(q.get("size"), 0);
            String origin = unwrapOrigin(q.get("origin"));
            if (subjectId == null || subjectId.isEmpty() || res <= 0 || se < 0 || ep < 0) {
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
            if (total <= 1) { sendStatus(out, 502, "Empty DASH stream"); return; }
            HttpByteRange range = HttpByteRange.parse(rangeHeader, total, isHead);
            if (range == null) {
                sendHeaders(out, "416 Range Not Satisfiable", "Content-Range: bytes */" + total,
                        "Content-Length: 0", "Connection: close");
                return;
            }
            java.util.List<String> headers = new java.util.ArrayList<String>();
            headers.add("Content-Type: video/mp4"); headers.add("Accept-Ranges: bytes");
            headers.add("Content-Length: " + range.length()); headers.add("Connection: close");
            if (range.partial) headers.add("Content-Range: " + range.contentRange());
            sendHeaders(out, range.partial ? "206 Partial Content" : "200 OK", headers.toArray(new String[0]));
            if (!isHead) file.write(out, range.start, range.end);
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
        return getOrOpen(subjectId, se, ep, resolution, false);
    }

    /**
     * Opens (or reuses) the virtual MP4 for one coordinate.
     *
     * @param qualityFallback when true, a manifest that does not carry the requested height is
     *     reopened asking for any rendition. That is the case the field log showed: a row asked
     *     for 1080p while the catalogue only served a lower ladder, so the download died with
     *     "manifest lacks a video or audio track" and the sheet kept showing 0.0 B. It applies
     *     only to resolutions we inferred; a quality the user picked still fails honestly.
     */
    private static DashFile getOrOpen(final String subjectId, final int se, final int ep, final int resolution,
                                      final boolean qualityFallback) throws Exception {
        String key = subjectId + ":" + se + ":" + ep + ":" + resolution;
        DashFile cached = sessions.get(key);
        if (cached != null && matchesExpectedDuration(subjectId, cached)) return cached;
        if (cached != null) sessions.remove(key, cached);

        Object newLock = new Object();
        Object existing = locks.putIfAbsent(key, newLock);
        Object lock = existing != null ? existing : newLock;
        try {
            synchronized (lock) {
                cached = sessions.get(key);
                if (cached != null && matchesExpectedDuration(subjectId, cached)) return cached;

                final CloudFrontPlayInfoClient.PlayInfo info =
                        CloudFrontPlayInfoClient.fetch(subjectId, se, ep, resolution);
                if (info == null) {
                    throw new IOException("No DASH play-info for " + key);
                }
                final int targetHeight = resolution > 0 ? resolution : info.resolution;
                logI("DashServer opening " + key + " (height=" + targetHeight + ") -> " + info.mpdUrl);
                int[] servedHeight = new int[]{0};
                DashFile opened = null;
                IOException failure = null;
                try {
                    opened = openDash(info, subjectId, se, ep, resolution, targetHeight, servedHeight);
                } catch (IOException first) {
                    failure = first;
                }
                if (opened == null && isManifestMissing(failure)) {
                    // The manifest URL play-info advertised does not exist. Seen as
                    // ".../hls/<sid>-<se>-<ep>-<res>-<n>/index.mpd" -> HTTP 404, eighteen times in
                    // one session. Ask the catalogue again, uncached, for the coordinate it picks.
                    logI("DashServer manifest missing for " + key + " (" + failure.getMessage() + "), re-asking");
                    CloudFrontPlayInfoClient.invalidateCache(subjectId, se, ep);
                    CloudFrontPlayInfoClient.PlayInfo second = CloudFrontPlayInfoClient.fetch(subjectId, se, ep, 0);
                    if (second == null || second.mpdUrl == null || second.mpdUrl.equals(info.mpdUrl)) {
                        // The two play-info backends do not always agree; ask v1 before giving up.
                        second = CloudFrontPlayInfoClient.fetchV1(subjectId, se, ep, 0);
                    }
                    if (second != null && second.mpdUrl != null && !second.mpdUrl.equals(info.mpdUrl)) {
                        logI("DashServer re-ask for " + key + " -> " + second.mpdUrl);
                        try {
                            opened = openDash(second, subjectId, se, ep, 0,
                                    second.resolution > 0 ? second.resolution : 0, servedHeight);
                        } catch (IOException stillMissing) {
                            failure = stillMissing;
                        }
                    }
                }
                if (opened == null && qualityFallback) {
                    opened = openOnSiblingCdns(info, subjectId, se, ep, resolution, targetHeight,
                            servedHeight, failure);
                }
                if (opened == null) {
                    if (!qualityFallback) throw failure;
                    logI("DashServer retry " + key + ": " + targetHeight + "p not in this manifest ("
                            + failure.getMessage() + ")");
                    opened = openDash(info, subjectId, se, ep, resolution, 0, servedHeight);
                    logI("DashServer " + key + " served " + servedHeight[0] + "p instead of " + targetHeight + "p");
                }
                if (!matchesExpectedDuration(subjectId, opened)) {
                    throw new IOException("DASH duration does not match the selected movie");
                }
                if (servedHeight[0] > 0) {
                    SERVED_HEIGHTS.put(subjectId + ":" + se + ":" + ep + ":" + resolution, servedHeight[0]);
                }
                sessions.put(key, opened);
                return opened;
            }
        } finally {
            locks.remove(key, lock);
        }
    }

    /**
     * The catalogue named a path the CDN does not serve. Field log 2026-12-09: every resolution of
     * subject 8897005422016611368 came back as
     * "https://sbcdn7.hakunaymatata.com/hls/8897005422016611368-0-0-<res>-<n>/index.mpd" -> HTTP 404,
     * while the same session pulled other titles happily from "/low/480p/..." on the very same host.
     * The size the sheet advertises is catalogue metadata and survives; only the CDN mapping is
     * broken. So ask the same path of the sibling CDN hosts before declaring the title unfetchable.
     */
    private static DashFile openOnSiblingCdns(CloudFrontPlayInfoClient.PlayInfo info, String subjectId,
                                              int se, int ep, int resolution, int targetHeight,
                                              int[] servedHeight, IOException previous) {
        String host = hostOf(info.mpdUrl);
        if (host == null || host.isEmpty()) return null;
        StringBuilder tried = new StringBuilder();
        for (String candidate : SIBLING_CDN_HOSTS) {
            if (candidate.equalsIgnoreCase(host)) continue;
            try {
                DashFile opened = openDash(info.onHost(candidate), subjectId, se, ep, resolution,
                        targetHeight, servedHeight);
                logI("DashServer served " + subjectId + ":" + se + ":" + ep
                        + " from " + candidate + " after " + host + " 404ed (tried " + tried + ")");
                return opened;
            } catch (Throwable ignored) {
                if (tried.length() > 0) tried.append(',');
                tried.append(candidate);
            }
        }
        logI("DashServer gave up on " + subjectId + ":" + se + ":" + ep + ": " + host
                + " and " + tried + " all failed (" + previous.getMessage() + ")");
        exploreOtherDoors(info, subjectId, se, ep);
        return null;
    }

    /**
     * Nothing in the advertised family answered. Two cheap questions are worth answering out loud
     * before the title is declared unfetchable, because each one changes what we build next:
     *
     *   1. The dead path ends in index.mpd but lives under /hls/. Does the HLS playlist exist?
     *      If it does, the catalogue is emitting the wrong extension and the bytes are reachable.
     *   2. A movie is always addressed as se=0&amp;ep=0. Do the catalogue's own players ever use
     *      se=1&amp;ep=1 for it? If that coordinate answers with a live family, the door is open.
     */
    /**
     * Off in fixtures that count transport attempts (DownloadTransportTest): these probes are
     * extra requests by design. Production never turns them off.
     */
    private static volatile boolean EXTRA_PROBES_ENABLED = true;

    static void setExtraProbesEnabled(boolean enabled) { EXTRA_PROBES_ENABLED = enabled; }

    private static void exploreOtherDoors(CloudFrontPlayInfoClient.PlayInfo info, String subjectId,
                                          int se, int ep) {
        if (!EXTRA_PROBES_ENABLED) return;
        String url = info.mpdUrl;
        if (url != null && url.endsWith("index.mpd")) {
            String playlist = url.substring(0, url.length() - "index.mpd".length()) + "index.m3u8";
            logVariant("hls-playlist", playlist);
        }
        if (se == 0 && ep == 0) {
            int[][] variants = new int[][]{{1, 1}, {0, 1}, {1, 0}};
            for (int[] variant : variants) {
                try {
                    CloudFrontPlayInfoClient.PlayInfo alt =
                            CloudFrontPlayInfoClient.fetch(subjectId, variant[0], variant[1], 0);
                    if (alt != null && alt.mpdUrl != null) {
                        logI("DashServer other door " + subjectId + " se=" + variant[0] + " ep=" + variant[1]
                                + " -> " + alt.mpdUrl + " " + statusOf(alt.mpdUrl));
                    }
                } catch (Throwable ignored) {}
            }
        }
        // Route F: ask the two questions the official app asks before it downloads anything -
        // /resource/v2 (resolution=0, isVip=true) and then the start-download-resource claim.
        // Whichever answer moves the remark is the one worth building on; seeing both in one
        // log line is the whole point, so neither is inferred from the other.
        try {
            DownloadResourceDoor.Result routeF = DownloadResourceDoor.probe(
                    DownloadResourceDoor.httpTransport(), subjectId, se, ep);
            logI("DashServer routeF " + subjectId + ":" + se + ":" + ep + " v2 " + routeF.v2Log);
            logI("DashServer routeF row " + routeF.factsLog);
            logI("DashServer routeF rows " + routeF.rowsLog);
            logI("DashServer routeF body " + routeF.bodyLog);
            logI("DashServer routeF claim " + routeF.claimLog);
            logI("DashServer routeF after-claim " + routeF.v2AfterClaimLog);
            if (routeF.url != null) {
                // A real byte check, not a guess from the URL's shape.
                logI("DashServer routeF bytes " + routeF.urlLog + " " + statusOf(routeF.url));
            }
        } catch (Throwable ignored) {}
    }

    private static void logVariant(String label, String url) {
        logI("DashServer " + label + " " + url + " " + statusOf(url));
    }

    /** One request, no retries: enough to tell 200 from 403/404 without a stack trace. */
    private static String statusOf(String url) {
        HttpURLConnection conn = null;
        try {
            conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setInstanceFollowRedirects(false);
            conn.setConnectTimeout(PROBE_TIMEOUT_MS);
            conn.setReadTimeout(PROBE_TIMEOUT_MS);
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Range", "bytes=0-63");
            int code = conn.getResponseCode();
            String type = conn.getContentType();
            return "-> HTTP " + code + (type != null ? " " + type : "");
        } catch (Throwable t) {
            return "-> " + t.getClass().getSimpleName() + " " + t.getMessage();
        } finally {
            if (conn != null) conn.disconnect();
        }
    }

    private static String hostOf(String url) {
        if (url == null) return null;
        try {
            return new java.net.URL(url).getHost();
        } catch (Throwable t) {
            return null;
        }
    }

    /** A manifest the catalogue named but does not serve: the whole coordinate is unusable as-is. */
    private static boolean isManifestMissing(Throwable t) {
        if (t == null || t.getMessage() == null) return false;
        String message = t.getMessage();
        return message.contains("HTTP 404") || message.contains("HTTP 403");
    }

    private static DashFile openDash(final CloudFrontPlayInfoClient.PlayInfo info,
                                     final String subjectId, final int se, final int ep, final int resolution,
                                     final int height, final int[] servedHeightOut) throws IOException {
        return DashFile.open(info.mpdUrl, height, new DashFile.CookieProvider() {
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
        }, servedHeightOut);
    }

    private static boolean matchesExpectedDuration(String subjectId, DashFile file) {
        long expected = DownloadResourceMetadata.expectedDuration(subjectId);
        return expected <= 60 || file.durationSeconds <= 0 || file.durationSeconds >= expected * 0.8;
    }

    /** CDN hosts the catalogue has been seen to hand out for the same content. */
    static final String[] SIBLING_CDN_HOSTS = new String[]{
            "sbcdn7.hakunaymatata.com", "sacdn.hakunaymatata.com", "bcdn.hakunaymatata.com",
            "sbcdn6.hakunaymatata.com", "sbcdn8.hakunaymatata.com", "sbcdn5.hakunaymatata.com"
    };

    static void logI(String msg) {
        try {
            Log.i(TAG, msg);
        } catch (Throwable ignored) {}
    }

    private static void logW(String msg) {
        try {
            Log.w(TAG, msg);
        } catch (Throwable ignored) {}
    }

    private static void logE(String msg, Throwable t) {
        try {
            Log.e(TAG, msg, t);
        } catch (Throwable ignored) {}
    }

    private static long probeOriginSizeViaChain(Interceptor.Chain chain, String origin, long originSize) {
        if (origin == null || origin.isEmpty() || isPlaceholderUrl(origin)) return -1;
        if (chain == null) return probeOriginSize(origin, originSize);
        try {
            Response headResp = probeRemote(chain, new Request.Builder().url(origin)
                    .header("Accept-Encoding", "identity").head().build());
            try {
                if (headResp.code() != 200) return -1;
                ResponseBody body = headResp.body();
                long actual = body != null ? body.contentLength() : parseLongOr(headResp.header("Content-Length"), -1);
                if (actual < MIN_VALID_VIDEO_BYTES) return -1;
                return (originSize <= 0 || actual * 2 >= originSize) ? actual : -1;
            } finally {
                headResp.close();
            }
        } catch (Throwable t) {
            return -1;
        }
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
            long actual = code == 206 ? HttpByteRange.totalFromContentRange(conn.getHeaderField("Content-Range"))
                    : conn.getContentLengthLong();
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
        HttpByteRange range = HttpByteRange.parse(rangeHeader, total, isHead);
        if (range == null) {
            sendHeaders(out, "416 Range Not Satisfiable", "Content-Range: bytes */" + total,
                    "Content-Length: 0", "Connection: close"); return;
        }
        if (isHead) {
            sendHeaders(out, "200 OK", "Content-Type: video/mp4", "Content-Length: " + total,
                    "Accept-Ranges: bytes", "Connection: close"); return;
        }
        HttpURLConnection conn = (HttpURLConnection) new URL(origin).openConnection();
        conn.setInstanceFollowRedirects(true);
        conn.setConnectTimeout(15_000); conn.setReadTimeout(30_000);
        conn.setRequestProperty("Accept-Encoding", "identity");
        if (rangeHeader != null) conn.setRequestProperty("Range", rangeHeader);
        try {
            int code = conn.getResponseCode();
            long len = conn.getContentLengthLong();
            boolean valid = range.partial ? code == 206 && range.matchesContentRange(conn.getHeaderField("Content-Range"))
                    : code == 200 || code == 206 && range.matchesContentRange(conn.getHeaderField("Content-Range"));
            if (!valid || (len >= 0 && len != range.length())) {
                sendStatus(out, 502, "Invalid origin range"); return;
            }
            java.util.List<String> headers = new java.util.ArrayList<String>();
            headers.add("Content-Type: video/mp4"); headers.add("Accept-Ranges: bytes");
            headers.add("Content-Length: " + range.length()); headers.add("Connection: close");
            if (range.partial) headers.add("Content-Range: " + range.contentRange());
            sendHeaders(out, range.partial ? "206 Partial Content" : "200 OK", headers.toArray(new String[0]));
            try (InputStream in = conn.getInputStream()) {
                byte[] buf = new byte[COPY_BUF_SIZE];
                long remaining = range.length();
                while (remaining > 0) {
                    int n = in.read(buf, 0, (int) Math.min(buf.length, remaining));
                    if (n < 0) throw new IOException("Origin body ended before its advertised file size");
                    out.write(buf, 0, n); remaining -= n;
                }
            }
            out.flush();
        } finally { conn.disconnect(); }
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
