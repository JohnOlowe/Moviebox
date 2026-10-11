/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.manager;

import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class AdPlansStorageManager$queryAllAdPlansFromDb$1
extends ContinuationImpl {
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdPlansStorageManager this$0;

    AdPlansStorageManager$queryAllAdPlansFromDb$1(AdPlansStorageManager adPlansStorageManager, Continuation continuation) {
        this.this$0 = adPlansStorageManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return AdPlansStorageManager.d(this.this$0, this);
    }
}

