package hx;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/** Coalesced local I/O, independent of database repair, catalog work and Android UI lifetime. */
final class HistoryLoadGate {
    interface Loader { boolean load(); }
    interface Listener { void complete(boolean ready); }
    private boolean ready, loading;
    private final List<Listener> listeners = new ArrayList<Listener>();

    void load(Executor executor, final Loader loader, Listener listener) {
        boolean alreadyReady;
        synchronized (this) {
            alreadyReady = ready;
            if (!alreadyReady) {
                if (listener != null) listeners.add(listener);
                if (loading) return;
                loading = true;
            }
        }
        if (alreadyReady) { notifyListener(listener, true); return; }
        try {
            executor.execute(new Runnable() {
                @Override public void run() {
                    boolean loaded = false;
                    try { loaded = loader.load(); }
                    catch (RuntimeException ignored) {}
                    finally { finish(loaded); }
                }
            });
        } catch (RuntimeException e) { finish(false); }
    }

    private void finish(boolean loaded) {
        List<Listener> callbacks;
        synchronized (this) {
            ready = loaded;
            loading = false; // missing context / failed preferences / rejected executor can retry
            callbacks = new ArrayList<Listener>(listeners);
            listeners.clear();
        }
        for (Listener listener : callbacks) notifyListener(listener, loaded);
    }
    private static void notifyListener(Listener listener, boolean ready) {
        if (listener != null) {
            try { listener.complete(ready); } catch (RuntimeException ignored) {}
        }
    }
}
