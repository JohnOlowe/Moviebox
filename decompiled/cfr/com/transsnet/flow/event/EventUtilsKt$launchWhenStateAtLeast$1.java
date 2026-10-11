/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.PausingDispatcherKt;
import androidx.lifecycle.u;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class EventUtilsKt$launchWhenStateAtLeast$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function2 $block;
    final /* synthetic */ Lifecycle$State $minState;
    final /* synthetic */ u $this_launchWhenStateAtLeast;
    int label;

    EventUtilsKt$launchWhenStateAtLeast$1(u u8, Lifecycle$State lifecycle$State, Function2 function2, Continuation continuation) {
        this.$this_launchWhenStateAtLeast = u8;
        this.$minState = lifecycle$State;
        this.$block = function2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        u u8 = this.$this_launchWhenStateAtLeast;
        Lifecycle$State lifecycle$State = this.$minState;
        Function2 function2 = this.$block;
        object = new EventUtilsKt$launchWhenStateAtLeast$1(u8, lifecycle$State, function2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (EventUtilsKt$launchWhenStateAtLeast$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((EventUtilsKt$launchWhenStateAtLeast$1)object).invokeSuspend(object2);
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
            object = this.$this_launchWhenStateAtLeast.getLifecycle();
            Lifecycle$State lifecycle$State = this.$minState;
            Function2 function2 = this.$block;
            this.label = n9;
            object = PausingDispatcherKt.b((Lifecycle)object, lifecycle$State, function2, this);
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

