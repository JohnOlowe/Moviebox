/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.room.viewmodel.RoomViewModel$getMyRooms$1$1;
import com.transsion.room.viewmodel.RoomViewModel$getMyRooms$1$2;
import com.transsion.room.viewmodel.RoomViewModel$getMyRooms$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class RoomViewModel$getMyRooms$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ RoomViewModel this$0;

    RoomViewModel$getMyRooms$1(RoomViewModel roomViewModel, String string2, int n8, String string3, boolean bl, Continuation continuation) {
        this.this$0 = roomViewModel;
        this.$page = string2;
        this.$perPage = n8;
        this.$userId = string3;
        this.$isRefresh = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomViewModel roomViewModel = this.this$0;
        String string2 = this.$page;
        int n8 = this.$perPage;
        String string3 = this.$userId;
        boolean bl = this.$isRefresh;
        object = new RoomViewModel$getMyRooms$1(roomViewModel, string2, n8, string3, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomViewModel$getMyRooms$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomViewModel$getMyRooms$1)object).invokeSuspend(object2);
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
            RoomViewModel roomViewModel = this.this$0;
            String string2 = this.$page;
            int n10 = this.$perPage;
            String string3 = this.$userId;
            object = new RoomViewModel$getMyRooms$1$1(roomViewModel, string2, n10, string3, null);
            object = d.s((Function2)object);
            Object object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new RoomViewModel$getMyRooms$1$2(null);
            object = d.f((b)object, (Function3)object3);
            boolean bl = this.$isRefresh;
            roomViewModel = this.this$0;
            object3 = new RoomViewModel$getMyRooms$1$a(bl, roomViewModel);
            this.label = n9;
            object = object.a((c)object3, this);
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

