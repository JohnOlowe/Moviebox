package hx;

import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import kotlin.coroutines.Continuation;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

import static org.junit.Assert.*;

/** Host fixture for the scoped native bridge; the actual obfuscated API is also checked in DEX. */
public class HistoryNativeSearchTest {
    private static final Object SUSPENDED = new Object();
    private static final Executor DIRECT = new Executor() { @Override public void execute(Runnable r) { r.run(); } };

    public static final class RetrofitFixture {
        final Call.Factory b;
        final HttpUrl c;
        final List<Object> d, f;
        final int e, g;
        final Executor h;
        final boolean i;
        RetrofitFixture(Call.Factory factory, HttpUrl url, List<Object> converters, int converterCount,
                List<Object> adapters, int adapterCount, Executor callback, boolean validate) {
            b = factory; c = url; d = converters; e = converterCount; f = adapters; g = adapterCount; h = callback; i = validate;
        }
        public Object c(String host, RequestBody body, final Continuation<Object> continuation) {
            Request request = new Request.Builder().url(c.resolve("/wefeed-mobile-bff/subject-api/search/v2")
                    .newBuilder().addQueryParameter("host", host).build()).post(body).tag("native legacy tag").build();
            b.newCall(request).enqueue(new Callback() {
                @Override public void onFailure(Call call, IOException error) { continuation.resumeWith(error); }
                @Override public void onResponse(Call call, Response response) throws IOException {
                    try { continuation.resumeWith(response.body().string()); }
                    finally { response.close(); }
                }
            });
            return SUSPENDED;
        }
    }

    private static RetrofitFixture fixture(Call.Factory calls, String url) {
        return new RetrofitFixture(calls, HttpUrl.parse(url), Arrays.<Object>asList(new Object(), new Object()), 1,
                Arrays.<Object>asList(new Object()), 2, DIRECT, true);
    }
    private static Method searchMethod() throws Exception {
        return RetrofitFixture.class.getDeclaredMethod("c", String.class, RequestBody.class, Continuation.class);
    }

    @Test public void cloneRetainsNativeConfigurationWithoutChangingGlobalClient() throws Exception {
        OkHttpClient client = new OkHttpClient();
        HistoryMatcherRequests.Operation operation = new HistoryMatcherRequests.Operation();
        HistoryNativeSearch.OwnedCalls owned = new HistoryNativeSearch.OwnedCalls(client, operation);
        RetrofitFixture original = fixture(client, "https://native.example.test/");
        RetrofitFixture copy = (RetrofitFixture) HistoryNativeSearch.copyWithCalls(original, owned);
        assertNotSame(original, copy); assertSame(client, original.b); assertSame(owned, copy.b);
        assertSame(original.c, copy.c); assertSame(original.d, copy.d); assertEquals(original.e, copy.e);
        assertSame(original.f, copy.f); assertEquals(original.g, copy.g); assertSame(original.h, copy.h); assertEquals(original.i, copy.i);
        owned.close();
    }

    @Test public void ownedCallKeepsNativeTagsAndNeverCancelsOtherCalls() {
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder().url("https://native.example.test/").tag("legacy")
                .tag(Integer.class, 71).build();
        Call ordinary = client.newCall(request);
        HistoryMatcherRequests.Operation operation = new HistoryMatcherRequests.Operation();
        HistoryNativeSearch.OwnedCalls owned = new HistoryNativeSearch.OwnedCalls(client, operation);
        Call search = owned.newCall(request);
        assertTrue(HistoryMatcherRequests.isMetadata(search.request()));
        assertEquals("legacy", search.request().tag()); assertEquals(Integer.valueOf(71), search.request().tag(Integer.class));
        operation.cancel();
        assertTrue(search.isCanceled()); assertFalse(ordinary.isCanceled());
        owned.close();
        assertTrue(owned.newCall(request).isCanceled()); assertFalse(ordinary.isCanceled());
    }

