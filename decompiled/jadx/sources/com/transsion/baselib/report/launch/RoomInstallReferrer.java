package com.transsion.baselib.report.launch;

import android.app.Application;
import com.transsion.baselib.helper.ReferrerBean;
import com.transsion.ga.AthenaAnalytics;
import g5.c;
import g5.d;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class RoomInstallReferrer {

    /* renamed from: a  reason: collision with root package name */
    public static final RoomInstallReferrer f1678a = new RoomInstallReferrer();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static g5.a f1679b;

    /* renamed from: c  reason: collision with root package name */
    private static a f1680c;

    /* compiled from: source */
    public interface a {
        void a(ReferrerBean referrerBean);
    }

    private RoomInstallReferrer() {
    }

    /* access modifiers changed from: private */
    public final void g(Application application, d dVar) {
        String d11 = dVar.d();
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "RoomInstallReferrer", "fetchInstallReferrer referrerUrl: " + d11, false, 4, (Object) null);
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new RoomInstallReferrer$fetchInstallReferrer$1(application, d11, dVar, (Continuation<? super RoomInstallReferrer$fetchInstallReferrer$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void h(Application application, String str) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "RoomInstallReferrer", "fetchInstallReferrerErr msg: " + str, false, 4, (Object) null);
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new RoomInstallReferrer$fetchInstallReferrerErr$1(application, (Continuation<? super RoomInstallReferrer$fetchInstallReferrerErr$1>) null), 3, (Object) null);
    }

    private final void j(c cVar) {
        throw null;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x006c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object k(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.transsion.baselib.report.launch.RoomInstallReferrer$waitForPsReferrerResult$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.transsion.baselib.report.launch.RoomInstallReferrer$waitForPsReferrerResult$1 r0 = (com.transsion.baselib.report.launch.RoomInstallReferrer$waitForPsReferrerResult$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.baselib.report.launch.RoomInstallReferrer$waitForPsReferrerResult$1 r0 = new com.transsion.baselib.report.launch.RoomInstallReferrer$waitForPsReferrerResult$1
            r0.<init>(r11, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r4) goto L_0x002c
            long r5 = r0.J$0
            kotlin.ResultKt.b(r12)
            goto L_0x0053
        L_0x002c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0034:
            kotlin.ResultKt.b(r12)
            long r5 = java.lang.System.currentTimeMillis()
            com.transsion.baselib.report.launch.b r12 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r12 = r12.b()
            java.lang.String r2 = "k_install_referrer"
            java.lang.String r12 = r12.getString(r2, r3)
            if (r12 == 0) goto L_0x0053
            int r12 = r12.length()
            if (r12 != 0) goto L_0x0050
            goto L_0x0053
        L_0x0050:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        L_0x0053:
            android.app.Application r12 = com.blankj.utilcode.util.Utils.a()
            com.transsion.athena.attribution.SpUtils r12 = com.transsion.athena.attribution.SpUtils.getInstance(r12)
            java.lang.String r2 = "key_referrer_palm_store"
            java.lang.String r12 = r12.getString(r2)
            java.lang.String r2 = "SnowballReferrer"
            if (r12 == 0) goto L_0x00a4
            int r7 = r12.length()
            if (r7 != 0) goto L_0x006c
            goto L_0x00a4
        L_0x006c:
            lg.a$a r0 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r5 = "get referrer: "
            r1.append(r5)
            r1.append(r12)
            java.lang.String r1 = r1.toString()
            r0.c(r2, r1, r4)
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0099 }
            java.lang.Class<com.transsion.baselib.report.launch.c> r0 = com.transsion.baselib.report.launch.c.class
            java.lang.Object r12 = com.blankj.utilcode.util.o.d(r12, r0)     // Catch:{ all -> 0x0099 }
            android.support.v4.media.session.c.a(r12)     // Catch:{ all -> 0x0099 }
            kotlin.jvm.internal.Intrinsics.e(r3)     // Catch:{ all -> 0x0099 }
            r11.j(r3)     // Catch:{ all -> 0x0099 }
            kotlin.Unit r12 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0099 }
            kotlin.Result.m1constructorimpl(r12)     // Catch:{ all -> 0x0099 }
            goto L_0x00b6
        L_0x0099:
            r12 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r12 = kotlin.ResultKt.a(r12)
            kotlin.Result.m1constructorimpl(r12)
            goto L_0x00b6
        L_0x00a4:
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 - r5
            r9 = 10000(0x2710, double:4.9407E-320)
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 <= 0) goto L_0x00b9
            lg.a$a r12 = lg.a.f27369a
            java.lang.String r0 = "wait referrer timeout"
            r12.x(r2, r0, r4)
        L_0x00b6:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        L_0x00b9:
            r0.J$0 = r5
            r0.label = r4
            r7 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r12 = kotlinx.coroutines.u0.a(r7, r0)
            if (r12 != r1) goto L_0x0053
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.report.launch.RoomInstallReferrer.k(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e(Application application, a aVar) {
        Intrinsics.h(application, "context");
        Intrinsics.h(aVar, "lis");
        g5.a aVar2 = null;
        String string = b.f1681a.b().getString("k_install_referrer", (String) null);
        if (string == null || string.length() == 0) {
            f1680c = aVar;
            try {
                g5.a a11 = g5.a.c(application).a();
                f1679b = a11;
                if (a11 == null) {
                    Intrinsics.z("referrerClient");
                } else {
                    aVar2 = a11;
                }
                aVar2.d(new b(application));
            } catch (Exception unused) {
                h(application, "unknown err");
            }
        } else {
            a.C0299a aVar3 = lg.a.f27369a;
            a.C0299a.f(aVar3, "RoomInstallReferrer", "localReferrerUrl:" + string, false, 4, (Object) null);
        }
    }

    public final Object f(n0 n0Var, Continuation continuation) {
        try {
            Result.Companion companion = Result.Companion;
            AthenaAnalytics.Y(2570);
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        t1 unused = k.d(n0Var, (CoroutineContext) null, (CoroutineStart) null, new RoomInstallReferrer$checkSnowballInstallReferrer$3((Continuation<? super RoomInstallReferrer$checkSnowballInstallReferrer$3>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0044, code lost:
        if (r3 == null) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(android.app.Application r8, java.lang.String r9, g5.d r10) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.h(r8, r0)
            java.lang.String r0 = "referrer"
            kotlin.jvm.internal.Intrinsics.h(r9, r0)
            com.transsion.baselib.report.launch.b r0 = com.transsion.baselib.report.launch.b.f1681a     // Catch:{ Exception -> 0x0040 }
            com.tencent.mmkv.MMKV r0 = r0.b()     // Catch:{ Exception -> 0x0040 }
            java.lang.String r1 = "k_install_referrer"
            r0.putString(r1, r9)     // Catch:{ Exception -> 0x0040 }
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ Exception -> 0x0040 }
            r0.<init>()     // Catch:{ Exception -> 0x0040 }
            android.content.pm.PackageManager r1 = r8.getPackageManager()     // Catch:{ Exception -> 0x0040 }
            java.lang.String r2 = r8.getPackageName()     // Catch:{ Exception -> 0x0040 }
            r3 = 0
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r3)     // Catch:{ Exception -> 0x0040 }
            com.transsion.baselib.helper.b r2 = com.transsion.baselib.helper.b.f52516a     // Catch:{ Exception -> 0x0040 }
            com.transsion.baselib.helper.ReferrerBean r2 = r2.d(r9)     // Catch:{ Exception -> 0x0040 }
            java.lang.String r3 = r2.getUtmSource()     // Catch:{ Exception -> 0x0040 }
            if (r3 == 0) goto L_0x0046
            int r4 = r3.length()     // Catch:{ Exception -> 0x0040 }
            if (r4 != 0) goto L_0x0044
            yg.b$a r3 = yg.b.f27678a     // Catch:{ Exception -> 0x0040 }
            java.lang.String r3 = r3.e(r8)     // Catch:{ Exception -> 0x0040 }
            goto L_0x0044
        L_0x0040:
            r8 = move-exception
            r3 = r8
            goto L_0x00e5
        L_0x0044:
            if (r3 != 0) goto L_0x004a
        L_0x0046:
            java.lang.String r3 = r2.getUtmSource()     // Catch:{ Exception -> 0x0040 }
        L_0x004a:
            if (r3 == 0) goto L_0x0051
            bh.a$a r4 = bh.a.f21717a     // Catch:{ Exception -> 0x0040 }
            r4.e(r3)     // Catch:{ Exception -> 0x0040 }
        L_0x0051:
            java.lang.String r3 = r2.getUtmCampaign()     // Catch:{ Exception -> 0x0040 }
            if (r3 == 0) goto L_0x005c
            bh.a$a r4 = bh.a.f21717a     // Catch:{ Exception -> 0x0040 }
            r4.g(r3)     // Catch:{ Exception -> 0x0040 }
        L_0x005c:
            bh.a$a r3 = bh.a.f21717a     // Catch:{ Exception -> 0x0040 }
            java.util.UUID r4 = java.util.UUID.randomUUID()     // Catch:{ Exception -> 0x0040 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0040 }
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)     // Catch:{ Exception -> 0x0040 }
            r3.f(r4)     // Catch:{ Exception -> 0x0040 }
            java.lang.String r3 = "install_time"
            long r4 = r1.lastUpdateTime     // Catch:{ Exception -> 0x0040 }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ Exception -> 0x0040 }
            r0.put(r3, r4)     // Catch:{ Exception -> 0x0040 }
            java.lang.String r3 = "install_version"
            java.lang.String r1 = r1.versionName     // Catch:{ Exception -> 0x0040 }
            r0.put(r3, r1)     // Catch:{ Exception -> 0x0040 }
            java.lang.String r1 = "install_referrer"
            r0.put(r1, r9)     // Catch:{ Exception -> 0x0040 }
            java.lang.String r9 = "install_store"
            yg.b$a r1 = yg.b.f27678a     // Catch:{ Exception -> 0x0040 }
            java.lang.String r8 = r1.e(r8)     // Catch:{ Exception -> 0x0040 }
            r0.put(r9, r8)     // Catch:{ Exception -> 0x0040 }
            if (r10 == 0) goto L_0x00d3
            java.lang.String r8 = "referrer_click_timestamp_seconds"
            long r3 = r10.f()     // Catch:{ Exception -> 0x0040 }
            java.lang.String r9 = java.lang.String.valueOf(r3)     // Catch:{ Exception -> 0x0040 }
            r0.put(r8, r9)     // Catch:{ Exception -> 0x0040 }
            java.lang.String r8 = "install_begin_timestamp_seconds"
            long r3 = r10.b()     // Catch:{ Exception -> 0x0040 }
            java.lang.String r9 = java.lang.String.valueOf(r3)     // Catch:{ Exception -> 0x0040 }
            r0.put(r8, r9)     // Catch:{ Exception -> 0x0040 }
            java.lang.String r8 = "google_play_instant"
            boolean r9 = r10.a()     // Catch:{ Exception -> 0x0040 }
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch:{ Exception -> 0x0040 }
            r0.put(r8, r9)     // Catch:{ Exception -> 0x0040 }
            java.lang.String r8 = "referrer_click_timestamp_server_seconds"
            long r3 = r10.g()     // Catch:{ Exception -> 0x0040 }
            java.lang.String r9 = java.lang.String.valueOf(r3)     // Catch:{ Exception -> 0x0040 }
            r0.put(r8, r9)     // Catch:{ Exception -> 0x0040 }
            java.lang.String r8 = "install_begin_timestamp_server_seconds"
            long r9 = r10.g()     // Catch:{ Exception -> 0x0040 }
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch:{ Exception -> 0x0040 }
            r0.put(r8, r9)     // Catch:{ Exception -> 0x0040 }
        L_0x00d3:
            hj.i r8 = hj.i.f61672a     // Catch:{ Exception -> 0x0040 }
            java.lang.String r9 = "app_install"
            r8.t(r9, r0)     // Catch:{ Exception -> 0x0040 }
            com.transsion.baselib.report.launch.RoomInstallReferrer$a r8 = f1680c     // Catch:{ Exception -> 0x0040 }
            if (r8 == 0) goto L_0x00e1
            r8.a(r2)     // Catch:{ Exception -> 0x0040 }
        L_0x00e1:
            r8 = 0
            f1680c = r8     // Catch:{ Exception -> 0x0040 }
            goto L_0x00f2
        L_0x00e5:
            lg.a$a r0 = lg.a.f27369a
            r5 = 8
            r6 = 0
            java.lang.String r1 = "RoomInstallReferrer"
            java.lang.String r2 = ""
            r4 = 0
            lg.a.C0299a.e(r0, r1, r2, r3, r4, r5, r6)
        L_0x00f2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.report.launch.RoomInstallReferrer.i(android.app.Application, java.lang.String, g5.d):void");
    }

    /* compiled from: source */
    public static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Application f52582a;

        b(Application application) {
            this.f52582a = application;
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(4:16|17|18|19) */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0032, code lost:
            if (r6 == null) goto L_0x0034;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0034, code lost:
            kotlin.jvm.internal.Intrinsics.z("referrerClient");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0038, code lost:
            r0 = r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0039, code lost:
            r0.a();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
            com.transsion.baselib.report.launch.RoomInstallReferrer.b(com.transsion.baselib.report.launch.RoomInstallReferrer.f1678a, r5.f52582a, "unknown err");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            r6 = com.transsion.baselib.report.launch.RoomInstallReferrer.c();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x004a, code lost:
            if (r6 != null) goto L_0x0038;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
            r2 = com.transsion.baselib.report.launch.RoomInstallReferrer.c();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0052, code lost:
            if (r2 == null) goto L_0x0054;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0054, code lost:
            kotlin.jvm.internal.Intrinsics.z("referrerClient");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0058, code lost:
            r0 = r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0059, code lost:
            r0.a();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x005c, code lost:
            throw r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0014, code lost:
            r6 = move-exception;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x003d */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onInstallReferrerSetupFinished(int r6) {
            /*
                r5 = this;
                r0 = 0
                java.lang.String r1 = "referrerClient"
                if (r6 != 0) goto L_0x0023
                com.transsion.baselib.report.launch.RoomInstallReferrer r6 = com.transsion.baselib.report.launch.RoomInstallReferrer.f1678a     // Catch:{ Exception -> 0x003d }
                android.app.Application r2 = r5.f52582a     // Catch:{ Exception -> 0x003d }
                g5.a r3 = com.transsion.baselib.report.launch.RoomInstallReferrer.f1679b     // Catch:{ Exception -> 0x003d }
                if (r3 != 0) goto L_0x0016
                kotlin.jvm.internal.Intrinsics.z(r1)     // Catch:{ Exception -> 0x003d }
                r3 = r0
                goto L_0x0016
            L_0x0014:
                r6 = move-exception
                goto L_0x004e
            L_0x0016:
                g5.d r3 = r3.b()     // Catch:{ Exception -> 0x003d }
                java.lang.String r4 = "getInstallReferrer(...)"
                kotlin.jvm.internal.Intrinsics.g(r3, r4)     // Catch:{ Exception -> 0x003d }
                r6.g(r2, r3)     // Catch:{ Exception -> 0x003d }
                goto L_0x002e
            L_0x0023:
                com.transsion.baselib.report.launch.RoomInstallReferrer r2 = com.transsion.baselib.report.launch.RoomInstallReferrer.f1678a     // Catch:{ Exception -> 0x003d }
                android.app.Application r3 = r5.f52582a     // Catch:{ Exception -> 0x003d }
                java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch:{ Exception -> 0x003d }
                r2.h(r3, r6)     // Catch:{ Exception -> 0x003d }
            L_0x002e:
                g5.a r6 = com.transsion.baselib.report.launch.RoomInstallReferrer.f1679b     // Catch:{ Exception -> 0x004d }
                if (r6 != 0) goto L_0x0038
            L_0x0034:
                kotlin.jvm.internal.Intrinsics.z(r1)     // Catch:{ Exception -> 0x004d }
                goto L_0x0039
            L_0x0038:
                r0 = r6
            L_0x0039:
                r0.a()     // Catch:{ Exception -> 0x004d }
                goto L_0x004d
            L_0x003d:
                com.transsion.baselib.report.launch.RoomInstallReferrer r6 = com.transsion.baselib.report.launch.RoomInstallReferrer.f1678a     // Catch:{ all -> 0x0014 }
                android.app.Application r2 = r5.f52582a     // Catch:{ all -> 0x0014 }
                java.lang.String r3 = "unknown err"
                r6.h(r2, r3)     // Catch:{ all -> 0x0014 }
                g5.a r6 = com.transsion.baselib.report.launch.RoomInstallReferrer.f1679b     // Catch:{ Exception -> 0x004d }
                if (r6 != 0) goto L_0x0038
                goto L_0x0034
            L_0x004d:
                return
            L_0x004e:
                g5.a r2 = com.transsion.baselib.report.launch.RoomInstallReferrer.f1679b     // Catch:{ Exception -> 0x005c }
                if (r2 != 0) goto L_0x0058
                kotlin.jvm.internal.Intrinsics.z(r1)     // Catch:{ Exception -> 0x005c }
                goto L_0x0059
            L_0x0058:
                r0 = r2
            L_0x0059:
                r0.a()     // Catch:{ Exception -> 0x005c }
            L_0x005c:
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.report.launch.RoomInstallReferrer.b.onInstallReferrerSetupFinished(int):void");
        }

        public void onInstallReferrerServiceDisconnected() {
        }
    }
}
