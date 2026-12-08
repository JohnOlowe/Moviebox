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

    @Test public void eightEpisodesGetARealisticBudgetNotTwelveSeconds() {
        long ms = AppPatch.resourceProbeDeadlineMs(8, AppPatch.RESOURCE_PROBE_POOL_SIZE);
        // 2 waves x 20 s + 5 s slack. The old flat 12 s covered 4.5 s/episode and failed at 6 s.
        assertEquals(45_000L, ms);
        assertTrue("must exceed the old 12 s ceiling that starved later episodes", ms > 12_000L);
    }

    @Test public void budgetScalesWithTheNumberOfWavesNotAsAFlatCeiling() {
        long one = AppPatch.resourceProbeDeadlineMs(1, 4);
        long sixteen = AppPatch.resourceProbeDeadlineMs(16, 4);
        long eight = AppPatch.resourceProbeDeadlineMs(8, 4);
        assertTrue("more episodes need more wall clock", sixteen > eight);
        assertTrue(eight > one);
        assertEquals("a single episode must still be bounded by one timeout", 25_000L, one);
        assertEquals("4 waves for 16 episodes on 4 threads", 85_000L, sixteen);
    }

    @Test public void degenerateInputDoesNotDivideByZero() {
        assertEquals("an empty batch still gets one timeout", 25_000L,
                AppPatch.resourceProbeDeadlineMs(0, 4));
        assertEquals("negative counts clamp to one wave", 25_000L,
                AppPatch.resourceProbeDeadlineMs(-3, 4));
        assertEquals("a bad pool size must not divide by zero", 165_000L,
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

    // ---------------------------------------------- which path did this episode actually take?

    @Test public void anInstantZeroIsThePlaceholderPathNotAStarvedDeadline() {
        // Every probe returned 0 in ~2 ms: no manifest was fetched at all, so the deadline
        // cannot be the explanation and the log must not imply that it is.
        assertEquals("placeholder", AppPatch.describeProbePath(new long[]{2, 1, 1, 0}));
    }

    @Test public void slowWorkIsTheDashPathWhereTheBudgetActuallyMatters() {
        assertEquals("dash", AppPatch.describeProbePath(new long[]{1800, 2400, 3100}));
        assertEquals("dash", AppPatch.describeProbePath(new long[]{250}));
    }

    @Test public void aMixedBatchIsJudgedByItsSlowestProbe() {
        // One real manifest fetch is enough to prove the DASH path was used for this batch.
        assertEquals("dash", AppPatch.describeProbePath(new long[]{1, 2, 2600, 1}));
    }

    @Test public void emptyTimingsAreNotMistakenForSlowWork() {
        assertEquals("placeholder", AppPatch.describeProbePath(new long[0]));
        assertEquals("placeholder", AppPatch.describeProbePath(null));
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
