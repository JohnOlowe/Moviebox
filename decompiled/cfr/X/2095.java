/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.GETMODPC;

public final class 2095
implements Application.ActivityLifecycleCallbacks {
    static {
        GETMODPC.classesInit0(94);
    }

    public static native void socs(Object var0);

    public native void onActivityCreated(Activity var1, Bundle var2);

    public native void onActivityDestroyed(Activity var1);

    public native void onActivityPaused(Activity var1);

    public native void onActivityResumed(Activity var1);

    public native void onActivitySaveInstanceState(Activity var1, Bundle var2);

    public native void onActivityStarted(Activity var1);

    public native void onActivityStopped(Activity var1);
}

