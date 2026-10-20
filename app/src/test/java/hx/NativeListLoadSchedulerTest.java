package hx;

import org.junit.Test;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.Assert.*;

/** Also run in a 64 MiB JVM: duplicate list snapshots must not exhaust memory. */
public class NativeListLoadSchedulerTest {
    private static final class Queue implements Executor {
        final ArrayDeque<Runnable> tasks = new ArrayDeque<Runnable>();
        @Override public synchronized void execute(Runnable task) { tasks.add(task); }
        synchronized int size() { return tasks.size(); }
        void runOne() { Runnable task; synchronized(this) { task = tasks.poll(); } if (task != null) task.run(); }
    }
    private static final class Work {
        final int kind; final boolean force; final NativeListLoadScheduler.Completion completion;
        final byte[] snapshot;
        Work(int kind, boolean force, NativeListLoadScheduler.Completion completion, int bytes) {
            this.kind = kind; this.force = force; this.completion = completion; snapshot = new byte[bytes];
        }
    }
    private static final class Loader implements NativeListLoadScheduler.Launcher {
        final List<Work> work = new ArrayList<Work>();
        boolean fail; int bytes;
        @Override public synchronized void start(Object owner, int kind, boolean force, NativeListLoadScheduler.Completion callback) {
            if (fail) throw new IllegalStateException("fixture launch failure");
            work.add(new Work(kind, force, callback, bytes));
        }
    }

    @Test public void firstLoadStartsImmediatelyAndRepeatedRequestsCoalesce() {
        Loader loader = new Loader(); Queue queue = new Queue(); Object owner = new Object();
        NativeListLoadScheduler gate = new NativeListLoadScheduler(loader, queue);
        gate.request(owner, 0, false);
        for (int i = 0; i < 10000; i++) gate.request(owner, 0, false);
        assertEquals(1, loader.work.size()); assertEquals(0, queue.size());
        loader.work.get(0).completion.complete(true); assertEquals(1, queue.size());
        queue.runOne(); assertEquals(2, loader.work.size());
        loader.work.get(1).completion.complete(true); assertEquals(0, queue.size());
    }

    @Test public void explicitDatabaseRefreshIsNotLostAmongCachedRefreshes() {
        Loader loader = new Loader(); Queue queue = new Queue(); Object owner = new Object();
        NativeListLoadScheduler gate = new NativeListLoadScheduler(loader, queue);
        gate.request(owner, 0, false); gate.request(owner, 0, true); gate.request(owner, 0, false);
        loader.work.get(0).completion.complete(true); queue.runOne();
        assertTrue(loader.work.get(1).force);
    }

    @Test public void requestsWhileFollowUpIsQueuedJoinThatLoad() {
        Loader loader = new Loader(); Queue queue = new Queue(); Object owner = new Object();
        NativeListLoadScheduler gate = new NativeListLoadScheduler(loader, queue);
        gate.request(owner, 0, false); gate.request(owner, 0, false);
        loader.work.get(0).completion.complete(true);
        for (int i = 0; i < 1000; i++) gate.request(owner, 0, true);
        queue.runOne(); assertEquals(2, loader.work.size()); assertTrue(loader.work.get(1).force);
        loader.work.get(1).completion.complete(true); assertEquals(0, queue.size());
    }

    @Test public void differentViewsAndListKindsDoNotBlockEachOther() {
        Loader loader = new Loader(); Queue queue = new Queue(); Object a = new Object(), b = new Object();
        NativeListLoadScheduler gate = new NativeListLoadScheduler(loader, queue);
        gate.request(a, 0, false); gate.request(a, 1, false); gate.request(a, 2, false); gate.request(b, 0, false);
        assertEquals(4, loader.work.size()); assertEquals(0, queue.size());
    }

    @Test public void cancelledOrFailedJobDoesNotRelaunchButCanBeRetriedExplicitly() {
        Loader loader = new Loader(); Queue queue = new Queue(); Object owner = new Object();
        NativeListLoadScheduler gate = new NativeListLoadScheduler(loader, queue);
        gate.request(owner, 0, false); gate.request(owner, 0, true);
        loader.work.get(0).completion.complete(false); assertEquals(0, queue.size());
        gate.request(owner, 0, false); assertEquals(2, loader.work.size());
    }

