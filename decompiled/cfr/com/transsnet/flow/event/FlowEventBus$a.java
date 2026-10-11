/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import com.transsnet.flow.event.FlowEventBus;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.c;

final class FlowEventBus$a
implements c {
    final /* synthetic */ FlowEventBus a;
    final /* synthetic */ Function1 b;

    FlowEventBus$a(FlowEventBus flowEventBus, Function1 function1) {
        this.a = flowEventBus;
        this.b = function1;
    }

    public final Object emit(Object object, Continuation object2) {
        object2 = this.a;
        Function1 function1 = this.b;
        FlowEventBus.access$invokeReceived((FlowEventBus)object2, object, function1);
        return Unit.a;
    }
}

