package hx;

import org.json.JSONObject;
import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;

import static org.junit.Assert.*;

/** Real OkHttp calls/chains plus in-memory transport. No Android stubs or external network at runtime. */
public class PlayInfoInterceptorTest {
    private static final String PATH_V2 = "/wefeed-mobile-bff/subject-api/play-info/v2";
    private static final String EMPTY = "{\"code\":0,\"data\":{\"streams\":[]}}";
    private static final String MPD = "https://sacdn.hakunaymatata.com/fixture/index.mpd";
    private static final String COOKIE = "Edge-Cache-Cookie=URLPrefix=" + Base64.getUrlEncoder().withoutPadding()
            .encodeToString("https://sacdn.hakunaymatata.com/fixture/".getBytes(StandardCharsets.UTF_8)) + ":Signature=fixture";
    private static final String EDGE = "{\"code\":0,\"data\":{\"streams\":[{\"url\":\"" + MPD
            + "\",\"format\":\"MP4\",\"resolutions\":\"1080\",\"signCookie\":\"" + COOKIE + "\"}]}}";
    private static final AtomicInteger forbiddenNetwork = new AtomicInteger();
    private static Method intercept;
    private static Method executeGet;
    private final List<OkHttpClient> clients = new ArrayList<OkHttpClient>();

    @BeforeClass public static void prepareRuntime() throws Exception {
        // Even a regression that falls back to HttpURLConnection must not contact the real API.
        URL.setURLStreamHandlerFactory(new URLStreamHandlerFactory() {
            @Override public URLStreamHandler createURLStreamHandler(String protocol) {
                if (!"http".equals(protocol) && !"https".equals(protocol)) return null;
                return new URLStreamHandler() {
                    @Override protected URLConnection openConnection(URL url) throws IOException {
                        forbiddenNetwork.incrementAndGet();
                        throw new IOException("External network forbidden in interceptor tests");
                    }
                };
            }
        });
        intercept = AppPatch.class.getDeclaredMethod("intercept", Interceptor.Chain.class);
        intercept.setAccessible(true);
        executeGet = CloudFrontPlayInfoClient.class.getDeclaredMethod("executeGet", String.class, String.class, int.class, int.class);
        executeGet.setAccessible(true);
    }

    @Before public void resetCaches() throws Exception {
        forbiddenNetwork.set(0);
        for (String name : new String[]{"rawPlayInfoCache", "rawPlayInfoTime", "hostTokens"}) {
            ((Map<?, ?>) field(name).get(null)).clear();
        }
        field("signerProbed").set(null, Boolean.TRUE);
        field("signerInstance").set(null, null);
        field("signMethod").set(null, null);
        assertFalse(PlayInfoRequestGuard.shouldBypass(null));
    }

    @After public void cleanup() throws Exception {
        for (OkHttpClient client : clients) {
            client.connectionPool().evictAll();
            client.dispatcher().executorService().shutdownNow();
        }
        field("httpClient").set(null, null);
        field("apiBaseUrl").set(null, null);
        field("signerInstance").set(null, null);
        field("signMethod").set(null, null);
        assertFalse("Raw-request scope leaked onto a reused thread", PlayInfoRequestGuard.shouldBypass(null));
        assertEquals("Unexpected fallback to real network code", 0, forbiddenNetwork.get());
    }

    private static Field field(String name) throws Exception {
        Field f = CloudFrontPlayInfoClient.class.getDeclaredField(name);
        f.setAccessible(true);
        return f;
    }

