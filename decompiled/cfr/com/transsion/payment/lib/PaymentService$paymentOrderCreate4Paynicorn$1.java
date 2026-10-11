/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import com.transsion.payment.lib.PaymentService;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PaymentService$paymentOrderCreate4Paynicorn$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PaymentService this$0;

    PaymentService$paymentOrderCreate4Paynicorn$1(PaymentService paymentService, Continuation continuation) {
        this.this$0 = paymentService;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.i(null, null, null, null, this);
    }
}

