/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

public final class RoomFragment$observerPublishEvent$1$invokeSuspend$$inlined$observeEvent$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isSticky;
    final /* synthetic */ Function1 $onReceived;
    int label;

    public RoomFragment$observerPublishEvent$1$invokeSuspend$$inlined$observeEvent$1(boolean bl, Function1 function1, Continuation continuation) {
        this.$isSticky = bl;
        this.$onReceived = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isSticky;
        Function1 function1 = this.$onReceived;
        object = new RoomFragment$observerPublishEvent$1$invokeSuspend$$inlined$observeEvent$1(bl, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomFragment$observerPublishEvent$1$invokeSuspend$$inlined$observeEvent$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomFragment$observerPublishEvent$1$invokeSuspend$$inlined$observeEvent$1)object).invokeSuspend(object2);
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
            object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            String string2 = PublishEvent.class.getName();
            String string3 = "getName(...)";
            Intrinsics.g(string2, string3);
            boolean bl = this.$isSticky;
            Function1 function1 = this.$onReceived;
            this.label = n9;
            object = ((FlowEventBus)object).observeWithoutLifecycle(string2, bl, function1, this);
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

