package com.transsion.baseui.activity;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public abstract class k {
    public static final void a(String str) {
        Intrinsics.h(str, "tag");
        a.f27369a.p(str, new String[]{"Application onCreate"}, true);
    }

    public static /* synthetic */ void b(String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "CommonInfo";
        }
        a(str);
    }

    public static final void c(String str, Activity activity) {
        Intrinsics.h(str, "tag");
        Intrinsics.h(activity, "activity");
        a.C0299a aVar = a.f27369a;
        String localClassName = activity.getLocalClassName();
        aVar.p(str, new String[]{localClassName + " onCreate"}, true);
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
        aVar.p(str, new String[]{localClassName + " onDestroy"}, true);
    }

    public static /* synthetic */ void f(String str, Activity activity, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "CommonInfo";
        }
        e(str, activity);
    }

    public static final void g(String str, Fragment fragment, boolean z10, String str2) {
        Intrinsics.h(str, "tag");
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str2, OfflineConstantsKt.OFFLINE_DOWNLOAD_CHANNEL_MODE_OTHER);
        a.C0299a aVar = a.f27369a;
        String simpleName = fragment.getClass().getSimpleName();
        aVar.p(str, new String[]{simpleName + " hidden=" + z10 + " " + str2}, true);
    }

    public static /* synthetic */ void h(String str, Fragment fragment, boolean z10, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "CommonInfo";
        }
        if ((i11 & 8) != 0) {
            str2 = "";
        }
        g(str, fragment, z10, str2);
    }

    public static final void i(String str, Activity activity) {
        Intrinsics.h(str, "tag");
        Intrinsics.h(activity, "activity");
        a.C0299a aVar = a.f27369a;
        String localClassName = activity.getLocalClassName();
        aVar.p(str, new String[]{localClassName + " onPause"}, true);
    }

    public static final void j(String str, Fragment fragment, String str2) {
        Intrinsics.h(str, "tag");
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str2, OfflineConstantsKt.OFFLINE_DOWNLOAD_CHANNEL_MODE_OTHER);
        a.C0299a aVar = a.f27369a;
        String simpleName = fragment.getClass().getSimpleName();
        aVar.p(str, new String[]{simpleName + " onPause " + str2}, true);
    }

    public static /* synthetic */ void k(String str, Activity activity, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "CommonInfo";
        }
        i(str, activity);
    }

    public static /* synthetic */ void l(String str, Fragment fragment, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "CommonInfo";
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        j(str, fragment, str2);
    }

    public static final void m(String str, Activity activity) {
        Intrinsics.h(str, "tag");
        Intrinsics.h(activity, "activity");
        a.C0299a aVar = a.f27369a;
        String localClassName = activity.getLocalClassName();
        aVar.p(str, new String[]{localClassName + " onResume"}, true);
    }

    public static final void n(String str, Fragment fragment, String str2) {
        Intrinsics.h(str, "tag");
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str2, OfflineConstantsKt.OFFLINE_DOWNLOAD_CHANNEL_MODE_OTHER);
        a.C0299a aVar = a.f27369a;
        String simpleName = fragment.getClass().getSimpleName();
        aVar.p(str, new String[]{simpleName + " onResume " + str2}, true);
    }

    public static /* synthetic */ void o(String str, Activity activity, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "CommonInfo";
        }
        m(str, activity);
    }

    public static /* synthetic */ void p(String str, Fragment fragment, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "CommonInfo";
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        n(str, fragment, str2);
    }
}
