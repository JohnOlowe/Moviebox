/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import com.GETMODPC;

public final class 2097 {
    private static volatile boolean active;
    private static volatile long dispatchCompletedAt;
    private static volatile long dispatchFailedAt;
    private static volatile long dispatchSequence;
    private static volatile long dispatchStartedAt;
    private static volatile long failureCount;
    private static volatile int lastActivityId;
    private static volatile long lastDispatchTime;
    private static volatile int lastModule;
    private static volatile long ownerThreadId;
    private static volatile long skippedCount;
    private static volatile long successCount;

    static {
        GETMODPC.classesInit0(96);
    }

    private static native void beginDispatch();

    public static native void cons();

    public static native long coso();

    public static native long csno();

    public static native void dispatch(Activity var0);

    public static synchronized native boolean dispatchNow(Activity var0);

    private static native boolean duplicate(Activity var0);

    private static native void finishFailure();

    private static native void finishSuccess();

    private static native void markModule(int var0);

    private static native void markSkipped();

    public static native void ncoo();

    public static native void ncso();

    public static native int nnsn();

    public static native void nsoc();

    public static native boolean ocon(Object var0);

    public static native long onoc();

    public static native boolean osoo();

    public static native long scno();

    public static native boolean socn();

    public static native long sooc();

    public static native void soso(int var0);

    public static native long ssos();

    private static native boolean staleActive();

    public static native boolean usable(Activity var0);
}

