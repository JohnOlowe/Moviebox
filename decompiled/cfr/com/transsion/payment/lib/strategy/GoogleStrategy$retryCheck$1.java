/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import com.transsion.payment.lib.strategy.GoogleStrategy;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class GoogleStrategy$retryCheck$1
extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GoogleStrategy this$0;

    GoogleStrategy$retryCheck$1(GoogleStrategy googleStrategy, Continuation continuation) {
        this.this$0 = googleStrategy;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return GoogleStrategy.r(this.this$0, 0L, null, this);
    }
}

