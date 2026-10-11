package com.transsion.startup.pref.consume;

import android.app.Activity;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import hj.i;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f66723a = new c();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static long f66724b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static long f66725c;

    /* renamed from: d  reason: collision with root package name */
    private static long f66726d;

    /* renamed from: e  reason: collision with root package name */
    private static long f66727e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static long f66728f;

    /* renamed from: g  reason: collision with root package name */
    private static long f66729g;

    /* renamed from: h  reason: collision with root package name */
    private static boolean f66730h = true;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static boolean f66731i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static boolean f66732j;

    /* renamed from: k  reason: collision with root package name */
    private static boolean f66733k;

    /* renamed from: l  reason: collision with root package name */
    private static boolean f66734l;

    /* renamed from: m  reason: collision with root package name */
    private static boolean f66735m;

    /* compiled from: source */
    public static final class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f66736a;

        a(View view) {
            this.f66736a = view;
        }

        public boolean onPreDraw() {
            ViewTreeObserver viewTreeObserver;
            View view = this.f66736a;
            if (!(view == null || (viewTreeObserver = view.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            c cVar = c.f66723a;
            c.f66728f = SystemClock.elapsedRealtime();
            long a11 = c.f66728f - c.f66724b;
            long h11 = c.f66723a.h();
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "AppStartup", "🚀 [Phase 3] MainActivity TTID:", false, 4, (Object) null);
            a.C0299a.l(aVar, "AppStartup", "   ├─ 总耗时 (含广告等待): " + a11 + "ms", false, 4, (Object) null);
            a.C0299a aVar2 = aVar;
            a.C0299a.l(aVar2, "AppStartup", "   ├─ 广告等待时长: " + h11 + "ms", false, 4, (Object) null);
            a.C0299a.l(aVar2, "AppStartup", "   └─ 真实启动时间 (TTID): " + (a11 - h11) + "ms", false, 4, (Object) null);
            c.f66732j = true;
            return true;
        }
    }

    /* compiled from: source */
    public static final class b implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f66737a;

        b(View view) {
            this.f66737a = view;
        }

        public boolean onPreDraw() {
            ViewTreeObserver viewTreeObserver;
            View view = this.f66737a;
            if (!(view == null || (viewTreeObserver = view.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            c cVar = c.f66723a;
            c.f66725c = SystemClock.elapsedRealtime();
            long c11 = c.f66725c - c.f66724b;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "AppStartup", "🚀 [Phase 1] Splash TTID: " + c11 + "ms (进程启动 → Splash首帧)", false, 4, (Object) null);
            c.f66731i = true;
            return true;
        }
    }

    private c() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002a, code lost:
        if (r10 > 0) goto L_0x001f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001d, code lost:
        if (r10 > 0) goto L_0x001f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001f, code lost:
        r10 = r8 - r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void n() {
        /*
            r20 = this;
            r0 = 0
            r1 = 1
            long r2 = f66725c
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x000e
            long r6 = f66724b
            long r2 = r2 - r6
            goto L_0x000f
        L_0x000e:
            r2 = r4
        L_0x000f:
            long r6 = r20.h()
            long r8 = f66728f
            int r10 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r10 <= 0) goto L_0x0022
            long r10 = f66727e
            int r12 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r12 <= 0) goto L_0x0022
        L_0x001f:
            long r10 = r8 - r10
            goto L_0x002e
        L_0x0022:
            int r10 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r10 <= 0) goto L_0x002d
            long r10 = f66725c
            int r12 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r12 <= 0) goto L_0x002d
            goto L_0x001f
        L_0x002d:
            r10 = r4
        L_0x002e:
            long r12 = f66729g
            int r14 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r14 <= 0) goto L_0x003a
            int r14 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r14 <= 0) goto L_0x003a
            long r4 = r12 - r8
        L_0x003a:
            long r8 = f66724b
            long r12 = r12 - r8
            long r8 = r12 - r6
            boolean r14 = f66735m
            if (r14 == 0) goto L_0x0048
            java.lang.String r6 = java.lang.String.valueOf(r6)
            goto L_0x004a
        L_0x0048:
            java.lang.String r6 = "无广告"
        L_0x004a:
            lg.a$a r14 = lg.a.f27369a
            kotlin.jvm.internal.StringCompanionObject r7 = kotlin.jvm.internal.StringCompanionObject.f74635a
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r3[r0] = r2
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r3, r1)
            java.lang.String r3 = "%6d"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            java.lang.String r7 = "format(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r7)
            java.lang.Object[] r15 = new java.lang.Object[r1]
            r15[r0] = r6
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r15, r1)
            java.lang.String r15 = "%6s"
            java.lang.String r6 = java.lang.String.format(r15, r6)
            kotlin.jvm.internal.Intrinsics.g(r6, r7)
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.Object[] r11 = new java.lang.Object[r1]
            r11[r0] = r10
            java.lang.Object[] r10 = java.util.Arrays.copyOf(r11, r1)
            java.lang.String r10 = java.lang.String.format(r3, r10)
            kotlin.jvm.internal.Intrinsics.g(r10, r7)
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r5 = new java.lang.Object[r1]
            r5[r0] = r4
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r5, r1)
            java.lang.String r4 = java.lang.String.format(r3, r4)
            kotlin.jvm.internal.Intrinsics.g(r4, r7)
            java.lang.Long r5 = java.lang.Long.valueOf(r12)
            java.lang.Object[] r11 = new java.lang.Object[r1]
            r11[r0] = r5
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r11, r1)
            java.lang.String r5 = java.lang.String.format(r3, r5)
            kotlin.jvm.internal.Intrinsics.g(r5, r7)
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            java.lang.Object[] r9 = new java.lang.Object[r1]
            r9[r0] = r8
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r9, r1)
            java.lang.String r0 = java.lang.String.format(r3, r0)
            kotlin.jvm.internal.Intrinsics.g(r0, r7)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r7 = "\n            |\n            |╔══════════════════════════════════════════════════════════════╗\n            |║                    🚀 启动性能分析报告                        ║\n            |╠══════════════════════════════════════════════════════════════╣\n            |║ 阶段分解：                                                    ║\n            |║   [1] 进程启动 → Splash首帧:        "
            r3.append(r7)
            r3.append(r2)
            java.lang.String r2 = "ms              ║\n            |║   [2] 广告等待时长:                 "
            r3.append(r2)
            r3.append(r6)
            java.lang.String r2 = "ms  (已排除)    ║\n            |║   [3] 广告结束 → MainActivity首帧:  "
            r3.append(r2)
            r3.append(r10)
            java.lang.String r2 = "ms              ║\n            |║   [4] MainActivity首帧 → 数据加载:  "
            r3.append(r2)
            r3.append(r4)
            java.lang.String r2 = "ms              ║\n            |╠══════════════════════════════════════════════════════════════╣\n            |║ 汇总：                                                        ║\n            |║   总耗时 (含广告等待):             "
            r3.append(r2)
            r3.append(r5)
            java.lang.String r2 = "ms              ║\n            |║   真实启动时间 (TTFD):             "
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = "ms              ║\n            |╚══════════════════════════════════════════════════════════════╝\n        "
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2 = 0
            java.lang.String r16 = kotlin.text.StringsKt.p(r0, r2, r1, r2)
            r18 = 4
            r19 = 0
            java.lang.String r15 = "AppStartup"
            r17 = 0
            lg.a.C0299a.l(r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.startup.pref.consume.c.n():void");
    }

    private final void p() {
        f66725c = 0;
        f66726d = 0;
        f66727e = 0;
        f66728f = 0;
        f66729g = 0;
        f66730h = true;
        f66731i = false;
        f66732j = false;
        f66733k = false;
        f66734l = false;
        f66735m = false;
    }

    public final long h() {
        boolean z10 = f66735m;
        if (z10) {
            long j11 = f66727e;
            long j12 = f66726d;
            if (j11 > j12) {
                return j11 - j12;
            }
        }
        if (!z10 || !f66734l) {
            return 0;
        }
        return SystemClock.elapsedRealtime() - f66726d;
    }

    public final b i() {
        long j11;
        long j12;
        long h11 = h();
        long j13 = f66729g;
        long j14 = 0;
        if (j13 > 0) {
            j11 = j13 - f66724b;
        } else {
            j11 = 0;
        }
        long j15 = f66725c;
        if (j15 > 0) {
            j12 = j15 - f66724b;
        } else {
            j12 = 0;
        }
        long j16 = f66728f;
        if (j16 > 0) {
            j14 = (j16 - f66724b) - h11;
        }
        return new b(j12, h11, j14, j11, j11 - h11, f66735m);
    }

    public final void j() {
        long j11;
        if (Build.VERSION.SDK_INT >= 24) {
            j11 = Process.getStartElapsedRealtime();
        } else {
            j11 = SystemClock.elapsedRealtime();
        }
        f66724b = j11;
        p();
        a.C0299a aVar = lg.a.f27369a;
        long j12 = f66724b;
        a.C0299a.l(aVar, "AppStartup", "📍 [Phase 0] App Process Started at: " + j12, false, 4, (Object) null);
    }

    public final void k(Activity activity) {
        View findViewById;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.h(activity, "activity");
        if (f66730h && !f66732j && (findViewById = activity.findViewById(16908290)) != null && (viewTreeObserver = findViewById.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(new a(findViewById));
        }
    }

    public final void l(Activity activity) {
        View findViewById;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.h(activity, "activity");
        if (f66730h && !f66731i && (findViewById = activity.findViewById(16908290)) != null && (viewTreeObserver = findViewById.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(new b(findViewById));
        }
    }

    public final void m() {
        if (f66730h && !f66734l) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            f66726d = elapsedRealtime;
            f66734l = true;
            f66735m = true;
            long j11 = elapsedRealtime - f66724b;
            a.C0299a aVar = lg.a.f27369a;
            long j12 = f66726d;
            a.C0299a.l(aVar, "AppStartup", "⏸️ [Phase 2] Paused for Ad at: " + j12 + " (已运行 " + j11 + "ms)", false, 4, (Object) null);
        }
    }

    public final void o(Activity activity) {
        if (f66730h && !f66733k) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            f66729g = elapsedRealtime;
            long j11 = elapsedRealtime - f66724b;
            long h11 = h();
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "AppStartup", "✅ [Phase 4] TTFD (Full Display):", false, 4, (Object) null);
            a.C0299a.l(aVar, "AppStartup", "   ├─ 总耗时 (含广告等待): " + j11 + "ms", false, 4, (Object) null);
            a.C0299a aVar2 = aVar;
            a.C0299a.l(aVar2, "AppStartup", "   ├─ 广告等待时长: " + h11 + "ms", false, 4, (Object) null);
            a.C0299a.l(aVar2, "AppStartup", "   └─ 真实启动时间 (TTFD): " + (j11 - h11) + "ms", false, 4, (Object) null);
            n();
            b i11 = i();
            i.f61672a.s("app_startup_stat_ab_new", "app_perf", MapsKt.l(TuplesKt.a("splash_ttid", String.valueOf(i11.e())), TuplesKt.a("ad_wait_duration", String.valueOf(i11.a())), TuplesKt.a("main_activity_ttid", String.valueOf(i11.c())), TuplesKt.a("total_ttfd", String.valueOf(i11.f())), TuplesKt.a("real_ttfd", String.valueOf(i11.d())), TuplesKt.a("has_ad", String.valueOf(i11.b()))));
            f66733k = true;
            f66730h = false;
        }
    }

    public final void q() {
        if (f66730h && f66734l) {
            f66727e = SystemClock.elapsedRealtime();
            f66734l = false;
            long h11 = h();
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "AppStartup", "▶️ [Phase 2] Resumed after Ad, Wait Duration: " + h11 + "ms (广告等待时间，已从统计中排除)", false, 4, (Object) null);
        }
    }

    public final void r() {
        if (f66730h) {
            if (f66734l) {
                a.C0299a.l(lg.a.f27369a, "AppStartup", "⏭️ [Phase 2] Ad Skipped - No ad shown, resuming timer", false, 4, (Object) null);
            }
            f66734l = false;
            f66735m = false;
            f66726d = 0;
            f66727e = 0;
        }
    }
}
