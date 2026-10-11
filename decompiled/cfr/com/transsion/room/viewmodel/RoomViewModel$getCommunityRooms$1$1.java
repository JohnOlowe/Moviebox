/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import android.content.Context;
import com.blankj.utilcode.util.o;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.room.viewmodel.RoomViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;
import mq.a;

final class RoomViewModel$getCommunityRooms$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomViewModel this$0;

    RoomViewModel$getCommunityRooms$1$1(RoomViewModel roomViewModel, Context context, Continuation continuation) {
        this.this$0 = roomViewModel;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomViewModel roomViewModel = this.this$0;
        Context context = this.$context;
        RoomViewModel$getCommunityRooms$1$1 roomViewModel$getCommunityRooms$1$1 = new RoomViewModel$getCommunityRooms$1$1(roomViewModel, context, continuation);
        roomViewModel$getCommunityRooms$1$1.L$0 = object;
        return roomViewModel$getCommunityRooms$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (RoomViewModel$getCommunityRooms$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomViewModel$getCommunityRooms$1$1)object).invokeSuspend(object2);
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
            object = (c)this.L$0;
            Object object3 = RoomViewModel.g(this.this$0);
            Object object4 = this.$context;
            object3 = ((a)object3).a((Context)object4);
            object4 = RoomBean.class;
            object3 = (RoomBean)o.d((String)object3, (Class)object4);
            if (object3 == null) return Unit.a;
            this.label = n9;
            if ((object = object.emit(object3, this)) != object2) return Unit.a;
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

