package hx;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/** The actual yq.g search service, with its converters and only this operation's calls. */
final class HistoryNativeSearch {
    static final class Attempt {
        final boolean available;
        final String raw;
        Attempt(boolean available, String raw) { this.available = available; this.raw = raw; }
    }

    private HistoryNativeSearch() {}

    static Attempt search(String query, int type, boolean v2, HistoryMatcherRequests.Budget budget) {
        return search(query, type, v2, 1, budget);
    }

    static Attempt search(String query, int type, boolean v2, int page, HistoryMatcherRequests.Budget budget) {
        String route = v2 ? "Native search v2" : "Native search v1";
        OwnedCalls calls = null;
        boolean invoked = false;
        try {
            if (budget.remainingMillis() <= 0) return new Attempt(true, null);
            OkHttpClient client = CloudFrontPlayInfoClient.getOrResolveHttpClient();
            if (client == null) return new Attempt(false, null);
            Class<?> managerClass = Class.forName("zg.c");
            Object lazy = field(managerClass, "f").get(null);
            Method getValue = lazy.getClass().getMethod("getValue");
            getValue.setAccessible(true);
            Object manager = getValue.invoke(lazy);
            Object original = field(managerClass, "c").get(manager);
            if (original == null) return new Attempt(false, null);

            // Preserve the native dynamic-host, gateway signing, converters, call adapters and
            // callback executor. Never swap the shared Retrofit factory or cancel its dispatcher.
            calls = new OwnedCalls(HistoryMatcherRequests.bounded(client, budget, 40000L), budget.operation);
            Object retrofit = copyWithCalls(original, calls);
            Class<?> apiClass = Class.forName("yq.g");
            Method create = retrofit.getClass().getDeclaredMethod("b", Class.class);
            create.setAccessible(true);
            Object api = create.invoke(retrofit, apiClass);
            Method search = apiClass.getDeclaredMethod(v2 ? "c" : "e", String.class,
                    RequestBody.class, Continuation.class);
            search.setAccessible(true);
            Object suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.f();
            invoked = true;
            Object dto = await(search, api, new Object[]{v2 ? CloudFrontPlayInfoClient.getActiveHost()
                    : CloudFrontPlayInfoClient.getActiveBaseUrlString(), HistoryMatcherRequests.searchBody(query, type, v2, page)},
                    suspended, budget);
            if (dto == null) {
                if (!budget.operation.isCancelled()) budget.failure(route, "request did not finish");
                return new Attempt(true, null);
            }
            if ("kotlin.Result$Failure".equals(dto.getClass().getName())) {
                Object error = field(dto.getClass(), "exception").get(dto);
                if (error instanceof Throwable) budget.failure(route, (Throwable) error);
                else budget.failure(route, "native service error");
                return new Attempt(true, null);
            }
            return new Attempt(true, new com.google.gson.Gson().toJson(dto));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return new Attempt(true, null);
        } catch (Exception e) {
            budget.failure(route, e);
            return new Attempt(invoked, null);
        } catch (LinkageError e) {
            // An incompatible/missing native API can use the signed HTTP path, not a plain client.
            budget.failure(route, "native API unavailable");
            return new Attempt(invoked, null);
        } finally {
            if (calls != null) calls.close();
        }
    }

    /** This constructor and fields are verified against the original classes9.dex in tests. */
    static Object copyWithCalls(Object original, Call.Factory calls) throws Exception {
        Class<?> cls = original.getClass();
        Constructor<?> constructor = cls.getDeclaredConstructor(Call.Factory.class, HttpUrl.class,
                List.class, int.class, List.class, int.class, Executor.class, boolean.class);
        constructor.setAccessible(true);
        return constructor.newInstance(calls, field(cls, "c").get(original), field(cls, "d").get(original),
                field(cls, "e").get(original), field(cls, "f").get(original), field(cls, "g").get(original),
                field(cls, "h").get(original), field(cls, "i").get(original));
    }

    private static Field field(Class<?> cls, String name) throws Exception {
        Field f = cls.getDeclaredField(name); f.setAccessible(true); return f;
    }

    static Object await(Method method, Object api, Object[] prefix, Object suspended,
            HistoryMatcherRequests.Budget budget) throws Exception {
        final Object[] result = new Object[1];
        final CountDownLatch ready = new CountDownLatch(1);
        Continuation<Object> continuation = new Continuation<Object>() {
            @Override public CoroutineContext getContext() { return EmptyCoroutineContext.INSTANCE; }
            @Override public void resumeWith(Object value) { result[0] = value; ready.countDown(); }
        };
        Object[] args = new Object[prefix.length + 1];
        System.arraycopy(prefix, 0, args, 0, prefix.length);
        args[prefix.length] = continuation;
        Object direct = method.invoke(api, args);
        if (budget.operation.isCancelled()) return null;
        if (direct != suspended) return direct;
        return budget.operation.await(ready, budget.remainingMillis()) && !budget.operation.isCancelled()
                ? result[0] : null;
    }

    /** A late callback/newCall cannot escape cancellation after a search is superseded. */
    static final class OwnedCalls implements Call.Factory {
        private final Call.Factory delegate;
        private final HistoryMatcherRequests.Operation operation;
        private final List<Call> calls = new ArrayList<Call>();
        private boolean closed;
        OwnedCalls(Call.Factory delegate, HistoryMatcherRequests.Operation operation) {
            this.delegate = delegate; this.operation = operation;
        }
        @Override public synchronized Call newCall(Request request) {
            Call call = delegate.newCall(HistoryMatcherRequests.mark(request.newBuilder()).build());
            if (closed) { call.cancel(); return call; }
            if (operation.register(call)) calls.add(call);
            return call;
        }
        synchronized void close() {
            closed = true;
            for (Call call : calls) { call.cancel(); operation.finished(call); }
            calls.clear();
        }
    }
}
