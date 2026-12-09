package hx;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Fixtures are the shapes the live API actually returned on 2026-12-06, recorded in
 * LIVE_API_NOTES.md: a blocked series list (one URL and one size across ten episodes
 * with ten different durations) and a healthy movie list (one file per quality).
 */
public class NoticeSignatureTest {

    private static final String NOTICE_URL =
            "https://macdn.aoneroom.com/other/2026/10/10/80da52722ee7de7a4303290af6783424.mp4";

    private static JSONObject item(String link, long size, int res, int ep) throws Exception {
        return new JSONObject().put("resourceLink", link).put("size", size)
                .put("resolution", res).put("se", 1).put("ep", ep)
                .put("duration", 3000 + ep);
    }

    private static JSONObject list(JSONArray items) throws Exception {
        return new JSONObject().put("subjectId", "1").put("list", items);
    }

    /** The exact live shape: ten episodes, one URL, one size, ten durations. */
    @Test public void catchesTheLiveBlockedSeriesShape() throws Exception {
        JSONArray arr = new JSONArray();
        for (int ep = 1; ep <= 10; ep++) arr.put(item(NOTICE_URL, 824720L, 360, ep));
        NoticeSignature.Verdict v = NoticeSignature.inspect(list(arr));
        assertTrue("one URL and one size across ten episodes is a notice", v.notice);
        assertEquals(10, v.items);
        assertEquals(1, v.distinctLinks);
        assertEquals(1, v.distinctSizes);
    }

    /** A healthy list has one file per quality. */
    @Test public void acceptsAHealthyMovieList() throws Exception {
        JSONArray arr = new JSONArray();
        long[] sizes = {94_646_355L, 687_016_980L, 412_000_000L};
        int[] res = {480, 1080, 2160};
        for (int i = 0; i < sizes.length; i++) {
            arr.put(item("https://cdn.example.test/" + res[i] + ".mp4", sizes[i], res[i], 0));
        }
        NoticeSignature.Verdict v = NoticeSignature.inspect(list(arr));
        assertFalse(v.notice);
        assertEquals(3, v.distinctLinks);
    }

    /** Distinct URLs with an equal size are still distinct files; not a notice. */
    @Test public void equalSizesWithDifferentUrlsAreNotANotice() throws Exception {
        JSONArray arr = new JSONArray();
        for (int ep = 1; ep <= 4; ep++) {
            arr.put(item("https://cdn.example.test/ep" + ep + ".mp4", 500_000L, 360, ep));
        }
        assertFalse(NoticeSignature.inspect(list(arr)).notice);
    }

    /** One URL but genuinely different sizes cannot be the same file. */
    @Test public void oneUrlWithDifferentSizesIsNotANotice() throws Exception {
        JSONArray arr = new JSONArray();
        for (int ep = 1; ep <= 4; ep++) arr.put(item(NOTICE_URL, 100_000L * ep, 360, ep));
        assertFalse(NoticeSignature.inspect(list(arr)).notice);
    }

    /** Too few items is no evidence; never reject on thin data. */
    @Test public void shortListsAreNeverRejected() throws Exception {
        JSONArray arr = new JSONArray();
        arr.put(item(NOTICE_URL, 824720L, 480, 0));
        arr.put(item(NOTICE_URL, 824720L, 1080, 0));
        assertFalse(NoticeSignature.inspect(list(arr)).notice);
        assertEquals(2, NoticeSignature.inspect(list(arr)).items);
    }

    /** Missing sizes must not be read as "all equal". */
    @Test public void unknownSizesCannotProveANotice() throws Exception {
        JSONArray arr = new JSONArray();
        for (int ep = 1; ep <= 6; ep++) {
            arr.put(new JSONObject().put("resourceLink", NOTICE_URL).put("resolution", 360).put("ep", ep));
        }
        NoticeSignature.Verdict v = NoticeSignature.inspect(list(arr));
        assertFalse("size 0/absent means unknown, not equal", v.notice);
        assertFalse(v.sizesKnown);
    }

    @Test public void emptyOrMalformedInputIsSafe() throws Exception {
        assertFalse(NoticeSignature.inspect(null).notice);
        assertFalse(NoticeSignature.inspect(new JSONObject()).notice);
        assertFalse(NoticeSignature.inspect(list(new JSONArray())).notice);
    }

    @Test public void movieSingleFileMatchesTheKnownNoticeSize() {
        assertTrue(NoticeSignature.looksLikeNotice(NOTICE_URL, 824720L, 824720L));
        assertFalse(NoticeSignature.looksLikeNotice(NOTICE_URL, 94_646_355L, 824720L));
        assertFalse(NoticeSignature.looksLikeNotice("", 824720L, 824720L));
        assertFalse("no known size yet means no judgement", NoticeSignature.looksLikeNotice(NOTICE_URL, 824720L, 0L));
    }

    @Test public void describeNamesTheEvidence() throws Exception {
        JSONArray arr = new JSONArray();
        for (int ep = 1; ep <= 5; ep++) arr.put(item(NOTICE_URL, 824720L, 360, ep));
        String d = NoticeSignature.inspect(list(arr)).describe();
        assertTrue(d, d.contains("items=5"));
        assertTrue(d, d.contains("links=1"));
        assertTrue(d, d.contains("NOTICE"));
    }
}
