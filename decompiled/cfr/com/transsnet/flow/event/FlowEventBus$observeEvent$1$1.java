/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.FlowEventBus$observeEvent$1$1$1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;

final class FlowEventBus$observeEvent$1$1
implements c {
    final /* synthetic */ n0 a;
    final /* synthetic */ i0 b;
    final /* synthetic */ FlowEventBus c;
    final /* synthetic */ Function1 d;

    FlowEventBus$observeEvent$1$1(n0 n02, i0 i02, FlowEventBus flowEventBus, Function1 function1) {
        this.a = n02;
        this.b = i02;
        this.c = flowEventBus;
        this.d = function1;
    }

    public final Object emit(Object object, Continuation object2) {
        n0 n02 = this.a;
        i0 i02 = this.b;
        object2 = this.c;
        Function1 function1 = this.d;
        FlowEventBus$observeEvent$1$1$1 flowEventBus$observeEvent$1$1$1 = new FlowEventBus$observeEvent$1$1$1((FlowEventBus)object2, object, function1, null);
        i.d(n02, i02, null, flowEventBus$observeEvent$1$1$1, 2, null);
        return Unit.a;
    }
}

