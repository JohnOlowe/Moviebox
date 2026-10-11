package com.transsion.ad.monopoly.intercept;

/* compiled from: source */
public final class ValidTimeHandler extends a {
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(java.lang.String r11, com.transsion.ad.db.plan.MbAdDbPlans r12, java.util.Map r13, kotlin.coroutines.Continuation r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.transsion.ad.monopoly.intercept.ValidTimeHandler$doHandle$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.transsion.ad.monopoly.intercept.ValidTimeHandler$doHandle$1 r0 = (com.transsion.ad.monopoly.intercept.ValidTimeHandler$doHandle$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.intercept.ValidTimeHandler$doHandle$1 r0 = new com.transsion.ad.monopoly.intercept.ValidTimeHandler$doHandle$1
            r0.<init>(r10, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r14)
            goto L_0x006d
        L_0x0029:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0031:
            kotlin.ResultKt.b(r14)
            ti.p r14 = ti.p.f63667a
            long r4 = r14.d()
            r6 = 0
            if (r12 == 0) goto L_0x0049
            java.lang.String r14 = r12.getStartTime()
            if (r14 == 0) goto L_0x0049
            long r8 = java.lang.Long.parseLong(r14)
            goto L_0x004a
        L_0x0049:
            r8 = r6
        L_0x004a:
            if (r12 == 0) goto L_0x0056
            java.lang.String r14 = r12.getEndTime()
            if (r14 == 0) goto L_0x0056
            long r6 = java.lang.Long.parseLong(r14)
        L_0x0056:
            int r14 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r14 > 0) goto L_0x0076
            int r14 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r14 > 0) goto L_0x0076
            com.transsion.ad.monopoly.intercept.a r14 = r10.c()
            if (r14 == 0) goto L_0x0071
            r0.label = r3
            java.lang.Object r14 = r14.b(r11, r12, r13, r0)
            if (r14 != r1) goto L_0x006d
            return r1
        L_0x006d:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r14 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r14
            if (r14 != 0) goto L_0x007e
        L_0x0071:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r14 = r10.e()
            goto L_0x007e
        L_0x0076:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r14 = new com.transsion.ad.monopoly.model.AdPlansHitResponse
            r11 = 0
            java.lang.String r12 = "当前不在展示时间内--有效期"
            r14.<init>(r11, r12)
        L_0x007e:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.intercept.ValidTimeHandler.b(java.lang.String, com.transsion.ad.db.plan.MbAdDbPlans, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
