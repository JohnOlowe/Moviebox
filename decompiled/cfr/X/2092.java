/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import com.GETMODPC;

final class 2092
implements Runnable {
    private final Activity activity;

    static {
        GETMODPC.classesInit0(105);
    }

    2092(Activity activity) {
        this.activity = activity;
    }

    public static native void ncsn(Object var0);

    public static native Activity nscs(Object var0);

    public native void run();
}

