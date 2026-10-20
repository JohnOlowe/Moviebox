package hx;

import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.*;

/** Post-save queue behavior plus wiring checks for the Android dialog (not an on-device UI test). */
public class HistoryMatcherNavigationTest {
    private static final int UNVERIFIED = 4, NEEDS_REVIEW = 3;

    private static HistoryMatcherNavigation.Rows rows(final int[] order, Integer... included) {
        final Set<Integer> eligible = new HashSet<Integer>(Arrays.asList(included));
        return new HistoryMatcherNavigation.Rows() {
            @Override public int size() { return order.length; }
            @Override public int rankAt(int i) { return order[i]; }
            @Override public boolean includes(int i) { return eligible.contains(order[i]); }
        };
    }
    private static int next(HistoryMatcherNavigation.Rows rows, int saved) {
        return HistoryMatcherNavigation.afterVerification(rows, saved, saved, true, true, true);
    }
    private static DownloadHistoryManager.HistoryEntry entry(int rank, String title) {
        return new DownloadHistoryManager.HistoryEntry(rank, title + " display", title + " (2022)", title,
                "", "2022", "", "Movie", 720, 1, 1, 0, "930.2MB", 975385395L,
                "Not open", 0, 100000, "fixture", "fixture.jpg");
    }
    private static DownloadHistoryManager.MatchRecord verified(int type) {
        DownloadHistoryManager.MatchRecord record = new DownloadHistoryManager.MatchRecord();
        record.subjectId = "subject"; record.matchedSubjectType = type; record.userConfirmed = true;
        record.selectedMovieResolution = 720; record.selectedEpisodesSpec = type == 2 ? "1:2,2:3" : "";
        return record;
    }

    @Test public void successfulVerificationSelectsNextUnverifiedNotTheFirstRow() {
        assertEquals(71, next(rows(new int[]{1, 70, 71, 72}, 1, 71, 72), 70));
    }

    @Test public void alreadyVerifiedRowsAreSkipped() {
        assertEquals(74, next(rows(new int[]{70, 71, 72, 73, 74, 75}, 74, 75), 70));
    }

    @Test public void listOrderIsPreservedWithoutAssumingConsecutiveRankNumbers() {
        assertEquals(5, next(rows(new int[]{40, 7, 200, 5, 99}, 40, 5, 99), 7));
    }

    @Test public void nextRowCanBeBeyondTheRenderedEightyRows() {
        int[] order = new int[485]; for (int i = 0; i < order.length; i++) order[i] = i + 1;
        assertEquals(433, next(rows(order, 433, 463), 70));
    }

    @Test public void endOfListWrapsToAnEarlierUnfinishedRowOnce() {
        assertEquals(2, next(rows(new int[]{1, 2, 3, 484, 485}, 2, 3), 485));
    }

    @Test public void lastMatchingRowCompletesTheQueueInsteadOfReloadingIt() {
        assertEquals(HistoryMatcherNavigation.QUEUE_COMPLETE, next(rows(new int[]{1, 70, 84}), 70));
        assertEquals(HistoryMatcherNavigation.QUEUE_COMPLETE, next(rows(new int[]{70}, 70), 70));
    }

    @Test public void emptyOrUnknownSelectionCannotNavigateAnotherQueue() {
        assertEquals(HistoryMatcherNavigation.KEEP_CURRENT, next(rows(new int[0]), 70));
        assertEquals(HistoryMatcherNavigation.KEEP_CURRENT, next(rows(new int[]{1, 2}, 2), 70));
    }

    @Test public void failedCancelledOrDismissedOperationDoesNotAdvance() {
        HistoryMatcherNavigation.Rows rows = rows(new int[]{70, 71}, 71);
        assertEquals(HistoryMatcherNavigation.KEEP_CURRENT,
                HistoryMatcherNavigation.afterVerification(rows, 70, 70, false, true, true));
        assertEquals(HistoryMatcherNavigation.KEEP_CURRENT,
                HistoryMatcherNavigation.afterVerification(rows, 70, 70, true, false, true));
    }

    @Test public void staleOrDuplicateCompletionCannotSkipTheNextSelectedRow() {
        HistoryMatcherNavigation.Rows rows = rows(new int[]{70, 71, 72}, 71, 72);
        int selected = next(rows, 70); assertEquals(71, selected);
        assertEquals(HistoryMatcherNavigation.KEEP_CURRENT,
                HistoryMatcherNavigation.afterVerification(rows, selected, 70, true, true, true));
    }

