/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.transsion.shorttv_pugc.base.widget.toast.core.a$a;
import kotlin.jvm.internal.Intrinsics;

public final class a
implements Application.ActivityLifecycleCallbacks {
    public static final a$a b;
    private Activity a;

    static {
        a$a a$a;
        b = a$a = new a$a(null);
    }

    public final Activity a() {
        return this.a;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivityDestroyed(Activity activity) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivityPaused(Activity activity) {
        Intrinsics.h(activity, "activity");
        Activity activity2 = this.a;
        if (activity2 != activity) {
            return;
        }
        this.a = null;
    }

    public void onActivityResumed(Activity activity) {
        Intrinsics.h(activity, "activity");
        this.a = activity;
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

