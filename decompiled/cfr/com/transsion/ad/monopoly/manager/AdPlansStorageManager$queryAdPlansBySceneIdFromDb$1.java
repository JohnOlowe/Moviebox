/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.manager;

import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class AdPlansStorageManager$queryAdPlansBySceneIdFromDb$1
extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdPlansStorageManager this$0;

    AdPlansStorageManager$queryAdPlansBySceneIdFromDb$1(AdPlansStorageManager adPlansStorageManager, Continuation continuation) {
        this.this$0 = adPlansStorageManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return AdPlansStorageManager.c(this.this$0, null, this);
    }
}

