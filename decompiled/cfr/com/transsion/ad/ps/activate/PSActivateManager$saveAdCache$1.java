/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.activate;

import com.transsion.ad.ps.activate.PSActivateManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PSActivateManager$saveAdCache$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PSActivateManager this$0;

    PSActivateManager$saveAdCache$1(PSActivateManager pSActivateManager, Continuation continuation) {
        this.this$0 = pSActivateManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.g(null, this);
    }
}

