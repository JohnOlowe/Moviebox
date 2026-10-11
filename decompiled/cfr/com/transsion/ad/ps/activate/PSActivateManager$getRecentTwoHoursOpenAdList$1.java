/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.activate;

import com.transsion.ad.ps.activate.PSActivateManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PSActivateManager$getRecentTwoHoursOpenAdList$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PSActivateManager this$0;

    PSActivateManager$getRecentTwoHoursOpenAdList$1(PSActivateManager pSActivateManager, Continuation continuation) {
        this.this$0 = pSActivateManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.c(this);
    }
}

