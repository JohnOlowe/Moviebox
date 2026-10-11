package com.transsion.ad.ps.attribution;

import com.transsion.ad.db.pslink.AttributionPoint;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class AttributionConsumeManager extends BaseAttributionProvider {

    /* renamed from: c  reason: collision with root package name */
    public static final AttributionConsumeManager f51535c = new AttributionConsumeManager();

    /* renamed from: d  reason: collision with root package name */
    private static AtomicBoolean f51536d = new AtomicBoolean(false);

    /* renamed from: e  reason: collision with root package name */
    private static AttributionPoint f51537e;

    private AttributionConsumeManager() {
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0185  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0194  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o(kotlin.coroutines.Continuation r19) {
        /*
            r18 = this;
            r0 = r19
            boolean r1 = r0 instanceof com.transsion.ad.ps.attribution.AttributionConsumeManager$doNetWork$1
            if (r1 == 0) goto L_0x0017
            r1 = r0
            com.transsion.ad.ps.attribution.AttributionConsumeManager$doNetWork$1 r1 = (com.transsion.ad.ps.attribution.AttributionConsumeManager$doNetWork$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.label = r2
            r2 = r18
            goto L_0x001e
        L_0x0017:
            com.transsion.ad.ps.attribution.AttributionConsumeManager$doNetWork$1 r1 = new com.transsion.ad.ps.attribution.AttributionConsumeManager$doNetWork$1
            r2 = r18
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r1.label
            r5 = 3
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L_0x0044
            if (r4 == r7) goto L_0x003f
            if (r4 == r6) goto L_0x003a
            if (r4 != r5) goto L_0x0032
            goto L_0x003a
        L_0x0032:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003a:
            kotlin.ResultKt.b(r0)
            goto L_0x0230
        L_0x003f:
            kotlin.ResultKt.b(r0)
            goto L_0x017f
        L_0x0044:
            kotlin.ResultKt.b(r0)
            hi.f r0 = hi.f.f61639a
            boolean r4 = r0.b()
            java.lang.String r9 = " --> url = "
            java.lang.String r10 = " --> psId = "
            java.lang.String r11 = " --> id = "
            if (r4 == 0) goto L_0x00d0
            oi.a r12 = oi.a.f62864a
            java.lang.String r4 = r18.e()
            com.transsion.ad.db.pslink.AttributionPoint r13 = f51537e
            if (r13 == 0) goto L_0x0064
            com.transsion.ad.db.pslink.AttributionPoint$AttributionType r13 = r13.getType()
            goto L_0x0065
        L_0x0064:
            r13 = 0
        L_0x0065:
            com.transsion.ad.db.pslink.AttributionPoint r14 = f51537e
            if (r14 == 0) goto L_0x0072
            int r14 = r14.getId()
            java.lang.Integer r14 = kotlin.coroutines.jvm.internal.Boxing.d(r14)
            goto L_0x0073
        L_0x0072:
            r14 = 0
        L_0x0073:
            com.transsion.ad.db.pslink.AttributionPoint r15 = f51537e
            if (r15 == 0) goto L_0x0080
            int r15 = r15.getFailCount()
            java.lang.Integer r15 = kotlin.coroutines.jvm.internal.Boxing.d(r15)
            goto L_0x0081
        L_0x0080:
            r15 = 0
        L_0x0081:
            com.transsion.ad.db.pslink.AttributionPoint r16 = f51537e
            if (r16 == 0) goto L_0x008c
            java.lang.String r16 = r16.getPsId()
            r8 = r16
            goto L_0x008d
        L_0x008c:
            r8 = 0
        L_0x008d:
            com.transsion.ad.db.pslink.AttributionPoint r16 = f51537e
            if (r16 == 0) goto L_0x0098
            java.lang.String r16 = r16.getReportUrl()
            r5 = r16
            goto L_0x0099
        L_0x0098:
            r5 = 0
        L_0x0099:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            java.lang.String r4 = " --> consume() --> 开始归因 --> type = "
            r6.append(r4)
            r6.append(r13)
            r6.append(r11)
            r6.append(r14)
            java.lang.String r4 = " --> failCount = "
            r6.append(r4)
            r6.append(r15)
            r6.append(r10)
            r6.append(r8)
            r6.append(r9)
            r6.append(r5)
            java.lang.String r13 = r6.toString()
            r16 = 6
            r17 = 0
            r14 = 0
            r15 = 0
            oi.a.k(r12, r13, r14, r15, r16, r17)
        L_0x00d0:
            okhttp3.Request$Builder r4 = new okhttp3.Request$Builder
            r4.<init>()
            com.transsion.ad.db.pslink.AttributionPoint r5 = f51537e
            if (r5 == 0) goto L_0x00df
            java.lang.String r5 = r5.getReportUrl()
            if (r5 != 0) goto L_0x00e1
        L_0x00df:
            java.lang.String r5 = ""
        L_0x00e1:
            okhttp3.Request$Builder r4 = r4.url((java.lang.String) r5)
            okhttp3.Request r4 = r4.build()
            ni.b r5 = ni.b.f62797a
            okhttp3.OkHttpClient r5 = r5.d()
            okhttp3.Call r4 = r5.newCall(r4)
            okhttp3.Response r4 = com.google.firebase.perf.network.FirebasePerfOkHttpClient.execute(r4)
            boolean r5 = r4.isSuccessful()
            java.lang.String r6 = " --> response = "
            if (r5 == 0) goto L_0x019a
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x0170
            oi.a r12 = oi.a.f62864a
            java.lang.String r0 = r18.e()
            com.transsion.ad.db.pslink.AttributionPoint r5 = f51537e
            if (r5 == 0) goto L_0x0114
            com.transsion.ad.db.pslink.AttributionPoint$AttributionType r5 = r5.getType()
            goto L_0x0115
        L_0x0114:
            r5 = 0
        L_0x0115:
            com.transsion.ad.db.pslink.AttributionPoint r8 = f51537e
            if (r8 == 0) goto L_0x0122
            int r8 = r8.getId()
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.d(r8)
            goto L_0x0123
        L_0x0122:
            r8 = 0
        L_0x0123:
            com.transsion.ad.db.pslink.AttributionPoint r13 = f51537e
            if (r13 == 0) goto L_0x012c
            java.lang.String r13 = r13.getPsId()
            goto L_0x012d
        L_0x012c:
            r13 = 0
        L_0x012d:
            com.transsion.ad.db.pslink.AttributionPoint r14 = f51537e
            if (r14 == 0) goto L_0x0136
            java.lang.String r14 = r14.getReportUrl()
            goto L_0x0137
        L_0x0136:
            r14 = 0
        L_0x0137:
            java.lang.String r4 = r4.message()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r0)
            java.lang.String r0 = " --> consume() --> 归因成功 --> type = "
            r15.append(r0)
            r15.append(r5)
            r15.append(r11)
            r15.append(r8)
            r15.append(r10)
            r15.append(r13)
            r15.append(r9)
            r15.append(r14)
            r15.append(r6)
            r15.append(r4)
            java.lang.String r13 = r15.toString()
            r16 = 6
            r17 = 0
            r14 = 0
            r15 = 0
            oi.a.k(r12, r13, r14, r15, r16, r17)
        L_0x0170:
            com.transsion.ad.db.pslink.AttributionPoint r0 = f51537e
            if (r0 == 0) goto L_0x017f
            com.transsion.ad.ps.attribution.AttributionConsumeManager r4 = f51535c
            r1.label = r7
            java.lang.Object r0 = r4.c(r0, r1)
            if (r0 != r3) goto L_0x017f
            return r3
        L_0x017f:
            com.transsion.ad.ps.PSReportUtil r0 = com.transsion.ad.ps.PSReportUtil.f51528a
            com.transsion.ad.db.pslink.AttributionPoint r1 = f51537e
            if (r1 == 0) goto L_0x018a
            com.transsion.ad.db.pslink.AttributionPoint$AttributionType r1 = r1.getType()
            goto L_0x018b
        L_0x018a:
            r1 = 0
        L_0x018b:
            com.transsion.ad.db.pslink.AttributionPoint r3 = f51537e
            if (r3 == 0) goto L_0x0194
            java.lang.String r8 = r3.getPsId()
            goto L_0x0195
        L_0x0194:
            r8 = 0
        L_0x0195:
            r0.a(r1, r8)
            goto L_0x0230
        L_0x019a:
            oi.a r9 = oi.a.f62864a
            java.lang.String r0 = r18.e()
            com.transsion.ad.db.pslink.AttributionPoint r5 = f51537e
            if (r5 == 0) goto L_0x01a9
            com.transsion.ad.db.pslink.AttributionPoint$AttributionType r5 = r5.getType()
            goto L_0x01aa
        L_0x01a9:
            r5 = 0
        L_0x01aa:
            com.transsion.ad.db.pslink.AttributionPoint r8 = f51537e
            if (r8 == 0) goto L_0x01b7
            int r8 = r8.getId()
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.d(r8)
            goto L_0x01b8
        L_0x01b7:
            r8 = 0
        L_0x01b8:
            com.transsion.ad.db.pslink.AttributionPoint r12 = f51537e
            if (r12 == 0) goto L_0x01c1
            java.lang.String r12 = r12.getPsId()
            goto L_0x01c2
        L_0x01c1:
            r12 = 0
        L_0x01c2:
            com.transsion.ad.db.pslink.AttributionPoint r13 = f51537e
            if (r13 == 0) goto L_0x01cb
            java.lang.String r13 = r13.getReportUrl()
            goto L_0x01cc
        L_0x01cb:
            r13 = 0
        L_0x01cc:
            java.lang.String r4 = r4.message()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r0)
            java.lang.String r0 = " --> consume() --> 归因失败 --> type = "
            r14.append(r0)
            r14.append(r5)
            r14.append(r11)
            r14.append(r8)
            r14.append(r10)
            r14.append(r12)
            java.lang.String r0 = "--> url = "
            r14.append(r0)
            r14.append(r13)
            r14.append(r6)
            r14.append(r4)
            java.lang.String r10 = r14.toString()
            r13 = 6
            r14 = 0
            r11 = 0
            r12 = 0
            oi.a.k(r9, r10, r11, r12, r13, r14)
            com.transsion.ad.db.pslink.AttributionPoint r0 = f51537e
            if (r0 == 0) goto L_0x0230
            int r4 = r0.getFailCount()
            int r4 = r4 + r7
            r0.setFailCount(r4)
            int r4 = r0.getFailCount()
            r5 = 5
            if (r4 < r5) goto L_0x0224
            com.transsion.ad.ps.attribution.AttributionConsumeManager r4 = f51535c
            r5 = 2
            r1.label = r5
            java.lang.Object r0 = r4.c(r0, r1)
            if (r0 != r3) goto L_0x0230
            return r3
        L_0x0224:
            com.transsion.ad.ps.attribution.AttributionConsumeManager r4 = f51535c
            r5 = 3
            r1.label = r5
            java.lang.Object r0 = r4.j(r0, r1)
            if (r0 != r3) goto L_0x0230
            return r3
        L_0x0230:
            r18.p()
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.attribution.AttributionConsumeManager.o(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void p() {
        f51536d.set(false);
        n();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object q(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.transsion.ad.ps.attribution.AttributionConsumeManager$safeCall$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsion.ad.ps.attribution.AttributionConsumeManager$safeCall$1 r0 = (com.transsion.ad.ps.attribution.AttributionConsumeManager$safeCall$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.ps.attribution.AttributionConsumeManager$safeCall$1 r0 = new com.transsion.ad.ps.attribution.AttributionConsumeManager$safeCall$1
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x0040
            if (r2 == r6) goto L_0x003c
            if (r2 == r5) goto L_0x0038
            if (r2 != r4) goto L_0x0030
            kotlin.ResultKt.b(r8)
            goto L_0x009c
        L_0x0030:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0038:
            kotlin.ResultKt.b(r8)
            goto L_0x008d
        L_0x003c:
            kotlin.ResultKt.b(r8)
            goto L_0x0062
        L_0x0040:
            kotlin.ResultKt.b(r8)
            nh.m r8 = nh.m.f34545a
            boolean r8 = r8.e()
            if (r8 != 0) goto L_0x004e
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        L_0x004e:
            java.util.concurrent.atomic.AtomicBoolean r8 = f51536d
            boolean r8 = r8.compareAndSet(r3, r6)
            if (r8 != 0) goto L_0x0059
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        L_0x0059:
            r0.label = r6
            java.lang.Object r8 = r7.d(r0)
            if (r8 != r1) goto L_0x0062
            return r1
        L_0x0062:
            com.transsion.ad.db.pslink.AttributionPoint r8 = (com.transsion.ad.db.pslink.AttributionPoint) r8
            f51537e = r8
            if (r8 != 0) goto L_0x0070
            java.util.concurrent.atomic.AtomicBoolean r8 = f51536d
            r8.set(r3)
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        L_0x0070:
            if (r8 == 0) goto L_0x0077
            java.lang.String r8 = r8.getReportUrl()
            goto L_0x0078
        L_0x0077:
            r8 = 0
        L_0x0078:
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 == 0) goto L_0x0093
            com.transsion.ad.db.pslink.AttributionPoint r8 = f51537e
            if (r8 == 0) goto L_0x008d
            com.transsion.ad.ps.attribution.AttributionConsumeManager r2 = f51535c
            r0.label = r5
            java.lang.Object r8 = r2.c(r8, r0)
            if (r8 != r1) goto L_0x008d
            return r1
        L_0x008d:
            r7.p()
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        L_0x0093:
            r0.label = r4
            java.lang.Object r8 = r7.o(r0)
            if (r8 != r1) goto L_0x009c
            return r1
        L_0x009c:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.attribution.AttributionConsumeManager.q(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void n() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AttributionConsumeManager$consume$1((Continuation<? super AttributionConsumeManager$consume$1>) null), 3, (Object) null);
    }
}
