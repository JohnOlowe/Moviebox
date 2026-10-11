/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.transsion.member.promotion.SkuPromotionRepository;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class SkuPromotionRepository$getPromotion$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SkuPromotionRepository this$0;

    SkuPromotionRepository$getPromotion$1(SkuPromotionRepository skuPromotionRepository, Continuation continuation) {
        this.this$0 = skuPromotionRepository;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.d(this);
    }
}

