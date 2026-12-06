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
}
