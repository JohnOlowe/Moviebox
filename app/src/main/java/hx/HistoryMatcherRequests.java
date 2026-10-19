package hx;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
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

/** Bounded foreground catalog requests, without trailer fetching or native DB work in an interceptor. */
final class HistoryMatcherRequests {
    static final Object RAW_METADATA = new Object();

    static final class Operation {
        private final AtomicBoolean cancelled = new AtomicBoolean();
        private final Set<Call> calls = new HashSet<Call>();
        boolean isCancelled() { return cancelled.get(); }
        synchronized boolean register(Call call) {
            if (isCancelled()) { call.cancel(); return false; }
            calls.add(call); return true;
        }
        synchronized void finished(Call call) { calls.remove(call); }
        synchronized void cancel() {
            cancelled.set(true);
            for (Call call : calls) call.cancel();
            calls.clear();
        }
    }

    static final class Budget {
        final Operation operation;
        private final long deadline;
        Budget(Operation operation, long millis) {
            this.operation = operation; deadline = System.nanoTime() + millis * 1000000L;
        }
        long remainingMillis() {
            return operation.isCancelled() || Thread.currentThread().isInterrupted() ? 0
                    : Math.max(0L, (deadline - System.nanoTime()) / 1000000L);
        }
    }

    private HistoryMatcherRequests() {}

    static String namespace() {
        HttpUrl base = CloudFrontPlayInfoClient.getOrResolveBaseUrl();
        return base == null ? "" : base.toString() + "|" + CloudFrontPlayInfoClient.CLIENT_BUILD;
    }

    static String search(String query, int type, boolean v2, Budget budget) {
        try {
            JSONObject json = new JSONObject().put("keyword", query).put("page", 1).put("perPage", 24);
            if (!v2) json.put("subjectType", type).put("resultMode", 1);
            HttpUrl base = CloudFrontPlayInfoClient.getOrResolveBaseUrl();
            if (base == null) return null;
            HttpUrl url = base.newBuilder().encodedPath(v2 ? "/wefeed-mobile-bff/subject-api/search/v2"
                    : "/wefeed-mobile-bff/subject-api/search").query(null)
                    .addQueryParameter("host", v2 ? CloudFrontPlayInfoClient.getActiveHost() : CloudFrontPlayInfoClient.getActiveBaseUrlString()).build();
            return execute(new Request.Builder().url(url).post(RequestBody.create(MediaType.parse("application/json"), json.toString())), budget);
        } catch (Exception e) { return null; }
    }

    static String metadata(String sid, int type, boolean resources, Budget budget) {
        HttpUrl base = CloudFrontPlayInfoClient.getOrResolveBaseUrl();
        if (base == null || sid == null || sid.isEmpty()) return null;
        HttpUrl.Builder url = base.newBuilder().query(null).encodedPath(resources
                ? "/wefeed-mobile-bff/subject-api/resource" : "/wefeed-mobile-bff/subject-api/get")
                .addQueryParameter("subjectId", sid);
        if (resources) url.addQueryParameter("se", type == 2 ? "1" : "0").addQueryParameter("ep", type == 2 ? "1" : "0");
        return execute(new Request.Builder().url(url.build()).get(), budget);
    }

    private static String execute(Request.Builder builder, Budget budget) {
        long remaining = budget.remainingMillis();
        if (remaining <= 0) return null;
        OkHttpClient client = CloudFrontPlayInfoClient.getOrResolveHttpClient();
        if (client == null) return null;
        Call call = null;
        try {
            OkHttpClient bounded = client.newBuilder().connectTimeout(Math.min(4000, remaining), TimeUnit.MILLISECONDS)
                    .readTimeout(Math.min(7000, remaining), TimeUnit.MILLISECONDS)
                    .callTimeout(Math.min(8000, remaining), TimeUnit.MILLISECONDS).build();
            Request request = builder.header("X-Client-Build", CloudFrontPlayInfoClient.CLIENT_BUILD)
                    .tag(RAW_METADATA).build();
            call = bounded.newCall(request);
            if (!budget.operation.register(call)) return null;
            Response response = call.execute();
            try {
                ResponseBody body = response.body();
                if (!response.isSuccessful() || body == null || body.contentLength() > 2 * 1024 * 1024) return null;
                ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                InputStream in = body.byteStream(); byte[] buffer = new byte[8192]; int n;
                while ((n = in.read(buffer)) >= 0) {
                    if (budget.remainingMillis() <= 0 || bytes.size() + n > 2 * 1024 * 1024) return null;
                    bytes.write(buffer, 0, n);
                }
                return budget.operation.isCancelled() ? null : bytes.toString("UTF-8");
            } finally { response.close(); }
        } catch (Exception e) { return null; }
        finally { if (call != null) budget.operation.finished(call); }
    }
}
