/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

public final class ObserveEventKt$observeEvent$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isSticky;
    final /* synthetic */ Function1 $onReceived;
    final /* synthetic */ y0 $scope;
    int label;

    public ObserveEventKt$observeEvent$2(y0 y02, boolean bl, Function1 function1, Continuation continuation) {
        this.$scope = y02;
        this.$isSticky = bl;
        this.$onReceived = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        y0 y02 = this.$scope;
        boolean bl = this.$isSticky;
        Function1 function1 = this.$onReceived;
        object = new ObserveEventKt$observeEvent$2(y02, bl, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ObserveEventKt$observeEvent$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ObserveEventKt$observeEvent$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object3 = this.$scope;
            object = new v0((y0)object3);
            object = (FlowEventBus)((v0)object).a(FlowEventBus.class);
            n8 = 4;
            Intrinsics.n(n8, "T");
            object3 = Object.class.getName();
            String string2 = "getName(...)";
            Intrinsics.g(object3, string2);
            boolean bl = this.$isSticky;
            Function1 function1 = this.$onReceived;
            this.label = n9;
            object = ((FlowEventBus)object).observeWithoutLifecycle((String)object3, bl, function1, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

