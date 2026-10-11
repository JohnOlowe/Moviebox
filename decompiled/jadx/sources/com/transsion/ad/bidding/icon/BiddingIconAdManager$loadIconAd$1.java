package com.transsion.ad.bidding.icon;

import di.a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.ad.bidding.icon.BiddingIconAdManager", f = "BiddingIconAdManager.kt", l = {340, 366}, m = "loadIconAd")
/* compiled from: source */
final class BiddingIconAdManager$loadIconAd$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BiddingIconAdManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BiddingIconAdManager$loadIconAd$1(BiddingIconAdManager biddingIconAdManager, Continuation<? super BiddingIconAdManager$loadIconAd$1> continuation) {
        super(continuation);
        this.this$0 = biddingIconAdManager;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.R((String) null, false, 0, (a) null, (Map) null, this);
    }
}
