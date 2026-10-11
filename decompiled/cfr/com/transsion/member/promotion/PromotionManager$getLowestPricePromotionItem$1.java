/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.transsion.member.promotion.PromotionManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PromotionManager$getLowestPricePromotionItem$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PromotionManager this$0;

    PromotionManager$getLowestPricePromotionItem$1(PromotionManager promotionManager, Continuation continuation) {
        this.this$0 = promotionManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return PromotionManager.k(this.this$0, null, this);
    }
}

