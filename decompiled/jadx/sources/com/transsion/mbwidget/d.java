package com.transsion.mbwidget;

import ak.a0;
import android.app.Activity;
import android.app.Application;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.WorkManager;
import androidx.work.b0;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.launch.b;
import com.transsion.gslb.GslbSdk;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.mbwidget.data.SportWidgetPeriodicWorker;
import com.transsion.mbwidget.data.WidgetRefreshWorker;
import com.transsion.mbwidget.guide.AddWidgetDialog;
import com.transsnet.downloader.manager.p;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lj.a;
import sm.f;

/* compiled from: source */
public final class d extends a {

    /* renamed from: a  reason: collision with root package name */
    public static final d f55196a;

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f55197b = LazyKt.b(new c());

    /* renamed from: c  reason: collision with root package name */
    private static com.transsion.mbwidget.guide.a f55198c;

    /* renamed from: d  reason: collision with root package name */
    private static final long f55199d = 604800000;

    static {
        d dVar = new d();
        f55196a = dVar;
        p.f71502a.a(Utils.a()).e(dVar);
        Application a11 = Utils.a();
        a0 a0Var = a0.f50085a;
        Intrinsics.e(a11);
        if (a0Var.a(a11)) {
            dVar.q();
        } else {
            lg.a.f27369a.x("DeskWidget_", "Skip widget workers because storage or WorkManager is unavailable", false);
        }
    }

    private d() {
    }

    private final boolean l() {
        String value;
        Boolean m12;
        ConfigBean c11 = f.f2508c.a().c("widget_guide_enable", true);
        if (c11 == null || (value = c11.getValue()) == null || (m12 = StringsKt.m1(value)) == null) {
            return true;
        }
        return m12.booleanValue();
    }

    /* access modifiers changed from: private */
    public static final MMKV p() {
        MMKV I = MMKV.I("desk_widget");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    private final void q() {
        Object obj;
        Context context;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        b0 b0Var = (b0) ((b0.a) new b0.a(WidgetRefreshWorker.class, 30, timeUnit).a("desk_widget")).b();
        try {
            Result.Companion companion = Result.Companion;
            if (Build.VERSION.SDK_INT >= 24) {
                context = GslbSdk.context.createDeviceProtectedStorageContext();
            } else {
                context = GslbSdk.context;
            }
            WorkManager.a aVar = WorkManager.f954a;
            Intrinsics.e(context);
            WorkManager a11 = aVar.a(context);
            ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.KEEP;
            a11.e("unique_desk_widget", existingPeriodicWorkPolicy, b0Var);
            obj = Result.m1constructorimpl(aVar.a(context).e("unique_sport_widget_periodic", existingPeriodicWorkPolicy, (b0) ((b0.a) new b0.a(SportWidgetPeriodicWorker.class, 60, timeUnit).a("sport_widget_periodic")).b()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj);
        if (r02 != null) {
            a0.f50085a.g(r02);
            a.C0299a aVar2 = lg.a.f27369a;
            String message = r02.getMessage();
            aVar2.x("DeskWidget_", "Failed to schedule widget workers: " + message, false);
        }
    }

    public static /* synthetic */ boolean t(d dVar, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            function0 = null;
        }
        return dVar.s(function0);
    }

    public void e(DownloadBean downloadBean, String str) {
        String str2;
        Intrinsics.h(downloadBean, "bean");
        Activity b11 = com.blankj.utilcode.util.a.b();
        if (b11 != null) {
            str2 = b11.getLocalClassName();
        } else {
            str2 = null;
        }
        if (Intrinsics.c(str2, "com.transsion.subroom.activity.MainActivity")) {
            t(this, (Function0) null, 1, (Object) null);
        }
    }

    public final boolean i(Function0 function0) {
        long j11 = k().getLong("desk_widget_guide_show_first", 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("firstStartShow :");
        sb2.append(j11);
        if (j11 == 0) {
            return s(function0);
        }
        if (b.f1681a.b().getInt("k_open_day_count", 0) >= 3) {
            return s(function0);
        }
        return false;
    }

    public final com.transsion.mbwidget.guide.a j() {
        return f55198c;
    }

    public final MMKV k() {
        return (MMKV) f55197b.getValue();
    }

    public final boolean m() {
        boolean z10;
        int[] appWidgetIds = AppWidgetManager.getInstance(GslbSdk.context).getAppWidgetIds(new ComponentName(GslbSdk.context, HotSubjectWidgetProvider.class));
        if (appWidgetIds == null) {
            return false;
        }
        if (appWidgetIds.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        String str = Build.MANUFACTURER;
        Intrinsics.g(str, "MANUFACTURER");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.g(lowerCase, "toLowerCase(...)");
        return StringsKt.H(lowerCase, "xiaomi", true);
    }

    public final boolean o() {
        AppWidgetManager appWidgetManager;
        Object systemService = Utils.a().getSystemService("appwidget");
        if (systemService instanceof AppWidgetManager) {
            appWidgetManager = (AppWidgetManager) systemService;
        } else {
            appWidgetManager = null;
        }
        if (appWidgetManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return appWidgetManager.isRequestPinAppWidgetSupported();
        }
        return true;
    }

    public final void r(com.transsion.mbwidget.guide.a aVar) {
        f55198c = aVar;
    }

    public final boolean s(Function0 function0) {
        boolean z10;
        boolean z11 = false;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis() - k().getLong("desk_widget_guide_show_time", 0);
            boolean m11 = m();
            boolean o11 = o();
            boolean l11 = l();
            long j11 = f55199d;
            if (currentTimeMillis > j11) {
                z10 = true;
            } else {
                z10 = false;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("showAddDialog sup:");
            sb2.append(o11);
            sb2.append("， show:");
            sb2.append(m11);
            sb2.append(", over:");
            sb2.append(z10);
            sb2.append("，guideEnable:");
            sb2.append(l11);
            sb2.append(" ");
            if (l11 && o11 && !m11 && currentTimeMillis > j11) {
                Activity b11 = com.blankj.utilcode.util.a.b();
                if (!b11.isFinishing() && !b11.isDestroyed()) {
                    AddWidgetDialog addWidgetDialog = new AddWidgetDialog();
                    addWidgetDialog.t0(function0);
                    addWidgetDialog.g0(b11, "AddWidgetDialog");
                    z11 = true;
                }
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        return z11;
    }
}