    private OkHttpClient client(final Transport transport, final boolean dropTags) {
        OkHttpClient.Builder b = new OkHttpClient.Builder();
        if (dropTags) b.addInterceptor(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException {
                return chain.proceed(chain.request().newBuilder().tag((Object) null).build());
            }
        });
        b.addInterceptor(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException {
                try { return (Response) PlayInfoInterceptorTest.intercept.invoke(null, chain); }
                catch (IllegalAccessException e) { throw new AssertionError(e); }
                catch (InvocationTargetException e) {
                    Throwable cause = e.getCause();
                    if (cause instanceof IOException) throw (IOException) cause;
                    if (cause instanceof RuntimeException) throw (RuntimeException) cause;
                    if (cause instanceof Error) throw (Error) cause;
                    throw new IOException(cause);
                }
            }
        });
        b.addInterceptor(transport);
        OkHttpClient client = b.build();
        clients.add(client);
        CloudFrontPlayInfoClient.init(client, HttpUrl.parse("https://api.example.test/"));
        return client;
    }

    private static Request normalRequest() {
        return new Request.Builder().url("https://api.example.test" + PATH_V2 + "?subjectId=123&se=0&ep=0").build();
    }

    private static String raw(String path) throws Exception {
        return (String) executeGet.invoke(null, path, "123", Integer.valueOf(0), Integer.valueOf(0));
    }

    private static final class Transport implements Interceptor {
        final AtomicInteger calls = new AtomicInteger();
        final List<TrackedBody> bodies = new ArrayList<TrackedBody>();
        Request lastRequest;
        String body = EDGE;
        String firstBody;
        int code = 200;
        boolean fail;
        @Override public Response intercept(Chain chain) throws IOException {
            int n = calls.incrementAndGet();
            // Fail fast rather than allowing a regression to overflow the host JVM's stack.
            if (n > 12) throw new IOException("Recursive play-info request budget exceeded");
            lastRequest = chain.request();
            if (fail) throw new IOException("Simulated connection failure");
            TrackedBody responseBody = new TrackedBody(n == 1 && firstBody != null ? firstBody : body);
            bodies.add(responseBody);
            return new Response.Builder().request(chain.request()).protocol(Protocol.HTTP_1_1)
                    .code(code).message("fixture").body(responseBody).build();
        }
        void assertClosed() { for (TrackedBody body : bodies) assertTrue("Response body not closed", body.closed); }
    }

    private static final class TrackedBody extends ResponseBody {
        final long length;
        final BufferedSource source;
        boolean closed;
        TrackedBody(String content) {
            Buffer buffer = new Buffer().writeUtf8(content);
            length = buffer.size();
            source = Okio.buffer(new ForwardingSource(buffer) {
                @Override public void close() throws IOException { closed = true; super.close(); }
            });
        }
        @Override public MediaType contentType() { return MediaType.parse("application/json"); }
        @Override public long contentLength() { return length; }
        @Override public BufferedSource source() { return source; }
    }

    @Test public void rawV2EdgeCookieIsFetchedOnceAndCachedWithoutRewriting() throws Exception {
        Transport t = new Transport(); client(t, false);
        String raw = CloudFrontPlayInfoClient.fetchRawV2("123", 0, 0);
        assertEquals(EDGE, raw);
        assertEquals(1, t.calls.get());
        assertSame(PlayInfoRequestGuard.RAW_REQUEST, t.lastRequest.tag());
        CloudFrontPlayInfoClient.PlayInfo info = CloudFrontPlayInfoClient.parsePlayInfo(raw, 1080);
        assertNotNull(info); assertEquals(MPD, info.mpdUrl); assertEquals(COOKIE, info.cookie);
        assertEquals(EDGE, CloudFrontPlayInfoClient.fetchRawV2("123", 0, 0));
        assertEquals(1, t.calls.get()); t.assertClosed();
    }

    @Test public void nativeEdgeResponseStillRewritesWithOnlyOneInternalFallback() throws Exception {
        Transport t = new Transport(); OkHttpClient c = client(t, false);
        try (Response response = c.newCall(normalRequest()).execute()) {
            JSONObject stream = new JSONObject(response.body().string()).getJSONObject("data").getJSONArray("streams").getJSONObject(0);
            assertEquals("DASH", stream.getString("format"));
            assertEquals(MPD, stream.getString("url"));
        }
        assertEquals(2, t.calls.get()); t.assertClosed();
    }

    @Test public void emptyNativeResponseCanRecoverWithoutRecursiveFallbacks() throws Exception {
        Transport t = new Transport(); t.firstBody = EMPTY;
        OkHttpClient c = client(t, false);
        try (Response response = c.newCall(normalRequest()).execute()) {
            assertEquals("DASH", new JSONObject(response.body().string()).getJSONObject("data")
                    .getJSONArray("streams").getJSONObject(0).getString("format"));
        }
        assertEquals(2, t.calls.get()); t.assertClosed();
    }

    @Test public void rawV1AndEmptyV2ResponsesBypassRewriting() throws Exception {
        Transport t = new Transport(); client(t, false);
        assertEquals(EDGE, raw("/wefeed-mobile-bff/subject-api/play-info"));
        t.body = EMPTY;
        assertEquals(EMPTY, raw(PATH_V2));
        t.body = "<html>upstream error</html>";
        assertEquals(t.body, raw(PATH_V2));
        assertEquals(3, t.calls.get()); t.assertClosed();
    }

    @Test public void rawScopeProtectsTheCallEvenWhenMiddlewareDropsItsTag() throws Exception {
        Transport t = new Transport(); client(t, true);
        assertEquals(EDGE, CloudFrontPlayInfoClient.fetchRawV2("123", 0, 0));
        assertEquals(1, t.calls.get()); assertNull(t.lastRequest.tag()); t.assertClosed();
    }

    @Test public void explicitTagAlsoProtectsCallsWithoutAThreadScope() throws Exception {
        Transport t = new Transport(); OkHttpClient c = client(t, false);
        assertFalse(PlayInfoRequestGuard.shouldBypass(null));
        try (Response response = c.newCall(normalRequest().newBuilder().tag(PlayInfoRequestGuard.RAW_REQUEST).build()).execute()) {
            assertEquals(EDGE, response.body().string());
        }
        assertEquals(1, t.calls.get()); t.assertClosed();
    }

    @Test public void failuresReleaseScopeAndCloseErrorBodies() throws Exception {
        Transport t = new Transport(); OkHttpClient c = client(t, false);
        t.code = 503;
        assertNull(raw(PATH_V2)); assertFalse(PlayInfoRequestGuard.shouldBypass(null)); t.assertClosed();
        t.fail = true;
        assertNull(raw(PATH_V2)); assertFalse(PlayInfoRequestGuard.shouldBypass(null));
        t.fail = false; t.code = 200;
        try (Response response = c.newCall(normalRequest()).execute()) {
            assertEquals("DASH", new JSONObject(response.body().string()).getJSONObject("data")
                    .getJSONArray("streams").getJSONObject(0).getString("format"));
        }
        assertEquals(4, t.calls.get()); t.assertClosed();
    }

    public static final class ReplacingSigner {
        public Request sign(Request request) {
            return request.newBuilder().tag(new Object()).header("X-Fixture-Signature", "retained").build();
        }
    }

    @Test public void signingCanReplaceTheRequestWithoutLosingRawProtectionOrHeaders() throws Exception {
        Transport t = new Transport(); client(t, false);
        field("signerInstance").set(null, new ReplacingSigner());
        field("signMethod").set(null, ReplacingSigner.class.getDeclaredMethod("sign", Request.class));
        assertEquals(EDGE, raw(PATH_V2));
        assertSame(PlayInfoRequestGuard.RAW_REQUEST, t.lastRequest.tag());
        assertEquals("retained", t.lastRequest.header("X-Fixture-Signature"));
        assertEquals(CloudFrontPlayInfoClient.CLIENT_BUILD, t.lastRequest.header("X-Client-Build"));
        assertEquals(1, t.calls.get()); t.assertClosed();
    }

    @Test public void nestedScopesRestoreStateAndDoubleCloseCannotClearANewScope() {
        PlayInfoRequestGuard.Scope outer = PlayInfoRequestGuard.enter();
        try {
            PlayInfoRequestGuard.Scope inner = PlayInfoRequestGuard.enter();
            try { assertTrue(PlayInfoRequestGuard.shouldBypass(null)); }
            finally { inner.close(); }
            assertTrue(PlayInfoRequestGuard.shouldBypass(null));
        } finally { outer.close(); }
        assertFalse(PlayInfoRequestGuard.shouldBypass(null));
        PlayInfoRequestGuard.Scope next = PlayInfoRequestGuard.enter();
        try { outer.close(); assertTrue(PlayInfoRequestGuard.shouldBypass(null)); }
        finally { next.close(); }
    }

    @Test public void rawScopeOnOneThreadDoesNotDisableAnotherThreadsNativeRewriting() throws Exception {
        final CountDownLatch entered = new CountDownLatch(1), release = new CountDownLatch(1);
        ExecutorService worker = Executors.newSingleThreadExecutor();
        Future<?> background = worker.submit(new Runnable() {
            @Override public void run() {
                PlayInfoRequestGuard.Scope scope = PlayInfoRequestGuard.enter();
                try { entered.countDown(); assertTrue(release.await(5, TimeUnit.SECONDS)); }
                catch (InterruptedException e) { throw new AssertionError(e); }
                finally { scope.close(); }
            }
        });
        try {
            assertTrue(entered.await(5, TimeUnit.SECONDS));
            Transport t = new Transport(); OkHttpClient c = client(t, false);
            assertFalse(PlayInfoRequestGuard.shouldBypass(null));
            try (Response response = c.newCall(normalRequest()).execute()) {
                assertEquals("DASH", new JSONObject(response.body().string()).getJSONObject("data")
                        .getJSONArray("streams").getJSONObject(0).getString("format"));
            }
            assertEquals(2, t.calls.get()); t.assertClosed();
        } finally {
            release.countDown();
            try { background.get(5, TimeUnit.SECONDS); }
            finally { worker.shutdownNow(); }
        }
    }
}
