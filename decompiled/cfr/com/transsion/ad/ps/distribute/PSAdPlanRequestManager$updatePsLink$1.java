/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import com.transsion.ad.ps.distribute.PSAdPlanRequestManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PSAdPlanRequestManager$updatePsLink$1
extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PSAdPlanRequestManager this$0;

    PSAdPlanRequestManager$updatePsLink$1(PSAdPlanRequestManager pSAdPlanRequestManager, Continuation continuation) {
        this.this$0 = pSAdPlanRequestManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.b(this);
    }
}

