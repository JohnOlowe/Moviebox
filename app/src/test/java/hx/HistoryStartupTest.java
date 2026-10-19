package hx;

import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.Assert.*;

/** Local readiness is behavioral; Android layout/startup assertions check wiring, not device timing. */
public class HistoryStartupTest {
    private static final Executor DIRECT = new Executor() { @Override public void execute(Runnable r) { r.run(); } };
    private static final class Queued implements Executor {
        final List<Runnable> tasks = new ArrayList<Runnable>();
        @Override public void execute(Runnable task) { tasks.add(task); }
    }
    private static HistoryLoadGate.Listener record(final List<Boolean> events) {
        return new HistoryLoadGate.Listener() { @Override public void complete(boolean ready) { events.add(ready); } };
    }
    private static String source(String path) throws Exception {
        return new String(Files.readAllBytes(Paths.get("app/src/main/java/" + path)), StandardCharsets.UTF_8);
    }

    @Test public void localReadsCoalesceAndAllListenersSeeThePublishedChoices() {
        final AtomicInteger loads = new AtomicInteger(); final List<String> choices = new ArrayList<String>();
        HistoryLoadGate gate = new HistoryLoadGate(); Queued queue = new Queued();
        final List<Boolean> first = new ArrayList<Boolean>(), second = new ArrayList<Boolean>();
        HistoryLoadGate.Loader loader = new HistoryLoadGate.Loader() {
            @Override public boolean load() { loads.incrementAndGet(); choices.add("manual-720P-selection"); return true; }
        };
        gate.load(queue, loader, new HistoryLoadGate.Listener() {
            @Override public void complete(boolean ready) { assertEquals("manual-720P-selection", choices.get(0)); first.add(ready); }
        });
        gate.load(queue, loader, record(second));
        assertEquals(1, queue.tasks.size()); assertTrue(first.isEmpty()); assertEquals(0, loads.get());
        queue.tasks.get(0).run();
        assertEquals(Arrays.asList(true), first); assertEquals(first, second); assertEquals(1, loads.get());
        gate.load(queue, loader, record(first)); // immediately available; no second read or network dependency
        assertEquals(1, queue.tasks.size()); assertEquals(Arrays.asList(true, true), first);
    }

    @Test public void failedReadCanRetryInsteadOfPermanentlyLatchingInitialization() {
        final AtomicInteger loads = new AtomicInteger(); HistoryLoadGate gate = new HistoryLoadGate();
        List<Boolean> events = new ArrayList<Boolean>();
        HistoryLoadGate.Loader loader = new HistoryLoadGate.Loader() {
            @Override public boolean load() { return loads.incrementAndGet() > 1; }
        };
        gate.load(DIRECT, loader, record(events)); gate.load(DIRECT, loader, record(events));
        gate.load(DIRECT, loader, record(events));
        assertEquals(Arrays.asList(false, true, true), events); assertEquals(2, loads.get());
    }

    @Test public void rejectedWorkerAndThrownReadAlsoAllowRetry() {
        HistoryLoadGate gate = new HistoryLoadGate(); List<Boolean> events = new ArrayList<Boolean>();
        HistoryLoadGate.Loader good = new HistoryLoadGate.Loader() { @Override public boolean load() { return true; } };
        gate.load(new Executor() { @Override public void execute(Runnable r) { throw new RejectedExecutionException(); } }, good, record(events));
        gate.load(DIRECT, new HistoryLoadGate.Loader() { @Override public boolean load() { throw new IllegalStateException("preferences unavailable"); } }, record(events));
        gate.load(DIRECT, good, record(events));
        assertEquals(Arrays.asList(false, false, true), events);
    }

    @Test public void brokenOrDismissedListenerCannotBlockOtherHistoryReaders() {
        HistoryLoadGate gate = new HistoryLoadGate(); Queued queue = new Queued(); List<Boolean> events = new ArrayList<Boolean>();
        HistoryLoadGate.Loader loader = new HistoryLoadGate.Loader() { @Override public boolean load() { return true; } };
        gate.load(queue, loader, new HistoryLoadGate.Listener() { @Override public void complete(boolean ready) { throw new IllegalStateException("dismissed"); } });
        gate.load(queue, loader, record(events)); queue.tasks.get(0).run();
        assertEquals(Arrays.asList(true), events);
    }

    @Test public void databaseRepairDoesNotDelayTheLocalReadyNotification() {
        HistoryLoadGate gate = new HistoryLoadGate(); final Queued database = new Queued();
        final List<Boolean> events = new ArrayList<Boolean>();
        HistoryLoadGate.Loader loader = new HistoryLoadGate.Loader() { @Override public boolean load() { return true; } };
        gate.load(DIRECT, loader, new HistoryLoadGate.Listener() {
            @Override public void complete(boolean ready) { database.execute(new Runnable() { @Override public void run() {} }); }
        });
        // DB repair has not run, yet a dialog can read the complete local snapshot immediately.
        gate.load(DIRECT, loader, record(events));
        assertEquals(1, database.tasks.size()); assertEquals(Arrays.asList(true), events);
    }

