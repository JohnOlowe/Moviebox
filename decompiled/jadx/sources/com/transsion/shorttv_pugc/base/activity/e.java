package com.transsion.shorttv_pugc.base.activity;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public abstract class e {
    public static final void a(String str, Activity activity) {
        Intrinsics.h(str, "tag");
        Intrinsics.h(activity, "activity");
        a.C0299a aVar = a.f27369a;
        String localClassName = activity.getLocalClassName();
        aVar.p(str, new String[]{localClassName + " onDestroy"}, true);
    }

    public static /* synthetic */ void b(String str, Activity activity, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "CommonInfo";
        }
        a(str, activity);
    }

    public static final void c(String str, Activity activity) {
        Intrinsics.h(str, "tag");
        Intrinsics.h(activity, "activity");
        a.C0299a aVar = a.f27369a;
        String localClassName = activity.getLocalClassName();
        aVar.p(str, new String[]{localClassName + " onPause"}, true);
    }

    public static /* synthetic */ void d(String str, Activity activity, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "CommonInfo";
        }
        c(str, activity);
    }

    public static final void e(String str, Activity activity) {
        Intrinsics.h(str, "tag");
        Intrinsics.h(activity, "activity");
        a.C0299a aVar = a.f27369a;
        String localClassName = activity.getLocalClassName();
        aVar.p(str, new String[]{localClassName + " onResume"}, true);
    }

    public static /* synthetic */ void f(String str, Activity activity, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "CommonInfo";
        }
        e(str, activity);
    }
}
