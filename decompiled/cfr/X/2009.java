/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import com.GETMODPC;
import org.json.JSONObject;

final class 2009
implements Runnable {
    private final Activity activity;
    private final JSONObject json;

    static {
        GETMODPC.classesInit0(73);
    }

    2009(Activity activity, JSONObject jSONObject) {
        this.activity = activity;
        this.json = jSONObject;
    }

    public static native Activity cnnn(Object var0);

    public static native void oosc(Object var0, Object var1);

    public static native JSONObject osss(Object var0);

    public static native void sonn();

    public native void run();
}

