/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class BiddingHiSspNativeProvider$preLoadAd$1
extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BiddingHiSspNativeProvider this$0;

    BiddingHiSspNativeProvider$preLoadAd$1(BiddingHiSspNativeProvider biddingHiSspNativeProvider, Continuation continuation) {
        this.this$0 = biddingHiSspNativeProvider;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.q(null, 0, null, this);
    }
}

