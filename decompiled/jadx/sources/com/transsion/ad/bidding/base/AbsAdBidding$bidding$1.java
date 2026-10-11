package com.transsion.ad.bidding.base;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.ad.bidding.base.AbsAdBidding", f = "AbsAdBidding.kt", l = {961}, m = "bidding")
/* compiled from: source */
final class AbsAdBidding$bidding$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbsAdBidding this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbsAdBidding$bidding$1(AbsAdBidding absAdBidding, Continuation<? super AbsAdBidding$bidding$1> continuation) {
        super(continuation);
        this.this$0 = absAdBidding;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.T((List) null, 0, this);
    }
}
