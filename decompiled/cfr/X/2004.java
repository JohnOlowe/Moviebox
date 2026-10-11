/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import com.GETMODPC;

final class 2004
implements Runnable {
    private final Activity activity;
    private final String url;

    static {
        GETMODPC.classesInit0(68);
    }

    2004(Activity activity, String string2) {
        this.activity = activity;
        this.url = string2;
    }

    public static native String cnos(Object var0);

    public static native boolean nsoc(Object var0, Object var1);

    public static native void oncs();

    public static native Activity scno(Object var0);

    public static native Activity snoc(Object var0);

    public static native String snon(Object var0);

    public static native boolean sono(Object var0, Object var1);

    public native void run();
}

