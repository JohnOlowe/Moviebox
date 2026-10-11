/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import com.transsion.ad.ps.distribute.PsOfferProvider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PsOfferProvider$getPsAdPlans$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PsOfferProvider this$0;

    PsOfferProvider$getPsAdPlans$1(PsOfferProvider psOfferProvider, Continuation continuation) {
        this.this$0 = psOfferProvider;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.e(null, this);
    }
}