    @Test public void nativeConfiguredAsyncPathSendsRealHttpAndResumesWithTheBody() throws Exception {
        final AtomicReference<String> seen = new AtomicReference<String>();
        final AtomicReference<Throwable> serverError = new AtomicReference<Throwable>();
        final ServerSocket server = new ServerSocket(0);
        final String raw = "{\"code\":0,\"data\":{\"results\":[]}}";
        Thread responder = new Thread(new Runnable() {
            @Override public void run() {
                try (Socket socket = server.accept()) {
                    socket.setSoTimeout(3000);
                    InputStream in = socket.getInputStream(); ByteArrayOutputStream header = new ByteArrayOutputStream();
                    int value;
                    while ((value = in.read()) >= 0) {
                        header.write(value);
                        if (header.toString("UTF-8").endsWith("\r\n\r\n")) break;
                    }
                    String headers = header.toString("UTF-8");
                    assertTrue(headers.startsWith("POST /wefeed-mobile-bff/subject-api/search/v2?host="));
                    assertTrue(headers.contains("X-Fixture-Native-Signing: retained"));
                    int length = -1;
                    for (String line : headers.split("\r\n")) {
                        if (line.toLowerCase(java.util.Locale.ROOT).startsWith("content-length:")) length = Integer.parseInt(line.substring(15).trim());
                    }
                    assertTrue(length > 0); byte[] body = new byte[length]; int read = 0, count;
                    while (read < length && (count = in.read(body, read, length - read)) > 0) read += count;
                    assertEquals(length, read); seen.set(new String(body, StandardCharsets.UTF_8));
                    byte[] bytes = raw.getBytes(StandardCharsets.UTF_8);
                    OutputStream out = socket.getOutputStream();
                    out.write(("HTTP/1.1 200 OK\r\nContent-Type: application/json\r\nContent-Length: " + bytes.length
                            + "\r\nConnection: close\r\n\r\n").getBytes(StandardCharsets.US_ASCII));
                    out.write(bytes); out.flush();
                } catch (Throwable error) { serverError.set(error); }
            }
        }, "native-search-fixture");
        responder.setDaemon(true); responder.start();
        OkHttpClient client = new OkHttpClient.Builder().addInterceptor(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException {
                assertTrue(HistoryMatcherRequests.isMetadata(chain.request()));
                assertEquals("native legacy tag", chain.request().tag());
                return chain.proceed(chain.request().newBuilder().header("X-Fixture-Native-Signing", "retained").build());
            }
        }).build();
        HistoryMatcherRequests.Operation operation = new HistoryMatcherRequests.Operation();
        HistoryMatcherRequests.Budget budget = new HistoryMatcherRequests.Budget(operation, 3000L);
        HistoryNativeSearch.OwnedCalls owned = new HistoryNativeSearch.OwnedCalls(HistoryMatcherRequests.bounded(client, budget, 40000L), operation);
        try {
            RetrofitFixture original = fixture(client, "http://127.0.0.1:" + server.getLocalPort() + "/");
            RetrofitFixture copy = (RetrofitFixture) HistoryNativeSearch.copyWithCalls(original, owned);
            Object result = HistoryNativeSearch.await(searchMethod(), copy, new Object[]{"native.example.test",
                    HistoryMatcherRequests.searchBody("Measure of Revenge", 0, true)}, SUSPENDED, budget);
            assertEquals(raw, result);
            JSONObject request = new JSONObject(seen.get());
            assertEquals(10, request.getInt("perPage")); assertEquals(1, request.getInt("page"));
            assertEquals("Measure of Revenge", request.getString("keyword"));
            assertFalse(request.has("subjectType")); assertFalse(request.has("tabId"));
        } finally {
            owned.close(); server.close(); responder.join(3000L);
            client.dispatcher().executorService().shutdownNow(); client.connectionPool().evictAll();
        }
        if (serverError.get() != null) throw new AssertionError(serverError.get());
    }

    public static final class SuspendedFixture {
        final CountDownLatch started = new CountDownLatch(1);
        Continuation<Object> continuation;
        public Object c(Continuation<Object> continuation) { this.continuation = continuation; started.countDown(); return SUSPENDED; }
        public Object immediate(Continuation<Object> continuation) { return "ready"; }
    }

    @Test public void cancellationWakesNativeCoroutineWaitWithoutWaitingForDeadline() throws Exception {
        final SuspendedFixture api = new SuspendedFixture();
        final HistoryMatcherRequests.Operation operation = new HistoryMatcherRequests.Operation();
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            Future<Object> future = executor.submit(new Callable<Object>() {
                @Override public Object call() throws Exception {
                    return HistoryNativeSearch.await(SuspendedFixture.class.getDeclaredMethod("c", Continuation.class), api,
                            new Object[0], SUSPENDED, new HistoryMatcherRequests.Budget(operation, 45000L));
                }
            });
            assertTrue(api.started.await(2, TimeUnit.SECONDS)); operation.cancel();
            assertNull(future.get(1, TimeUnit.SECONDS));
            api.continuation.resumeWith("stale result"); // callback after close cannot publish a result
            assertTrue(operation.isCancelled());
        } finally { executor.shutdownNow(); }
    }

    @Test public void synchronousNativeResultHasNoArtificialWait() throws Exception {
        Object result = HistoryNativeSearch.await(SuspendedFixture.class.getDeclaredMethod("immediate", Continuation.class),
                new SuspendedFixture(), new Object[0], SUSPENDED,
                new HistoryMatcherRequests.Budget(new HistoryMatcherRequests.Operation(), 1000L));
        assertEquals("ready", result);
    }

    @Test public void nativeWaitIsBoundedEvenIfServiceNeverResumes() throws Exception {
        assertNull(HistoryNativeSearch.await(SuspendedFixture.class.getDeclaredMethod("c", Continuation.class), new SuspendedFixture(),
                new Object[0], SUSPENDED, new HistoryMatcherRequests.Budget(new HistoryMatcherRequests.Operation(), 5L)));
    }

    @Test public void nativeTimeoutsArePreservedUnlessOverallBudgetIsSmaller() {
        OkHttpClient original = new OkHttpClient.Builder().connectTimeout(40, TimeUnit.SECONDS)
                .readTimeout(20, TimeUnit.SECONDS).writeTimeout(20, TimeUnit.SECONDS).callTimeout(40, TimeUnit.SECONDS).build();
        OkHttpClient bounded = HistoryMatcherRequests.bounded(original,
                new HistoryMatcherRequests.Budget(new HistoryMatcherRequests.Operation(), 45000L), 40000L);
        assertEquals(40000, bounded.connectTimeoutMillis()); assertEquals(20000, bounded.readTimeoutMillis());
        assertEquals(40000, bounded.callTimeoutMillis()); assertEquals(40000, original.connectTimeoutMillis());
        OkHttpClient shortCall = HistoryMatcherRequests.bounded(original,
                new HistoryMatcherRequests.Budget(new HistoryMatcherRequests.Operation(), 250L), 40000L);
        assertTrue(shortCall.callTimeoutMillis() <= 250); assertTrue(shortCall.connectTimeoutMillis() <= 250);
    }
}
