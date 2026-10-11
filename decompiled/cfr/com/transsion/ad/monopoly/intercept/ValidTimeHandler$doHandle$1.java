/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.monopoly.intercept.ValidTimeHandler;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class ValidTimeHandler$doHandle$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ValidTimeHandler this$0;

    ValidTimeHandler$doHandle$1(ValidTimeHandler validTimeHandler, Continuation continuation) {
        this.this$0 = validTimeHandler;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.b(null, null, null, this);
    }
}

