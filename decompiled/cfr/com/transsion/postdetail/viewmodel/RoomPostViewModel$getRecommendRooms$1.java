/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import android.location.Address;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getRecommendRooms$1$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getRecommendRooms$1$2;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getRecommendRooms$1$a;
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

final class RoomPostViewModel$getRecommendRooms$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Address $address;
    final /* synthetic */ double $lat;
    final /* synthetic */ double $lon;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$getRecommendRooms$1(RoomPostViewModel roomPostViewModel, double d9, double d10, Address address, Continuation continuation) {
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
        object = new RoomPostViewModel$getRecommendRooms$1(roomPostViewModel, d9, d10, address, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostViewModel$getRecommendRooms$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$getRecommendRooms$1)object).invokeSuspend(object2);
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
            RoomPostViewModel roomPostViewModel = this.this$0;
            double d9 = this.$lat;
            double d10 = this.$lon;
            Address address = this.$address;
            Object object3 = object;
            object = new RoomPostViewModel$getRecommendRooms$1$1(roomPostViewModel, d9, d10, address, null);
            object = d.s((Function2)object);
            Object object4 = y0.b();
            object = d.u((b)object, (CoroutineContext)object4);
            object4 = new RoomPostViewModel$getRecommendRooms$1$2(null);
            object = d.f((b)object, (Function3)object4);
            object3 = this.this$0;
            object4 = new RoomPostViewModel$getRecommendRooms$1$a((RoomPostViewModel)object3);
            this.label = n9;
            object = object.a((c)object4, this);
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

