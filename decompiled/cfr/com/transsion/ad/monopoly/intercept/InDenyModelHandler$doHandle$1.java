/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.monopoly.intercept.InDenyModelHandler;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class InDenyModelHandler$doHandle$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InDenyModelHandler this$0;

    InDenyModelHandler$doHandle$1(InDenyModelHandler inDenyModelHandler, Continuation continuation) {
        this.this$0 = inDenyModelHandler;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.b(null, null, null, this);
    }
}

