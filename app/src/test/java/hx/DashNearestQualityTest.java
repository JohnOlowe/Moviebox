package hx;

import static org.junit.Assert.*;

import org.junit.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * The nearest real video track is used when the requested raster is absent.
 *
 * Why the rule is distance and not equality — field log, 784222266707137040 (Moana, subjectType 1)
 * and 4956801153355891744, from a session where the user was a member:
 *
 *   14:14:53  opening …:0:0:1080 -> /low/480p/24656442/…/index.mpd
 *   14:14:53  DASH quality 1080p unavailable: manifest offers 648p
 *   14:15:02  DASH quality  480p unavailable: manifest offers 648p
 *   14:17:17  DASH quality  360p unavailable: manifest offers 648p
 *   14:17:02  DASH quality 2160p unavailable: manifest offers 480p
 *
 * A 360p request and a 1080p request answered by the same 648p manifest means the source is not
 * serving a different rendition list per quality — it serves one file. Under an equality rule that
 * file matches almost nothing, so every probe failed and nothing downloaded. Series appeared fixed
 * only because their 480p manifest matched the 480p request.
 *
 * Equality is still preferred: an exact raster wins whenever one exists. Distance only decides when
 * nothing matches, and the size that gets reported is the size of the file actually served.
 */
public class DashNearestQualityTest {

    private static Object video(String id, int width, int height, int bandwidth) throws Exception {
        return rep(id, "video", width, height, bandwidth);
    }

    private static Object audio(String id, int bandwidth) throws Exception {
        return rep(id, "audio", 0, 0, bandwidth);
    }

    private static Object rep(String id, String type, int width, int height, int bandwidth) throws Exception {
        Class<?> c = Class.forName("hx.DashFile$Representation");
        Constructor<?> ctor = c.getDeclaredConstructor();
        ctor.setAccessible(true);
        Object r = ctor.newInstance();
        set(r, "id", id); set(r, "type", type);
        set(r, "width", width); set(r, "height", height); set(r, "bandwidth", bandwidth);
        return r;
    }

    private static void set(Object target, String name, Object value) throws Exception {
        Field f = target.getClass().getDeclaredField(name);
        f.setAccessible(true);
        f.set(target, value);
    }

    private static Object nearest(List<Object> reps, int quality) throws Exception {
        java.lang.reflect.Method m = DashFile.class.getDeclaredMethod("nearestVideo", List.class, int.class);
        m.setAccessible(true);
        return m.invoke(null, reps, quality);
    }

    private static String idOf(Object rep) throws Exception {
        Field f = rep.getClass().getDeclaredField("id");
        f.setAccessible(true);
        return (String) f.get(rep);
    }

    // ---- the regression: every one of these used to fail, so nothing downloaded -------------

    /**
     * The actual Moana failure. A 648p-only manifest must yield a downloadable track for every
     * quality the catalog offers, because that is the file the source intends to serve.
     */
    @Test public void aSingleTrackManifestServesEveryRequestedQuality() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        reps.add(video("v", 1152, 648, 1500000));
        reps.add(audio("a", 128000));
        assertEquals("v", idOf(nearest(reps, 360)));
        assertEquals("v", idOf(nearest(reps, 480)));
        assertEquals("v", idOf(nearest(reps, 720)));
        assertEquals("v", idOf(nearest(reps, 1080)));
        assertEquals("v", idOf(nearest(reps, 2160)));
    }

    /** The second real failure: 1080p and 2160p answered with an 480p manifest. */
    @Test public void a480pOnlyManifestServesA1080pRequestInsteadOfRefusing() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        reps.add(video("a", 854, 480, 800000));
        assertEquals("a", idOf(nearest(reps, 1080)));
        assertEquals("a", idOf(nearest(reps, 2160)));
    }

    // ---- equality still wins when it can ----------------------------------------------------

    @Test public void anExactRenditionIsPreferredOverANearerLookingNeighbour() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        reps.add(video("480", 854, 480, 800000));
        reps.add(video("720", 1280, 720, 2000000));
        reps.add(video("1080", 1920, 1080, 6000000));
        assertEquals("1080", idOf(nearest(reps, 1080)));
        assertEquals("720", idOf(nearest(reps, 720)));
        assertEquals("480", idOf(nearest(reps, 480)));
    }

    @Test public void theClosestOfSeveralRealTracksIsChosen() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        reps.add(video("480", 854, 480, 800000));
        reps.add(video("720", 1280, 720, 2000000));
        reps.add(video("1080", 1920, 1080, 6000000));
        // Nothing exact at 900p: 1080 and 720 are both 180 away -> tie, higher bitrate wins.
        assertEquals("1080", idOf(nearest(reps, 900)));
        // 1000p: 1080 is nearer than 720.
        assertEquals("1080", idOf(nearest(reps, 1000)));
        // 640p: 720 is 80 away, 480 is ~160 away, so 720 wins on distance alone.
        assertEquals("720", idOf(nearest(reps, 640)));
    }

    /** A cropped 1920x800 raster is a 1080p rendition for selection purposes. */
    @Test public void croppedRastersAreMeasuredByTheirRealQuality() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        reps.add(video("crop", 1920, 800, 6000000));
        reps.add(video("small", 854, 480, 800000));
        assertEquals("crop", idOf(nearest(reps, 1080)));
        assertEquals("small", idOf(nearest(reps, 480)));
    }

    /** Only a manifest with no video at all may yield nothing. */
    @Test public void anAudioOnlyManifestStillYieldsNoVideoTrack() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        reps.add(audio("a", 128000));
        assertNull(nearest(reps, 720));
    }

    /**
     * The anti-notice guarantee lives in isPlaceholderUrl, not in height matching, so it must
     * survive this change untouched.
     */
    @Test public void aNoticeUrlIsStillRecognisedAsANotice() {
        assertTrue(DashServer.isPlaceholderUrl(
                "https://macdn.aoneroom.com/other/2026/10/10/80da52722ee7de7a4303290af6783424.mp4"));
        assertTrue(DashServer.isPlaceholderUrl("https://x/notice.mp4"));
        assertFalse(DashServer.isPlaceholderUrl("https://sbcdn7.hakunaymatata.com/low/480p/24656442/v1/1121464/index.mpd"));
    }
}
