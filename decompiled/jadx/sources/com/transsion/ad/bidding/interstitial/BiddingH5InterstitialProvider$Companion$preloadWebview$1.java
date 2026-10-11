package com.transsion.ad.bidding.interstitial;

import com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider$Companion", f = "BiddingH5InterstitialProvider.kt", l = {48, 58, 74}, m = "preloadWebview")
/* compiled from: source */
final class BiddingH5InterstitialProvider$Companion$preloadWebview$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BiddingH5InterstitialProvider.Companion this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BiddingH5InterstitialProvider$Companion$preloadWebview$1(BiddingH5InterstitialProvider.Companion companion, Continuation<? super BiddingH5InterstitialProvider$Companion$preloadWebview$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a((String) null, this);
    }
}
