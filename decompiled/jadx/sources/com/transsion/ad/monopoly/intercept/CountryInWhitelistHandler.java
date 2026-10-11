package com.transsion.ad.monopoly.intercept;

/* compiled from: source */
public final class CountryInWhitelistHandler extends a {
    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object h(java.util.List r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler$isCountryInWhitelist$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler$isCountryInWhitelist$1 r0 = (com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler$isCountryInWhitelist$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler$isCountryInWhitelist$1 r0 = new com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler$isCountryInWhitelist$1
            r0.<init>(r7, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 != r3) goto L_0x0039
            java.lang.Object r8 = r0.L$2
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r9 = r0.L$1
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r2 = r0.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.b(r10)
            r6 = r0
            r0 = r9
            r9 = r2
        L_0x0037:
            r2 = r6
            goto L_0x007b
        L_0x0039:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0041:
            kotlin.ResultKt.b(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L_0x004f:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L_0x0087
            java.lang.Object r2 = r8.next()
            java.lang.String r2 = (java.lang.String) r2
            com.transsion.ad.strategy.NationalInformationManager r4 = com.transsion.ad.strategy.NationalInformationManager.f51582a
            java.util.Locale r5 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r5)
            java.lang.String r5 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r5)
            r0.L$0 = r9
            r0.L$1 = r10
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r2 = r4.g(r2, r0)
            if (r2 != r1) goto L_0x0077
            return r1
        L_0x0077:
            r6 = r0
            r0 = r10
            r10 = r2
            goto L_0x0037
        L_0x007b:
            java.util.List r10 = (java.util.List) r10
            if (r10 == 0) goto L_0x0084
            java.util.Collection r10 = (java.util.Collection) r10
            r0.addAll(r10)
        L_0x0084:
            r10 = r0
            r0 = r2
            goto L_0x004f
        L_0x0087:
            com.transsion.ad.strategy.NationalInformationManager r8 = com.transsion.ad.strategy.NationalInformationManager.f51582a
            java.lang.String r8 = r8.e()
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            java.lang.String r1 = "toUpperCase(...)"
            if (r0 == 0) goto L_0x00ca
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r8 = r10.iterator()
        L_0x009b:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L_0x00fb
            java.lang.Object r10 = r8.next()
            com.transsion.ad.db.mcc.LocalMcc r10 = (com.transsion.ad.db.mcc.LocalMcc) r10
            java.lang.String r10 = r10.getIso()
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r10 = r10.toUpperCase(r0)
            kotlin.jvm.internal.Intrinsics.g(r10, r1)
            if (r9 == 0) goto L_0x00be
            java.lang.String r0 = r9.toUpperCase(r0)
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            goto L_0x00bf
        L_0x00be:
            r0 = 0
        L_0x00bf:
            boolean r10 = android.text.TextUtils.equals(r10, r0)
            if (r10 == 0) goto L_0x009b
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r8
        L_0x00ca:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r9 = r10.iterator()
        L_0x00d0:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x00fb
            java.lang.Object r10 = r9.next()
            com.transsion.ad.db.mcc.LocalMcc r10 = (com.transsion.ad.db.mcc.LocalMcc) r10
            java.lang.String r10 = r10.getMcc()
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r10 = r10.toUpperCase(r0)
            kotlin.jvm.internal.Intrinsics.g(r10, r1)
            java.lang.String r0 = r8.toUpperCase(r0)
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            boolean r10 = android.text.TextUtils.equals(r10, r0)
            if (r10 == 0) goto L_0x00d0
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r8
        L_0x00fb:
            r8 = 0
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler.h(java.util.List, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: java.util.Map} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: com.transsion.ad.db.plan.MbAdDbPlans} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(java.lang.String r7, com.transsion.ad.db.plan.MbAdDbPlans r8, java.util.Map r9, kotlin.coroutines.Continuation r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler$doHandle$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler$doHandle$1 r0 = (com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler$doHandle$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler$doHandle$1 r0 = new com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler$doHandle$1
            r0.<init>(r6, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0047
            if (r2 == r4) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            kotlin.ResultKt.b(r10)
            goto L_0x008e
        L_0x002d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0035:
            java.lang.Object r7 = r0.L$2
            r9 = r7
            java.util.Map r9 = (java.util.Map) r9
            java.lang.Object r7 = r0.L$1
            r8 = r7
            com.transsion.ad.db.plan.MbAdDbPlans r8 = (com.transsion.ad.db.plan.MbAdDbPlans) r8
            java.lang.Object r7 = r0.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.b(r10)
            goto L_0x0071
        L_0x0047:
            kotlin.ResultKt.b(r10)
            if (r8 == 0) goto L_0x0051
            java.util.List r10 = r8.getCountry()
            goto L_0x0052
        L_0x0051:
            r10 = r5
        L_0x0052:
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L_0x0077
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x005e
            goto L_0x0077
        L_0x005e:
            java.lang.String r2 = r8.getCountryCode()
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r4
            java.lang.Object r10 = r6.h(r10, r2, r0)
            if (r10 != r1) goto L_0x0071
            return r1
        L_0x0071:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r4 = r10.booleanValue()
        L_0x0077:
            if (r4 == 0) goto L_0x0097
            com.transsion.ad.monopoly.intercept.a r10 = r6.c()
            if (r10 == 0) goto L_0x0092
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r10 = r10.b(r7, r8, r9, r0)
            if (r10 != r1) goto L_0x008e
            return r1
        L_0x008e:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r10 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r10
            if (r10 != 0) goto L_0x009f
        L_0x0092:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r10 = r6.e()
            goto L_0x009f
        L_0x0097:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r10 = new com.transsion.ad.monopoly.model.AdPlansHitResponse
            r7 = 0
            java.lang.String r8 = "当前国家不在白名单中"
            r10.<init>(r7, r8)
        L_0x009f:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler.b(java.lang.String, com.transsion.ad.db.plan.MbAdDbPlans, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
