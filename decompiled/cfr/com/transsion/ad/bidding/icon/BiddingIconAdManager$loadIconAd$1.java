/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class BiddingIconAdManager$loadIconAd$1
extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BiddingIconAdManager this$0;

    BiddingIconAdManager$loadIconAd$1(BiddingIconAdManager biddingIconAdManager, Continuation continuation) {
        this.this$0 = biddingIconAdManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.R(null, false, 0, null, null, this);
    }
}

