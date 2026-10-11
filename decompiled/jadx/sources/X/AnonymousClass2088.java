package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.GETMODPC;

/* renamed from: X.2088  reason: invalid class name */
public final class AnonymousClass2088 implements Application.ActivityLifecycleCallbacks {
    static {
        GETMODPC.classesInit0(80);
    }

    public AnonymousClass2088() {
    }

    public native void onActivityCreated(Activity activity, Bundle bundle);

    public native void onActivityDestroyed(Activity activity);

    public native void onActivityPaused(Activity activity);

    public native void onActivityResumed(Activity activity);

    public native void onActivitySaveInstanceState(Activity activity, Bundle bundle);

    public native void onActivityStarted(Activity activity);

    public native void onActivityStopped(Activity activity);
}
