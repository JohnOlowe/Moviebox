/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.fragment.RoomFragment;
import com.transsion.room.fragment.RoomFragment$observerPublishEvent$1$invokeSuspend$$inlined$observeEvent$1;
import com.transsion.room.fragment.o0;
import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

final class RoomFragment$observerPublishEvent$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomFragment this$0;

    RoomFragment$observerPublishEvent$1(RoomFragment roomFragment, Continuation continuation) {
        this.this$0 = roomFragment;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(RoomFragment roomFragment, PublishEvent publishEvent) {
        return RoomFragment$observerPublishEvent$1.d(roomFragment, publishEvent);
    }

    private static final Unit d(RoomFragment object, PublishEvent serializable) {
        Object object2 = RoomFragment.f0((RoomFragment)object);
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            boolean bl;
            object2 = ((Iterable)object2).iterator();
            int n8 = 0;
            while (bl = object2.hasNext()) {
                String string2;
                Object object3 = object2.next();
                int n9 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object3 = (RoomItem)object3;
                String string3 = ((PublishEvent)serializable).getGroupId();
                boolean bl2 = Intrinsics.c(string3, string2 = ((RoomItem)object3).getGroupId());
                if (bl2) {
                    serializable = ((RoomItem)object3).getPostCount();
                    if (serializable != null) {
                        long l8 = (Long)serializable;
                        long l9 = 1L;
                        serializable = Long.valueOf(l8 += l9);
                    } else {
                        serializable = null;
                    }
                    ((RoomItem)object3).setPostCount((Long)serializable);
                    object = RoomFragment.f0((RoomFragment)object);
                    if (object != null) {
                        ((RecyclerView$Adapter)object).notifyItemChanged(n8);
                    }
                    return Unit.a;
                }
                n8 = n9;
            }
        }
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomFragment roomFragment = this.this$0;
        RoomFragment$observerPublishEvent$1 roomFragment$observerPublishEvent$1 = new RoomFragment$observerPublishEvent$1(roomFragment, continuation);
        roomFragment$observerPublishEvent$1.L$0 = object;
        return roomFragment$observerPublishEvent$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomFragment$observerPublishEvent$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomFragment$observerPublishEvent$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object2 = object = this.L$0;
            object2 = (n0)object;
            object = this.this$0;
            o0 o02 = new o0((RoomFragment)object);
            RoomFragment$observerPublishEvent$1$invokeSuspend$$inlined$observeEvent$1 roomFragment$observerPublishEvent$1$invokeSuspend$$inlined$observeEvent$1 = new RoomFragment$observerPublishEvent$1$invokeSuspend$$inlined$observeEvent$1(false, o02, null);
            i.d((n0)object2, null, null, roomFragment$observerPublishEvent$1$invokeSuspend$$inlined$observeEvent$1, 3, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

