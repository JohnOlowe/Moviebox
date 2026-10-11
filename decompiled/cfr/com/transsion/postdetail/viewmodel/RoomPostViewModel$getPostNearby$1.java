/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostNearby$1$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostNearby$1$2;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostNearby$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;

final class RoomPostViewModel$getPostNearby$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ double $lat;
    final /* synthetic */ double $lon;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$getPostNearby$1(RoomPostViewModel roomPostViewModel, String string2, int n8, double d9, double d10, boolean bl, Continuation continuation) {
        this.this$0 = roomPostViewModel;
        this.$page = string2;
        this.$perPage = n8;
        this.$lon = d9;
        this.$lat = d10;
        this.$isRefresh = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomPostViewModel roomPostViewModel = this.this$0;
        String string2 = this.$page;
        int n8 = this.$perPage;
        double d9 = this.$lon;
        double d10 = this.$lat;
        boolean bl = this.$isRefresh;
        object = new RoomPostViewModel$getPostNearby$1(roomPostViewModel, string2, n8, d9, d10, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostViewModel$getPostNearby$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$getPostNearby$1)object).invokeSuspend(object2);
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
            Object object3 = this.$page;
            int n10 = this.$perPage;
            double d9 = this.$lon;
            double d10 = this.$lat;
            object = new RoomPostViewModel$getPostNearby$1$1(roomPostViewModel, (String)object3, n10, d9, d10, null);
            object = d.s((Function2)object);
            Object object4 = new RoomPostViewModel$getPostNearby$1$2(null);
            object = d.f((b)object, (Function3)object4);
            boolean bl = this.$isRefresh;
            object3 = this.this$0;
            double d11 = this.$lat;
            double d12 = this.$lon;
            object4 = new RoomPostViewModel$getPostNearby$1$a(bl, (RoomPostViewModel)object3, d11, d12);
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

