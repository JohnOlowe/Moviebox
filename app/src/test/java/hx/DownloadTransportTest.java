package hx;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

import static org.junit.Assert.*;

/** Actual MPD -> fragmented MP4 -> downloader/loopback HTTP, with a deterministic offline CDN. */
public class DownloadTransportTest {
    private static final String SID = DownloadResourceMetadataTest.SID;
    private static final String BASE = "https://sacdn.hakunaymatata.com/fixture/";
    private static final Path FIXTURE = Paths.get("app/src/test/resources/dash");
    private static final AtomicInteger forbidden = new AtomicInteger();
    private static Method patch;
    private final List<OkHttpClient> clients = new ArrayList<OkHttpClient>();
    private final List<Request> apiRequests = Collections.synchronizedList(new ArrayList<Request>());
    private String manifest;
    private boolean unavailable;
    private int expectedBlockedFallbacks;
    private OkHttpClient api, downloads;

    @BeforeClass public static void noExternalConnections() throws Exception {
        URL.setURLStreamHandlerFactory(new URLStreamHandlerFactory() {
            @Override public URLStreamHandler createURLStreamHandler(String protocol) {
                if (!protocol.equals("http") && !protocol.equals("https")) return null;
                return new URLStreamHandler() {
                    @Override protected URLConnection openConnection(URL url) throws IOException {
                        forbidden.incrementAndGet(); throw new IOException("Real network forbidden in download tests");
                    }
                };
            }
        });
        patch = AppPatch.class.getDeclaredMethod("intercept", Interceptor.Chain.class); patch.setAccessible(true);
    }

    private static Field field(Class<?> type, String name) throws Exception {
        Field f = type.getDeclaredField(name); f.setAccessible(true); return f;
    }

