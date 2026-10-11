package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class i implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    private Activity f66181a;

    /* renamed from: b  reason: collision with root package name */
    private ToastImpl f66182b;

    public i(Activity activity) {
        this.f66181a = activity;
    }

    public final Activity a() {
        return this.f66181a;
    }

    public final void b(ToastImpl toastImpl) {
        this.f66182b = toastImpl;
        Activity activity = this.f66181a;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                Intrinsics.e(activity);
                activity.registerActivityLifecycleCallbacks(this);
                return;
            }
            Intrinsics.e(activity);
            activity.getApplication().registerActivityLifecycleCallbacks(this);
        }
    }

    public final void c() {
        this.f66182b = null;
        Activity activity = this.f66181a;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                Intrinsics.e(activity);
                activity.unregisterActivityLifecycleCallbacks(this);
                return;
            }
            Intrinsics.e(activity);
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivityDestroyed(Activity activity) {
        Intrinsics.h(activity, "activity");
        if (this.f66181a == activity) {
            ToastImpl toastImpl = this.f66182b;
            if (toastImpl != null) {
                Intrinsics.e(toastImpl);
                toastImpl.e();
            }
            c();
            this.f66181a = null;
        }
    }

    public void onActivityPaused(Activity activity) {
        ToastImpl toastImpl;
        Intrinsics.h(activity, "activity");
        if (this.f66181a == activity && (toastImpl = this.f66182b) != null) {
            Intrinsics.e(toastImpl);
            toastImpl.e();
        }
    }

    public void onActivityResumed(Activity activity) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
        Intrinsics.h(bundle, "outState");
    }

    public void onActivityStarted(Activity activity) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivityStopped(Activity activity) {
        Intrinsics.h(activity, "activity");
    }
}
