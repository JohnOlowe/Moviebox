/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import com.transsion.payment.lib.PayUtils;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PayUtils$retryWithBackoff$1
extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PayUtils this$0;

    PayUtils$retryWithBackoff$1(PayUtils payUtils, Continuation continuation) {
        this.this$0 = payUtils;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.a(0L, 0, null, this);
    }
}

