/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import com.transsion.ad.ps.distribute.PsOfferProvider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PsOfferProvider$getAvailablePsOffer$1
extends ContinuationImpl {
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

    PsOfferProvider$getAvailablePsOffer$1(PsOfferProvider psOfferProvider, Continuation continuation) {
        this.this$0 = psOfferProvider;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return PsOfferProvider.a(this.this$0, null, this);
    }
}

