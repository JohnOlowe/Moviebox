package com.transsion.ad.ps.activate;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.ps.activate.PSActivateRequest$getPsActivateList$3", f = "PSActivateRequest.kt", l = {94, 115, 132}, m = "invokeSuspend")
/* compiled from: source */
final class PSActivateRequest$getPsActivateList$3 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    PSActivateRequest$getPsActivateList$3(Continuation<? super PSActivateRequest$getPsActivateList$3> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PSActivateRequest$getPsActivateList$3(continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00f1 A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0138 A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0143 A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0156 A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x015b A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0166 A[Catch:{ all -> 0x001c }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0186  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            r23 = this;
            r1 = r23
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r1.label
            r3 = 0
            java.lang.String r4 = " --> getPsActivateList() --> url = "
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L_0x0047
            if (r2 == r7) goto L_0x0033
            if (r2 == r6) goto L_0x0027
            if (r2 != r5) goto L_0x001f
            kotlin.ResultKt.b(r24)     // Catch:{ all -> 0x001c }
            goto L_0x0167
        L_0x001c:
            r0 = move-exception
            goto L_0x0175
        L_0x001f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0027:
            java.lang.Object r2 = r1.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.b(r24)     // Catch:{ all -> 0x001c }
            r7 = r2
            r2 = r24
            goto L_0x00e7
        L_0x0033:
            java.lang.Object r2 = r1.L$2
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            java.lang.Object r7 = r1.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r9 = r1.L$0
            org.json.JSONObject r9 = (org.json.JSONObject) r9
            kotlin.ResultKt.b(r24)     // Catch:{ all -> 0x001c }
            r10 = r9
            r9 = r7
            r7 = r24
            goto L_0x0070
        L_0x0047:
            kotlin.ResultKt.b(r24)
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x001c }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ all -> 0x001c }
            r2.<init>()     // Catch:{ all -> 0x001c }
            java.lang.String r9 = "gaid"
            ih.b r10 = ih.b.f2362a     // Catch:{ all -> 0x001c }
            java.lang.String r10 = r10.i()     // Catch:{ all -> 0x001c }
            r2.put(r9, r10)     // Catch:{ all -> 0x001c }
            java.lang.String r9 = "pkgList"
            com.transsion.ad.ps.activate.PSActivateManager r10 = com.transsion.ad.ps.activate.PSActivateManager.f51529a     // Catch:{ all -> 0x001c }
            r1.L$0 = r2     // Catch:{ all -> 0x001c }
            r1.L$1 = r9     // Catch:{ all -> 0x001c }
            r1.L$2 = r2     // Catch:{ all -> 0x001c }
            r1.label = r7     // Catch:{ all -> 0x001c }
            java.lang.Object r7 = r10.c(r1)     // Catch:{ all -> 0x001c }
            if (r7 != r0) goto L_0x006f
            return r0
        L_0x006f:
            r10 = r2
        L_0x0070:
            r2.put(r9, r7)     // Catch:{ all -> 0x001c }
            hi.f r2 = hi.f.f61639a     // Catch:{ all -> 0x001c }
            boolean r7 = r2.e()     // Catch:{ all -> 0x001c }
            if (r7 == 0) goto L_0x007e
            java.lang.String r7 = "https://feature-api.palmplaystore.com"
            goto L_0x0080
        L_0x007e:
            java.lang.String r7 = "https://test-feature-api.palmplaystore.com"
        L_0x0080:
            boolean r2 = r2.b()     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x00b0
            oi.a r11 = oi.a.f62864a     // Catch:{ all -> 0x001c }
            com.transsion.ad.ps.activate.PSActivateRequest r2 = com.transsion.ad.ps.activate.PSActivateRequest.f51531a     // Catch:{ all -> 0x001c }
            java.lang.String r2 = r2.f()     // Catch:{ all -> 0x001c }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x001c }
            r9.<init>()     // Catch:{ all -> 0x001c }
            r9.append(r2)     // Catch:{ all -> 0x001c }
            r9.append(r4)     // Catch:{ all -> 0x001c }
            r9.append(r7)     // Catch:{ all -> 0x001c }
            java.lang.String r2 = " --> jsonObject = "
            r9.append(r2)     // Catch:{ all -> 0x001c }
            r9.append(r10)     // Catch:{ all -> 0x001c }
            java.lang.String r12 = r9.toString()     // Catch:{ all -> 0x001c }
            r15 = 6
            r16 = 0
            r13 = 0
            r14 = 0
            oi.a.m(r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x001c }
        L_0x00b0:
            com.transsion.ad.ps.PSReportUtil r17 = com.transsion.ad.ps.PSReportUtil.f51528a     // Catch:{ all -> 0x001c }
            com.transsion.ad.ps.PSReportUtil$PSRequestState r18 = com.transsion.ad.ps.PSReportUtil.PSRequestState.REQUEST_TRIGGER     // Catch:{ all -> 0x001c }
            java.lang.String r21 = ""
            com.transsion.ad.ps.PSReportUtil$PsDistributeSceneEnum r2 = com.transsion.ad.ps.PSReportUtil.PsDistributeSceneEnum.PS_DISTRIBUTE_SCENE_ACTIVATE     // Catch:{ all -> 0x001c }
            java.lang.String r22 = r2.getValue()     // Catch:{ all -> 0x001c }
            r19 = 0
            r20 = 0
            r17.d(r18, r19, r20, r21, r22)     // Catch:{ all -> 0x001c }
            com.transsion.ad.ps.activate.PSActivateRequest r2 = com.transsion.ad.ps.activate.PSActivateRequest.f51531a     // Catch:{ all -> 0x001c }
            qi.a r2 = r2.i()     // Catch:{ all -> 0x001c }
            bh.b$a r9 = bh.b.f21719a     // Catch:{ all -> 0x001c }
            java.lang.String r10 = r10.toString()     // Catch:{ all -> 0x001c }
            java.lang.String r11 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r10, r11)     // Catch:{ all -> 0x001c }
            okhttp3.RequestBody r9 = r9.a(r10)     // Catch:{ all -> 0x001c }
            r1.L$0 = r7     // Catch:{ all -> 0x001c }
            r1.L$1 = r8     // Catch:{ all -> 0x001c }
            r1.L$2 = r8     // Catch:{ all -> 0x001c }
            r1.label = r6     // Catch:{ all -> 0x001c }
            java.lang.Object r2 = r2.a(r9, r7, r1)     // Catch:{ all -> 0x001c }
            if (r2 != r0) goto L_0x00e7
            return r0
        L_0x00e7:
            com.transsion.ad.ps.activate.PsActivateDto r2 = (com.transsion.ad.ps.activate.PsActivateDto) r2     // Catch:{ all -> 0x001c }
            hi.f r6 = hi.f.f61639a     // Catch:{ all -> 0x001c }
            boolean r6 = r6.b()     // Catch:{ all -> 0x001c }
            if (r6 == 0) goto L_0x012c
            oi.a r9 = oi.a.f62864a     // Catch:{ all -> 0x001c }
            com.transsion.ad.ps.activate.PSActivateRequest r6 = com.transsion.ad.ps.activate.PSActivateRequest.f51531a     // Catch:{ all -> 0x001c }
            java.lang.String r6 = r6.f()     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x010a
            java.util.List r10 = r2.getData()     // Catch:{ all -> 0x001c }
            if (r10 == 0) goto L_0x010a
            int r10 = r10.size()     // Catch:{ all -> 0x001c }
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.d(r10)     // Catch:{ all -> 0x001c }
            goto L_0x010b
        L_0x010a:
            r10 = r8
        L_0x010b:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x001c }
            r11.<init>()     // Catch:{ all -> 0x001c }
            r11.append(r6)     // Catch:{ all -> 0x001c }
            r11.append(r4)     // Catch:{ all -> 0x001c }
            r11.append(r7)     // Catch:{ all -> 0x001c }
            java.lang.String r4 = " --> postPsRecommendList = "
            r11.append(r4)     // Catch:{ all -> 0x001c }
            r11.append(r10)     // Catch:{ all -> 0x001c }
            java.lang.String r10 = r11.toString()     // Catch:{ all -> 0x001c }
            r13 = 6
            r14 = 0
            r11 = 0
            r12 = 0
            oi.a.m(r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x001c }
        L_0x012c:
            com.transsion.ad.ps.PSReportUtil r15 = com.transsion.ad.ps.PSReportUtil.f51528a     // Catch:{ all -> 0x001c }
            com.transsion.ad.ps.PSReportUtil$PSRequestState r16 = com.transsion.ad.ps.PSReportUtil.PSRequestState.REQUEST_SUCCESS     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x0143
            java.util.List r4 = r2.getData()     // Catch:{ all -> 0x001c }
            if (r4 == 0) goto L_0x0143
            int r4 = r4.size()     // Catch:{ all -> 0x001c }
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.d(r4)     // Catch:{ all -> 0x001c }
            r17 = r4
            goto L_0x0145
        L_0x0143:
            r17 = r8
        L_0x0145:
            java.lang.String r19 = ""
            com.transsion.ad.ps.PSReportUtil$PsDistributeSceneEnum r4 = com.transsion.ad.ps.PSReportUtil.PsDistributeSceneEnum.PS_DISTRIBUTE_SCENE_ACTIVATE     // Catch:{ all -> 0x001c }
            java.lang.String r20 = r4.getValue()     // Catch:{ all -> 0x001c }
            r18 = 0
            r15.d(r16, r17, r18, r19, r20)     // Catch:{ all -> 0x001c }
            com.transsion.ad.ps.activate.PSActivateManager r4 = com.transsion.ad.ps.activate.PSActivateManager.f51529a     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x015b
            java.util.List r2 = r2.getData()     // Catch:{ all -> 0x001c }
            goto L_0x015c
        L_0x015b:
            r2 = r8
        L_0x015c:
            r1.L$0 = r8     // Catch:{ all -> 0x001c }
            r1.label = r5     // Catch:{ all -> 0x001c }
            java.lang.Object r2 = r4.g(r2, r1)     // Catch:{ all -> 0x001c }
            if (r2 != r0) goto L_0x0167
            return r0
        L_0x0167:
            java.util.concurrent.atomic.AtomicBoolean r0 = com.transsion.ad.ps.activate.PSActivateRequest.f51533c     // Catch:{ all -> 0x001c }
            r0.set(r3)     // Catch:{ all -> 0x001c }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x001c }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x001c }
            goto L_0x017f
        L_0x0175:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x017f:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x0186
            goto L_0x01bb
        L_0x0186:
            oi.a r4 = oi.a.f62864a
            com.transsion.ad.ps.activate.PSActivateRequest r2 = com.transsion.ad.ps.activate.PSActivateRequest.f51531a
            java.lang.String r2 = r2.f()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            java.lang.String r2 = " --> getPsActivateList() --> it = "
            r5.append(r2)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r8 = 4
            r9 = 0
            r6 = 6
            r7 = 0
            oi.a.m(r4, r5, r6, r7, r8, r9)
            java.util.concurrent.atomic.AtomicBoolean r0 = com.transsion.ad.ps.activate.PSActivateRequest.f51533c
            r0.set(r3)
            long r2 = android.os.SystemClock.elapsedRealtime()
            r4 = 6900000(0x694920, double:3.409053E-317)
            long r2 = r2 - r4
            com.transsion.ad.ps.activate.PSActivateRequest.f51534d = r2
        L_0x01bb:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.activate.PSActivateRequest$getPsActivateList$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PSActivateRequest$getPsActivateList$3) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
