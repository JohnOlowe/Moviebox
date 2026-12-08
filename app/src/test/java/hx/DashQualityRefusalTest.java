package hx;

import static org.junit.Assert.*;

import org.junit.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * A quality the CDN does not serve must be refused — and the refusal must say so.
 *
 * The policy is unchanged and deliberate: a lower rendition is never substituted for a higher
 * request, because certifying a 480p file as a 1080p episode is exactly the notice-clip failure
 * the project already paid for once. What was broken is that the refusal was anonymous.
 *
 * Field log, 2845168888013275776, is_member:true, direct-file rows pointing at /low/480p/:
 *
 *   13:50:07  resource sizes …: 0/4 sized (none, path=placeholder, slowest=67ms)
 *   13:50:10  resource sizes …: 0/4 sized (none, path=placeholder, slowest=87ms)
 *
 * while 480p and 720p sized fine in the same session. Sub-100 ms with no size is not a network
 * problem: no manifest was read. DashFile demanded a rendition matching the requested raster and
 * threw when there was none, so the row stayed at 0 B with nothing pointing at the real cause.
 */
public class DashQualityRefusalTest {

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

    private static Object select(List<Object> reps, int quality) throws Exception {
        java.lang.reflect.Method m = DashFile.class.getDeclaredMethod("select", List.class, String.class, int.class);
        m.setAccessible(true);
        return m.invoke(null, reps, "video", quality);
    }

    private static String describe(List<Object> reps) throws Exception {
        java.lang.reflect.Method m = DashFile.class.getDeclaredMethod("describeRasters", List.class);
        m.setAccessible(true);
        return (String) m.invoke(null, reps);
    }

    private static List<Object> only720() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        reps.add(video("1", 1280, 720, 4000000));
        reps.add(audio("9", 128000));
        return reps;
    }

    // ---- policy: unchanged, still strict -------------------------------------------------

    @Test public void a1080pRequestIsStillRefusedByA720pOnlyManifest() throws Exception {
        assertNull("substituting a lower rendition is what the project forbids", select(only720(), 1080));
    }

    @Test public void a2160pRequestIsStillRefusedByA720pOnlyManifest() throws Exception {
        assertNull(select(only720(), 2160));
    }

    @Test public void aRequestIsNeverSatisfiedByAHigherTrackEither() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        reps.add(video("0", 3840, 2160, 15000000));
        assertNull(select(reps, 360));
    }

    @Test public void anExactRenditionIsStillChosen() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        reps.add(video("2", 854, 480, 800000));
        reps.add(video("1", 1280, 720, 2000000));
        assertEquals("1", idOf(select(reps, 720)));
        assertEquals("2", idOf(select(reps, 480)));
    }

    // ---- legibility: the new part --------------------------------------------------------

    /** This is the sentence the field log was missing. */
    @Test public void theRefusalNamesTheQualitiesTheSourceActuallyOffers() throws Exception {
        String available = describe(only720());
        assertEquals("720p", available);
    }

    @Test public void everyDistinctRasterIsListedOnceInAscendingOrder() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        reps.add(video("2", 854, 480, 800000));
        reps.add(video("1", 1280, 720, 2000000));
        reps.add(video("0", 1920, 1080, 6000000));
        reps.add(video("0b", 1920, 1088, 6100000));
        assertEquals("480p,720p,1080p,1088p", describe(reps));
    }

    @Test public void aCroppedRasterIsReportedByItsRealQuality() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        reps.add(video("0", 1920, 800, 6000000));
        assertEquals("1080p", describe(reps));
    }

    @Test public void audioOnlyIsSaidPlainlyRatherThanLeftEmpty() throws Exception {
        List<Object> reps = new ArrayList<Object>();
        reps.add(audio("9", 128000));
        assertEquals("no video tracks", describe(reps));
    }

    /** A fast empty batch is a refusal; a slow empty batch is a CDN or deadline problem. */
    @Test public void anUnsizedPlaceholderBatchIsReportedAsARefusalNotAPlaceholder() {
        String cause = AppPatch.describeUnsizedCause("placeholder", 0, 4);
        assertTrue(cause, cause.contains("quality-not-offered-or-refused"));
        assertTrue("the log must not read as though a notice was served", !cause.contains("notice"));
    }

    @Test public void anUnsizedDashBatchIsReportedAsAProbeFailureNotARefusal() {
        String cause = AppPatch.describeUnsizedCause("dash", 0, 7);
        assertTrue(cause, cause.contains("probe-no-size"));
        assertFalse(cause.contains("quality-not-offered"));
    }

    @Test public void aFullySizedBatchAddsNoCauseAtAll() {
        assertEquals("", AppPatch.describeUnsizedCause("dash", 7, 7));
        assertEquals("", AppPatch.describeUnsizedCause("placeholder", 4, 4));
    }

    private static String idOf(Object rep) throws Exception {
        Field f = rep.getClass().getDeclaredField("id");
        f.setAccessible(true);
        return (String) f.get(rep);
    }
}
