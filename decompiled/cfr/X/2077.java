/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import com.GETMODPC;

final class 2077
implements Runnable {
    private final Activity activity;
    private final String url;

    static {
        GETMODPC.classesInit0(23);
    }

    2077(Activity activity, String string2) {
        this.activity = activity;
        this.url = string2;
    }

    public static native String coco(Object var0);

    public static native boolean cssc(Object var0, Object var1);

    public static native void ncoc();

    public static native Activity nscc(Object var0);

    public static native Activity oooo(Object var0);

    public static native String sncs(Object var0);

    public static native boolean snoc(Object var0, Object var1);

    public native void run();
}

