/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import com.transsnet.flow.event.FlowEventBus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class FlowEventBus$observeEvent$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $onReceived;
    final /* synthetic */ Object $value;
    int label;
    final /* synthetic */ FlowEventBus this$0;

    FlowEventBus$observeEvent$1$1$1(FlowEventBus flowEventBus, Object object, Function1 function1, Continuation continuation) {
        this.this$0 = flowEventBus;
        this.$value = object;
        this.$onReceived = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        FlowEventBus flowEventBus = this.this$0;
        Object object2 = this.$value;
        Function1 function1 = this.$onReceived;
        object = new FlowEventBus$observeEvent$1$1$1(flowEventBus, object2, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FlowEventBus$observeEvent$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FlowEventBus$observeEvent$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            Object object2 = this.$value;
            Function1 function1 = this.$onReceived;
            FlowEventBus.access$invokeReceived((FlowEventBus)object, object2, function1);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

