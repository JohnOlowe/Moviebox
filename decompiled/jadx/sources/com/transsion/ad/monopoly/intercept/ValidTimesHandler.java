package com.transsion.ad.monopoly.intercept;

/* compiled from: source */
public final class ValidTimesHandler extends a {
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(java.lang.String r6, com.transsion.ad.db.plan.MbAdDbPlans r7, java.util.Map r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.transsion.ad.monopoly.intercept.ValidTimesHandler$doHandle$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.transsion.ad.monopoly.intercept.ValidTimesHandler$doHandle$1 r0 = (com.transsion.ad.monopoly.intercept.ValidTimesHandler$doHandle$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.intercept.ValidTimesHandler$doHandle$1 r0 = new com.transsion.ad.monopoly.intercept.ValidTimesHandler$doHandle$1
            r0.<init>(r5, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r9)
            goto L_0x005a
        L_0x0029:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0031:
            kotlin.ResultKt.b(r9)
            r9 = 0
            if (r7 == 0) goto L_0x0042
            java.lang.Integer r2 = r7.getDisplayTimes()
            if (r2 == 0) goto L_0x0042
            int r2 = r2.intValue()
            goto L_0x0043
        L_0x0042:
            r2 = r9
        L_0x0043:
            com.transsion.ad.monopoly.intercept.NonAdShowedTimesManager r4 = com.transsion.ad.monopoly.intercept.NonAdShowedTimesManager.f51492a
            int r4 = r4.b(r7)
            if (r4 >= r2) goto L_0x0063
            com.transsion.ad.monopoly.intercept.a r9 = r5.c()
            if (r9 == 0) goto L_0x005e
            r0.label = r3
            java.lang.Object r9 = r9.b(r6, r7, r8, r0)
            if (r9 != r1) goto L_0x005a
            return r1
        L_0x005a:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r9 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r9
            if (r9 != 0) goto L_0x006b
        L_0x005e:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r9 = r5.e()
            goto L_0x006b
        L_0x0063:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r6 = new com.transsion.ad.monopoly.model.AdPlansHitResponse
            java.lang.String r7 = "展示次数已经达到上限"
            r6.<init>(r9, r7)
            r9 = r6
        L_0x006b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.intercept.ValidTimesHandler.b(java.lang.String, com.transsion.ad.db.plan.MbAdDbPlans, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