    @Test public void staleCompletionCannotReleaseOrDuplicateTheCurrentJob() {
        Loader loader = new Loader(); Queue queue = new Queue(); Object owner = new Object();
        NativeListLoadScheduler gate = new NativeListLoadScheduler(loader, queue);
        gate.request(owner, 0, false); gate.request(owner, 0, true);
        NativeListLoadScheduler.Completion old = loader.work.get(0).completion;
        old.complete(true); queue.runOne(); old.complete(true); old.complete(false);
        assertEquals(0, queue.size()); assertEquals(2, loader.work.size());
        gate.request(owner, 0, false); assertEquals(2, loader.work.size());
        loader.work.get(1).completion.complete(true); assertEquals(1, queue.size());
    }

    @Test public void launchFailureAndRejectedFollowUpDoNotLatchTheOwner() {
        Loader loader = new Loader(); Queue queue = new Queue(); Object owner = new Object();
        NativeListLoadScheduler gate = new NativeListLoadScheduler(loader, queue);
        loader.fail = true; gate.request(owner, 0, false);
        loader.fail = false; gate.request(owner, 0, false); assertEquals(1, loader.work.size());
        gate = new NativeListLoadScheduler(loader, new Executor() {
            @Override public void execute(Runnable r) { throw new RejectedExecutionException(); }
        });
        gate.request(owner, 1, false); gate.request(owner, 1, false);
        loader.work.get(1).completion.complete(true);
        gate.request(owner, 1, false); assertEquals(3, loader.work.size());
    }

    @Test public void alreadyCompletedJobDoesNotWaitForATimer() {
        final AtomicInteger starts = new AtomicInteger(); Queue queue = new Queue(); Object owner = new Object();
        NativeListLoadScheduler gate = new NativeListLoadScheduler(new NativeListLoadScheduler.Launcher() {
            @Override public void start(Object owner, int kind, boolean db, NativeListLoadScheduler.Completion callback) {
                starts.incrementAndGet(); callback.complete(true);
            }
        }, queue);
        gate.request(owner, 0, false); gate.request(owner, 0, false);
        assertEquals(2, starts.get()); assertEquals(0, queue.size());
    }

    @Test public void collectedOwnerIsNotRetainedOrRelaunchedByTheRegistry() throws Exception {
        Loader loader = new Loader(); Queue queue = new Queue(); Object owner = new Object();
        NativeListLoadScheduler gate = new NativeListLoadScheduler(loader, queue);
        gate.request(owner, 0, false); gate.request(owner, 0, true);
        Field owners = NativeListLoadScheduler.class.getDeclaredField("owners"); owners.setAccessible(true);
        Object state = ((Map<?, ?>) owners.get(gate)).get(owner);
        Field reference = state.getClass().getDeclaredField("reference"); reference.setAccessible(true);
        ((WeakReference<?>) reference.get(state)).clear(); // deterministic collection/lifetime simulation
        loader.work.get(0).completion.complete(true); assertEquals(0, queue.size());
    }

    @Test public void concurrentRequestStormStillStartsOnlyOneJob() throws Exception {
        final Loader loader = new Loader(); Queue queue = new Queue(); final Object owner = new Object();
        final NativeListLoadScheduler gate = new NativeListLoadScheduler(loader, queue);
        ExecutorService workers = Executors.newFixedThreadPool(8); final CountDownLatch done = new CountDownLatch(8);
        try {
            for (int n = 0; n < 8; n++) workers.execute(new Runnable() {
                @Override public void run() { for (int i = 0; i < 2000; i++) gate.request(owner, 0, false); done.countDown(); }
            });
            assertTrue(done.await(5, TimeUnit.SECONDS)); assertEquals(1, loader.work.size());
        } finally { workers.shutdownNow(); }
    }

