package hx;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.Assert.*;

/**
 * A series episode shows "0.0B" when the size probe never finishes. On the phone each
 * episode costs 1.3–3.5 s to open (play-info + DASH manifest), and the probe used a flat
 * 12 s deadline for the whole batch across 4 threads — so later episodes lost the race and
 * were stored at size 0 with status 5.
 *
 * These tests pin the arithmetic, the partial results that survive a lost race, and the
 * one-word cause the log now prints.
 */
public class SeriesSizeProbeBudgetTest {

    // ---------------------------------------------------------------- deadline arithmetic

    @Test public void theProbeNeverFreezesTheDownloadSheetForLong() {
        // Regression: the budget was briefly raised to waves x 20 s + 5 s (45-85 s, and
        // 135-255 s with retries) to "stop starving" the probe. It runs on the interceptor
        // thread, so that froze the sheet the user had to wait on. The ceiling is now hard.
        for (int n : new int[]{1, 7, 8, 10, 16, 40}) {
            long ms = AppPatch.resourceProbeDeadlineMs(n, AppPatch.RESOURCE_PROBE_POOL_SIZE);
            assertTrue("n=" + n + " blocked the sheet for " + ms + "ms",
                    ms <= AppPatch.PROBE_WALL_CEILING_MS);
        }
        assertEquals("a small batch finishes inside one short wave", 4_000L,
                AppPatch.resourceProbeDeadlineMs(4, 4));
    }

    @Test public void aHealthyEpisodeAtThreePointFiveSecondsStillFits() {
        // Measured on the device 2026-12-05: 1.3-3.5 s per real episode.
        assertTrue(AppPatch.resourceProbeDeadlineMs(1, 4) >= 3_500L);
    }

    @Test public void theCeilingIsShorterThanTheWaitTheUserAlreadyComplainsAbout() {
        // They reported ~10 s for a season. The fix must be strictly faster, not slower.
        assertTrue(AppPatch.PROBE_WALL_CEILING_MS < 10_000L);
    }

    @Test public void degenerateInputDoesNotDivideByZero() {
        assertEquals("an empty batch still gets one wave", 4_000L,
                AppPatch.resourceProbeDeadlineMs(0, 4));
        assertEquals("negative counts clamp to one wave", 4_000L,
                AppPatch.resourceProbeDeadlineMs(-3, 4));
        assertEquals("a bad pool size must not divide by zero", AppPatch.PROBE_WALL_CEILING_MS,
                AppPatch.resourceProbeDeadlineMs(8, 0));
    }

    // ---------------------------------------------------------------- partial results survive

    private static HistoryResources.Resource res(int ep, int quality, long size) {
        HistoryResources.Resource r = new HistoryResources.Resource();
        r.subjectId = "5209002732488643616";
        r.resourceId = "514121740738152445" + ep;
        r.postId = "42219687755641797" + ep;
        r.resolution = quality;
        r.se = 1;
        r.ep = ep;
        r.size = size;
        return r;
    }

    @Test public void aNamedFileWithNoSizeIsNotAFailureAndIsNotUsable() {
        HistoryResources.Resource unsized = res(3, 720, 0L);
        assertFalse("an unsized file must never be certified as usable", unsized.isUsable());
        assertTrue("but the catalog did name it", unsized.isResolvedWithoutSize());
        assertNotEquals("it is not a ported placeholder either",
                "ported", unsized.resourceId.substring(0, 6));
    }

    @Test public void aPortedPlaceholderIsNotTreatedAsNamed() {
        HistoryResources.Resource ported = res(1, 720, 0L);
        ported.resourceId = "ported_res_2_1";
        assertFalse(ported.isUsable());
        assertFalse("a ported row names no catalog file", ported.isResolvedWithoutSize());
    }

