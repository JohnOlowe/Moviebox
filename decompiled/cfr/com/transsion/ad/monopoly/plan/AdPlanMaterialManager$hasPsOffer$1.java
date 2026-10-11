/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.plan;

import com.transsion.ad.monopoly.plan.AdPlanMaterialManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class AdPlanMaterialManager$hasPsOffer$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdPlanMaterialManager this$0;

    AdPlanMaterialManager$hasPsOffer$1(AdPlanMaterialManager adPlanMaterialManager, Continuation continuation) {
        this.this$0 = adPlanMaterialManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.d(null, this);
    }
}