    @Test public void reloadBurstKeepsSnapshotMemoryBounded() throws Exception {
        Loader loader = new Loader(); loader.bytes = 1024 * 1024;
        Queue queue = new Queue(); Object owner = new Object();
        NativeListLoadScheduler gate = new NativeListLoadScheduler(loader, queue);
        boolean ungated = Boolean.getBoolean("moviebox.test.ungated");
        for (int i = 0; i < 1000; i++) {
            if (ungated) loader.start(owner, 0, false, new NativeListLoadScheduler.Completion() { @Override public void complete(boolean ok) {} });
            else gate.request(owner, 0, false);
        }
        assertEquals(1, loader.work.size());
        loader.work.get(0).completion.complete(true); queue.runOne();
        assertEquals(2, loader.work.size()); // 2 MiB total in the fixture, not 1 GiB of duplicate snapshots
    }

    @Test public void refreshBurstsPostOneNotificationAndRecoverAfterRejection() {
        Queue queue = new Queue(); final AtomicInteger notifications = new AtomicInteger();
        Runnable action = new Runnable() { @Override public void run() { notifications.incrementAndGet(); } };
        CoalescedRefresh refresh = new CoalescedRefresh(queue, action);
        for (int i = 0; i < 10000; i++) refresh.request();
        assertEquals(1, queue.size()); queue.runOne(); assertEquals(1, notifications.get());
        refresh.request(); queue.runOne(); assertEquals(2, notifications.get());
        final AtomicInteger posts = new AtomicInteger();
        CoalescedRefresh retry = new CoalescedRefresh(new Executor() {
            @Override public void execute(Runnable r) { if (posts.incrementAndGet() == 1) throw new RejectedExecutionException(); r.run(); }
        }, action);
        retry.request(); retry.request(); assertEquals(3, notifications.get());
    }

    @Test public void identicalResourcesNeedNoNativeReloadButChangedUrlsSizesAndMetadataDo() {
        HistoryResources.Resource a = HistoryRecoveryTest.resource("resource", 1, 2, 720, 500000000);
        HistoryResources.Resource b = HistoryRecoveryTest.resource("resource", 1, 2, 720, 500000000);
        assertTrue(HistoryResources.sameResource(a, b));
        b.size++; assertFalse(HistoryResources.sameResource(a, b)); b.size--;
        b.url = "https://cdn.example.test/fresh-signature"; assertFalse(HistoryResources.sameResource(a, b)); b.url = a.url;
        b.duration++; assertFalse(HistoryResources.sameResource(a, b)); b.duration--;
        b.releaseDate = "2026"; assertFalse(HistoryResources.sameResource(a, b)); b.releaseDate = a.releaseDate;
        b.resolution = 1080; assertFalse(HistoryResources.sameResource(a, b));
        assertFalse(HistoryResources.sameResource(null, b));
    }

    @Test public void refreshWiringDoesNotWalkActivitiesOrReloadForStatusOnlyChanges() throws Exception {
        String source = new String(Files.readAllBytes(Paths.get("app/src/main/java/hx/DownloadHistoryManager.java")), StandardCharsets.UTF_8);
        assertFalse(source.contains("refreshFragmentsInManager")); assertFalse(source.contains("invokeViewModelRefresh"));
        assertFalse(source.contains("lastKnownActivity")); assertTrue(source.contains("WeakReference<Object> lastDownloadedAdapter"));
        assertTrue(source.contains("WeakReference<Runnable>")); assertTrue(source.contains("NATIVE_REFRESH.request()"));
        assertTrue(source.contains("if (rowsChanged) postDownloadRefreshEvent();\n            else notifyHistoryChanged();"));
        String ui = new String(Files.readAllBytes(Paths.get("app/src/main/java/hx/DownloadHistoryPortDialog.java")), StandardCharsets.UTF_8);
        String dismiss = ui.substring(ui.indexOf("dialog.setOnDismissListener"), ui.indexOf("dialog.setContentView(root)"));
        assertFalse(dismiss.contains("postDownloadRefreshEvent()")); assertTrue(dismiss.contains("notifyHistoryChanged()"));
    }
}