    @Test public void completenessRequiresASizeForEveryEpisode() {
        Map<String, HistoryResources.Resource> partial = new LinkedHashMap<String, HistoryResources.Resource>();
        partial.put("1:1", res(1, 720, 687_016_980L));
        partial.put("1:2", res(2, 720, 724_121_596L));
        partial.put("1:3", res(3, 720, 0L));
        assertFalse("3 files but only 2 sizes is not complete",
                HistoryResourceResolver.allSized(partial, 3));
        assertTrue("a missing episode is not complete either",
                !HistoryResourceResolver.allSized(partial, 4));

        partial.put("1:3", res(3, 720, 699_086_118L));
        assertTrue("every episode has a real size now",
                HistoryResourceResolver.allSized(partial, 3));
    }

    @Test public void anEmptySelectionIsNeverComplete() {
        assertFalse(HistoryResourceResolver.allSized(null, 1));
        assertFalse(HistoryResourceResolver.allSized(
                new LinkedHashMap<String, HistoryResources.Resource>(), 1));
    }

    // ---------------------------------------------------------------- the log names the cause

    private static JSONArray episodes(int count, long size) throws Exception {
        JSONArray list = new JSONArray();
        for (int ep = 1; ep <= count; ep++) {
            list.put(new JSONObject()
                    .put("resourceLink", "https://sbcdn7.hakunaymatata.com/low/480p/19834946/v1/1157442/index.mpd")
                    .put("size", size).put("resolution", 360).put("se", 1).put("ep", ep));
        }
        return list;
    }

    @Test public void noSizeOnAnyEpisodeIsACatalogProblem() throws Exception {
        JSONArray noLink = episodes(3, 0L);
        for (int i = 0; i < noLink.length(); i++) {
            noLink.getJSONObject(i).put("resourceLink", "");
        }
        assertEquals("no-link", AppPatch.zeroSizeCause(noLink, noLink.getJSONObject(0), false));

        JSONArray withLink = episodes(3, 0L);
        assertEquals("a named file that still has no size means we ran out of time",
                "probe-timeout", AppPatch.zeroSizeCause(withLink, withLink.getJSONObject(0), false));
    }

    @Test public void someSizesLandedSoTheProbeRanOutOfTime() throws Exception {
        JSONArray list = episodes(3, 0L);
        list.getJSONObject(0).put("size", 687_016_980L);
        assertEquals("partial-probe-timeout",
                AppPatch.zeroSizeCause(list, list.getJSONObject(0), false));
    }

    @Test public void aPlaceholderOutranksEveryOtherExplanation() throws Exception {
        JSONArray list = episodes(3, 0L);
        assertEquals("notice", AppPatch.zeroSizeCause(list, list.getJSONObject(0), true));
    }

    @Test public void missingQualityOrCoordinatesStayDistinguishable() throws Exception {
        JSONArray noQuality = episodes(2, 0L);
        noQuality.getJSONObject(0).put("resolution", 0);
        assertEquals("no-quality", AppPatch.zeroSizeCause(noQuality, noQuality.getJSONObject(0), false));

        JSONArray noEpisode = episodes(2, 0L);
        noEpisode.getJSONObject(0).remove("ep");
        assertEquals("no-coordinates", AppPatch.zeroSizeCause(noEpisode, noEpisode.getJSONObject(0), false));
    }

    @Test public void theCauseReachesTheTraceLineWithoutALinkOrToken() throws Exception {
        JSONArray list = episodes(3, 0L);
        JSONObject data = new JSONObject().put("subjectId", "5209002732488643616")
                .put("subjectType", 2).put("list", list);
        String line = AppPatch.traceZeroSeriesSizesForTest(null, data, "5209002732488643616");
        assertTrue(line, line.contains("cause=probe-timeout"));
        assertTrue("the whole point is naming the cause", line.contains("zeroSizes 3/3"));
        assertFalse("no link, token or hash may be logged", line.contains("hakunaymatata"));
        assertFalse("no link, token or hash may be logged", line.contains("sign="));
    }
}
