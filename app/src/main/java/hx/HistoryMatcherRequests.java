package hx;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/** Cancellable native catalog requests, without trailer fetching or DB work in an interceptor. */
final class HistoryMatcherRequests {
    static final class MetadataTag { private MetadataTag() {} }
    static final MetadataTag RAW_METADATA = new MetadataTag();

    static final class Operation {
        private final AtomicBoolean cancelled = new AtomicBoolean();
        private final Set<Call> calls = new HashSet<Call>();
        private final Set<CountDownLatch> waiters = new HashSet<CountDownLatch>();
        boolean isCancelled() { return cancelled.get(); }
        synchronized boolean register(Call call) {
            if (isCancelled()) { call.cancel(); return false; }
            calls.add(call); return true;
        }
        synchronized void finished(Call call) { calls.remove(call); }
        boolean await(CountDownLatch ready, long millis) throws InterruptedException {
            synchronized (this) {
                if (isCancelled() || millis <= 0) return false;
                waiters.add(ready);
            }
            try { return ready.await(millis, TimeUnit.MILLISECONDS) && !isCancelled(); }
            finally { synchronized (this) { waiters.remove(ready); } }
        }
        synchronized void cancel() {
            cancelled.set(true);
            for (Call call : calls) call.cancel();
            for (CountDownLatch ready : waiters) ready.countDown();
            calls.clear(); waiters.clear();
        }
    }

    static final class Budget {
        final Operation operation;
        private final long deadline;
        private volatile String lastFailure = "The catalog service did not return a usable response.";
        Budget(Operation operation, long millis) {
            this.operation = operation; deadline = System.nanoTime() + millis * 1000000L;
        }
        long remainingMillis() {
            return operation.isCancelled() || Thread.currentThread().isInterrupted() ? 0
                    : Math.max(0L, (deadline - System.nanoTime()) / 1000000L);
        }
        void failure(String route, String reason) {
            if (operation.isCancelled()) return;
            lastFailure = route + ": " + reason;
            // Deliberately exclude query text, response bodies, URLs, headers and credentials.
            try { android.util.Log.w("MovieBoxMatcher", lastFailure); } catch (Throwable ignored) {}
        }
        void failure(String route, Throwable error) {
            while (error instanceof InvocationTargetException && error.getCause() != null) error = error.getCause();
            if ("retrofit2.HttpException".equals(error.getClass().getName())) {
                try {
                    Object code = error.getClass().getMethod("code").invoke(error);
                    if (code instanceof Number) { failure(route, "HTTP " + ((Number) code).intValue()); return; }
                } catch (Exception ignored) {}
            }
            failure(route, error instanceof InterruptedIOException ? "request timed out"
                    : "request failed (" + error.getClass().getSimpleName() + ")");
        }
        String failureMessage() {
            return remainingMillis() <= 0 && !operation.isCancelled()
                    ? "Catalog request timed out. Tap Search to retry." : lastFailure + ". Tap Search to retry.";
        }
    }

    private HistoryMatcherRequests() {}

    static String namespace() {
        HttpUrl base = CloudFrontPlayInfoClient.getOrResolveBaseUrl();
        return base == null ? "" : base.toString() + "|" + CloudFrontPlayInfoClient.CLIENT_BUILD;
    }

    static RequestBody searchBody(String query, int type, boolean v2) throws Exception {
        return searchBody(query, type, v2, 1);
    }

    static RequestBody searchBody(String query, int type, boolean v2, int page) throws Exception {
        // Native Search v2 uses perPage=10; live Search v1 enforces perPage <= 20 ("LIMIT_EXCEED: Up to 20").
        JSONObject json = new JSONObject()
                .put("page", Math.max(1, page))
                .put("perPage", v2 ? 10 : 20)
                .put("keyword", query);
        if (!v2) json.put("subjectType", Math.max(0, type)).put("resultMode", 1);
        return RequestBody.create(MediaType.parse("application/json"), json.toString());
    }

    static String search(String query, int type, boolean v2, Budget budget) {
        return search(query, type, v2, 1, budget);
    }

    static String search(String query, int type, boolean v2, int page, Budget budget) {
        HistoryNativeSearch.Attempt nativeResult = page <= 1
                ? HistoryNativeSearch.search(query, type, v2, budget)
                : HistoryNativeSearch.search(query, type, v2, page, budget);
        if (nativeResult.available || budget.remainingMillis() <= 0) return nativeResult.raw;
        String route = v2 ? "Search v2" : "Search v1";
        try {
            HttpUrl base = CloudFrontPlayInfoClient.getOrResolveBaseUrl();
            if (base == null) { budget.failure(route, "API host is not ready"); return null; }
            HttpUrl url = base.newBuilder().encodedPath(v2 ? "/wefeed-mobile-bff/subject-api/search/v2"
                    : "/wefeed-mobile-bff/subject-api/search").query(null)
                    .addQueryParameter("host", v2 ? CloudFrontPlayInfoClient.getActiveHost() : CloudFrontPlayInfoClient.getActiveBaseUrlString()).build();
            return execute(new Request.Builder().url(url).post(searchBody(query, type, v2, page)), budget, route);
        } catch (Exception e) { budget.failure(route, e); return null; }
    }

