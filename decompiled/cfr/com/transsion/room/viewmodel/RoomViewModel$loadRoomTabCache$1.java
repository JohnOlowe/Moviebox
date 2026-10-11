/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.RoomTabBean;
import com.transsion.room.viewmodel.RoomViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class RoomViewModel$loadRoomTabCache$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomViewModel this$0;

    RoomViewModel$loadRoomTabCache$1(RoomViewModel roomViewModel, Continuation continuation) {
        this.this$0 = roomViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomViewModel roomViewModel = this.this$0;
        RoomViewModel$loadRoomTabCache$1 roomViewModel$loadRoomTabCache$1 = new RoomViewModel$loadRoomTabCache$1(roomViewModel, continuation);
        roomViewModel$loadRoomTabCache$1.L$0 = object;
        return roomViewModel$loadRoomTabCache$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomViewModel$loadRoomTabCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomViewModel$loadRoomTabCache$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4;
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 != 0) {
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = (n0)this.L$0;
        object = this.this$0;
        try {
            int n9;
            object4 = Result.Companion;
            object4 = b.a;
            object4 = ((b)object4).b();
            object3 = "k_room_tab_cache";
            object2 = null;
            object4 = ((MMKV)object4).getString((String)object3, null);
            if (object4 == null || (n9 = object4.length()) == 0) {
                object4 = RoomViewModel.p((RoomViewModel)object);
            }
            object3 = RoomTabBean.class;
        }
        catch (Throwable throwable) {}
        try {
            object4 = o.d((String)object4, (Class)object3);
            object2 = object4 = (RoomTabBean)object4;
        }
        catch (Throwable throwable) {}
        object = RoomViewModel.l((RoomViewModel)object);
        ((b0)object).n(object2);
        object = Unit.a;
        Result.constructor-impl(object);
        return Unit.a;
        object4 = Result.Companion;
        Object object5 = ResultKt.a(throwable);
        Result.constructor-impl(object5);
        return Unit.a;
    }
}

