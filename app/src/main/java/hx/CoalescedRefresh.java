package hx;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/** One queued main-thread notification for any burst; no delay in the first notification. */
final class CoalescedRefresh {
    private final AtomicBoolean queued = new AtomicBoolean();
    private final Executor executor;
    private final Runnable action;
    CoalescedRefresh(Executor executor, Runnable action) { this.executor = executor; this.action = action; }
    void request() {
        if (!queued.compareAndSet(false, true)) return;
        try {
            executor.execute(new Runnable() {
                @Override public void run() { queued.set(false); action.run(); }
            });
        } catch (RuntimeException e) { queued.set(false); }
    }
}
