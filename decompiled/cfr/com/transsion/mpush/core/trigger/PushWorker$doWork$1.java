/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.trigger;

import com.transsion.mpush.core.trigger.PushWorker;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PushWorker$doWork$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PushWorker this$0;

    PushWorker$doWork$1(PushWorker pushWorker, Continuation continuation) {
        this.this$0 = pushWorker;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.n(this);
    }
}

