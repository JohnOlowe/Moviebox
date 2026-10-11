/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import com.transsion.ad.ps.distribute.PsDistributeRequestManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PsDistributeRequestManager$analyzeData$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PsDistributeRequestManager this$0;

    PsDistributeRequestManager$analyzeData$1(PsDistributeRequestManager psDistributeRequestManager, Continuation continuation) {
        this.this$0 = psDistributeRequestManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return PsDistributeRequestManager.b(this.this$0, null, null, null, this);
    }
}

