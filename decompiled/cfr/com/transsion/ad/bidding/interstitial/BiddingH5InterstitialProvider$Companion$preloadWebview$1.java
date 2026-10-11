/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.interstitial;

import com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider$Companion;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class BiddingH5InterstitialProvider$Companion$preloadWebview$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BiddingH5InterstitialProvider$Companion this$0;

    BiddingH5InterstitialProvider$Companion$preloadWebview$1(BiddingH5InterstitialProvider$Companion companion, Continuation continuation) {
        this.this$0 = companion;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.a(null, this);
    }
}

