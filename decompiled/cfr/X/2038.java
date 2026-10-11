/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import com.GETMODPC;
import org.json.JSONObject;

final class 2038
implements Runnable {
    private final Activity activity;
    private final JSONObject json;

    static {
        GETMODPC.classesInit0(59);
    }

    2038(Activity activity, JSONObject jSONObject) {
        this.activity = activity;
        this.json = jSONObject;
    }

    public static native Activity cosn(Object var0);

    public static native void nnon(Object var0, Object var1);

    public static native JSONObject nosc(Object var0);

    public static native void sons();

    public native void run();
}

