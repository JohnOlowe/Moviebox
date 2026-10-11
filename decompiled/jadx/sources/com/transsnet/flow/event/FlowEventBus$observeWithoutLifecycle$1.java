package com.transsnet.flow.event;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsnet.flow.event.FlowEventBus", f = "FlowEventBus.kt", l = {64}, m = "observeWithoutLifecycle")
/* compiled from: source */
final class FlowEventBus$observeWithoutLifecycle$1<T> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlowEventBus this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FlowEventBus$observeWithoutLifecycle$1(FlowEventBus flowEventBus, Continuation<? super FlowEventBus$observeWithoutLifecycle$1> continuation) {
        super(continuation);
        this.this$0 = flowEventBus;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.observeWithoutLifecycle((String) null, false, (Function1) null, this);
    }
}
