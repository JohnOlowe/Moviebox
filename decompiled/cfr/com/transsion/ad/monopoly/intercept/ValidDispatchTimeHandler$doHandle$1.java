/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class ValidDispatchTimeHandler$doHandle$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ValidDispatchTimeHandler this$0;

    ValidDispatchTimeHandler$doHandle$1(ValidDispatchTimeHandler validDispatchTimeHandler, Continuation continuation) {
        this.this$0 = validDispatchTimeHandler;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.b(null, null, null, this);
    }
}

