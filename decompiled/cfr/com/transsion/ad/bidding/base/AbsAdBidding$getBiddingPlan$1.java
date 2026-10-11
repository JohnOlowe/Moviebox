/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsAdBidding;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class AbsAdBidding$getBiddingPlan$1
extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbsAdBidding this$0;

    AbsAdBidding$getBiddingPlan$1(AbsAdBidding absAdBidding, Continuation continuation) {
        this.this$0 = absAdBidding;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return AbsAdBidding.K(this.this$0, null, 0, this);
    }
}