    @Test public void onlyTheTwoUnverifiedViewsAutoAdvance() {
        assertTrue(DownloadHistoryPortDialog.isUnverifiedView(UNVERIFIED));
        assertTrue(DownloadHistoryPortDialog.isUnverifiedView(NEEDS_REVIEW));
        for (int mode : new int[]{0, 1, 2, 5, 6, 7, 8}) {
            assertFalse(DownloadHistoryPortDialog.isUnverifiedView(mode));
            assertEquals(HistoryMatcherNavigation.KEEP_CURRENT,
                    HistoryMatcherNavigation.afterVerification(rows(new int[]{70, 71}, 71), 70, 70, true, true,
                            DownloadHistoryPortDialog.isUnverifiedView(mode)));
        }
    }

    @Test public void activeTitleAndRankFiltersRemainAppliedWhenAdvancing() {
        final DownloadHistoryManager.HistoryEntry[] entries = {entry(70, "Measure of Revenge"),
                entry(71, "Other Movie"), entry(84, "Measure of Revenge"), entry(90, "Other Movie")};
        HistoryMatcherNavigation.Rows filtered = new HistoryMatcherNavigation.Rows() {
            @Override public int size() { return entries.length; }
            @Override public int rankAt(int i) { return entries[i].rank; }
            @Override public boolean includes(int i) {
                return i > 0 && DownloadHistoryPortDialog.matchesHistoryQuery(entries[i], "  MEASURE  ");
            }
        };
        assertEquals(84, next(filtered, 70));
        assertTrue(DownloadHistoryPortDialog.matchesHistoryQuery(entries[0], "#70"));
        assertTrue(DownloadHistoryPortDialog.matchesHistoryQuery(entries[0], "70"));
        assertFalse(DownloadHistoryPortDialog.matchesHistoryQuery(entries[1], "#70"));
        assertTrue(DownloadHistoryPortDialog.matchesHistoryQuery(entries[0], "display"));
        assertTrue(DownloadHistoryPortDialog.matchesHistoryQuery(entries[0], "2022"));
        assertTrue(DownloadHistoryPortDialog.matchesHistoryQuery(entries[0], null));
    }

    @Test public void needsReviewStillExcludesKnownUniqueExactMatchesAndVerifiedItems() {
        DownloadHistoryManager.HistoryEntry entry = entry(70, "Measure of Revenge");
        DownloadHistoryManager.MatchRecord record = new DownloadHistoryManager.MatchRecord();
        assertTrue(DownloadHistoryPortDialog.matchesHistoryFilter(entry, record, NEEDS_REVIEW));
        record.exactMatchSafe = true; record.exactMatchComplete = true; record.exactMatchCount = 1;
        record.exactMatchSubjectId = "subject"; record.exactMatchQuery = "measure of revenge";
        assertFalse(DownloadHistoryPortDialog.matchesHistoryFilter(entry, record, NEEDS_REVIEW));
        assertTrue(DownloadHistoryPortDialog.matchesHistoryFilter(entry, record, UNVERIFIED));
        record.userConfirmed = true;
        assertFalse(DownloadHistoryPortDialog.matchesHistoryFilter(entry, record, UNVERIFIED));
        assertFalse(DownloadHistoryPortDialog.matchesHistoryFilter(entry, record, NEEDS_REVIEW));
    }

    @Test public void completionRequiresTheActualConfirmedMovieAndExplicitQuality() {
        DownloadHistoryManager.MatchRecord record = verified(1);
        assertTrue(HistoryMatcherNavigation.savedSelectionMatches(record, "subject", 1, "", 720));
        assertTrue(HistoryMatcherNavigation.savedSelectionMatches(record, "subject", 1, "", 0)); // known screenshot quality
        assertFalse(HistoryMatcherNavigation.savedSelectionMatches(record, "subject", 1, "", 480));
        assertFalse(HistoryMatcherNavigation.savedSelectionMatches(record, "different", 1, "", 720));
        assertFalse(HistoryMatcherNavigation.savedSelectionMatches(record, "subject", 2, "1:2", 0));
        assertFalse(HistoryMatcherNavigation.savedSelectionMatches(null, "subject", 1, "", 720));
        assertFalse(HistoryMatcherNavigation.savedSelectionMatches(record, null, 1, "", 720));
        record.subjectId = "ported_70";
        assertFalse(HistoryMatcherNavigation.savedSelectionMatches(record, "ported_70", 1, "", 720));
        record.subjectId = "subject";
        record.userConfirmed = false;
        assertFalse(HistoryMatcherNavigation.savedSelectionMatches(record, "subject", 1, "", 720));
        record.userConfirmed = true; record.markedRemoved = true;
        assertFalse(HistoryMatcherNavigation.savedSelectionMatches(record, "subject", 1, "", 720));
    }

