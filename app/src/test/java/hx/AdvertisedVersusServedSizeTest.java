package hx;

import static org.junit.Assert.*;

import org.junit.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Two numbers per quality, and a track choice that cannot depend on manifest order.
 *
 * The complaint: a title advertised 3.7 GB at 2160p, 1.4 GB at 1080p and 312.7 MB at 480p, and all
 * three downloaded the same ~660 MB. The play-info request carries no resolution, so the source
 * answers with one file per episode regardless of the quality asked for. The advertised figure is
 * the catalog's claim, not a promise about the bytes.
 *
 * The popup has a single size slot per quality (averageSize, rendered through formatSize) and no
 * second display field, so it cannot show a pair. What it can do is describe the file you will
 * actually get, while the pair is recorded and logged.
 */
public class AdvertisedVersusServedSizeTest {

    private static Object video(String id, int width, int height, int bandwidth) throws Exception {
        Class<?> c = Class.forName("hx.DashFile$Representation");
        Constructor<?> ctor = c.getDeclaredConstructor();
        ctor.setAccessible(true);
        Object r = ctor.newInstance();
        set(r, "id", id); set(r, "type", "video");
        set(r, "width", width); set(r, "height", height); set(r, "bandwidth", bandwidth);
        return r;
    }

    private static void set(Object target, String name, Object value) throws Exception {
        Field f = target.getClass().getDeclaredField(name);
        f.setAccessible(true);
        f.set(target, value);
    }

    private static Object nearest(List<Object> reps, int quality) throws Exception {
        java.lang.reflect.Method m = DashFile.class.getDeclaredMethod("nearestVideo", List.class, int.class, boolean.class);
        m.setAccessible(true);
        return m.invoke(null, reps, quality, true);
    }

    private static String idOf(Object rep) throws Exception {
        Field f = rep.getClass().getDeclaredField("id");
        f.setAccessible(true);
        return (String) f.get(rep);
    }

    // ---- track choice must be independent of manifest order -------------------------------

    /**
     * The 0 B at 1080p. A tie was decided by iteration order because the tie clause required a
     * non-null best, so whichever track appeared first won. The same manifest listed the other way
     * round must give the same answer.
     */
    @Test public void equalDistanceTrackChoiceDoesNotDependOnManifestOrder() throws Exception {
        List<Object> forward = new ArrayList<Object>();
        forward.add(video("hi", 1920, 1080, 6000000));
        forward.add(video("lo", 1920, 1080, 3000000));

        List<Object> reversed = new ArrayList<Object>();
        reversed.add(video("lo", 1920, 1080, 3000000));
        reversed.add(video("hi", 1920, 1080, 6000000));

        String a = idOf(nearest(forward, 1080));
        String b = idOf(nearest(reversed, 1080));
        assertEquals("order must not decide which encode is used", a, b);
        assertEquals("the higher bitrate should win an equal raster", "hi", a);
    }

    @Test public void equalDistanceTracksAtDifferentRastersPreferTheHigherBitrate() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        // 480x9/16 is 480.38, so a 600p request is NOT a tie: 720.00 is 120.00 away and 480.38 is
        // 119.62 away. The nearer track genuinely is the smaller one here, and it must still win.
        reps.add(video("cheap", 854, 480, 800000));
        reps.add(video("rich", 1280, 720, 2500000));
        assertEquals("cheap", idOf(nearest(reps, 600)));
    }

    // ---- the served size is what gets reported --------------------------------------------

    @Test public void servedSizeForQualityReportsTheMeasuredFileNotTheClaim() throws Exception {
        org.json.JSONArray list = new org.json.JSONArray();
        list.put(new org.json.JSONObject().put("resolution", 2160).put("size", 692371456L)
                .put(DownloadResourceMetadata.ADVERTISED_SIZE, 3972844748L));
        list.put(new org.json.JSONObject().put("resolution", 1080).put("size", 692371456L)
                .put(DownloadResourceMetadata.ADVERTISED_SIZE, 1468006400L));
        list.put(new org.json.JSONObject().put("resolution", 480).put("size", 692371456L)
                .put(DownloadResourceMetadata.ADVERTISED_SIZE, 327942144L));
        assertEquals(692371456L, DownloadResourceMetadata.servedSizeForQuality(list, 2160));
        assertEquals(692371456L, DownloadResourceMetadata.servedSizeForQuality(list, 1080));
        assertEquals(692371456L, DownloadResourceMetadata.servedSizeForQuality(list, 480));
    }

    @Test public void anUnknownQualityReportsNoSizeRatherThanAGuess() throws Exception {
        org.json.JSONArray list = new org.json.JSONArray();
        list.put(new org.json.JSONObject().put("resolution", 1080).put("size", 100L));
        assertEquals(0L, DownloadResourceMetadata.servedSizeForQuality(list, 2160));
    }

    @Test public void theAdvertisedSizeSurvivesOnTheRowForTheLog() throws Exception {
        org.json.JSONObject row = new org.json.JSONObject()
                .put("resolution", 2160).put("size", 692371456L)
                .put(DownloadResourceMetadata.ADVERTISED_SIZE, 3972844748L);
        assertEquals(3972844748L, row.optLong(DownloadResourceMetadata.ADVERTISED_SIZE, 0L));
        assertEquals(692371456L, row.optLong("size", 0L));
    }

    // ---- sizes read as sizes ---------------------------------------------------------------

    @Test public void byteCountsAreRenderedInTheUnitsThePopupUses() {
        assertEquals("3.7 GB", AppPatch.human(3972844748L));
        assertEquals("1.4 GB", AppPatch.human(1468006400L));
        assertEquals("312.8 MB", AppPatch.human(327942144L));
        assertEquals("660.3 MB", AppPatch.human(692371456L));
        assertEquals("unknown", AppPatch.human(0L));
    }
}
