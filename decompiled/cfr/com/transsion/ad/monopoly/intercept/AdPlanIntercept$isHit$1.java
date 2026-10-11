/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.monopoly.intercept.AdPlanIntercept;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class AdPlanIntercept$isHit$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdPlanIntercept this$0;

    AdPlanIntercept$isHit$1(AdPlanIntercept adPlanIntercept, Continuation continuation) {
        this.this$0 = adPlanIntercept;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.d(null, null, null, this);
    }
}

