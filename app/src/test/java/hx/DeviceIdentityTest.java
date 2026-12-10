package hx;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * The device the backend judges, and how to leave a bad one behind.
 *
 * docs/app_work.txt: a non-official client identity taints the device_id, and from then on real
 * rows come back as the 824,720-byte notice clip. Since the id we send is md5(SALT + raw), a new
 * device is one constant away.
 */
public class DeviceIdentityTest {

    @Test
    public void theSameSeedAlwaysProducesTheSameDevice() {
        assertEquals(AppPatch.deriveCleanDeviceId("seed-1"), AppPatch.deriveCleanDeviceId("seed-1"));
        assertFalse(AppPatch.deriveCleanDeviceId("seed-1").equals(AppPatch.deriveCleanDeviceId("seed-2")));
    }

    /** Rotating means the backend sees a device it has never judged. */
    @Test
    public void aRotatedSeedIsANewDevice() {
        String before = AppPatch.deriveCleanDeviceId("seed-1");
        String after = AppPatch.deriveCleanDeviceId("seed-2");
        assertFalse(before.equals(after));
        assertTrue(before, before.matches("[0-9a-f]{32}"));
    }

    @Test
    public void theGaidIsAWellFormedUuid() {
        String gaid = AppPatch.deriveGaid(AppPatch.deriveCleanDeviceId("seed-1"));
        assertNotNull(gaid);
        assertTrue(gaid, gaid.matches("[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}"));
        assertFalse(gaid, gaid.equals(AppPatch.deriveGaid(AppPatch.deriveCleanDeviceId("seed-2"))));
    }

    /** The salt is the rotation switch: changing it changes every device. */
    @Test
    public void theSaltIsPartOfTheIdentity() {
        assertTrue(DeviceIdentity.SALT.length() > 0);
        assertEquals("hx-mb-clean-dev-v3:", DeviceIdentity.SALT);
    }

    @Test
    public void aSeedIsAvailableWithoutAndroid() {
        String seed = DeviceIdentity.seed(null);
        assertNotNull(seed);
        assertFalse(seed.isEmpty());
        assertEquals(seed, DeviceIdentity.seed(null));
    }
}
