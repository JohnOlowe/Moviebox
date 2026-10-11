/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import android.location.Address;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.room.api.bean.RoomGeo;
import com.transsion.room.api.bean.RoomRequestEntity;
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

final class RoomPostViewModel$getRecommendRooms$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Address $address;
    final /* synthetic */ double $lat;
    final /* synthetic */ double $lon;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$getRecommendRooms$1$1(RoomPostViewModel roomPostViewModel, double d9, double d10, Address address, Continuation continuation) {
        this.this$0 = roomPostViewModel;
        this.$lat = d9;
        this.$lon = d10;
        this.$address = address;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomPostViewModel roomPostViewModel = this.this$0;
        double d9 = this.$lat;
        double d10 = this.$lon;
        Address address = this.$address;
        RoomPostViewModel$getRecommendRooms$1$1 roomPostViewModel$getRecommendRooms$1$1 = new RoomPostViewModel$getRecommendRooms$1$1(roomPostViewModel, d9, d10, address, continuation);
        roomPostViewModel$getRecommendRooms$1$1.L$0 = object;
        return roomPostViewModel$getRecommendRooms$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (RoomPostViewModel$getRecommendRooms$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$getRecommendRooms$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            Object object2;
            Object object3;
            Object object4;
            int n8;
            int n9;
            Object object5;
            RoomPostViewModel$getRecommendRooms$1$1 roomPostViewModel$getRecommendRooms$1$1;
            block9: {
                RoomRequestEntity roomRequestEntity;
                block6: {
                    block7: {
                        roomPostViewModel$getRecommendRooms$1$1 = this;
                        object5 = IntrinsicsKt.f();
                        int n10 = this.label;
                        int n11 = 3;
                        n9 = 2;
                        n8 = 1;
                        if (n10 == 0) break block6;
                        if (n10 == n8) break block7;
                        if (n10 != n9 && n10 != n11) {
                            object5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object5;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    object4 = (c)this.L$0;
                    ResultKt.b(object);
                    object3 = object;
                    break block9;
                }
                ResultKt.b(object);
                object4 = (c)this.L$0;
                object2 = RequestBody.Companion;
                String string2 = null;
                int n12 = 10;
                String string3 = null;
                Object object6 = roomRequestEntity;
                object3 = roomRequestEntity;
                int n13 = 56;
                roomRequestEntity = new RoomRequestEntity(null, n12, 0, null, null, null, n13, null);
                double d9 = this.$lat;
                double d10 = this.$lon;
                Object object7 = this.$address;
                String string4 = object7 != null ? (string3 = ((Address)object7).getCountryCode()) : null;
                String string5 = object7 != null ? (string3 = ((Address)object7).getAdminArea()) : null;
                Object object8 = object7 != null ? (object7 = ((Address)object7).getLocality()) : null;
                int n14 = 96;
                RoomGeo roomGeo = new RoomGeo(d9, d10, string4, string5, (String)object8, null, null, n14, null);
                ((RoomRequestEntity)object3).setGeo(roomGeo);
                object3 = o.j(object3);
                Intrinsics.g(object3, "toJson(...)");
                object6 = MediaType.Companion;
                string2 = "application/json";
                object6 = ((MediaType$Companion)object6).parse(string2);
                object3 = ((RequestBody$Companion)object2).create((String)object3, (MediaType)object6);
                object2 = RoomPostViewModel.p(roomPostViewModel$getRecommendRooms$1$1.this$0);
                object6 = a.a.a();
                roomPostViewModel$getRecommendRooms$1$1.L$0 = object4;
                roomPostViewModel$getRecommendRooms$1$1.label = n8;
                object3 = object2.b((String)object6, (RequestBody)object3, roomPostViewModel$getRecommendRooms$1$1);
                if (object3 == object5) {
                    return object5;
                }
            }
            object3 = (BaseDto)object3;
            String string6 = ((BaseDto)object3).getCode();
            object2 = "0";
            n8 = Intrinsics.c(string6, object2) ? 1 : 0;
            if (n8 == 0) {
                roomPostViewModel$getRecommendRooms$1$1.L$0 = null;
                roomPostViewModel$getRecommendRooms$1$1.label = n9;
                if ((object4 = object4.emit(null, roomPostViewModel$getRecommendRooms$1$1)) == object5) {
                    return object5;
                }
            } else {
                object3 = ((BaseDto)object3).getData();
                roomPostViewModel$getRecommendRooms$1$1.L$0 = null;
                roomPostViewModel$getRecommendRooms$1$1.label = n9 = 3;
                if ((object4 = object4.emit(object3, roomPostViewModel$getRecommendRooms$1$1)) == object5) {
                    return object5;
                }
            }
        }
        return Unit.a;
    }
}