    @Test public void confirmedSeriesAdvancesWithoutWaitingForNativeResourceSync() {
        DownloadHistoryManager.MatchRecord record = verified(2); record.nativeSyncComplete = false;
        assertTrue(HistoryMatcherNavigation.savedSelectionMatches(record, "subject", 2, "1:2,2:3", 0));
        assertFalse(HistoryMatcherNavigation.savedSelectionMatches(record, "subject", 2, "1:1", 0));
        assertEquals("1:2,2:3", record.selectedEpisodesSpec); assertFalse(record.nativeSyncComplete);
    }

    @Test public void repeatedVerificationsVisitEveryRemainingRowExactlyOnce() {
        final int[] order = new int[485]; final Set<Integer> remaining = new HashSet<Integer>();
        for (int i = 0; i < order.length; i++) { order[i] = i + 1; if (i % 7 == 0) remaining.add(i + 1); }
        HistoryMatcherNavigation.Rows rows = new HistoryMatcherNavigation.Rows() {
            @Override public int size() { return order.length; }
            @Override public int rankAt(int i) { return order[i]; }
            @Override public boolean includes(int i) { return remaining.contains(order[i]); }
        };
        int total = remaining.size(), current = 281; Set<Integer> visited = new HashSet<Integer>();
        while (current > 0) {
            assertTrue(remaining.remove(current)); assertTrue(visited.add(current));
            current = next(rows, current);
        }
        assertEquals(HistoryMatcherNavigation.QUEUE_COMPLETE, current);
        assertEquals(total, visited.size()); assertTrue(remaining.isEmpty());
    }

    @Test public void dialogCompletionIsExplicitImmediateAndIndependentOfDrawerVisibility() throws Exception {
        String source = new String(Files.readAllBytes(Paths.get(System.getProperty("moviebox.test.matcher.source",
                "app/src/main/java/hx/DownloadHistoryPortDialog.java"))), StandardCharsets.UTF_8);
        int start = source.indexOf("afterVerificationRef[0] = new Runnable()");
        assertTrue("Save completion needs an explicit navigation action, not three refresh callbacks", start >= 0);
        String completion = source.substring(start, source.indexOf("for (int i = 0; i < filterChips.length; i++)", start));
        assertTrue(completion.contains("HistoryMatcherNavigation.afterVerification"));
        assertTrue(completion.contains("currentRank[0] = next")); assertTrue(completion.contains("selectRankAction.run()"));
        assertFalse(completion.contains("postDelayed")); assertFalse(completion.contains("browserDrawer.getVisibility()"));
        assertTrue(completion.contains("searchOperation[0].cancel()"));
        assertTrue(completion.contains("No unverified items remain in this filter."));
        String list = source.substring(source.indexOf("rebuildHistoryDrawerListRef[0] = new Runnable()"), start);
        assertTrue(list.indexOf("refreshFilterCounts.run()") < list.indexOf("browserDrawer.getVisibility()"));
        assertTrue(list.contains("!MATCH_SAVING.containsKey(currentRank[0])"));
        String save = source.substring(source.indexOf("private static void commitCandidateMatch"), source.indexOf("private static void showSeriesEpisodeSelectorDialog"));
        assertTrue(save.indexOf("savedSelectionMatches") < save.indexOf("onVerified.run()"));
        assertTrue(save.indexOf("if (!saved)") < save.indexOf("onVerified.run()"));
        assertTrue(save.indexOf("MATCH_SAVING.remove(entry.rank)") > save.indexOf("onVerified.run()"));
        assertFalse(save.contains("rerunSearch"));
        assertTrue(source.contains("searchSeq.get() != mySeq\n                                                || currentRank[0] != entry.rank"));
        assertTrue(source.contains("spec, 0, triggerRedownloadAfter,\n                        onVerified, operation"));
        assertTrue(source.contains("qualities.get(selected[0]).resolution, redownload, onVerified, operation"));
    }
}
