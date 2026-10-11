/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.room.api.bean.RoomRequestEntity;
import com.transsion.room.viewmodel.RoomViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import okhttp3.MediaType;
import okhttp3.MediaType$Companion;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import vg.a;

final class RoomViewModel$getCommunityRooms$1$4
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomViewModel this$0;

    RoomViewModel$getCommunityRooms$1$4(String string2, int n8, RoomViewModel roomViewModel, Continuation continuation) {
        this.$page = string2;
        this.$perPage = n8;
        this.this$0 = roomViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$page;
        int n8 = this.$perPage;
        RoomViewModel roomViewModel = this.this$0;
        RoomViewModel$getCommunityRooms$1$4 roomViewModel$getCommunityRooms$1$4 = new RoomViewModel$getCommunityRooms$1$4(string2, n8, roomViewModel, continuation);
        roomViewModel$getCommunityRooms$1$4.L$0 = object;
        return roomViewModel$getCommunityRooms$1$4;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (RoomViewModel$getCommunityRooms$1$4)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomViewModel$getCommunityRooms$1$4)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            int n8;
            int n9;
            Object object6;
            RoomViewModel$getCommunityRooms$1$4 roomViewModel$getCommunityRooms$1$4;
            block9: {
                RoomRequestEntity roomRequestEntity;
                int n10;
                block6: {
                    block7: {
                        roomViewModel$getCommunityRooms$1$4 = this;
                        object6 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n9 = 3;
                        n8 = 2;
                        n10 = 1;
                        if (n11 == 0) break block6;
                        if (n11 == n10) break block7;
                        if (n11 != n8 && n11 != n9) {
                            object6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object6;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    object5 = (c)this.L$0;
                    ResultKt.b(object);
                    object4 = object;
                    break block9;
                }
                ResultKt.b(object);
                object5 = (c)this.L$0;
                object3 = RequestBody.Companion;
                Object object7 = this.$page;
                int n12 = this.$perPage;
                int n13 = 56;
                object2 = roomRequestEntity;
                roomRequestEntity = new RoomRequestEntity((String)object7, n12, 0, null, null, null, n13, null);
                object2 = o.j(roomRequestEntity);
                Intrinsics.g(object2, "toJson(...)");
                object7 = MediaType.Companion;
                String string2 = "application/json";
                object7 = ((MediaType$Companion)object7).parse(string2);
                object3 = ((RequestBody$Companion)object3).create((String)object2, (MediaType)object7);
                object2 = RoomViewModel.o(this.this$0);
                object7 = a.a.a();
                this.L$0 = object5;
                this.label = n10;
                object4 = object2.h((String)object7, (RequestBody)object3, this);
                if (object4 == object6) {
                    return object6;
                }
            }
            object4 = (BaseDto)object4;
            object3 = ((BaseDto)object4).getCode();
            boolean bl = Intrinsics.c(object3, "0");
            object2 = null;
            if (!bl) {
                roomViewModel$getCommunityRooms$1$4.L$0 = null;
                roomViewModel$getCommunityRooms$1$4.label = n8;
                if ((object5 = object5.emit(null, roomViewModel$getCommunityRooms$1$4)) == object6) {
                    return object6;
                }
            } else {
                Object object8 = ((BaseDto)object4).getData();
                roomViewModel$getCommunityRooms$1$4.L$0 = null;
                roomViewModel$getCommunityRooms$1$4.label = n9;
                if ((object5 = object5.emit(object8, roomViewModel$getCommunityRooms$1$4)) == object6) {
                    return object6;
                }
            }
        }
        return Unit.a;
    }
}

