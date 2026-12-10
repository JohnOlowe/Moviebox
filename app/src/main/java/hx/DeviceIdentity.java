package hx;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * The half of the identity that decides whether the backend trusts an answer.
 *
 * `docs/app_work.txt` records the mechanism: a client that sends a non-official
 * `X-Client-Build`, or an `X-Client-Info` without `gaid`, gets its `device_id` tainted, and from
 * then on the backend answers real rows with the 824,720-byte notice clip - free rows included.
 * That is indistinguishable from a paywall in a log, so it has to be rotatable and visible.
 *
 * The device id the backend sees is not the phone's: it is `md5(SALT + raw)` where `raw` is the
 * app's own `apkdeviceid` (or a seed we keep). Rotating is therefore one constant - bump `SALT` -
 * and every install presents a device the backend has never judged. `rotateNow()` does the same
 * thing at runtime by choosing a fresh seed, for when a poisoned answer proves the current one is
 * burned.
 */
final class DeviceIdentity {

    /** Bumped from v2: every install built from this source presents a new device to the backend. */
    static final String SALT = "hx-mb-clean-dev-v3:";

    private static final String PREFS = "hx_device_identity";
    private static final String KEY_SEED = "seed";
    private static final String KEY_ROTATIONS = "rotations";

    private static volatile String sessionSeed;

    /** The seed used when the app has no `apkdeviceid` of its own: stable across restarts. */
    static String seed(Context context) {
        String active = sessionSeed;
        if (active != null) return active;
        String stored = storedSeed(context);
        if (stored != null) {
            sessionSeed = stored;
            return stored;
        }
        String fresh = newSeed();
        sessionSeed = fresh;
        return fresh;
    }

    /**
     * The persisted seed, or null. Everything Android lives behind a `Throwable` catch: this code
     * also runs on a plain JVM in the test harness, where `android.content.Context` does not exist.
     */
    private static String storedSeed(Context context) {
        try {
            Context app = context != null ? app(context) : DownloadHistoryManager.getAppContext();
            if (app == null) return null;
            SharedPreferences sp = app.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            String stored = sp.getString(KEY_SEED, null);
            return stored != null && stored.length() > 0 ? stored : null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    /**
     * Throw the current device identity away. The next request carries a device the backend has
     * never seen, which is the only way out of a tainted one short of a reinstall.
     */
    static String rotateNow(Context context) {
        String fresh = newSeed();
        sessionSeed = fresh;
        try {
            Context app = context != null ? app(context) : DownloadHistoryManager.getAppContext();
            if (app != null) {
                SharedPreferences sp = app.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
                int rotations = sp.getInt(KEY_ROTATIONS, 0);
                sp.edit().putString(KEY_SEED, fresh).putInt(KEY_ROTATIONS, rotations + 1).apply();
            }
        } catch (Throwable ignored) {
        }
        String clean = AppPatch.deriveCleanDeviceId(fresh);
        try {
            DashServer.logI("DashServer identity rotated (seed " + mask(fresh) + "), new device_id="
                    + mask(clean) + " gaid=" + AppPatch.deriveGaid(clean));
        } catch (Throwable ignored) {
        }
        return fresh;
    }

    static int rotations(Context context) {
        try {
            Context app = context != null ? app(context) : DownloadHistoryManager.getAppContext();
            if (app == null) return 0;
            return app.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(KEY_ROTATIONS, 0);
        } catch (Throwable t) {
            return 0;
        }
    }

    private static Context app(Context context) {
        Context app = context.getApplicationContext();
        return app != null ? app : context;
    }

    private static String newSeed() {
        return java.util.UUID.randomUUID().toString().replace("-", "");
    }

    /** Enough of an id to recognise it in a log, not enough to be one. */
    private static String mask(String value) {
        if (value == null) return "none";
        return value.length() <= 8 ? value : value.substring(0, 8) + "…";
    }

    private DeviceIdentity() {}
}
