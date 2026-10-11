/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.consume;

import android.app.Activity;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.firebase.perf.metrics.a;
import com.transsion.startup.pref.consume.b;
import com.transsion.startup.pref.consume.c$a;
import com.transsion.startup.pref.consume.c$b;
import hj.i;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import lg.a$a;

public final class c {
    public static final c a;
    private static long b;
    private static long c;
    private static long d;
    private static long e;
    private static long f;
    private static long g;
    private static boolean h;
    private static boolean i;
    private static boolean j;
    private static boolean k;
    private static boolean l;
    private static boolean m;

    static {
        c c9;
        a = c9 = new c();
        h = true;
    }

    private c() {
    }

    public static final /* synthetic */ long a() {
        return f;
    }

    public static final /* synthetic */ long b() {
        return b;
    }

    public static final /* synthetic */ long c() {
        return c;
    }

    public static final /* synthetic */ void d(boolean bl) {
        j = bl;
    }

    public static final /* synthetic */ void e(boolean bl) {
        i = bl;
    }

    public static final /* synthetic */ void f(long l8) {
        f = l8;
    }

    public static final /* synthetic */ void g(long l8) {
        c = l8;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void n() {
        void var19_17;
        long l8;
        long l9;
        long l10;
        long l11;
        long l12;
        Object var1_1 = null;
        int n8 = 1;
        long l13 = c;
        long l14 = 0L;
        long l15 = l13 - l14;
        long l16 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
        if (l16 > 0) {
            l12 = b;
            l13 -= l12;
        } else {
            l13 = l14;
        }
        l12 = this.h();
        long l17 = f;
        long l18 = l17 == l14 ? 0 : (l17 < l14 ? -1 : 1);
        l9 = l18 > 0 && (l11 = (l10 = (l9 = e) - l14) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0 || (l18 = l17 == l14 ? 0 : (l17 < l14 ? -1 : 1)) > 0 && (l11 = (l8 = (l9 = c) - l14) == 0L ? 0 : (l8 < 0L ? -1 : 1)) > 0 ? l17 - l9 : l14;
        long l19 = g;
        long l20 = l19 == l14 ? 0 : (l19 < l14 ? -1 : 1);
        if (l20 > 0 && (l20 = l17 == l14 ? 0 : (l17 < l14 ? -1 : 1)) > 0) {
            l14 = l19 - l17;
        }
        l17 = b;
        l19 -= l17;
        l17 = l19 - l12;
        l20 = (long)m;
        if (l20 != false) {
            String string2 = String.valueOf(l12);
        } else {
            String string3 = "\u65e0\u5e7f\u544a";
        }
        a$a a$a = lg.a.a;
        Object object = StringCompanionObject.a;
        Long l21 = l13;
        Object object2 = new Object[n8];
        object2[0] = l21;
        Object[] objectArray = Arrays.copyOf(object2, n8);
        object2 = "%6d";
        String string4 = String.format((String)object2, objectArray);
        object = "format(...)";
        Intrinsics.g(string4, (String)object);
        Object[] objectArray2 = new Object[n8];
        objectArray2[0] = var19_17;
        Object[] objectArray3 = Arrays.copyOf(objectArray2, n8);
        String string5 = String.format("%6s", objectArray3);
        Intrinsics.g(string5, (String)object);
        Long l22 = l9;
        Object[] objectArray4 = new Object[n8];
        objectArray4[0] = l22;
        Object[] objectArray5 = Arrays.copyOf(objectArray4, n8);
        String string6 = String.format((String)object2, objectArray5);
        Intrinsics.g(string6, (String)object);
        Long l23 = l14;
        Object[] objectArray6 = new Object[n8];
        objectArray6[0] = l23;
        Object[] objectArray7 = Arrays.copyOf(objectArray6, n8);
        String string7 = String.format((String)object2, objectArray7);
        Intrinsics.g(string7, (String)object);
        Long l24 = l19;
        objectArray4 = new Object[n8];
        objectArray4[0] = l24;
        Object[] objectArray8 = Arrays.copyOf(objectArray4, n8);
        String string8 = String.format((String)object2, objectArray8);
        Intrinsics.g(string8, (String)object);
        Long l25 = l17;
        Object[] objectArray9 = new Object[n8];
        objectArray9[0] = l25;
        Object[] objectArray10 = Arrays.copyOf(objectArray9, n8);
        String string9 = String.format((String)object2, objectArray10);
        Intrinsics.g(string9, (String)object);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("\n            |\n            |\u2554\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2557\n            |\u2551                    \ud83d\ude80 \u542f\u52a8\u6027\u80fd\u5206\u6790\u62a5\u544a                        \u2551\n            |\u2560\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2563\n            |\u2551 \u9636\u6bb5\u5206\u89e3\uff1a                                                    \u2551\n            |\u2551   [1] \u8fdb\u7a0b\u542f\u52a8 \u2192 Splash\u9996\u5e27:        ");
        ((StringBuilder)object2).append(string4);
        ((StringBuilder)object2).append("ms              \u2551\n            |\u2551   [2] \u5e7f\u544a\u7b49\u5f85\u65f6\u957f:                 ");
        ((StringBuilder)object2).append(string5);
        ((StringBuilder)object2).append("ms  (\u5df2\u6392\u9664)    \u2551\n            |\u2551   [3] \u5e7f\u544a\u7ed3\u675f \u2192 MainActivity\u9996\u5e27:  ");
        ((StringBuilder)object2).append(string6);
        ((StringBuilder)object2).append("ms              \u2551\n            |\u2551   [4] MainActivity\u9996\u5e27 \u2192 \u6570\u636e\u52a0\u8f7d:  ");
        ((StringBuilder)object2).append(string7);
        ((StringBuilder)object2).append("ms              \u2551\n            |\u2560\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2563\n            |\u2551 \u6c47\u603b\uff1a                                                        \u2551\n            |\u2551   \u603b\u8017\u65f6 (\u542b\u5e7f\u544a\u7b49\u5f85):             ");
        ((StringBuilder)object2).append(string8);
        ((StringBuilder)object2).append("ms              \u2551\n            |\u2551   \u771f\u5b9e\u542f\u52a8\u65f6\u95f4 (TTFD):             ");
        ((StringBuilder)object2).append(string9);
        ((StringBuilder)object2).append("ms              \u2551\n            |\u255a\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u255d\n        ");
        String string10 = StringsKt.p(((StringBuilder)object2).toString(), null, n8, null);
        a$a.l(a$a, "AppStartup", string10, false, 4, null);
    }

    private final void p() {
        long l8;
        c = l8 = 0L;
        d = l8;
        e = l8;
        f = l8;
        g = l8;
        h = true;
        i = false;
        j = false;
        k = false;
        l = false;
        m = false;
    }

    public final long h() {
        long l8;
        long l9;
        long l10;
        long l11;
        boolean bl = m;
        if (bl && (l11 = (l10 = (l9 = e) - (l8 = d)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
            l9 -= l8;
        } else if (bl && (bl = l)) {
            long l12 = SystemClock.elapsedRealtime();
            long l13 = d;
            l9 = l12 - l13;
        } else {
            l9 = 0L;
        }
        return l9;
    }

    public final b i() {
        long l8;
        long l9;
        long l10;
        long l11 = this.h();
        long l12 = g;
        long l13 = 0L;
        long l14 = l12 - l13;
        long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
        if (l15 > 0) {
            l10 = b;
            l12 -= l10;
            l10 = l12;
        } else {
            l10 = l13;
        }
        l12 = c;
        l15 = l12 == l13 ? 0 : (l12 < l13 ? -1 : 1);
        if (l15 > 0) {
            l9 = b;
            l8 = l12 -= l9;
        } else {
            l8 = l13;
        }
        l9 = f;
        long l16 = l9 == l13 ? 0 : (l9 < l13 ? -1 : 1);
        if (l16 > 0) {
            l13 = b;
            l13 = l9 = l9 - l13 - l11;
        }
        l9 = l10 - l11;
        boolean bl = m;
        b b9 = new b(l8, l11, l13, l10, l9, bl);
        return b9;
    }

    public final void j() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        long l8 = n8 >= n9 ? com.google.firebase.perf.metrics.a.a() : SystemClock.elapsedRealtime();
        b = l8;
        this.p();
        a$a a$a = lg.a.a;
        l8 = b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\ud83d\udccd [Phase 0] App Process Started at: ");
        stringBuilder.append(l8);
        String string2 = stringBuilder.toString();
        a$a.l(a$a, "AppStartup", string2, false, 4, null);
    }

    public final void k(Activity activity) {
        Object object = "activity";
        Intrinsics.h(activity, (String)object);
        int n8 = h;
        if (n8 != 0 && (n8 = j) == 0 && (activity = activity.findViewById(n8 = 0x1020002)) != null && (object = ((View)((Object)activity)).getViewTreeObserver()) != null) {
            c$a c$a = new c$a((View)((Object)activity));
            ((ViewTreeObserver)object).addOnPreDrawListener(c$a);
        }
    }

    public final void l(Activity activity) {
        Object object = "activity";
        Intrinsics.h(activity, (String)object);
        int n8 = h;
        if (n8 != 0 && (n8 = i) == 0 && (activity = activity.findViewById(n8 = 0x1020002)) != null && (object = ((View)((Object)activity)).getViewTreeObserver()) != null) {
            c$b c$b = new c$b((View)((Object)activity));
            ((ViewTreeObserver)object).addOnPreDrawListener(c$b);
        }
    }

    public final void m() {
        boolean bl = h;
        if (bl && !(bl = l)) {
            boolean bl2;
            long l8;
            d = l8 = SystemClock.elapsedRealtime();
            l = bl2 = true;
            m = bl2;
            long l9 = b;
            l8 -= l9;
            a$a a$a = lg.a.a;
            long l10 = d;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "\u23f8\ufe0f [Phase 2] Paused for Ad at: ";
            stringBuilder.append(string2);
            stringBuilder.append(l10);
            stringBuilder.append(" (\u5df2\u8fd0\u884c ");
            stringBuilder.append(l8);
            String string3 = "ms)";
            stringBuilder.append(string3);
            String string4 = stringBuilder.toString();
            int n8 = 4;
            String string5 = "AppStartup";
            stringBuilder = null;
            a$a.l(a$a, string5, string4, false, n8, null);
        }
    }

    public final void o(Activity activity) {
        int n8 = 1;
        boolean bl = h;
        if (bl && !(bl = k)) {
            long l8;
            g = l8 = SystemClock.elapsedRealtime();
            long l9 = b;
            l8 -= l9;
            l9 = this.h();
            long l10 = l8 - l9;
            a$a a$a = lg.a.a;
            int n9 = 4;
            Pair[] pairArray = a$a;
            a$a.l(a$a, "AppStartup", "\u2705 [Phase 4] TTFD (Full Display):", false, n9, null);
            pairArray = new StringBuilder();
            pairArray.append("   \u251c\u2500 \u603b\u8017\u65f6 (\u542b\u5e7f\u544a\u7b49\u5f85): ");
            pairArray.append(l8);
            Object object = "ms";
            pairArray.append((String)object);
            String string2 = pairArray.toString();
            pairArray = a$a;
            a$a.l(a$a, "AppStartup", string2, false, n9, null);
            Object object2 = new StringBuilder();
            ((StringBuilder)object2).append("   \u251c\u2500 \u5e7f\u544a\u7b49\u5f85\u65f6\u957f: ");
            ((StringBuilder)object2).append(l9);
            ((StringBuilder)object2).append((String)object);
            string2 = ((StringBuilder)object2).toString();
            a$a.l(a$a, "AppStartup", string2, false, n9, null);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("   \u2514\u2500 \u771f\u5b9e\u542f\u52a8\u65f6\u95f4 (TTFD): ");
            ((StringBuilder)object2).append(l10);
            ((StringBuilder)object2).append((String)object);
            string2 = ((StringBuilder)object2).toString();
            String string3 = "AppStartup";
            a$a.l(a$a, string3, string2, false, n9, null);
            this.n();
            object = this.i();
            long l11 = ((b)object).e();
            object2 = String.valueOf(l11);
            object2 = TuplesKt.a("splash_ttid", object2);
            l9 = ((b)object).a();
            Object object3 = String.valueOf(l9);
            object3 = TuplesKt.a("ad_wait_duration", object3);
            long l12 = ((b)object).c();
            Object object4 = String.valueOf(l12);
            object4 = TuplesKt.a("main_activity_ttid", object4);
            l10 = ((b)object).f();
            Object object5 = String.valueOf(l10);
            object5 = TuplesKt.a("total_ttfd", object5);
            long l13 = ((b)object).d();
            Object object6 = String.valueOf(l13);
            object6 = TuplesKt.a("real_ttfd", object6);
            bl = ((b)object).b();
            object = String.valueOf(bl);
            object = TuplesKt.a("has_ad", object);
            int n10 = 6;
            pairArray = new Pair[n10];
            pairArray[0] = object2;
            pairArray[n8] = object3;
            pairArray[2] = object4;
            pairArray[3] = object5;
            pairArray[4] = object6;
            int n11 = 5;
            pairArray[n11] = object;
            object = MapsKt.l(pairArray);
            object2 = hj.i.a;
            object3 = "app_startup_stat_ab_new";
            object4 = "app_perf";
            ((i)object2).s((String)object3, (String)object4, (Map)object);
            k = n8;
            h = false;
        }
    }

    public final void q() {
        boolean bl = h;
        if (bl && (bl = l)) {
            e = SystemClock.elapsedRealtime();
            bl = false;
            l = false;
            long l8 = this.h();
            a$a a$a = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("\u25b6\ufe0f [Phase 2] Resumed after Ad, Wait Duration: ");
            charSequence.append(l8);
            String string2 = "ms (\u5e7f\u544a\u7b49\u5f85\u65f6\u95f4\uff0c\u5df2\u4ece\u7edf\u8ba1\u4e2d\u6392\u9664)";
            charSequence.append(string2);
            String string3 = charSequence.toString();
            int n8 = 4;
            charSequence = "AppStartup";
            a$a.l(a$a, (String)charSequence, string3, false, n8, null);
        }
    }

    public final void r() {
        long l8;
        boolean bl = h;
        if (!bl) {
            return;
        }
        bl = l;
        if (bl) {
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string2 = "AppStartup";
            String string3 = "\u23ed\ufe0f [Phase 2] Ad Skipped - No ad shown, resuming timer";
            a$a.l(a$a, string2, string3, false, n8, null);
        }
        l = false;
        m = false;
        d = l8 = 0L;
        e = l8;
    }
}

