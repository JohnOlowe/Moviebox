/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.room.viewmodel.RoomViewModel;
import eq.a;
import eq.a$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;

final class RoomViewModel$getMyRooms$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $userId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomViewModel this$0;

    RoomViewModel$getMyRooms$1$1(RoomViewModel roomViewModel, String string2, int n8, String string3, Continuation continuation) {
        this.this$0 = roomViewModel;
        this.$page = string2;
        this.$perPage = n8;
        this.$userId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomViewModel roomViewModel = this.this$0;
        String string2 = this.$page;
        int n8 = this.$perPage;
        String string3 = this.$userId;
        RoomViewModel$getMyRooms$1$1 roomViewModel$getMyRooms$1$1 = new RoomViewModel$getMyRooms$1$1(roomViewModel, string2, n8, string3, continuation);
        roomViewModel$getMyRooms$1$1.L$0 = object;
        return roomViewModel$getMyRooms$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (RoomViewModel$getMyRooms$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomViewModel$getMyRooms$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            String string2;
            String string3;
            Object object2;
            Object object3;
            int n8;
            int n9;
            int n10;
            Object object4;
            block9: {
                block6: {
                    block7: {
                        RoomViewModel$getMyRooms$1$1 roomViewModel$getMyRooms$1$1 = this;
                        object4 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n10 = 3;
                        n9 = 2;
                        n8 = 1;
                        if (n11 == 0) break block6;
                        if (n11 == n8) break block7;
                        if (n11 != n9 && n11 != n10) {
                            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw illegalStateException;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    object3 = (c)this.L$0;
                    ResultKt.b(object);
                    object2 = object3;
                    object3 = object;
                    break block9;
                }
                ResultKt.b(object);
                object2 = object3 = this.L$0;
                object2 = (c)object3;
                object3 = RoomViewModel.o(this.this$0);
                string3 = vg.a.a.a();
                String string4 = this.$page;
                int n12 = this.$perPage;
                String string5 = this.$userId;
                this.L$0 = object2;
                this.label = n8;
                int n13 = 48;
                string2 = string3;
                string3 = string4;
                String string6 = string5;
                string5 = null;
                object3 = a$a.a((a)object3, string2, string4, n12, string6, 0, 0, this, n13, null);
                if (object3 == object4) {
                    return object4;
                }
            }
            object3 = (BaseDto)object3;
            string2 = ((BaseDto)object3).getCode();
            n8 = Intrinsics.c(string2, "0") ? 1 : 0;
            string3 = null;
            if (n8 == 0) {
                roomViewModel$getMyRooms$1$1.L$0 = null;
                roomViewModel$getMyRooms$1$1.label = n9;
                object3 = object2.emit(null, this);
                if (object3 == object4) {
                    return object4;
                }
            } else {
                object3 = ((BaseDto)object3).getData();
                roomViewModel$getMyRooms$1$1.L$0 = null;
                roomViewModel$getMyRooms$1$1.label = n10;
                if ((object3 = object2.emit(object3, this)) == object4) {
                    return object4;
                }
            }
        }
        return Unit.a;
    }
}