    static String suggest(String query, Budget budget) {
        HttpUrl base = CloudFrontPlayInfoClient.getOrResolveBaseUrl();
        if (base == null) { budget.failure("Search suggestions", "API host is not ready"); return null; }
        HttpUrl url = base.newBuilder().encodedPath("/wefeed-mobile-bff/subject-api/search-suggest").query(null)
                .addQueryParameter("keyword", query).addQueryParameter("perPage", "24")
                .addQueryParameter("resultMode", "1").build();
        return execute(new Request.Builder().url(url).get(), budget, "Search suggestions");
    }

    static String metadata(String sid, int type, boolean resources, Budget budget) {
        HttpUrl base = CloudFrontPlayInfoClient.getOrResolveBaseUrl();
        if (base == null || sid == null || sid.isEmpty()) return null;
        HttpUrl.Builder url = base.newBuilder().query(null).encodedPath(resources
                ? "/wefeed-mobile-bff/subject-api/resource" : "/wefeed-mobile-bff/subject-api/get")
                .addQueryParameter("subjectId", sid);
        if (resources) url.addQueryParameter("se", type == 2 ? "1" : "0").addQueryParameter("ep", type == 2 ? "1" : "0");
        return execute(new Request.Builder().url(url.build()).get(), budget, resources ? "Catalog resources" : "Catalog details");
    }

    static boolean isMetadata(Request request) { return request.tag(MetadataTag.class) == RAW_METADATA; }
    static Request.Builder mark(Request.Builder builder) {
        // A typed tag preserves both Retrofit Invocation metadata and any native legacy tag.
        return builder.tag(MetadataTag.class, RAW_METADATA);
    }

    static OkHttpClient bounded(OkHttpClient client, Budget budget, long maximumMillis) {
        long remaining = Math.max(1L, Math.min(maximumMillis, budget.remainingMillis()));
        long call = client.callTimeoutMillis() > 0 ? Math.min(client.callTimeoutMillis(), remaining) : remaining;
        return client.newBuilder().connectTimeout(limit(client.connectTimeoutMillis(), remaining), TimeUnit.MILLISECONDS)
                .readTimeout(limit(client.readTimeoutMillis(), remaining), TimeUnit.MILLISECONDS)
                .writeTimeout(limit(client.writeTimeoutMillis(), remaining), TimeUnit.MILLISECONDS)
                .callTimeout(call, TimeUnit.MILLISECONDS).build();
    }
    private static long limit(int configured, long remaining) { return configured > 0 ? Math.min(configured, remaining) : remaining; }

    private static String execute(Request.Builder builder, Budget budget, String route) {
        if (budget.remainingMillis() <= 0) return null;
        OkHttpClient client = CloudFrontPlayInfoClient.getOrResolveHttpClient();
        if (client == null) { budget.failure(route, "native network client is not ready"); return null; }
        Call call = null;
        try {
            OkHttpClient bounded = bounded(client, budget, 12000L);
            Request request = mark(builder.header("X-Client-Build", CloudFrontPlayInfoClient.CLIENT_BUILD)).build();
            call = bounded.newCall(request);
            if (!budget.operation.register(call)) return null;
            Response response = call.execute();
            try {
                ResponseBody body = response.body();
                if (!response.isSuccessful()) { budget.failure(route, "HTTP " + response.code()); return null; }
                if (body == null) { budget.failure(route, "empty response"); return null; }
                if (body.contentLength() > 2 * 1024 * 1024) { budget.failure(route, "response exceeded size limit"); return null; }
                ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                InputStream in = body.byteStream(); byte[] buffer = new byte[8192]; int n;
                while ((n = in.read(buffer)) >= 0) {
                    if (budget.remainingMillis() <= 0) { call.cancel(); return null; }
                    if (bytes.size() + n > 2 * 1024 * 1024) { budget.failure(route, "response exceeded size limit"); return null; }
                    bytes.write(buffer, 0, n);
                }
                return budget.operation.isCancelled() ? null : bytes.toString("UTF-8");
            } finally { response.close(); }
        } catch (Exception e) { budget.failure(route, e); return null; }
        finally { if (call != null) budget.operation.finished(call); }
    }
}
