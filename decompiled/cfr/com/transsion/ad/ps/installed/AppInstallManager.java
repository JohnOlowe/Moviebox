/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.installed;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.transsion.ad.db.pslink.AppInstalledBean;
import com.transsion.ad.ps.installed.AppInstallManager$getRecentHoursOpenEvent$2;
import com.transsion.ad.ps.installed.AppInstallManager$isMbTriggerApp$2;
import com.transsion.ad.ps.installed.AppInstallManager$onInstallEvent$1;
import com.transsion.ad.ps.installed.AppInstallManager$onOpenEvent$1;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import oi.a;

public final class AppInstallManager {
    public static final AppInstallManager a;

    static {
        AppInstallManager appInstallManager;
        a = appInstallManager = new AppInstallManager();
    }

    private AppInstallManager() {
    }

    public static /* synthetic */ Object c(AppInstallManager appInstallManager, Context context, long l8, Continuation continuation, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            l8 = 0x6DDD00L;
        }
        return appInstallManager.b(context, l8, continuation);
    }

    public final AppInstalledBean a(String object) {
        Intrinsics.h(object, "pkg");
        AppInstalledBean appInstalledBean = new AppInstalledBean((String)object, null, null, null, null, null, null, null, null, 510, null);
        object = SystemClock.elapsedRealtime();
        appInstalledBean.setInstallTime((Long)object);
        return appInstalledBean;
    }

    public final Object b(Context context, long l8, Continuation continuation) {
        i0 i02 = y0.b();
        AppInstallManager$getRecentHoursOpenEvent$2 appInstallManager$getRecentHoursOpenEvent$2 = new AppInstallManager$getRecentHoursOpenEvent$2(l8, context, null);
        return i.g(i02, appInstallManager$getRecentHoursOpenEvent$2, continuation);
    }

    public final Object d(Context context, String string2, Continuation continuation) {
        i0 i02 = y0.b();
        AppInstallManager$isMbTriggerApp$2 appInstallManager$isMbTriggerApp$2 = new AppInstallManager$isMbTriggerApp$2(context, string2, null);
        return i.g(i02, appInstallManager$isMbTriggerApp$2, continuation);
    }

    public final void e(Context object, AppInstalledBean appInstalledBean) {
        Intrinsics.h(object, "context");
        Intrinsics.h(appInstalledBean, "appInfo");
        String string2 = appInstalledBean.getPackageName();
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            a a9 = oi.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("AppInstallManager --> onInstallEvent(\u5305\u540d\u4e3a\u7a7a) --> appInfo = ");
            ((StringBuilder)object).append(appInstalledBean);
            String string3 = ((StringBuilder)object).toString();
            oi.a.m(a9, string3, 0, false, 6, null);
            return;
        }
        n0 n02 = o0.a(y0.b());
        AppInstallManager$onInstallEvent$1 appInstallManager$onInstallEvent$1 = new AppInstallManager$onInstallEvent$1((Context)object, appInstalledBean, null);
        i.d(n02, null, null, appInstallManager$onInstallEvent$1, 3, null);
    }

    public final void f(Context object, String string2) {
        Intrinsics.h(object, "context");
        String string3 = "packageName";
        Intrinsics.h(string2, string3);
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            a a9 = oi.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("AppInstallManager --> onOpenEvent(\u5305\u540d\u4e3a\u7a7a) --> packageName = ");
            ((StringBuilder)object).append(string2);
            String string4 = ((StringBuilder)object).toString();
            oi.a.m(a9, string4, 0, false, 6, null);
            return;
        }
        n0 n02 = o0.a(y0.b());
        AppInstallManager$onOpenEvent$1 appInstallManager$onOpenEvent$1 = new AppInstallManager$onOpenEvent$1((Context)object, string2, null);
        i.d(n02, null, null, appInstallManager$onOpenEvent$1, 3, null);
    }
}

