/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import com.GETMODPC;

final class 2033
implements Runnable {
    private final Activity activity;
    private final String url;

    static {
        GETMODPC.classesInit0(64);
    }

    2033(Activity activity, String string2) {
        this.activity = activity;
        this.url = string2;
    }

    public static native String ccnc(Object var0);

    public static native void noco();

    public static native boolean oono(Object var0, Object var1);

    public static native Activity oooo(Object var0);

    public static native String snnn(Object var0);

    public static native Activity snsc(Object var0);

    public static native boolean ssos(Object var0, Object var1);

    public native void run();
}

