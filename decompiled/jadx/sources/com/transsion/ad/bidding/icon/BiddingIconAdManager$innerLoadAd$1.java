package com.transsion.ad.bidding.icon;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.ad.bidding.icon.BiddingIconAdManager", f = "BiddingIconAdManager.kt", l = {467}, m = "innerLoadAd")
/* compiled from: source */
final class BiddingIconAdManager$innerLoadAd$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BiddingIconAdManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BiddingIconAdManager$innerLoadAd$1(BiddingIconAdManager biddingIconAdManager, Continuation<? super BiddingIconAdManager$innerLoadAd$1> continuation) {
        super(continuation);
        this.this$0 = biddingIconAdManager;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.P((String) null, false, (List) null, this);
    }
}
