/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import com.GETMODPC;
import org.json.JSONObject;

final class 2082
implements Runnable {
    private final Activity activity;
    private final JSONObject json;

    static {
        GETMODPC.classesInit0(86);
    }

    2082(Activity activity, JSONObject jSONObject) {
        this.activity = activity;
        this.json = jSONObject;
    }

    public static native Activity ccss(Object var0);

    public static native void nsco(Object var0, Object var1);

    public static native JSONObject ooon(Object var0);

    public static native void snon();

    public native void run();
}

