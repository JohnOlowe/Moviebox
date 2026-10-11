/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import android.location.Address;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.room.viewmodel.RoomViewModel$getRoomList$1$1;
import com.transsion.room.viewmodel.RoomViewModel$getRoomList$1$2;
import com.transsion.room.viewmodel.RoomViewModel$getRoomList$1$a;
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

final class RoomViewModel$getRoomList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Address $address;
    final /* synthetic */ int $cid;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ Double $lat;
    final /* synthetic */ Double $lon;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    int label;
    final /* synthetic */ RoomViewModel this$0;

    RoomViewModel$getRoomList$1(Double d9, Double d10, Address address, String string2, int n8, int n9, RoomViewModel roomViewModel, boolean bl, Continuation continuation) {
        this.$lon = d9;
        this.$lat = d10;
        this.$address = address;
        this.$page = string2;
        this.$perPage = n8;
        this.$cid = n9;
        this.this$0 = roomViewModel;
        this.$isRefresh = bl;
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
        boolean bl = this.$isRefresh;
        object = new RoomViewModel$getRoomList$1(d9, d10, address, string2, n8, n9, roomViewModel, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomViewModel$getRoomList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomViewModel$getRoomList$1)object).invokeSuspend(object2);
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
            Object object3 = this.$lon;
            Double d9 = this.$lat;
            Address address = this.$address;
            String string2 = this.$page;
            int n10 = this.$perPage;
            int n11 = this.$cid;
            RoomViewModel roomViewModel = this.this$0;
            object = new RoomViewModel$getRoomList$1$1((Double)object3, d9, address, string2, n10, n11, roomViewModel, null);
            object = d.s((Function2)object);
            Object object4 = y0.b();
            object = d.u((b)object, (CoroutineContext)object4);
            object4 = new RoomViewModel$getRoomList$1$2(null);
            object = d.f((b)object, (Function3)object4);
            boolean bl = this.$isRefresh;
            object3 = this.this$0;
            object4 = new RoomViewModel$getRoomList$1$a(bl, (RoomViewModel)object3);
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

