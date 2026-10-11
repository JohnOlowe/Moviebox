/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle$State;
import com.transsion.room.api.RoomHomeCacheEvent;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class RoomPostExploreFragment$initViewModel$2$4$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Lifecycle $lifecycle;
    int label;

    RoomPostExploreFragment$initViewModel$2$4$1(Lifecycle lifecycle, Continuation continuation) {
        this.$lifecycle = lifecycle;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Lifecycle lifecycle = this.$lifecycle;
        object = new RoomPostExploreFragment$initViewModel$2$4$1(lifecycle, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostExploreFragment$initViewModel$2$4$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostExploreFragment$initViewModel$2$4$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            ResultKt.b(object);
            object = this.$lifecycle.b();
            Object object2 = Lifecycle$State.CREATED;
            boolean bl2 = ((Lifecycle$State)((Object)object)).isAtLeast((Lifecycle$State)((Object)object2));
            if (bl2) {
                boolean bl3 = true;
                object = new RoomHomeCacheEvent(bl3);
                object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                String string2 = RoomHomeCacheEvent.class.getName();
                String string3 = "getName(...)";
                Intrinsics.g(string2, string3);
                long l8 = 0L;
                ((FlowEventBus)object2).postEvent(string2, object, l8);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

