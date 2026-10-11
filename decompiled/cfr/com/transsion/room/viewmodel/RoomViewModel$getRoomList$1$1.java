/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import android.location.Address;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.room.api.bean.RoomGeo;
import com.transsion.room.api.bean.RoomRequestEntity;
import com.transsion.room.viewmodel.RoomViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import okhttp3.MediaType;
import okhttp3.MediaType$Companion;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import vg.a;

final class RoomViewModel$getRoomList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Address $address;
    final /* synthetic */ int $cid;
    final /* synthetic */ Double $lat;
    final /* synthetic */ Double $lon;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomViewModel this$0;

    RoomViewModel$getRoomList$1$1(Double d9, Double d10, Address address, String string2, int n8, int n9, RoomViewModel roomViewModel, Continuation continuation) {
        this.$lon = d9;
        this.$lat = d10;
        this.$address = address;
        this.$page = string2;
        this.$perPage = n8;
        this.$cid = n9;
        this.this$0 = roomViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Double d9 = this.$lon;
        Double d10 = this.$lat;
        Address address = this.$address;
        String string2 = this.$page;
        int n8 = this.$perPage;
        int n9 = this.$cid;
        RoomViewModel roomViewModel = this.this$0;
        RoomViewModel$getRoomList$1$1 roomViewModel$getRoomList$1$1 = new RoomViewModel$getRoomList$1$1(d9, d10, address, string2, n8, n9, roomViewModel, continuation);
        roomViewModel$getRoomList$1$1.L$0 = object;
        return roomViewModel$getRoomList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (RoomViewModel$getRoomList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomViewModel$getRoomList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block10: {
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            int n8;
            int n9;
            Object object6;
            RoomViewModel$getRoomList$1$1 roomViewModel$getRoomList$1$1;
            block11: {
                Object object7;
                int n10;
                block8: {
                    block9: {
                        roomViewModel$getRoomList$1$1 = this;
                        object6 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n9 = 3;
                        n8 = 2;
                        n10 = 1;
                        if (n11 == 0) break block8;
                        if (n11 == n10) break block9;
                        if (n11 != n8 && n11 != n9) {
                            object6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object6;
                        }
                        ResultKt.b(object);
                        break block10;
                    }
                    object5 = (c)this.L$0;
                    ResultKt.b(object);
                    object4 = object;
                    break block11;
                }
                ResultKt.b(object);
                object5 = (c)this.L$0;
                object3 = this.$lon;
                if (object3 != null && (object3 = this.$lat) != null) {
                    double d9 = this.$lon;
                    double d10 = this.$lat;
                    object2 = this.$address;
                    Object object8 = object2 != null ? (object2 = ((Address)object2).getCountryCode()) : null;
                    object2 = roomViewModel$getRoomList$1$1.$address;
                    Object object9 = object2 != null ? (object2 = ((Address)object2).getAdminArea()) : null;
                    object2 = roomViewModel$getRoomList$1$1.$address;
                    Object object10 = object2 != null ? (object2 = ((Address)object2).getLocality()) : null;
                    int n12 = 96;
                    object2 = object3;
                    object7 = object3 = new RoomGeo(d9, d10, (String)object8, (String)object9, (String)object10, null, null, n12, null);
                } else {
                    object7 = null;
                }
                object3 = RequestBody.Companion;
                Object object11 = roomViewModel$getRoomList$1$1.$page;
                int n13 = roomViewModel$getRoomList$1$1.$perPage;
                int n14 = roomViewModel$getRoomList$1$1.$cid;
                Integer n15 = Boxing.d(n14);
                int n16 = 32;
                object2 = new RoomRequestEntity((String)object11, n13, 0, n15, (RoomGeo)object7, null, n16, null);
                object2 = o.j(object2);
                Intrinsics.g(object2, "toJson(...)");
                object11 = MediaType.Companion;
                String string2 = "application/json";
                object11 = ((MediaType$Companion)object11).parse(string2);
                object3 = ((RequestBody$Companion)object3).create((String)object2, (MediaType)object11);
                object2 = RoomViewModel.o(roomViewModel$getRoomList$1$1.this$0);
                object11 = a.a.a();
                roomViewModel$getRoomList$1$1.L$0 = object5;
                roomViewModel$getRoomList$1$1.label = n10;
                object4 = object2.l((String)object11, (RequestBody)object3, roomViewModel$getRoomList$1$1);
                if (object4 == object6) {
                    return object6;
                }
            }
            object4 = (BaseDto)object4;
            object3 = ((BaseDto)object4).getCode();
            object2 = "0";
            boolean bl = Intrinsics.c(object3, object2);
            if (!bl) {
                roomViewModel$getRoomList$1$1.L$0 = null;
                roomViewModel$getRoomList$1$1.label = n8;
                if ((object5 = object5.emit(null, roomViewModel$getRoomList$1$1)) == object6) {
                    return object6;
                }
            } else {
                Object object12 = ((BaseDto)object4).getData();
                roomViewModel$getRoomList$1$1.L$0 = null;
                roomViewModel$getRoomList$1$1.label = n9;
                if ((object5 = object5.emit(object12, roomViewModel$getRoomList$1$1)) == object6) {
                    return object6;
                }
            }
        }
        return Unit.a;
    }
}