    @Before public void setup() throws Exception {
        DownloadResourceMetadata.clear(); forbidden.set(0);
        // These fixtures assert the exact number of transport attempts made by the play-info and
        // resource paths. The alternate-route lookup is an additional, deliberately opt-in round
        // trip, so it is off here and covered by AlternateSubjectLinkerTest instead.
        AlternateSubjectLinker.setNetworkEnabled(false);
        DashServer.setExtraProbesEnabled(false);
        ((Map<?, ?>) field(DashServer.class, "sessions").get(null)).clear();
        for (String name : new String[]{"rawPlayInfoCache", "rawPlayInfoTime"}) ((Map<?, ?>) field(CloudFrontPlayInfoClient.class, name).get(null)).clear();
        field(CloudFrontPlayInfoClient.class, "signerProbed").setBoolean(null, true);
        field(CloudFrontPlayInfoClient.class, "signMethod").set(null, null);
        manifest = new String(Files.readAllBytes(FIXTURE.resolve("index.mpd")), StandardCharsets.UTF_8);
        OkHttpClient cdn = new OkHttpClient.Builder().addInterceptor(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException {
                Request request = chain.request();
                assertEquals("sacdn.hakunaymatata.com", request.url().host());
                String name = request.url().encodedPath().substring("/fixture/".length());
                if (name.startsWith("time-")) {
                    String[] parts = name.substring(5, name.length() - 4).split("-");
                    long time = Long.parseLong(parts[1]);
                    int n = "3".equals(parts[0]) ? time == 0 ? 1 : time == 15360 ? 2 : 3 : (int) (time / 16384 + 1);
                    name = String.format(java.util.Locale.ROOT, "segment-%s-%05d.m4s", parts[0], n);
                }
                byte[] bytes = name.equals("index.mpd") ? manifest.getBytes(StandardCharsets.UTF_8) : Files.readAllBytes(FIXTURE.resolve(name));
                HttpByteRange range = HttpByteRange.parse(request.header("Range"), bytes.length, false);
                if (range == null) return response(request, 416, new byte[0]);
                Response.Builder result = response(request, range.partial ? 206 : 200,
                        Arrays.copyOfRange(bytes, (int) range.start, (int) range.end + 1)).newBuilder();
                if (range.partial) result.header("Content-Range", range.contentRange());
                return result.build();
            }
        }).build();
        clients.add(cdn); field(DashFile.class, "cdnClient").set(null, cdn);
        api = new OkHttpClient.Builder().addInterceptor(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException {
                try { return (Response) patch.invoke(null, chain); }
                catch (InvocationTargetException e) { throw new IOException(e.getCause()); }
                catch (Exception e) { throw new IOException(e); }
            }
        }).addInterceptor(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException {
                Request request = chain.request(); apiRequests.add(request);
                try {
                    String path = request.url().encodedPath();
                    if (path.endsWith("/search") && request.url().encodedPath().contains("/subject-api/")) {
                        return json(request, seriesDetail());
                    }
                    if (path.endsWith("/get")) {
                        return json(request, "series-search".equals(request.url().queryParameter("subjectId"))
                                ? seriesDetail() : detail(2));
                    }
                    if (path.endsWith("/resource")) {
                        int quality = Integer.parseInt(request.url().queryParameter("resolution"));
                        if ("campus-drivers".equals(request.url().queryParameter("subjectId"))) {
                            JSONArray eps = new JSONArray();
                            for (int ep = 1; ep <= 6; ep++) {
                                eps.put(new JSONObject()
                                        .put("resourceId", "cd-ep-" + ep)
                                        .put("postId", "post-cd")
                                        .put("se", 1)
                                        .put("ep", ep)
                                        .put("resolution", quality)
                                        .put("size", "824720")
                                        .put("resourceLink", "https://macdn.aoneroom.com/other/2026/10/10/80da52722ee7de7a4303290af6783424.mp4"));
                            }
                            JSONObject data = new JSONObject().put("subjectId", "campus-drivers")
                                    .put("releaseDate", "2020-05-12")
                                    .put("subjectType", 2).put("resolution", quality).put("list", eps);
                            return json(request, new JSONObject().put("code", 0).put("data", data).toString());
                        }
                        if ("series-search".equals(request.url().queryParameter("subjectId"))) {
                            JSONObject row = new JSONObject().put("resourceId", "episode-r720").put("resolution", quality)
                                    .put("size", 1).put("resourceLink", DownloadResourceMetadataTest.NOTICE);
                            JSONObject data = new JSONObject().put("subjectId", "series-search").put("subjectType", 2)
                                    .put("resolution", quality).put("list", new JSONArray().put(row));
                            return json(request, new JSONObject().put("code", 0).put("data", data).toString());
                        }
                        JSONObject data = DownloadResourceMetadataTest.popup().put("resolution", quality);
                        data.getJSONArray("list").getJSONObject(0).put("resourceId", "r" + quality);
                        return json(request, new JSONObject().put("code", 0).put("data", data).toString());
                    }
                    if (path.contains("/play-info")) {
                        if (unavailable) return json(request, "{\"code\":0,\"data\":{\"streams\":[]}}");
                        String cookie = "Edge-Cache-Cookie=URLPrefix=" + Base64.getUrlEncoder().withoutPadding()
                                .encodeToString(BASE.getBytes(StandardCharsets.UTF_8)) + ":Signature=fixture";
                        JSONObject stream = new JSONObject().put("resolutions", "1080,720,480").put("url", BASE + "index.mpd")
                                .put("signCookie", cookie).put("duration", 2);
                        return json(request, new JSONObject().put("code", 0).put("data", new JSONObject().put("streams", new JSONArray().put(stream))).toString());
                    }
                    throw new IOException("Unexpected API path: " + path);
                } catch (Exception e) { throw new IOException(e); }
            }
        }).build();
        clients.add(api); CloudFrontPlayInfoClient.init(api, HttpUrl.parse("https://api.example.test/"));
        downloads = downloader(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException { throw new IOException("Unexpected network outside the local stream"); }
        });
    }

    @After public void cleanup() throws Exception {
        AlternateSubjectLinker.setNetworkEnabled(true);
        DashServer.setExtraProbesEnabled(true);
        for (OkHttpClient client : clients) { client.connectionPool().evictAll(); client.dispatcher().executorService().shutdownNow(); }
        assertEquals("Every fallback URL attempt must be blocked by the test transport", expectedBlockedFallbacks, forbidden.get());
        assertFalse(PlayInfoRequestGuard.shouldBypass(null));
    }

    private String seriesDetail() throws Exception {
        JSONObject detector = new JSONObject().put("type", 1).put("resourceId", "episode-r720")
                .put("resolution", 720).put("firstSize", 700005).put("resourceLink", DownloadResourceMetadataTest.NOTICE);
        JSONObject episode = new JSONObject().put("ep", 4).put("resourceDetectors", new JSONArray().put(detector));
        JSONObject season = new JSONObject().put("se", 2).put("episodes", new JSONArray().put(episode));
        return new JSONObject().put("code", 0).put("data", new JSONObject().put("subjectId", "series-search")
                .put("subjectType", 2).put("title", "Fixture Series").put("releaseDate", "2020-01-01")
                .put("seasons", new JSONArray().put(season))).toString();
    }

    private String detail(long duration) throws Exception {
        JSONArray rows = new JSONArray();
        for (int i = 0; i < 3; i++) rows.put(DownloadResourceMetadataTest.row(DownloadResourceMetadataTest.QUALITIES[i],
                DownloadResourceMetadataTest.SIZES[i], DownloadResourceMetadataTest.NOTICE));
        return DownloadResourceMetadataTest.detail(SID, 1, rows, duration);
    }
    private OkHttpClient downloader(Interceptor network) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder(); DashServer.configureDownloadClient(builder);
        OkHttpClient client = builder.addInterceptor(network).build(); clients.add(client); return client;
    }
    private static Response response(Request request, int code, byte[] bytes) {
        return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(code).message("fixture")
                .header("Content-Length", String.valueOf(bytes.length)).body(ResponseBody.create(MediaType.parse("video/mp4"), bytes)).build();
    }
    private static Response json(Request request, String body) { return response(request, 200, body.getBytes(StandardCharsets.UTF_8)); }
    private String stream(int quality) { return DashServer.buildUrl(SID, 0, 0, quality, 0, DownloadResourceMetadataTest.NOTICE); }
    private byte[] get(String url, String range) throws Exception {
        Request.Builder request = new Request.Builder().url(url); if (range != null) request.header("Range", range);
        try (Response response = downloads.newCall(request.build()).execute()) {
            assertEquals(range == null ? 200 : 206, response.code());
            byte[] body = response.body().bytes(); assertEquals(Long.parseLong(response.header("Content-Length")), body.length); return body;
        }
    }

    @Test public void detailToPopupToHeadToDownloadReturnsRealMp4ForEachQuality() throws Exception {
        try (Response response = api.newCall(new Request.Builder().url("https://api.example.test/wefeed-mobile-bff/subject-api/get?subjectId=" + SID).build()).execute()) {
            assertTrue(response.body().string().contains("resourceDetectors"));
        }
        long previous = Long.MAX_VALUE;
        for (int i = 0; i < 3; i++) {
            int quality = DownloadResourceMetadataTest.QUALITIES[i];
            String url;
            Request request = new Request.Builder().url("https://api.example.test/wefeed-mobile-bff/subject-api/resource?subjectId=" + SID + "&resolution=" + quality)
                    .tag(CloudFrontPlayInfoClient.HISTORY_RESOURCE_REQUEST).build();
            try (Response response = api.newCall(request).execute()) {
                JSONObject data = new JSONObject(response.body().string()).getJSONObject("data");
                JSONObject item = data.getJSONArray("list").getJSONObject(0);
                assertEquals(quality, item.getInt("resolution"));
                assertEquals(DownloadResourceMetadataTest.SIZES[i], item.getLong("size"));
                assertEquals(DownloadResourceMetadataTest.SIZES[i], data.getJSONArray("collectionResolutions").getJSONObject(i).getLong("averageSize"));
                url = item.getString("resourceLink"); assertTrue(url.startsWith("http://127.0.0.1:"));
            }
            long length;
            try (Response response = downloads.newCall(new Request.Builder().url(url).head().build()).execute()) {
                assertEquals(200, response.code()); length = response.body().contentLength();
                assertTrue(length > 10000); assertEquals(-1, response.body().byteStream().read());
            }
            byte[] bytes = get(url, "bytes=0-");
            assertEquals(length, bytes.length); assertTrue(length < previous); previous = length;
            assertEquals("ftyp", new String(bytes, 4, 4, StandardCharsets.ISO_8859_1));
            Path out = Paths.get("/tmp/moviebox-build/test-download-" + quality + ".mp4"); Files.createDirectories(out.getParent()); Files.write(out, bytes);
        }
    }

    @Test public void normalSearchEpisodeResourceKeepsItsSizeAndDownloadsTheSelectedEpisode() throws Exception {
        Request detailRequest = new Request.Builder().url("https://api.example.test/wefeed-mobile-bff/subject-api/search?keyword=Fixture+Series").build();
        try (Response response = api.newCall(detailRequest).execute()) {
            JSONObject root = new JSONObject(response.body().string());
            JSONObject detector = root.getJSONObject("data").getJSONArray("seasons").getJSONObject(0)
                    .getJSONArray("episodes").getJSONObject(0).getJSONArray("resourceDetectors").getJSONObject(0);
            assertEquals(700005, detector.getLong("firstSize"));
            assertEquals(2, detector.getInt("se")); assertEquals(4, detector.getInt("ep"));
            assertEquals("https://cdn.example.test/notice.mp4", DashServer.unwrapOrigin(detector.getString("resourceLink")));
        }

        String url;
        Request resourceRequest = new Request.Builder().url("https://api.example.test/wefeed-mobile-bff/subject-api/resource?subjectId=series-search&resolution=720").build();
        try (Response response = api.newCall(resourceRequest).execute()) {
            JSONObject row = new JSONObject(response.body().string()).getJSONObject("data").getJSONArray("list").getJSONObject(0);
            assertEquals(700005, row.getLong("size"));
            assertEquals(2, row.getInt("se")); assertEquals(4, row.getInt("ep"));
            url = row.getString("resourceLink");
            assertTrue(url.startsWith("http://127.0.0.1:"));
            assertTrue(url.contains("&se=2&ep=4&res=720&size=700005&"));
        }

        long length;
        try (Response response = downloads.newCall(new Request.Builder().url(url).head().build()).execute()) {
            assertEquals(200, response.code()); length = response.body().contentLength(); assertTrue(length > 10000);
        }
        byte[] downloaded = get(url, "bytes=0-");
        assertEquals(length, downloaded.length);
        assertEquals("ftyp", new String(downloaded, 4, 4, StandardCharsets.ISO_8859_1));
        for (Request request : apiRequests) if (request.url().encodedPath().contains("/play-info")) {
            assertEquals("2", request.url().queryParameter("se")); assertEquals("4", request.url().queryParameter("ep"));
        }
    }

    @Test public void fullGetOpenEndedGetAndResumeRangesReturnTheSameBytes() throws Exception {
        String url = stream(720); byte[] whole = get(url, null);
        assertArrayEquals(whole, get(url, "bytes=0-"));
        assertArrayEquals(Arrays.copyOfRange(whole, 123, 1024), get(url, "bytes=123-1023"));
        assertArrayEquals(Arrays.copyOfRange(whole, whole.length - 17, whole.length), get(url, "bytes=-17"));
        assertArrayEquals(Arrays.copyOfRange(whole, 0, 1), get(url, "bytes=0-0"));
        try (Response response = downloads.newCall(new Request.Builder().url(url).header("Range", "bytes=" + whole.length + "-").build()).execute()) {
            assertEquals(416, response.code()); assertEquals("bytes */" + whole.length, response.header("Content-Range"));
        }
    }

    @Test public void socketRouteDoesNotSuppressAnOkhttpOpenEndedGetBody() throws Exception {
        String url = stream(480); byte[] direct = get(url, "bytes=0-"); URI uri = new URI(url);
        try (Socket socket = new Socket("127.0.0.1", uri.getPort())) {
            socket.setSoTimeout(10000);
            String request = "GET " + uri.getRawPath() + "?" + uri.getRawQuery() + " HTTP/1.1\r\nHost: localhost\r\nRange: bytes=0-\r\nUser-Agent: okhttp/4.fixture\r\nConnection: close\r\n\r\n";
            socket.getOutputStream().write(request.getBytes(StandardCharsets.ISO_8859_1));
            ByteArrayOutputStream response = new ByteArrayOutputStream(); byte[] buffer = new byte[8192]; int n;
            while ((n = socket.getInputStream().read(buffer)) >= 0) response.write(buffer, 0, n);
            byte[] all = response.toByteArray(); String headers = new String(all, StandardCharsets.ISO_8859_1);
            int split = headers.indexOf("\r\n\r\n"); assertTrue(split > 0); assertTrue(headers.startsWith("HTTP/1.1 206"));
            assertArrayEquals(direct, Arrays.copyOfRange(all, split + 4, all.length));
        }
    }

    @Test public void remoteHeadUsesTheTotalHeaderEvenWhenOkhttpHasAnEmptyBody() throws Exception {
        OkHttpClient client = downloader(new Interceptor() {
            @Override public Response intercept(Chain chain) { return response(chain.request(), 200, new byte[0]).newBuilder().header("Content-Length", "60000000").build(); }
        });
        try (Response result = client.newCall(new Request.Builder().url("https://cdn.example.test/movie.mp4").head().build()).execute()) {
            assertEquals(200, result.code()); assertEquals(60000000L, result.body().contentLength());
        }
    }

    @Test public void unsupportedHeadUsesContentRangeTotalNotTheOneByteProbeLength() throws Exception {
        final AtomicInteger calls = new AtomicInteger();
        OkHttpClient client = downloader(new Interceptor() {
            @Override public Response intercept(Chain chain) {
                calls.incrementAndGet();
                if (chain.request().method().equals("HEAD")) return response(chain.request(), 405, new byte[0]);
                assertEquals("bytes=0-0", chain.request().header("Range"));
                return response(chain.request(), 206, new byte[]{0}).newBuilder().header("Content-Range", "bytes 0-0/60000000").build();
            }
        });
        try (Response result = client.newCall(new Request.Builder().url("https://cdn.example.test/movie.mp4").head().build()).execute()) {
            assertEquals(200, result.code()); assertEquals(60000000L, result.body().contentLength()); assertEquals(2, calls.get());
        }
    }

    @Test public void aOneByte206WithoutATotalIsAFailureNotACompletedMovie() throws Exception {
        OkHttpClient client = downloader(new Interceptor() {
            @Override public Response intercept(Chain chain) { return response(chain.request(), chain.request().method().equals("HEAD") ? 405 : 206, new byte[]{0}); }
        });
        try (Response result = client.newCall(new Request.Builder().url("https://cdn.example.test/movie.mp4").head().build()).execute()) {
            assertEquals(502, result.code()); assertEquals(0, result.body().contentLength());
        }
    }

    @Test public void missingRequestedRenditionIsNotSilentlyReplacedWith480p() throws Exception {
        manifest = manifest.replaceAll("(?s)<AdaptationSet id=\"[01]\".*?</AdaptationSet>", "");
        try (Response result = downloads.newCall(new Request.Builder().url(stream(1080)).head().build()).execute()) {
            assertTrue(result.code() >= 400); assertEquals(0, result.body().contentLength());
        }
        assertTrue(get(stream(480), "bytes=0-").length > 10000);
    }

    @Test public void inferredQualityFallsBackToWhatTheManifestActuallyCarries() throws Exception {
        // Drop the 1080p and 720p ladder: only 480p remains, which is the field-log case where a
        // row asked for 1080p and the download died with "manifest lacks a video or audio track".
        manifest = manifest.replaceAll("(?s)<AdaptationSet id=\"[01]\".*?</AdaptationSet>", "");
        // A quality the user picked still fails loudly - it must not be swapped behind their back.
        try (Response result = downloads.newCall(new Request.Builder().url(stream(1080)).head().build()).execute()) {
            assertTrue(result.code() >= 400);
        }
        // A quality we inferred is allowed to take the best rendition that exists.
        String inferred = DashServer.buildUrl(SID, 0, 0, 1080, 0, DownloadResourceMetadataTest.NOTICE, true);
        try (Response result = downloads.newCall(new Request.Builder().url(inferred).head().build()).execute()) {
            assertEquals(200, result.code());
            assertTrue(result.body().contentLength() > 10000);
        }
    }

    @Test public void aManifestPathCanBeAskedOfASiblingCdn() {
        CloudFrontPlayInfoClient.PlayInfo original = new CloudFrontPlayInfoClient.PlayInfo(
                "https://sbcdn7.hakunaymatata.com/hls/8897005422016611368-0-0-1080-947/index.mpd",
                "cookie", 1080, 1800);
        CloudFrontPlayInfoClient.PlayInfo moved = original.onHost("sacdn.hakunaymatata.com");
        assertEquals("https://sacdn.hakunaymatata.com/hls/8897005422016611368-0-0-1080-947/index.mpd",
                moved.mpdUrl);
        assertEquals("the cookie must travel with the path", "cookie", moved.cookie);
        assertEquals(1800, moved.durationSeconds);
        assertTrue(DashServer.SIBLING_CDN_HOSTS.length > 1);
    }

    @Test public void applicationMimeNeverCountsAsATrackType() {
        assertEquals("video", DashFile.normalizeContentType("video"));
        assertEquals("video", DashFile.normalizeContentType("VIDEO"));
        assertEquals("audio", DashFile.normalizeContentType("audio"));
        assertNull(DashFile.normalizeContentType("application"));
        assertNull(DashFile.normalizeContentType("image"));
        assertNull(DashFile.normalizeContentType(null));
    }

    @Test public void chooseHeightTakesTheBestOfferedRenditionWhenNoPreferenceIsGiven() {
        assertEquals(1080, DashFile.chooseHeight(new int[]{480, 720, 1080}, 0));
        assertEquals(720, DashFile.chooseHeight(new int[]{480, 720, 1080}, 800));
        assertEquals(480, DashFile.chooseHeight(new int[]{480}, 1080));
        assertEquals(-1, DashFile.chooseHeight(new int[]{}, 720));
    }

    @Test public void aShortNoticeWithAnOpaqueUrlCannotReplaceAKnownFullMovie() throws Exception {
        DownloadResourceMetadata.observeSubject(detail(5400), SID);
        try (Response result = downloads.newCall(new Request.Builder().url(stream(1080)).head().build()).execute()) {
            assertTrue(result.code() >= 400); assertEquals(0, result.body().contentLength());
        }
    }

    @Test public void croppedAndPaddedRastersMatchOnlyTheirActualQuality() {
        assertTrue(DashFile.matchesQuality(1920, 800, 1080)); assertTrue(DashFile.matchesQuality(1920, 1088, 1080));
        assertTrue(DashFile.matchesQuality(1280, 544, 720)); assertTrue(DashFile.matchesQuality(854, 480, 480));
        assertFalse(DashFile.matchesQuality(854, 480, 1080)); assertFalse(DashFile.matchesQuality(1920, 800, 720));
    }

    @Test public void absoluteTemplatesAndBoundedNegativeRepeatsProduceTheWholeFile() throws Exception {
        byte[] expected = get(stream(720), null); ((Map<?, ?>) field(DashServer.class, "sessions").get(null)).clear();
        manifest = manifest.replace("initialization=\"init-", "initialization=\"" + BASE + "init-")
                .replace("media=\"segment-", "media=\"" + BASE + "segment-").replace(" r=\"1\"", " r=\"-1\"");
        assertArrayEquals(expected, get(stream(720), "bytes=0-"));
    }

    @Test public void timeTemplatesProduceTheSameMp4Bytes() throws Exception {
        byte[] expected = get(stream(480), null); ((Map<?, ?>) field(DashServer.class, "sessions").get(null)).clear();
        manifest = manifest.replace("segment-$RepresentationID$-$Number%05d$.m4s", "time-$RepresentationID$-$Time$.m4s");
        assertArrayEquals(expected, get(stream(480), "bytes=0-"));
    }

    @Test public void episodeCoordinatesAreNotReplacedWithAMovieOrPilot() throws Exception {
        CloudFrontPlayInfoClient.fetchRawV2(SID, 3, 7);
        for (Request request : apiRequests) if (request.url().encodedPath().contains("/play-info")) {
            assertEquals("3", request.url().queryParameter("se")); assertEquals("7", request.url().queryParameter("ep"));
        }
        assertEquals(1, apiRequests.size());
    }

    @Test public void failedEpisodeFetchNeverFallsBackToDifferentCoordinates() throws Exception {
        unavailable = true;
        expectedBlockedFallbacks = ((String[]) field(CloudFrontPlayInfoClient.class, "API_HOSTS").get(null)).length;
        assertNull(CloudFrontPlayInfoClient.fetch(SID, 3, 7, 720));
        assertEquals(2, apiRequests.size()); // V2 and V1, for the same exact episode.
        for (Request request : apiRequests) {
            assertEquals("3", request.url().queryParameter("se")); assertEquals("7", request.url().queryParameter("ep"));
        }
    }

    @Test public void invalidRangesAndMalformedTotalsAreNotGuessed() {
        assertNull(HttpByteRange.parse("bytes=10-2", 100, false)); assertNull(HttpByteRange.parse("bytes=0-1,3-4", 100, false));
        assertNull(HttpByteRange.parse("bytes=9223372036854775808-", 100, false));
        assertEquals(-1, HttpByteRange.totalFromContentRange("bytes garbage/100"));
        assertEquals(-1, HttpByteRange.totalFromContentRange("bytes 0-100/100"));
        assertEquals(100, HttpByteRange.totalFromContentRange("bytes 0-0/100"));
    }

    @Test public void seriesResourceListWithPlaceholderUrlsProbesDashSizesSoEpisodesNeverShowZeroBytes() throws Exception {
        Request resourceRequest = new Request.Builder()
                .url("https://api.example.test/wefeed-mobile-bff/subject-api/resource?subjectId=campus-drivers&resolution=480&se=1&epFrom=1&epTo=6")
                .build();
        JSONArray list;
        try (Response response = api.newCall(resourceRequest).execute()) {
            list = new JSONObject(response.body().string()).getJSONObject("data").getJSONArray("list");
        }
        assertEquals(6, list.length());
        for (int i = 0; i < 6; i++) {
            JSONObject epRow = list.getJSONObject(i);
            long size = epRow.getLong("size");
            assertTrue("Episode " + (i + 1) + " must probe real DASH length instead of 0.0B or 824720B placeholder, got " + size,
                    size > 10000 && size != 824720L);
            String url = epRow.getString("resourceLink");
            assertTrue(url.startsWith("http://127.0.0.1:"));
            assertTrue(url.contains("&se=1&ep=" + (i + 1) + "&res=480&"));
            if (i == 0) {
                byte[] downloaded = get(url, "bytes=0-");
                assertEquals(size, downloaded.length);
                assertEquals("ftyp", new String(downloaded, 4, 4, StandardCharsets.ISO_8859_1));
            }
        }
    }

    @Test public void seriesEpisodeQualityMissingFromDashFallsBackToDirectMp4Origin() throws Exception {
        final long virtualLength = 6_000_000L;
        final byte[] headerBytes = new byte[4096];
        System.arraycopy("ftypisom".getBytes(StandardCharsets.ISO_8859_1), 0, headerBytes, 4, 8);
        OkHttpClient hybridDownloader = downloader(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException {
                Request req = chain.request();
                assertEquals("bcdn.hakunaymatata.com", req.url().host());
                if ("HEAD".equals(req.method())) {
                    return response(req, 200, new byte[0]).newBuilder().header("Content-Length", String.valueOf(virtualLength)).build();
                }
                HttpByteRange range = HttpByteRange.parse(req.header("Range"), virtualLength, false);
                if (range == null) return response(req, 416, new byte[0]);
                int len = (int) range.length();
                byte[] slice = new byte[len];
                if (range.start < headerBytes.length) {
                    int copy = (int) Math.min(headerBytes.length - range.start, len);
                    System.arraycopy(headerBytes, (int) range.start, slice, 0, copy);
                }
                Response.Builder rb = response(req, range.partial ? 206 : 200, slice).newBuilder();
                if (range.partial) rb.header("Content-Range", range.contentRange());
                return rb.build();
            }
        });
        String directOrigin = "https://bcdn.hakunaymatata.com/bt/8a959a5905c5260e9b49ace9fcaa3452.mp4?sign=ok";
        String streamUrl = DashServer.buildUrl("campus-drivers-1", 1, 1, 360, virtualLength, directOrigin);
        try (Response head = hybridDownloader.newCall(new Request.Builder().url(streamUrl).head().build()).execute()) {
            assertEquals(200, head.code());
            assertEquals(virtualLength, head.body().contentLength());
        }
        try (Response get = hybridDownloader.newCall(new Request.Builder().url(streamUrl).header("Range", "bytes=0-4095").build()).execute()) {
            assertEquals(206, get.code());
            byte[] got = get.body().bytes();
            assertEquals(4096, got.length);
            assertEquals("ftyp", new String(got, 4, 4, StandardCharsets.ISO_8859_1));
        }
    }
}
