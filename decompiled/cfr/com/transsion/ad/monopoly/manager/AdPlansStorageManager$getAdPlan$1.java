/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.manager;

import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class AdPlansStorageManager$getAdPlan$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdPlansStorageManager this$0;

    AdPlansStorageManager$getAdPlan$1(AdPlansStorageManager adPlansStorageManager, Continuation continuation) {
        this.this$0 = adPlansStorageManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.h(null, null, null, null, this);
    }
}

