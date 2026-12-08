package hx;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * The series "0 B" defect, stated as the shapes the catalog actually serves.
 *
 * <p>Every case here fails on the code before {@link DirectFileSelection} existed, and each one
 * asserts a property rather than a number: a preview is never certified as an episode, the low
 * stream is never preferred over a file that is actually there, and a payload with no real episode
 * in it is left unknown instead of being filled with a fabricated size.
 */
public class DirectFileSelectionTest {

    private static final String SID = "5209002732488643616";
    private static final String PREVIEW =
            "https://macdn.aoneroom.com/preview/1226268/39992901/v1/index.mp4";
    private static final String LOW_480 =
            "https://sbcdn7.hakunaymatata.com/low/480p/39992901/v1/1226268/index.mpd";
    private static final String HIGH_1080 =
            "https://sbcdn7.hakunaymatata.com/high/1080p/39992901/v1/1226268/index.mpd";
    private static final String NOTICE =
            "https://cdn.example.test/80da52722ee7de7a4303290af6783424.mp4";

    private static final class Routes implements DownloadResourceMetadata.Routes {
        final Map<String, Long> sizes = new HashMap<String, Long>();
        @Override public long knownLength(String sid, int se, int ep, int quality) {
            Long n = sizes.get(sid + ":" + se + ":" + ep + ":" + quality);
            return n == null ? 0 : n;
        }
        @Override public String url(String sid, int se, int ep, int quality, long size, String origin) {
            return origin;
        }
    }

    private static JSONObject row(int se, int ep, int quality, long size, String link) throws Exception {
        return new JSONObject().put("resourceId", "r" + se + "_" + ep + "_" + quality)
                .put("postId", "p").put("se", se).put("ep", ep)
                .put("resolution", quality).put("size", size).put("resourceLink", link);
    }

    // ---- URL classification -------------------------------------------------------------

    @Test public void previewAndLowStreamAreRecognisedFromThePathAlone() {
        assertTrue(DirectFileSelection.isPreview(PREVIEW));
        assertFalse(DirectFileSelection.isPreview(LOW_480));
        assertTrue(DirectFileSelection.isLowStream(LOW_480));
        assertFalse(DirectFileSelection.isLowStream(HIGH_1080));
        // Query strings and fragments must not confuse the path test.
        assertTrue(DirectFileSelection.isPreview(PREVIEW + "?token=abc"));
        assertFalse(DirectFileSelection.isPreview(NOTICE));
    }

    @Test public void lowStreamHeightReadsTheQualityOutOfThePath() {
        assertEquals(480, DirectFileSelection.lowStreamHeight(LOW_480));
        assertEquals(360, DirectFileSelection.lowStreamHeight(
                "https://sbcdn7.hakunaymatata.com/low/360p/19827277/v1/892308/index.mpd"));
        assertEquals(720, DirectFileSelection.lowStreamHeight(
                "https://cdn.example.test/low/720p/1/v1/2/index.mpd?x=1"));
        // Not a low-stream path, or a low path with no height: unknown, never a guess.
        assertEquals(0, DirectFileSelection.lowStreamHeight(HIGH_1080));
        assertEquals(0, DirectFileSelection.lowStreamHeight("https://cdn.example.test/low/x/y.mp4"));
        assertEquals(0, DirectFileSelection.lowStreamHeight(null));
    }

    // ---- the defect itself --------------------------------------------------------------

    @Test public void seriesWhoseOnlyRowsArePreviewsStaysUnknownRatherThanZeroByteCertified() throws Exception {
        JSONArray list = new JSONArray();
        for (int ep = 1; ep <= 3; ep++) list.put(row(1, ep, 0, 824_720L, PREVIEW));
        JSONObject data = new JSONObject().put("subjectId", SID).put("subjectType", 2)
                .put("se", 1).put("list", list);

        DownloadResourceMetadata.rewriteResources(data, SID, 0, 1, 1, new Routes());

        for (int i = 0; i < 3; i++) {
            JSONObject r = data.getJSONArray("list").getJSONObject(i);
            assertEquals("episode " + (i + 1) + " is a preview sample, not an episode",
                    0L, r.getLong("size"));
            assertEquals("the sample link must not survive as a download target",
                    "", r.getString("resourceLink"));
            assertTrue("the row is marked so a field log can name it", r.optBoolean("previewOnly"));
        }
    }

