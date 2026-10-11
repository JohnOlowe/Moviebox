/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.FlowEventBus$observeEvent$1$1;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;

final class FlowEventBus$observeEvent$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ i0 $dispatcher;
    final /* synthetic */ String $eventName;
    final /* synthetic */ boolean $isSticky;
    final /* synthetic */ Function1 $onReceived;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FlowEventBus this$0;

    FlowEventBus$observeEvent$1(FlowEventBus flowEventBus, String string2, boolean bl, i0 i02, Function1 function1, Continuation continuation) {
        this.this$0 = flowEventBus;
        this.$eventName = string2;
        this.$isSticky = bl;
        this.$dispatcher = i02;
        this.$onReceived = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        FlowEventBus flowEventBus = this.this$0;
        String string2 = this.$eventName;
        boolean bl = this.$isSticky;
        i0 i02 = this.$dispatcher;
        Function1 function1 = this.$onReceived;
        FlowEventBus$observeEvent$1 flowEventBus$observeEvent$1 = new FlowEventBus$observeEvent$1(flowEventBus, string2, bl, i02, function1, continuation);
        flowEventBus$observeEvent$1.L$0 = object;
        return flowEventBus$observeEvent$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FlowEventBus$observeEvent$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FlowEventBus$observeEvent$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = (n0)this.L$0;
            Object object3 = this.this$0;
            Object object4 = this.$eventName;
            boolean bl = this.$isSticky;
            object3 = FlowEventBus.access$getEventFlow((FlowEventBus)object3, (String)object4, bl);
            i0 i02 = this.$dispatcher;
            FlowEventBus flowEventBus = this.this$0;
            Function1 function1 = this.$onReceived;
            object4 = new FlowEventBus$observeEvent$1$1((n0)object, i02, flowEventBus, function1);
            this.label = n9;
            object = object3.a((c)object4, this);
            if (object == object2) {
                return object2;
            }
        }
        object = new KotlinNothingValueException();
        throw object;
    }
}

