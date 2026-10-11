package com.transsion.ad.ps.installed;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.transsion.ad.db.pslink.AppInstalledBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.push.PushConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import oi.a;

/* compiled from: source */
public final class AppInstallManager {

    /* renamed from: a  reason: collision with root package name */
    public static final AppInstallManager f51554a = new AppInstallManager();

    private AppInstallManager() {
    }

    public static /* synthetic */ Object c(AppInstallManager appInstallManager, Context context, long j11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = 7200000;
        }
        return appInstallManager.b(context, j11, continuation);
    }

    public final AppInstalledBean a(String str) {
        Intrinsics.h(str, PushConstants.PROVIDER_FIELD_PKG);
        AppInstalledBean appInstalledBean = new AppInstalledBean(str, (String) null, (String) null, (String) null, (String) null, (String) null, (Double) null, (Long) null, (Long) null, DownloadException.EXCEPTION_IO_SSL_HANDSHAKE, (DefaultConstructorMarker) null);
        appInstalledBean.setInstallTime(Long.valueOf(SystemClock.elapsedRealtime()));
        return appInstalledBean;
    }

    public final Object b(Context context, long j11, Continuation continuation) {
        return i.g(y0.b(), new AppInstallManager$getRecentHoursOpenEvent$2(j11, context, (Continuation<? super AppInstallManager$getRecentHoursOpenEvent$2>) null), continuation);
    }

    public final Object d(Context context, String str, Continuation continuation) {
        return i.g(y0.b(), new AppInstallManager$isMbTriggerApp$2(context, str, (Continuation<? super AppInstallManager$isMbTriggerApp$2>) null), continuation);
    }

    public final void e(Context context, AppInstalledBean appInstalledBean) {
        Intrinsics.h(context, "context");
        Intrinsics.h(appInstalledBean, TmcConstants.EXTRA_APPINFO);
        if (TextUtils.isEmpty(appInstalledBean.getPackageName())) {
            a aVar = a.f62864a;
            a.m(aVar, "AppInstallManager --> onInstallEvent(包名为空) --> appInfo = " + appInstalledBean, 0, false, 6, (Object) null);
            return;
        }
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AppInstallManager$onInstallEvent$1(context, appInstalledBean, (Continuation<? super AppInstallManager$onInstallEvent$1>) null), 3, (Object) null);
    }

    public final void f(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "packageName");
        if (TextUtils.isEmpty(str)) {
            a aVar = a.f62864a;
            a.m(aVar, "AppInstallManager --> onOpenEvent(包名为空) --> packageName = " + str, 0, false, 6, (Object) null);
            return;
        }
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AppInstallManager$onOpenEvent$1(context, str, (Continuation<? super AppInstallManager$onOpenEvent$1>) null), 3, (Object) null);
    }
}
