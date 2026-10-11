/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import com.GETMODPC;
import org.json.JSONObject;

final class 2069
implements Runnable {
    private final Activity activity;
    private final JSONObject json;

    static {
        GETMODPC.classesInit0(0);
    }

    2069(Activity activity, JSONObject jSONObject) {
        this.activity = activity;
        this.json = jSONObject;
    }

    public static native void cnos(Object var0, Object var1);

    public static native Activity ocss(Object var0);

    public static native JSONObject scso(Object var0);

    public static native void socn();

    public native void run();
}

