package com.transsion.ad.ps.distribute;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class PSAdPlanRequestManager {

    /* renamed from: a  reason: collision with root package name */
    public static final PSAdPlanRequestManager f51542a = new PSAdPlanRequestManager();

    private PSAdPlanRequestManager() {
    }

    private final String a() {
        String simpleName = PSAdPlanRequestManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0218 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0251 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x025a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0030  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(kotlin.coroutines.Continuation r26) {
        /*
            r25 = this;
            r0 = r26
            boolean r1 = r0 instanceof com.transsion.ad.ps.distribute.PSAdPlanRequestManager$updatePsLink$1
            if (r1 == 0) goto L_0x0017
            r1 = r0
            com.transsion.ad.ps.distribute.PSAdPlanRequestManager$updatePsLink$1 r1 = (com.transsion.ad.ps.distribute.PSAdPlanRequestManager$updatePsLink$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.label = r2
            r2 = r25
            goto L_0x001e
        L_0x0017:
            com.transsion.ad.ps.distribute.PSAdPlanRequestManager$updatePsLink$1 r1 = new com.transsion.ad.ps.distribute.PSAdPlanRequestManager$updatePsLink$1
            r2 = r25
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r1.label
            r5 = 5
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            java.lang.String r10 = "key_ps_link_request_gap"
            r11 = 0
            if (r4 == 0) goto L_0x007a
            if (r4 == r9) goto L_0x0076
            if (r4 == r8) goto L_0x0066
            if (r4 == r7) goto L_0x0057
            if (r4 == r6) goto L_0x0047
            if (r4 != r5) goto L_0x003f
            kotlin.ResultKt.b(r0)
            goto L_0x0252
        L_0x003f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0047:
            java.lang.Object r4 = r1.L$1
            com.transsion.ad.db.plan.MbAdDbPlans r4 = (com.transsion.ad.db.plan.MbAdDbPlans) r4
            java.lang.Object r9 = r1.L$0
            java.util.Iterator r9 = (java.util.Iterator) r9
            kotlin.ResultKt.b(r0)
            r8 = r9
            r9 = r4
            r4 = r6
            goto L_0x0219
        L_0x0057:
            long r12 = r1.J$0
            java.lang.Object r4 = r1.L$1
            com.transsion.ad.db.plan.MbAdDbPlans r4 = (com.transsion.ad.db.plan.MbAdDbPlans) r4
            java.lang.Object r9 = r1.L$0
            java.util.Iterator r9 = (java.util.Iterator) r9
            kotlin.ResultKt.b(r0)
            goto L_0x0192
        L_0x0066:
            int r4 = r1.I$0
            java.lang.Object r9 = r1.L$1
            com.transsion.ad.db.plan.MbAdDbPlans r9 = (com.transsion.ad.db.plan.MbAdDbPlans) r9
            java.lang.Object r12 = r1.L$0
            java.util.Iterator r12 = (java.util.Iterator) r12
            kotlin.ResultKt.b(r0)
            r15 = r12
            goto L_0x0132
        L_0x0076:
            kotlin.ResultKt.b(r0)
            goto L_0x008e
        L_0x007a:
            kotlin.ResultKt.b(r0)
            com.transsion.ad.monopoly.manager.AdPlansStorageManager r0 = com.transsion.ad.monopoly.manager.AdPlansStorageManager.f51511a
            com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum r4 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_PS
            java.lang.String r4 = r4.getValue()
            r1.label = r9
            java.lang.Object r0 = r0.o(r4, r1)
            if (r0 != r3) goto L_0x008e
            return r3
        L_0x008e:
            java.util.List r0 = (java.util.List) r0
            hi.f r4 = hi.f.f61639a
            boolean r4 = r4.b()
            if (r4 == 0) goto L_0x00f2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            if (r0 == 0) goto L_0x00ba
            r9 = r0
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L_0x00a6:
            boolean r12 = r9.hasNext()
            if (r12 == 0) goto L_0x00ba
            java.lang.Object r12 = r9.next()
            com.transsion.ad.db.plan.MbAdDbPlans r12 = (com.transsion.ad.db.plan.MbAdDbPlans) r12
            java.lang.String r12 = r12.getExtAdSlot()
            r4.add(r12)
            goto L_0x00a6
        L_0x00ba:
            oi.a r13 = oi.a.f62864a
            java.lang.String r9 = r25.a()
            if (r0 == 0) goto L_0x00cb
            int r12 = r0.size()
            java.lang.Integer r12 = kotlin.coroutines.jvm.internal.Boxing.d(r12)
            goto L_0x00cc
        L_0x00cb:
            r12 = r11
        L_0x00cc:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r9)
            java.lang.String r9 = " --> updatePsLink(包断广告计划更新完成) --> 开始更新PS商单数据 --> plansBySource = "
            r14.append(r9)
            r14.append(r12)
            java.lang.String r9 = " --> sceneIdList = "
            r14.append(r9)
            r14.append(r4)
            java.lang.String r14 = r14.toString()
            r17 = 6
            r18 = 0
            r15 = 0
            r16 = 0
            oi.a.k(r13, r14, r15, r16, r17, r18)
        L_0x00f2:
            if (r0 == 0) goto L_0x0242
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x00fa:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0242
            java.lang.Object r4 = r0.next()
            com.transsion.ad.db.plan.MbAdDbPlans r4 = (com.transsion.ad.db.plan.MbAdDbPlans) r4
            java.lang.String r9 = r4.getExtAdSlot()
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            r12 = -1
            if (r9 != 0) goto L_0x011b
            java.lang.String r9 = r4.getExtAdSlot()
            if (r9 == 0) goto L_0x011b
            int r12 = java.lang.Integer.parseInt(r9)
        L_0x011b:
            if (r12 <= 0) goto L_0x023c
            com.transsion.ad.monopoly.plan.AdPlanMaterialManager r9 = com.transsion.ad.monopoly.plan.AdPlanMaterialManager.f51522a
            r1.L$0 = r0
            r1.L$1 = r4
            r1.I$0 = r12
            r1.label = r8
            java.lang.Object r9 = r9.d(r4, r1)
            if (r9 != r3) goto L_0x012e
            return r3
        L_0x012e:
            r15 = r0
            r0 = r9
            r9 = r4
            r4 = r12
        L_0x0132:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x01fb
            com.transsion.ad.strategy.f r0 = com.transsion.ad.strategy.f.f51590a
            com.tencent.mmkv.MMKV r0 = r0.b()
            java.lang.String r12 = r9.getId()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r10)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            r13 = 0
            long r12 = r0.getLong(r12, r13)
            long r5 = android.os.SystemClock.elapsedRealtime()
            com.transsion.ad.scene.b r0 = com.transsion.ad.scene.b.f51560a
            int r0 = r0.f()
            long r7 = (long) r0
            r16 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 * r16
            long r12 = r5 - r12
            int r0 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r0 <= 0) goto L_0x01b2
            com.transsion.ad.ps.distribute.PsDistributeRequestManager r12 = com.transsion.ad.ps.distribute.PsDistributeRequestManager.f51549a
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.d(r4)
            java.lang.String r16 = r9.getId()
            r1.L$0 = r15
            r1.L$1 = r9
            r1.J$0 = r5
            r7 = 3
            r1.label = r7
            r13 = 0
            r14 = 10
            r8 = r15
            r15 = r0
            r17 = r1
            java.lang.Object r0 = r12.n(r13, r14, r15, r16, r17)
            if (r0 != r3) goto L_0x018f
            return r3
        L_0x018f:
            r12 = r5
            r4 = r9
            r9 = r8
        L_0x0192:
            com.transsion.ad.strategy.f r0 = com.transsion.ad.strategy.f.f51590a
            com.tencent.mmkv.MMKV r0 = r0.b()
            java.lang.String r4 = r4.getId()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r10)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r0.putLong(r4, r12)
            r15 = r9
        L_0x01af:
            r4 = 4
            goto L_0x023a
        L_0x01b2:
            r8 = r15
            r7 = 3
            oi.a r19 = oi.a.f62864a
            com.transsion.ad.ps.distribute.PSAdPlanRequestManager r0 = f51542a
            java.lang.String r0 = r0.a()
            java.lang.String r5 = r9.getId()
            java.lang.String r6 = r9.getName()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r0)
            java.lang.String r0 = " --> updatePsLink() --> ID = "
            r9.append(r0)
            r9.append(r5)
            java.lang.String r0 = " --> name = "
            r9.append(r0)
            r9.append(r6)
            java.lang.String r0 = " --> psScene = "
            r9.append(r0)
            r9.append(r4)
            java.lang.String r0 = " --> 当前有资源，且在请求间隔内 --> 不做处理"
            r9.append(r0)
            java.lang.String r20 = r9.toString()
            r23 = 4
            r24 = 0
            r21 = 5
            r22 = 0
            oi.a.k(r19, r20, r21, r22, r23, r24)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            goto L_0x01af
        L_0x01fb:
            r8 = r15
            com.transsion.ad.ps.distribute.PsDistributeRequestManager r12 = com.transsion.ad.ps.distribute.PsDistributeRequestManager.f51549a
            java.lang.Integer r15 = kotlin.coroutines.jvm.internal.Boxing.d(r4)
            java.lang.String r16 = r9.getId()
            r1.L$0 = r8
            r1.L$1 = r9
            r4 = 4
            r1.label = r4
            r13 = 0
            r14 = 10
            r17 = r1
            java.lang.Object r0 = r12.n(r13, r14, r15, r16, r17)
            if (r0 != r3) goto L_0x0219
            return r3
        L_0x0219:
            com.transsion.ad.strategy.f r0 = com.transsion.ad.strategy.f.f51590a
            com.tencent.mmkv.MMKV r0 = r0.b()
            java.lang.String r5 = r9.getId()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r10)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            long r12 = android.os.SystemClock.elapsedRealtime()
            r0.putLong(r5, r12)
            r15 = r8
        L_0x023a:
            r0 = r15
            goto L_0x023d
        L_0x023c:
            r4 = r6
        L_0x023d:
            r6 = r4
            r5 = 5
            r8 = 2
            goto L_0x00fa
        L_0x0242:
            com.transsion.ad.ps.distribute.PsStorageManager r0 = com.transsion.ad.ps.distribute.PsStorageManager.f51553a
            r1.L$0 = r11
            r1.L$1 = r11
            r4 = 5
            r1.label = r4
            java.lang.Object r0 = r0.a(r1)
            if (r0 != r3) goto L_0x0252
            return r3
        L_0x0252:
            hi.f r0 = hi.f.f61639a
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x0278
            oi.a r3 = oi.a.f62864a
            java.lang.String r0 = r25.a()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " --> analyzeData() --> 删除无效素材文件"
            r1.append(r0)
            java.lang.String r4 = r1.toString()
            r7 = 6
            r8 = 0
            r5 = 0
            r6 = 0
            oi.a.k(r3, r4, r5, r6, r7, r8)
        L_0x0278:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.distribute.PSAdPlanRequestManager.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
