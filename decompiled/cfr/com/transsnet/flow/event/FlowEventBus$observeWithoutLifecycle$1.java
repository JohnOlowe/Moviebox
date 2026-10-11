/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import com.transsnet.flow.event.FlowEventBus;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class FlowEventBus$observeWithoutLifecycle$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlowEventBus this$0;

    FlowEventBus$observeWithoutLifecycle$1(FlowEventBus flowEventBus, Continuation continuation) {
        this.this$0 = flowEventBus;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.observeWithoutLifecycle(null, false, null, this);
    }
}

