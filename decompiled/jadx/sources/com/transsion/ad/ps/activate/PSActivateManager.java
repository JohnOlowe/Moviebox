package com.transsion.ad.ps.activate;

import java.util.concurrent.PriorityBlockingQueue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class PSActivateManager {

    /* renamed from: a  reason: collision with root package name */
    public static final PSActivateManager f51529a = new PSActivateManager();

    /* renamed from: b  reason: collision with root package name */
    private static final PriorityBlockingQueue f51530b = new PriorityBlockingQueue(11, new PSActivateManager$special$$inlined$compareByDescending$1());

    private PSActivateManager() {
    }

    public final void a(PsActivateBean psActivateBean) {
        Intrinsics.h(psActivateBean, "bean");
        f51530b.offer(psActivateBean);
    }

    public final PsActivateBean b() {
        return (PsActivateBean) f51530b.poll();
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0066 A[LOOP:0: B:17:0x0060->B:19:0x0066, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.transsion.ad.ps.activate.PSActivateManager$getRecentTwoHoursOpenAdList$1
            if (r0 == 0) goto L_0x0014
            r0 = r12
            com.transsion.ad.ps.activate.PSActivateManager$getRecentTwoHoursOpenAdList$1 r0 = (com.transsion.ad.ps.activate.PSActivateManager$getRecentTwoHoursOpenAdList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r5 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.ad.ps.activate.PSActivateManager$getRecentTwoHoursOpenAdList$1 r0 = new com.transsion.ad.ps.activate.PSActivateManager$getRecentTwoHoursOpenAdList$1
            r0.<init>(r11, r12)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r12 = r5.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L_0x0033
            if (r1 != r2) goto L_0x002b
            kotlin.ResultKt.b(r12)
            goto L_0x004f
        L_0x002b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0033:
            kotlin.ResultKt.b(r12)
            com.transsion.ad.ps.installed.AppInstallManager r1 = com.transsion.ad.ps.installed.AppInstallManager.f51554a
            android.app.Application r12 = com.blankj.utilcode.util.Utils.a()
            java.lang.String r3 = "getApp(...)"
            kotlin.jvm.internal.Intrinsics.g(r12, r3)
            r5.label = r2
            r3 = 0
            r6 = 2
            r7 = 0
            r2 = r12
            java.lang.Object r12 = com.transsion.ad.ps.installed.AppInstallManager.c(r1, r2, r3, r5, r6, r7)
            if (r12 != r0) goto L_0x004f
            return r0
        L_0x004f:
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.v(r12, r1)
            r0.<init>(r1)
            java.util.Iterator r12 = r12.iterator()
        L_0x0060:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L_0x0074
            java.lang.Object r1 = r12.next()
            com.transsion.ad.db.pslink.AppInstalledBean r1 = (com.transsion.ad.db.pslink.AppInstalledBean) r1
            java.lang.String r1 = r1.getPackageName()
            r0.add(r1)
            goto L_0x0060
        L_0x0074:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r12 = r0.iterator()
        L_0x007d:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L_0x0094
            java.lang.Object r0 = r12.next()
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = kotlin.text.StringsKt.q0(r1)
            if (r1 != 0) goto L_0x007d
            r2.add(r0)
            goto L_0x007d
        L_0x0094:
            r9 = 62
            r10 = 0
            java.lang.String r3 = ","
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r12 = kotlin.collections.CollectionsKt.s0(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.activate.PSActivateManager.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean d() {
        return !f51530b.isEmpty();
    }

    public final void e() {
        f(false);
    }

    public final void f(boolean z10) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PSActivateManager$requestActivateAd$1(z10, (Continuation<? super PSActivateManager$requestActivateAd$1>) null), 3, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.util.List r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.transsion.ad.ps.activate.PSActivateManager$saveAdCache$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsion.ad.ps.activate.PSActivateManager$saveAdCache$1 r0 = (com.transsion.ad.ps.activate.PSActivateManager$saveAdCache$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.ps.activate.PSActivateManager$saveAdCache$1 r0 = new com.transsion.ad.ps.activate.PSActivateManager$saveAdCache$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r7 = r0.L$1
            com.transsion.ad.ps.activate.PsActivateBean r7 = (com.transsion.ad.ps.activate.PsActivateBean) r7
            java.lang.Object r2 = r0.L$0
            java.util.Iterator r2 = (java.util.Iterator) r2
            kotlin.ResultKt.b(r8)
            goto L_0x007e
        L_0x0031:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0039:
            kotlin.ResultKt.b(r8)
            java.util.concurrent.PriorityBlockingQueue r8 = f51530b
            r8.clear()
            if (r7 == 0) goto L_0x0091
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
            r2 = r7
        L_0x004a:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L_0x0091
            java.lang.Object r7 = r2.next()
            com.transsion.ad.ps.activate.PsActivateBean r7 = (com.transsion.ad.ps.activate.PsActivateBean) r7
            com.transsion.ad.db.MbAdDatabase$n r8 = com.transsion.ad.db.MbAdDatabase.f51428p
            android.app.Application r4 = com.blankj.utilcode.util.Utils.a()
            java.lang.String r5 = "getApp(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)
            com.transsion.ad.db.MbAdDatabase r8 = r8.b(r4)
            mi.a r8 = r8.w0()
            java.lang.String r4 = r7.getPackageName()
            if (r4 != 0) goto L_0x0071
            java.lang.String r4 = ""
        L_0x0071:
            r0.L$0 = r2
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r8 = r8.b(r4, r0)
            if (r8 != r1) goto L_0x007e
            return r1
        L_0x007e:
            com.transsion.ad.db.pslink.AppInstalledBean r8 = (com.transsion.ad.db.pslink.AppInstalledBean) r8
            if (r8 == 0) goto L_0x0087
            java.lang.Double r8 = r8.getECPM()
            goto L_0x0088
        L_0x0087:
            r8 = 0
        L_0x0088:
            r7.setECPM(r8)
            java.util.concurrent.PriorityBlockingQueue r8 = f51530b
            r8.add(r7)
            goto L_0x004a
        L_0x0091:
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.activate.PSActivateManager.g(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
