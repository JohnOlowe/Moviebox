/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Activity;
import android.app.Application;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.j0;
import com.cloud.tmc.miniapp.dialog.b;
import com.transsion.shorttv_pugc.base.widget.toast.core.ToastImpl;
import kotlin.jvm.internal.Intrinsics;

public final class i
implements Application.ActivityLifecycleCallbacks {
    private Activity a;
    private ToastImpl b;

    public i(Activity activity) {
        this.a = activity;
    }

    public final Activity a() {
        return this.a;
    }

    public final void b(ToastImpl object) {
        this.b = object;
        object = this.a;
        if (object == null) {
            return;
        }
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            Intrinsics.e(object);
            j0.a((Activity)object, this);
        } else {
            Intrinsics.e(object);
            object = ((Activity)object).getApplication();
            ((Application)object).registerActivityLifecycleCallbacks(this);
        }
    }

    public final void c() {
        this.b = null;
        ContextWrapper contextWrapper = this.a;
        if (contextWrapper == null) {
            return;
        }
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            Intrinsics.e(contextWrapper);
            com.cloud.tmc.miniapp.dialog.b.a((Activity)contextWrapper, this);
        } else {
            Intrinsics.e(contextWrapper);
            contextWrapper = ((Activity)contextWrapper).getApplication();
            ((Application)contextWrapper).unregisterActivityLifecycleCallbacks(this);
        }
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivityDestroyed(Activity object) {
        Intrinsics.h(object, "activity");
        Activity activity = this.a;
        if (activity != object) {
            return;
        }
        object = this.b;
        if (object != null) {
            Intrinsics.e(object);
            ((ToastImpl)object).e();
        }
        this.c();
        this.a = null;
    }

    public void onActivityPaused(Activity object) {
        Intrinsics.h(object, "activity");
        Activity activity = this.a;
        if (activity != object) {
            return;
        }
        object = this.b;
        if (object == null) {
            return;
        }
        Intrinsics.e(object);
        ((ToastImpl)object).e();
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

