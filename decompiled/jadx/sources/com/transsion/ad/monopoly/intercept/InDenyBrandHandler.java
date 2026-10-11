package com.transsion.ad.monopoly.intercept;

/* compiled from: source */
public final class InDenyBrandHandler extends a {
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(java.lang.String r16, com.transsion.ad.db.plan.MbAdDbPlans r17, java.util.Map r18, kotlin.coroutines.Continuation r19) {
        /*
            r15 = this;
            r0 = r17
            r1 = r19
            boolean r2 = r1 instanceof com.transsion.ad.monopoly.intercept.InDenyBrandHandler$doHandle$1
            if (r2 == 0) goto L_0x0018
            r2 = r1
            com.transsion.ad.monopoly.intercept.InDenyBrandHandler$doHandle$1 r2 = (com.transsion.ad.monopoly.intercept.InDenyBrandHandler$doHandle$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0018
            int r3 = r3 - r4
            r2.label = r3
            r3 = r15
            goto L_0x001e
        L_0x0018:
            com.transsion.ad.monopoly.intercept.InDenyBrandHandler$doHandle$1 r2 = new com.transsion.ad.monopoly.intercept.InDenyBrandHandler$doHandle$1
            r3 = r15
            r2.<init>(r15, r1)
        L_0x001e:
            java.lang.Object r1 = r2.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r5 = r2.label
            r6 = 1
            if (r5 == 0) goto L_0x0038
            if (r5 != r6) goto L_0x0030
            kotlin.ResultKt.b(r1)
            goto L_0x00ed
        L_0x0030:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0038:
            kotlin.ResultKt.b(r1)
            r1 = 0
            if (r0 == 0) goto L_0x0043
            java.util.List r5 = r17.getDenyBrand()
            goto L_0x0044
        L_0x0043:
            r5 = r1
        L_0x0044:
            r7 = r5
            java.util.Collection r7 = (java.util.Collection) r7
            if (r7 == 0) goto L_0x00da
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L_0x0051
            goto L_0x00da
        L_0x0051:
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            bh.a$a r8 = bh.a.f21717a
            com.tencent.mmkv.MMKV r8 = r8.c()
            java.lang.String r9 = ""
            if (r8 == 0) goto L_0x006a
            java.lang.String r10 = "phone_brand"
            java.lang.String r8 = r8.getString(r10, r9)
            if (r8 != 0) goto L_0x0069
            goto L_0x006a
        L_0x0069:
            r9 = r8
        L_0x006a:
            r7.element = r9
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            boolean r8 = android.text.TextUtils.isEmpty(r9)
            if (r8 == 0) goto L_0x007c
            ih.b r8 = ih.b.f2362a
            java.lang.String r8 = r8.d()
            r7.element = r8
        L_0x007c:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r8 = r5 instanceof java.util.Collection
            if (r8 == 0) goto L_0x008c
            r8 = r5
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L_0x008c
            goto L_0x00da
        L_0x008c:
            java.util.Iterator r5 = r5.iterator()
        L_0x0090:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x00da
            java.lang.Object r8 = r5.next()
            java.lang.String r8 = (java.lang.String) r8
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r10 = r8.toLowerCase(r9)
            java.lang.String r11 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.g(r10, r11)
            T r12 = r7.element
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r12 = r12.toLowerCase(r9)
            kotlin.jvm.internal.Intrinsics.g(r12, r11)
            r13 = 0
            r14 = 2
            boolean r10 = kotlin.text.StringsKt.c0(r10, r12, r13, r14, r1)
            if (r10 != 0) goto L_0x00d2
            T r10 = r7.element
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r10 = r10.toLowerCase(r9)
            kotlin.jvm.internal.Intrinsics.g(r10, r11)
            java.lang.String r8 = r8.toLowerCase(r9)
            kotlin.jvm.internal.Intrinsics.g(r8, r11)
            boolean r8 = kotlin.text.StringsKt.c0(r10, r8, r13, r14, r1)
            if (r8 == 0) goto L_0x0090
        L_0x00d2:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r0 = new com.transsion.ad.monopoly.model.AdPlansHitResponse
            java.lang.String r1 = "当前手机品牌在黑名单中"
            r0.<init>(r13, r1)
            goto L_0x00f6
        L_0x00da:
            com.transsion.ad.monopoly.intercept.a r1 = r15.c()
            if (r1 == 0) goto L_0x00f2
            r2.label = r6
            r5 = r16
            r6 = r18
            java.lang.Object r1 = r1.b(r5, r0, r6, r2)
            if (r1 != r4) goto L_0x00ed
            return r4
        L_0x00ed:
            r0 = r1
            com.transsion.ad.monopoly.model.AdPlansHitResponse r0 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r0
            if (r0 != 0) goto L_0x00f6
        L_0x00f2:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r0 = r15.e()
        L_0x00f6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.intercept.InDenyBrandHandler.b(java.lang.String, com.transsion.ad.db.plan.MbAdDbPlans, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
