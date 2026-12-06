package hx;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * When a series popup returns a placeholder link per episode, the router blanks the size
 * instead of certifying a 23-second clip as an episode. That is correct, but "0.0 B" then
 * looks like a routing bug. The trace line has to name the cause without leaking a token.
 */
public class ZeroSizeTraceTest {

    private static JSONObject liveSeriesShape(boolean placeholder) throws Exception {
        JSONArray list = new JSONArray();
        for (int ep = 1; ep <= 3; ep++) {
            list.put(new JSONObject()
                    .put("resourceLink", placeholder
                            ? "https://macdn.aoneroom.com/other/2026/10/10/80da52722ee7de7a4303290af6783424.mp4"
                            : "https://sbcdn7.hakunaymatata.com/low/480p/1/v1/2/index.mpd")
                    .put("size", placeholder ? 0 : 687016980L)
                    .put("resolution", 360).put("se", 1).put("ep", ep));
        }
        return new JSONObject().put("subjectId", "5209002732488643616").put("subjectType", 2)
                .put("list", list);
    }

    @Test public void namesThePlaceholderAsTheCause() throws Exception {
        String line = AppPatch.traceZeroSeriesSizesForTest(null, liveSeriesShape(true), "5209002732488643616");
        assertTrue(line, line.contains("zeroSizes 3/3"));
        assertTrue("type must be reported so series vs movie is visible", line.contains("type=2"));
        assertTrue("the placeholder flag is the whole point", line.contains("placeholder=true"));
        assertTrue("the path distinguishes a notice from a CDN", line.contains("linkPath=/other"));
    }

    @Test public void staysSilentWhenEveryItemHasARealSize() throws Exception {
        assertEquals("", AppPatch.traceZeroSeriesSizesForTest(null, liveSeriesShape(false), "5209002732488643616"));
    }

    @Test public void neverLogsTheTokenOrHash() throws Exception {
        String line = AppPatch.traceZeroSeriesSizesForTest(null, liveSeriesShape(true), "5209002732488643616");
        assertFalse("the notice hash must not be logged", line.contains("80da5272"));
        assertFalse("a full URL must not be logged", line.contains("https://"));
    }

    @Test public void noticeRowsAreLabelledHonestlyInsteadOfShowingABareZero() throws Exception {
        // The user sees "0 B" for every episode and it reads like an app bug. When the catalog
        // serves one preview clip for every coordinate, the rows must say so, keep the card
        // usable, and never carry a fabricated byte count.
        JSONObject data = new JSONObject().put("subjectId", "5209002732488643616").put("subjectType", 2)
                .put("list", new JSONArray()
                        .put(new JSONObject().put("resourceId", "r1").put("se", 1).put("ep", 1)
                                .put("resolution", 360).put("size", 0)
                                .put("resourceLink", "http://127.0.0.1:1/stream.mp4?subjectId=x"))
                        .put(new JSONObject().put("resourceId", "r2").put("se", 1).put("ep", 2)
                                .put("resolution", 360).put("size", 0)
                                .put("resourceLink", "http://127.0.0.1:1/stream.mp4?subjectId=x")))
                .put("collectionResolutions", new JSONArray().put(
                        new JSONObject().put("resolution", 360).put("averageSize", 91_421_822)));

        int labelled = AppPatch.labelNoticeRows(data, "5209002732488643616");

        assertEquals(2, labelled);
        for (int i = 0; i < 2; i++) {
            JSONObject row = data.getJSONArray("list").getJSONObject(i);
            assertEquals("no invented bytes", 0L, row.getLong("size"));
            assertEquals(AppPatch.NOTICE_SIZE_LABEL, row.getString("sizeFormat"));
            assertTrue("the card must stay usable so the episode list does not collapse",
                    row.getBoolean("hasSize"));
        }
        assertEquals("a promised averageSize must not survive a notice",
                0L, data.getJSONArray("collectionResolutions").getJSONObject(0).getLong("averageSize"));
    }

    @Test public void aRowThatAlreadyHasARealSizeIsNeverRelabelled() throws Exception {
        JSONObject data = new JSONObject().put("list", new JSONArray().put(
                new JSONObject().put("resourceId", "r1").put("se", 1).put("ep", 1)
                        .put("resolution", 1080).put("size", 699_086_118L)));
        assertEquals(0, AppPatch.labelNoticeRows(data, "sid"));
        assertEquals(699_086_118L, data.getJSONArray("list").getJSONObject(0).getLong("size"));
        assertFalse(data.getJSONArray("list").getJSONObject(0).has("sizeFormat"));
    }
}
