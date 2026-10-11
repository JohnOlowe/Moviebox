/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class BiddingHiSavanaNativeProvider$preLoadAd$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BiddingHiSavanaNativeProvider this$0;

    BiddingHiSavanaNativeProvider$preLoadAd$1(BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider, Continuation continuation) {
        this.this$0 = biddingHiSavanaNativeProvider;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.u(null, null, this);
    }
}

