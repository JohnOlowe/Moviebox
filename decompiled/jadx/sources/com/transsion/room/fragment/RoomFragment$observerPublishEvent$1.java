package com.transsion.room.fragment;

import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.adapter.d;
import com.transsnet.flow.event.sync.event.PublishEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.room.fragment.RoomFragment$observerPublishEvent$1", f = "RoomFragment.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class RoomFragment$observerPublishEvent$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RoomFragment$observerPublishEvent$1(RoomFragment roomFragment, Continuation<? super RoomFragment$observerPublishEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = roomFragment;
    }

    /* access modifiers changed from: private */
    public static final Unit d(RoomFragment roomFragment, PublishEvent publishEvent) {
        List<Object> data;
        Long l11;
        d f02 = roomFragment.f60315c;
        if (!(f02 == null || (data = f02.getData()) == null)) {
            int i11 = 0;
            for (Object next : data) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                RoomItem roomItem = (RoomItem) next;
                if (Intrinsics.c(publishEvent.getGroupId(), roomItem.getGroupId())) {
                    Long postCount = roomItem.getPostCount();
                    if (postCount != null) {
                        l11 = Long.valueOf(postCount.longValue() + 1);
                    } else {
                        l11 = null;
                    }
                    roomItem.setPostCount(l11);
                    d f03 = roomFragment.f60315c;
                    if (f03 != null) {
                        f03.notifyItemChanged(i11);
                    }
                    return Unit.f74408a;
                }
                i11 = i12;
            }
        }
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RoomFragment$observerPublishEvent$1 roomFragment$observerPublishEvent$1 = new RoomFragment$observerPublishEvent$1(this.this$0, continuation);
        roomFragment$observerPublishEvent$1.L$0 = obj;
        return roomFragment$observerPublishEvent$1;
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            t1 unused = k.d((n0) this.L$0, (CoroutineContext) null, (CoroutineStart) null, new RoomFragment$observerPublishEvent$1$invokeSuspend$$inlined$observeEvent$1(false, new o0(this.this$0), (Continuation) null), 3, (Object) null);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((RoomFragment$observerPublishEvent$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
