package hx;

import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/** One native coroutine per view-model/list, plus one coalesced follow-up, not a queue of reloads. */
final class NativeListLoadScheduler {
    interface Completion { void complete(boolean successful); }
    interface Launcher { void start(Object owner, int kind, boolean fromDb, Completion completion) throws Exception; }
    private static final int KINDS = 3;
    private static final class Owner {
        final WeakReference<Object> reference;
        final Load[] loads = new Load[KINDS];
        Owner(Object value) { reference = new WeakReference<Object>(value); }
    }
    private static final class Load {
        final Owner owner;
        final int kind;
        boolean fromDb, started, dirty, forceNext;
        Load(Owner owner, int kind, boolean fromDb) { this.owner = owner; this.kind = kind; this.fromDb = fromDb; }
    }
    private final Map<Object, Owner> owners = new WeakHashMap<Object, Owner>();
    private final Launcher launcher;
    private final Executor followUps;

    NativeListLoadScheduler(Launcher launcher, Executor followUps) { this.launcher = launcher; this.followUps = followUps; }

    void request(Object owner, int kind, boolean fromDb) {
        if (owner == null) return;
        if (kind < 0 || kind >= KINDS) throw new IllegalArgumentException("Unknown native list kind");
        Load next;
        synchronized (this) {
            Owner state = owners.get(owner);
            if (state == null) { state = new Owner(owner); owners.put(owner, state); }
            Load active = state.loads[kind];
            if (active != null) {
                if (!active.started) active.fromDb |= fromDb;
                else { active.dirty = true; active.forceNext |= fromDb; }
                return;
            }
            next = new Load(state, kind, fromDb); state.loads[kind] = next;
        }
        launch(next); // first load has no timer or artificial wait
    }

    private void launch(final Load load) {
        Object owner;
        boolean fromDb;
        synchronized (this) {
            if (load.owner.loads[load.kind] != load || load.started) return;
            load.started = true;
            owner = load.owner.reference.get(); fromDb = load.fromDb;
        }
        if (owner == null) { finish(load, false); return; }
        try {
            launcher.start(owner, load.kind, fromDb, new Completion() {
                @Override public void complete(boolean successful) { finish(load, successful); }
            });
        } catch (Exception e) { finish(load, false); }
    }

    private void finish(Load load, boolean successful) {
        final Load next;
        synchronized (this) {
            if (load.owner.loads[load.kind] != load) return; // duplicate/late completion
            if (successful && load.dirty && load.owner.reference.get() != null) {
                next = new Load(load.owner, load.kind, load.forceNext);
            } else next = null; // do not relaunch cancelled/failed work on a destroyed view-model
            load.owner.loads[load.kind] = next;
        }
        if (next != null) {
            try {
                // Post, rather than recursively launch from an already-completed Kotlin Job.
                followUps.execute(new Runnable() { @Override public void run() { launch(next); } });
            } catch (RuntimeException e) { finish(next, false); }
        }
    }
}
