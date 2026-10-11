/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.attribution;

import com.transsion.ad.ps.attribution.AttributionConsumeManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class AttributionConsumeManager$doNetWork$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AttributionConsumeManager this$0;

    AttributionConsumeManager$doNetWork$1(AttributionConsumeManager attributionConsumeManager, Continuation continuation) {
        this.this$0 = attributionConsumeManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return AttributionConsumeManager.k(this.this$0, this);
    }
}