    @Test public void tallerDirectFileWinsOverTheLowStreamEvenWhenTheCatalogLabelledItLow() throws Exception {
        JSONArray list = new JSONArray();
        list.put(row(1, 1, 480, 94_646_355L, LOW_480));
        list.put(row(1, 1, 1080, 687_016_980L, HIGH_1080));
        JSONObject data = new JSONObject().put("subjectId", SID).put("subjectType", 2)
                .put("se", 1).put("list", list);

        DownloadResourceMetadata.rewriteResources(data, SID, 0, 1, 1, new Routes());

        JSONObject low = data.getJSONArray("list").getJSONObject(0);
        JSONObject high = data.getJSONArray("list").getJSONObject(1);
        assertEquals("the 1080p file is the one to download", 1080, low.getInt("resolution"));
        assertEquals(DashServer.unwrapOrigin(HIGH_1080), low.getString("resourceLink"));
        // The real high row is untouched.
        assertEquals(DashServer.unwrapOrigin(HIGH_1080), high.getString("resourceLink"));
    }

    @Test public void aPreviewIsNeverPreferredOverARealEpisodeInTheSamePayload() throws Exception {
        JSONArray list = new JSONArray();
        list.put(row(1, 1, 1080, 0L, PREVIEW));
        list.put(row(1, 1, 480, 94_646_355L, LOW_480));
        JSONObject data = new JSONObject().put("subjectId", SID).put("subjectType", 2)
                .put("se", 1).put("list", list);

        DownloadResourceMetadata.rewriteResources(data, SID, 0, 1, 1, new Routes());

        JSONObject preview = data.getJSONArray("list").getJSONObject(0);
        assertEquals("a 30-second sample must not win on resolution alone",
                "", preview.getString("resourceLink"));
        // The low stream is a real file and survives as the fallback.
        assertFalse(data.getJSONArray("list").getJSONObject(1).getString("resourceLink").isEmpty());
    }

    @Test public void bestRowIgnoresSamplesLowStreamsAndPlaceholders() throws Exception {
        JSONArray list = new JSONArray();
        list.put(row(1, 1, 2160, 0L, PREVIEW));
        list.put(row(1, 1, 0, 0L, NOTICE));
        list.put(new JSONObject().put("resourceId", "nil").put("se", 1).put("ep", 1)
                .put("resolution", 1080));                        // no link at all
        JSONObject real = row(1, 1, 720, 500_000_000L, HIGH_1080);
        list.put(real);

        JSONObject best = DirectFileSelection.bestRow(list, 2);
        assertNotNull(best);
        assertEquals(720, best.getInt("resolution"));
        assertEquals(real.getString("resourceLink"), best.getString("resourceLink"));
    }

    @Test public void payloadWithNoRealEpisodeHasNoBestRow() throws Exception {
        JSONArray list = new JSONArray();
        list.put(row(1, 1, 2160, 0L, PREVIEW));
        list.put(row(1, 2, 0, 0L, NOTICE));
        assertNull("nothing here is an episode, so nothing may be certified",
                DirectFileSelection.bestRow(list, 2));
    }

    @Test public void aSeriesRowWithNoEpisodeCoordinateIsASampleNotAnEpisode() throws Exception {
        JSONObject noEp = new JSONObject().put("resourceId", "x").put("resolution", 1080)
                .put("size", 0L).put("resourceLink", HIGH_1080);
        assertTrue(DirectFileSelection.isTrailingSample(noEp, 2));
        // The same row on a movie is a legitimate single file.
        assertFalse(DirectFileSelection.isTrailingSample(noEp, 1));
    }

    @Test public void previewDurationIsReadWhenTheCatalogStatesIt() throws Exception {
        assertEquals(30, DirectFileSelection.previewSeconds(
                new JSONObject().put("previewSeconds", 30)));
        assertEquals(23, DirectFileSelection.previewSeconds(
                new JSONObject().put("trailerDuration", 23)));
        assertEquals("no label means unknown, not zero-length", 0,
                DirectFileSelection.previewSeconds(new JSONObject()));
        assertEquals(0, DirectFileSelection.previewSeconds(null));
    }

    @Test public void aMovieIsUnaffectedByAnyOfThis() throws Exception {
        // The fix must not touch the case that already works.
        JSONArray list = new JSONArray();
        list.put(row(0, 0, 1080, 687_016_980L, HIGH_1080));
        JSONObject data = new JSONObject().put("subjectId", "movie").put("subjectType", 1)
                .put("resolution", 1080).put("list", list);

        int changed = DownloadResourceMetadata.rewriteResources(
                data, "movie", 1080, 0, 0, new Routes());

        JSONObject only = data.getJSONArray("list").getJSONObject(0);
        assertTrue(changed >= 1);
        assertEquals(DashServer.unwrapOrigin(HIGH_1080), only.getString("resourceLink"));
        assertFalse(only.optBoolean("previewOnly"));
    }
}
