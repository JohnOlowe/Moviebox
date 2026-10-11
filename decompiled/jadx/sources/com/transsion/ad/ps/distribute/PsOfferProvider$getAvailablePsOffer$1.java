package com.transsion.ad.ps.distribute;

import com.transsion.ad.monopoly.model.AdPlans;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.ad.ps.distribute.PsOfferProvider", f = "PsOfferProvider.kt", l = {65, 107, 118}, m = "getAvailablePsOffer")
/* compiled from: source */
final class PsOfferProvider$getAvailablePsOffer$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PsOfferProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PsOfferProvider$getAvailablePsOffer$1(PsOfferProvider psOfferProvider, Continuation<? super PsOfferProvider$getAvailablePsOffer$1> continuation) {
        super(continuation);
        this.this$0 = psOfferProvider;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c((AdPlans) null, this);
    }
}
