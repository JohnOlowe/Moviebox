/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import com.transsion.ad.ps.distribute.PSDistributionRequestManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PSDistributionRequestManager$getPsLinkListV2$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PSDistributionRequestManager this$0;

    PSDistributionRequestManager$getPsLinkListV2$1(PSDistributionRequestManager pSDistributionRequestManager, Continuation continuation) {
        this.this$0 = pSDistributionRequestManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.d(0, 0, null, null, null, this);
    }
}

