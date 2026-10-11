package com.transsnet.downloader.util;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.PowerManager;
import bf.c;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a;
import com.blankj.utilcode.util.c0;
import com.cloud.tmc.integration.event.EventConstants;
import com.transsion.baselib.report.launch.b;
import com.transsion.baselib.utils.ActivityPermissionUtil;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.dialog.RequestAuthorizationDialog;
import hj.i;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import sm.f;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f71896a = new d();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f71897b;

    private d() {
    }

    public static /* synthetic */ void f(d dVar, Context context, String str, Function0 function0, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            function0 = null;
        }
        dVar.e(context, str, function0);
    }

    /* access modifiers changed from: private */
    public static final Unit g(Ref.BooleanRef booleanRef, Context context, String str, Function0 function0) {
        booleanRef.element = true;
        f71896a.l(context, str, function0);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void h(Ref.BooleanRef booleanRef, Context context, DialogInterface dialogInterface) {
        if (!booleanRef.element) {
            c.f36111a.c(context);
        }
    }

    public static /* synthetic */ void m(d dVar, Context context, String str, Function0 function0, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            function0 = null;
        }
        dVar.l(context, str, function0);
    }

    /* access modifiers changed from: private */
    public static final Unit n(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    public final void d() {
        b bVar = b.f1681a;
        bVar.b().putLong("key_showed_times", bVar.b().getLong("key_showed_times", 0) + 1);
        bVar.b().putLong("key_show_last_time", System.currentTimeMillis());
    }

    public final void e(Context context, String str, Function0 function0) {
        long j11;
        int i11;
        String value;
        Integer v11;
        String value2;
        Long x10;
        Context context2 = context;
        String str2 = str;
        Function0 function02 = function0;
        Intrinsics.h(context2, "context");
        Intrinsics.h(str2, "pageFrom");
        b bVar = b.f1681a;
        long j12 = 0;
        long j13 = bVar.b().getLong("key_show_last_time", 0);
        long j14 = bVar.b().getLong("key_showed_times", 0);
        f.a aVar = f.f2508c;
        ConfigBean c11 = aVar.a().c("key_total_show_times", false);
        long j15 = 3;
        if (c11 == null || (value2 = c11.getValue()) == null || (x10 = StringsKt.x(value2)) == null) {
            j11 = 3;
        } else {
            j11 = x10.longValue();
        }
        if (j11 > 0) {
            j15 = j11;
        }
        ConfigBean c12 = aVar.a().c("sb_battery_interval_day", false);
        int i12 = 10;
        if (c12 == null || (value = c12.getValue()) == null || (v11 = StringsKt.v(value)) == null) {
            i11 = 10;
        } else {
            i11 = v11.intValue();
        }
        if (i11 > 0) {
            i12 = i11;
        }
        boolean f11 = c0.f(j13);
        if (TimeUtilKt.c() - TimeUtilKt.d(j13) > i12) {
            bVar.b().putLong("key_showed_times", 0);
        } else {
            j12 = j14;
        }
        if (f11 || j15 <= j12) {
            if (function02 != null) {
                function0.invoke();
            }
        } else if (!j(context)) {
            RequestAuthorizationDialog a11 = RequestAuthorizationDialog.f70787g.a();
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            a11.t0(new b(booleanRef, context2, str2, function02));
            Dialog dialog = a11.getDialog();
            if (dialog != null) {
                dialog.setCanceledOnTouchOutside(true);
            }
            a11.j0(new c(booleanRef, context2));
            if (c.f36111a.b(a11, "authorization_dialog")) {
                a11.k0(context2, "authorization_dialog");
            }
        } else if (function02 != null) {
            function0.invoke();
        }
    }

    public final void i(String str) {
        Intrinsics.h(str, "pageFrom");
        Activity b11 = a.b();
        if (b11 != null && !b11.isFinishing() && !b11.isDestroyed()) {
            f(f71896a, b11, str, (Function0) null, 4, (Object) null);
        }
    }

    public final boolean j(Context context) {
        Intrinsics.h(context, "context");
        Object systemService = context.getSystemService("power");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        boolean isIgnoringBatteryOptimizations = ((PowerManager) systemService).isIgnoringBatteryOptimizations(Utils.a().getPackageName());
        if (!f71897b) {
            HashMap hashMap = new HashMap();
            hashMap.put("battery_opt", String.valueOf(isIgnoringBatteryOptimizations));
            i.f61672a.s("battery_opt", "app_perf", hashMap);
            f71897b = true;
        }
        return isIgnoringBatteryOptimizations;
    }

    public final void k(Context context) {
        Intrinsics.h(context, "context");
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
            context.startActivity(intent);
            HashMap hashMap = new HashMap();
            hashMap.put(EventConstants.KEY_ACTION, "system_battery_page_show");
            i.f61672a.D("download_authorization", hashMap);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void l(Context context, String str, Function0 function0) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "pageFrom");
        try {
            ActivityPermissionUtil.f52583a.d("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "android.settings.APPLICATION_DETAILS_SETTINGS", 11101, new a(function0));
            HashMap hashMap = new HashMap();
            hashMap.put(EventConstants.KEY_ACTION, "system_dialog_show");
            hashMap.put(WebConstants.PAGE_FROM, str);
            i.f61672a.D("download_authorization", hashMap);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