    @Test public void localHistoryPrimesFilenameYearsWithoutRewritingPreferences() throws Exception {
        FileNameHelper.clearCacheForTesting();
        try {
            FileNameHelper.primeHistoryMetadata("history-subject#rank70", "Saved Movie", "2022-06-06");
            assertEquals("2022", FileNameHelper.resolveYear("history-subject", "Saved Movie", null, null, 0, 0));
            String manager = source("hx/DownloadHistoryManager.java");
            String load = manager.substring(manager.indexOf("private static Map<Integer, MatchRecord> loadSavedMatches"), manager.indexOf("private static void saveMatchRecord"));
            assertTrue(load.contains("primeHistoryMetadata")); assertFalse(load.contains(".edit()")); assertFalse(load.contains("recordMetadata("));
        } finally { FileNameHelper.clearCacheForTesting(); }
    }

    @Test public void applicationPreloadsWithContextAndFailureAlwaysResetsInitialization() throws Exception {
        String app = source("com/transsion/subroom/activity/SplashActivity.java");
        assertTrue(app.contains("loadLocalHistoryAsync(getApplicationContext(), null)"));
        String start = app.substring(app.indexOf("public void onCreate(Bundle bundle)"));
        assertTrue(start.indexOf("loadLocalHistoryAsync") < start.indexOf("hx.AppPatch.install"));
        String names = source("hx/FileNameHelper.java");
        assertTrue(names.contains("ensureInitializedAsync(appContext)"));
        String manager = source("hx/DownloadHistoryManager.java");
        String init = manager.substring(manager.indexOf("public static void ensureInitializedAsync()"), manager.indexOf("public static void registerDownloadCompletionListener"));
        assertFalse(init.contains("Thread.sleep")); assertFalse(init.contains("postDelayed"));
        assertTrue(init.contains("finally { INIT_STARTED.set(false); }"));
        assertTrue(init.contains("if (app == null || INIT_COMPLETE.get()"));
        String getters = manager.substring(manager.indexOf("public static HistoryEntry getEntryByRank"), manager.indexOf("public static List<Integer> getMergedRanks"));
        assertFalse(getters.contains("ensureLoaded(")); assertFalse(getters.contains("synchronized"));
        String local = manager.substring(manager.indexOf("public static void ensureLoaded"), manager.indexOf("private static Map<Integer, MatchRecord> loadSavedMatches"));
        assertTrue(local.indexOf("loadSavedMatches(context, parsed)") < local.indexOf("localReady = true"));
        assertTrue(local.contains("ENTRIES = Collections.unmodifiableList(parsed)"));
        assertTrue(local.contains("postDownloadRefreshEvent()"));
    }

    @Test public void dialogShowsBeforeLoadingAndUsesOneVerticalViewport() throws Exception {
        String ui = source("hx/DownloadHistoryPortDialog.java");
        String show = ui.substring(ui.indexOf("private static void showInternal"), ui.indexOf("private static int adjacentFilteredRank"));
        assertTrue(show.indexOf("dialog.show()") < show.indexOf("loadLocalHistoryAsync"));
        assertFalse(show.contains("ensureLoaded(")); assertFalse(show.contains("dp(dialogCtx, 155)"));
        assertEquals(1, show.split("new ScrollView\\(", -1).length - 1);
        assertTrue(show.contains("content.addView(browserDrawer")); assertTrue(show.contains("content.addView(candidatesContainer"));
        assertTrue(show.contains("SOFT_INPUT_ADJUST_RESIZE")); assertTrue(show.contains("Retry local history"));
        assertTrue(show.contains("addHistoryChangeListener(onHistoryChanged)"));
        assertTrue(show.contains("removeHistoryChangeListener(onHistoryChanged)"));
        assertFalse(show.contains("1500L")); assertFalse(show.contains("Check your connection and tap Search"));
        assertTrue(show.contains("scrollTouching[0] || now - lastScrollMotion[0]"));
        assertTrue(show.contains("removeCallbacks(deferredDrawerRefresh)"));
    }

    @Test public void nativeListDoesNotRestoreAnchorsDuringUserScrolling() throws Exception {
        String manager = source("hx/DownloadHistoryManager.java");
        String hook = manager.substring(manager.indexOf("public static void onUpdateDownloadedList"), manager.indexOf("private static androidx.recyclerview.widget.RecyclerView findRecyclerViewInFragment"));
        assertEquals(2, hook.split("getScrollState\\(\\) == androidx.recyclerview.widget.RecyclerView.SCROLL_STATE_IDLE", -1).length - 1);
    }

    @Test public void splashNavigatesOnceWithoutSchedulingAnAdDeadline() throws Exception {
        String splash = source("com/transsion/subroom/activity/SplashActivity.java");
        String navigation = splash.substring(splash.indexOf("private final void e0(boolean z)"), splash.indexOf("public void onWindowFocusChanged"));
        assertTrue(navigation.indexOf("mainStarted.compareAndSet(false, true)") < navigation.indexOf("startActivity(intent)"));
        assertTrue(navigation.contains("removeCallbacksAndMessages(null)"));
        String callback = splash.substring(splash.indexOf("public final void Z("), splash.indexOf("private final void setStatusBar"));
        assertTrue(callback.contains("if (mainStarted.get() || isFinishing()) return"));
        assertFalse(splash.contains("postDelayed(")); assertFalse(splash.contains("Thread.sleep("));
        assertFalse(splash.contains("\"ColdStartScene\""));
        String destroy = splash.substring(splash.indexOf("public void onDestroy()"), splash.indexOf("public void onPause()"));
        assertTrue(destroy.contains("removeCallbacksAndMessages(null)"));
    }
}
