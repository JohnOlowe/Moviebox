package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.GETMODPC;

/* renamed from: X.2095  reason: invalid class name */
public final class AnonymousClass2095 implements Application.ActivityLifecycleCallbacks {
    static {
        GETMODPC.classesInit0(94);
    }

    public AnonymousClass2095() {
    }

    public static native void socs(Object obj);

    public native void onActivityCreated(Activity activity, Bundle bundle);

    public native void onActivityDestroyed(Activity activity);

    public native void onActivityPaused(Activity activity);

    public native void onActivityResumed(Activity activity);

    public native void onActivitySaveInstanceState(Activity activity, Bundle bundle);

    public native void onActivityStarted(Activity activity);

    public native void onActivityStopped(Activity activity);
}
