/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report;

import android.os.SystemClock;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.g0;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.AppPeriodReport$startTimer$$inlined$timerTask$1;
import com.transsion.baselib.report.launch.b;
import com.transsion.mb.config.manager.ConfigBean;
import hj.i;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class AppPeriodReport
implements f {
    public static final AppPeriodReport a;
    private static Timer b;
    private static TimerTask c;
    private static final boolean d;
    private static long e;
    private static boolean f;
    private static Long g;
    private static long h;

    static {
        boolean bl;
        boolean bl2;
        AppPeriodReport appPeriodReport;
        a = appPeriodReport = new AppPeriodReport();
        String string2 = "app_period_report_debug";
        int n8 = 3;
        d = bl2 = appPeriodReport.c(string2, n8);
        long l8 = bl2 ? 5000L : 300000L;
        e = l8;
        f = bl = true;
        long l9 = bl2 ? 300L : 3000L;
        h = l9;
    }

    private AppPeriodReport() {
    }

    public static final /* synthetic */ long a() {
        return e;
    }

    private final boolean c(String string2, int n8) {
        try {
            return Log.isLoggable(string2, n8);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return false;
        }
    }

    public static /* synthetic */ void e(AppPeriodReport appPeriodReport, Long l8, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            l8 = null;
        }
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        appPeriodReport.d(l8, bl);
    }

    public final void b() {
        long l8;
        Object object = sm.f.c.a();
        Object object2 = "key_app_period_report";
        long l9 = (object = ((sm.f)object).c((String)object2, false)) != null && (object = ((ConfigBean)object).getValue()) != null && (object = StringsKt.x((String)object)) != null ? (Long)object : e;
        long l10 = l9 - (l8 = 0L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 == false) {
            l9 = e;
        }
        e = l9;
        long l12 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l12 <= 0) {
            object2 = lg.a.a;
            l8 = e;
            object = new StringBuilder();
            ((StringBuilder)object).append("event close period ");
            ((StringBuilder)object).append(l8);
            ((StringBuilder)object).append(" ");
            String string2 = ((StringBuilder)object).toString();
            a$a.f((a$a)object2, "AppPeriodReport", string2, false, 4, null);
            object = g0.i.a().getLifecycle();
            object2 = a;
            ((Lifecycle)object).d((t)object2);
            return;
        }
        this.f(true);
        object = g0.i.a().getLifecycle();
        object2 = a;
        ((Lifecycle)object).a((t)object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void d(Long l8, boolean bl) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        long l9;
        Long l10;
        long l11;
        long l12;
        boolean bl2;
        int n8 = 1;
        long l13 = SystemClock.elapsedRealtime();
        long l14 = e;
        if (l8 != null && !(bl2 = (l12 = (l11 = l8.longValue()) - l14) == 0L ? 0 : (l12 < 0L ? -1 : 1))) {
            l14 = e;
            l10 = l14;
        } else {
            l10 = g;
            if (l10 != null) {
                l14 = l10;
                l14 = l13 - l14;
                l10 = l14;
            } else {
                bl2 = false;
                l10 = null;
            }
        }
        Object object5 = l13;
        g = object5;
        if (l10 == null) return;
        l13 = l10;
        long l15 = l13 - (l9 = h);
        long l16 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
        if (l16 <= 0) {
            return;
        }
        object5 = bl ? "app_background" : "app_foreground";
        Object object6 = object5;
        object5 = "0";
        String string2 = "keyAliveOff";
        Object object7 = "alive_off";
        if (bl) {
            Locale locale = Locale.US;
            object4 = new SimpleDateFormat("yyyyMMdd", locale);
            object3 = new Date();
            object4 = ((DateFormat)object4).format((Date)object3);
            object3 = com.transsion.baselib.report.launch.b.a;
            MMKV mMKV = ((b)object3).b();
            String string3 = mMKV.getString((String)(object2 = "k_last_bg_alive_date"), (String)(object = ""));
            if (string3 != null) {
                object = string3;
            }
            boolean bl3 = Intrinsics.c(object4, object);
            if (!bl3) {
                ((b)object3).b().putString((String)object2, (String)object4);
                object4 = i.a;
                object3 = sm.f.c.a().c(string2, n8 != 0);
                if (object3 == null || (object3 = ((ConfigBean)object3).getValue()) == null) {
                    object3 = object5;
                }
                object3 = TuplesKt.a(object7, object3);
                Pair[] pairArray = new Pair[n8];
                pairArray[0] = object3;
                object3 = MapsKt.j(pairArray);
                String string4 = "app_bg_alive";
                object2 = "app_perf";
                ((i)object4).s(string4, (String)object2, (Map)object3);
            }
        }
        object = lg.a.a;
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("report event ");
        ((StringBuilder)object4).append((String)object6);
        object3 = " ";
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(l10);
        String string5 = ((StringBuilder)object4).toString();
        int n9 = 4;
        String string6 = "AppPeriodReport";
        a$a.f((a$a)object, string6, string5, false, n9, null);
        object2 = new HashMap();
        object4 = sm.f.c.a();
        Object object8 = ((sm.f)object4).c(string2, n8 != 0);
        if (object8 != null && (object8 = ((ConfigBean)object8).getValue()) != null) {
            object5 = object8;
        }
        ((HashMap)object2).put(object7, object5);
        object7 = i.a;
        object4 = "";
        long l17 = l10;
        ((i)object7).H((String)object4, (String)object6, l17, (Map)object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void f(boolean bl) {
        Throwable throwable2;
        Object object;
        block11: {
            Unit unit;
            block10: {
                long l8 = e;
                long l9 = 0L;
                long l10 = l8 - l9;
                long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                if (l11 <= 0) {
                    a$a a$a = lg.a.a;
                    l9 = e;
                    Object object2 = new StringBuilder();
                    ((StringBuilder)object2).append("close period ");
                    ((StringBuilder)object2).append(l9);
                    Object object3 = " ";
                    ((StringBuilder)object2).append((String)object3);
                    String string2 = ((StringBuilder)object2).toString();
                    int n8 = 4;
                    String string3 = "AppPeriodReport";
                    a$a.f(a$a, string3, string2, false, n8, null);
                    object2 = b;
                    if (object2 != null) {
                        ((Timer)object2).purge();
                    }
                    if ((object2 = b) != null) {
                        ((Timer)object2).cancel();
                    }
                    if ((object2 = c) != null) {
                        ((TimerTask)object2).cancel();
                    }
                    object2 = g0.i.a().getLifecycle();
                    object3 = a;
                    ((Lifecycle)object2).d((t)object3);
                    return;
                }
                l11 = (long)f;
                unit = null;
                if (bl != l11) {
                    int n9 = 1;
                    AppPeriodReport.e(this, null, (boolean)l11, n9, null);
                }
                f = bl;
                object = c;
                if (object != null) {
                    ((TimerTask)object).cancel();
                }
                c = null;
                object = b;
                if (object != null) {
                    ((Timer)object).cancel();
                }
                if ((object = b) != null) {
                    ((Timer)object).purge();
                }
                b = null;
                b = object = new Timer();
                c = object = new AppPeriodReport$startTimer$$inlined$timerTask$1(bl);
                try {
                    Result$Companion result$Companion = Result.Companion;
                    Timer timer = b;
                    if (timer == null) break block10;
                    TimerTask timerTask2 = c;
                    long l12 = e;
                    timer.schedule(timerTask2, l12, l12);
                    unit = Unit.a;
                }
                catch (Throwable throwable2) {
                    break block11;
                }
            }
            Result.constructor-impl(unit);
            return;
        }
        object = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
    }

    public /* synthetic */ void onCreate(u u8) {
        androidx.lifecycle.e.a(this, u8);
    }

    public /* synthetic */ void onDestroy(u u8) {
        androidx.lifecycle.e.b(this, u8);
    }

    public /* synthetic */ void onPause(u u8) {
        androidx.lifecycle.e.c(this, u8);
    }

    public /* synthetic */ void onResume(u u8) {
        androidx.lifecycle.e.d(this, u8);
    }

    public void onStart(u object) {
        Intrinsics.h(object, "owner");
        androidx.lifecycle.e.e(this, (u)object);
        a$a a$a = lg.a.a;
        long l8 = e;
        object = new StringBuilder();
        ((StringBuilder)object).append("onStart ");
        ((StringBuilder)object).append(l8);
        String string2 = " ";
        ((StringBuilder)object).append(string2);
        String string3 = ((StringBuilder)object).toString();
        int n8 = 4;
        String string4 = "AppPeriodReport";
        a$a.f(a$a, string4, string3, false, n8, null);
        object = g;
        if (object == null) {
            long l9 = SystemClock.elapsedRealtime();
            g = object = Long.valueOf(l9);
        }
        this.f(false);
    }

    public void onStop(u object) {
        Intrinsics.h(object, "owner");
        androidx.lifecycle.e.f(this, (u)object);
        a$a a$a = lg.a.a;
        long l8 = e;
        object = new StringBuilder();
        ((StringBuilder)object).append("onStop ");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(" ");
        String string2 = ((StringBuilder)object).toString();
        a$a.f(a$a, "AppPeriodReport", string2, false, 4, null);
        this.f(true);
    }
}

