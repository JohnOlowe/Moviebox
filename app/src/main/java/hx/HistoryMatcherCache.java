package hx;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/** Small expiring LRU with same-key request coalescing. No UI or networking while locked. */
final class HistoryMatcherCache<T> {
    interface Clock { long now(); }
    private static final Clock CLOCK = new Clock() {
        @Override public long now() { return System.nanoTime() / 1000000L; }
    };
    private static final class Value<T> {
        final T value; final long time;
        Value(T value, long time) { this.value = value; this.time = time; }
    }
    private final int limit;
    private final long ttl;
    private final Clock clock;
    private final Map<String, Value<T>> values = new LinkedHashMap<String, Value<T>>(16, 0.75f, true);
    private final Map<String, FutureTask<T>> pending = new HashMap<String, FutureTask<T>>();

    HistoryMatcherCache(int limit, long ttl) { this(limit, ttl, CLOCK); }
    HistoryMatcherCache(int limit, long ttl, Clock clock) {
        this.limit = limit; this.ttl = ttl; this.clock = clock;
    }
    synchronized T get(String key) {
        Value<T> found = values.get(key);
        if (found == null) return null;
        if (clock.now() - found.time >= ttl) { values.remove(key); return null; }
        return found.value;
    }
    synchronized void put(String key, T value) {
        if (value == null) return;
        values.put(key, new Value<T>(value, clock.now()));
        while (values.size() > limit) values.remove(values.keySet().iterator().next());
    }
    synchronized void invalidate(String key) { values.remove(key); }
    synchronized void clear() { values.clear(); }

    T getOrLoad(final String key, final Callable<T> loader) {
        FutureTask<T> task;
        boolean owner = false;
        synchronized (this) {
            T cached = get(key);
            if (cached != null) return cached;
            task = pending.get(key);
            if (task == null) {
                task = new FutureTask<T>(loader); pending.put(key, task); owner = true;
            }
        }
        try {
            if (owner) task.run();
            T value = task.get();
            if (owner) put(key, value); // failures/null are never cached as an empty catalog
            return value;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); return null; // don't cancel another view's shared load
        } catch (ExecutionException e) { return null; }
        finally { if (owner) synchronized (this) { if (pending.get(key) == task) pending.remove(key); } }
    }
}
