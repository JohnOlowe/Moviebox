/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import com.GETMODPC;

public final class 2098 {
    private static volatile long cachedAt;
    private static volatile boolean cachedOk;

    static {
        GETMODPC.classesInit0(98);
    }

    public static native boolean check(Activity var0);

    public static native void invalidate();

    public static native long ncns();

    public static native boolean scon();
}

