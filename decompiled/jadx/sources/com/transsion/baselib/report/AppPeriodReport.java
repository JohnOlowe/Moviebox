package com.transsion.baselib.report;

import android.os.SystemClock;
import android.util.Log;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.g0;
import androidx.lifecycle.u;
import com.transsion.baselib.report.launch.b;
import com.transsion.mb.config.manager.ConfigBean;
import hj.i;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;

/* compiled from: source */
public final class AppPeriodReport implements f {

    /* renamed from: a  reason: collision with root package name */
    public static final AppPeriodReport f1659a;

    /* renamed from: b  reason: collision with root package name */
    private static Timer f1660b;

    /* renamed from: c  reason: collision with root package name */
    private static TimerTask f1661c;

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f1662d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static long f1663e;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f1664f = true;

    /* renamed from: g  reason: collision with root package name */
    private static Long f1665g;

    /* renamed from: h  reason: collision with root package name */
    private static long f1666h;

    static {
        long j11;
        long j12;
        AppPeriodReport appPeriodReport = new AppPeriodReport();
        f1659a = appPeriodReport;
        boolean c11 = appPeriodReport.c("app_period_report_debug", 3);
        f1662d = c11;
        if (c11) {
            j11 = 5000;
        } else {
            j11 = 300000;
        }
        f1663e = j11;
        if (c11) {
            j12 = 300;
        } else {
            j12 = 3000;
        }
        f1666h = j12;
    }

    private AppPeriodReport() {
    }

    private final boolean c(String str, int i11) {
        try {
            return Log.isLoggable(str, i11);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    public static /* synthetic */ void e(AppPeriodReport appPeriodReport, Long l11, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            l11 = null;
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        appPeriodReport.d(l11, z10);
    }

    public final void b() {
        long j11;
        String value;
        Long x10;
        ConfigBean c11 = sm.f.f2508c.a().c("key_app_period_report", false);
        if (c11 == null || (value = c11.getValue()) == null || (x10 = StringsKt.x(value)) == null) {
            j11 = f1663e;
        } else {
            j11 = x10.longValue();
        }
        if (j11 == 0) {
            j11 = f1663e;
        }
        f1663e = j11;
        if (j11 <= 0) {
            a.C0299a aVar = a.f27369a;
            long j12 = f1663e;
            a.C0299a.f(aVar, "AppPeriodReport", "event close period " + j12 + " ", false, 4, (Object) null);
            g0.f10961i.a().getLifecycle().d(f1659a);
            return;
        }
        f(true);
        g0.f10961i.a().getLifecycle().a(f1659a);
    }

    public final void d(Long l11, boolean z10) {
        Long l12;
        String str;
        String value;
        String str2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j11 = f1663e;
        if (l11 != null && l11.longValue() == j11) {
            l12 = Long.valueOf(f1663e);
        } else {
            Long l13 = f1665g;
            if (l13 != null) {
                l12 = Long.valueOf(elapsedRealtime - l13.longValue());
            } else {
                l12 = null;
            }
        }
        f1665g = Long.valueOf(elapsedRealtime);
        if (l12 != null && l12.longValue() > f1666h) {
            if (z10) {
                str = "app_background";
            } else {
                str = "app_foreground";
            }
            String str3 = str;
            String str4 = "0";
            if (z10) {
                String format = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
                b bVar = b.f1681a;
                String str5 = "";
                String string = bVar.b().getString("k_last_bg_alive_date", str5);
                if (string != null) {
                    str5 = string;
                }
                if (!Intrinsics.c(format, str5)) {
                    bVar.b().putString("k_last_bg_alive_date", format);
                    i iVar = i.f61672a;
                    ConfigBean c11 = sm.f.f2508c.a().c("keyAliveOff", true);
                    if (c11 == null || (str2 = c11.getValue()) == null) {
                        str2 = str4;
                    }
                    iVar.s("app_bg_alive", "app_perf", MapsKt.j(TuplesKt.a("alive_off", str2)));
                }
            }
            a.C0299a aVar = a.f27369a;
            a.C0299a.f(aVar, "AppPeriodReport", "report event " + str3 + " " + l12, false, 4, (Object) null);
            HashMap hashMap = new HashMap();
            ConfigBean c12 = sm.f.f2508c.a().c("keyAliveOff", true);
            if (!(c12 == null || (value = c12.getValue()) == null)) {
                str4 = value;
            }
            hashMap.put("alive_off", str4);
            i.f61672a.H("", str3, l12.longValue(), hashMap);
        }
    }

    public final void f(boolean z10) {
        if (f1663e <= 0) {
            a.C0299a aVar = a.f27369a;
            long j11 = f1663e;
            a.C0299a.f(aVar, "AppPeriodReport", "close period " + j11 + " ", false, 4, (Object) null);
            Timer timer = f1660b;
            if (timer != null) {
                timer.purge();
            }
            Timer timer2 = f1660b;
            if (timer2 != null) {
                timer2.cancel();
            }
            TimerTask timerTask = f1661c;
            if (timerTask != null) {
                timerTask.cancel();
            }
            g0.f10961i.a().getLifecycle().d(f1659a);
            return;
        }
        boolean z11 = f1664f;
        Unit unit = null;
        if (z10 != z11) {
            e(this, (Long) null, z11, 1, (Object) null);
        }
        f1664f = z10;
        TimerTask timerTask2 = f1661c;
        if (timerTask2 != null) {
            timerTask2.cancel();
        }
        f1661c = null;
        Timer timer3 = f1660b;
        if (timer3 != null) {
            timer3.cancel();
        }
        Timer timer4 = f1660b;
        if (timer4 != null) {
            timer4.purge();
        }
        f1660b = null;
        f1660b = new Timer();
        f1661c = new AppPeriodReport$startTimer$$inlined$timerTask$1(z10);
        try {
            Result.Companion companion = Result.Companion;
            Timer timer5 = f1660b;
            if (timer5 != null) {
                TimerTask timerTask3 = f1661c;
                long j12 = f1663e;
                timer5.schedule(timerTask3, j12, j12);
                unit = Unit.f74408a;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public /* synthetic */ void onCreate(u uVar) {
        e.a(this, uVar);
    }

    public /* synthetic */ void onDestroy(u uVar) {
        e.b(this, uVar);
    }

    public /* synthetic */ void onPause(u uVar) {
        e.c(this, uVar);
    }

    public /* synthetic */ void onResume(u uVar) {
        e.d(this, uVar);
    }

    public void onStart(u uVar) {
        Intrinsics.h(uVar, "owner");
        e.e(this, uVar);
        a.C0299a aVar = a.f27369a;
        long j11 = f1663e;
        a.C0299a.f(aVar, "AppPeriodReport", "onStart " + j11 + " ", false, 4, (Object) null);
        if (f1665g == null) {
            f1665g = Long.valueOf(SystemClock.elapsedRealtime());
        }
        f(false);
    }

    public void onStop(u uVar) {
        Intrinsics.h(uVar, "owner");
        e.f(this, uVar);
        a.C0299a aVar = a.f27369a;
        long j11 = f1663e;
        a.C0299a.f(aVar, "AppPeriodReport", "onStop " + j11 + " ", false, 4, (Object) null);
        f(true);
    }
}
