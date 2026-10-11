/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostNewest$1$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostNewest$1$2;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostNewest$1$a;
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

final class RoomPostViewModel$getPostNewest$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $groupId;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $sortType;
    final /* synthetic */ boolean $with;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$getPostNewest$1(RoomPostViewModel roomPostViewModel, String string2, String string3, int n8, String string4, boolean bl, boolean bl2, Continuation continuation) {
        this.this$0 = roomPostViewModel;
        this.$groupId = string2;
        this.$page = string3;
        this.$perPage = n8;
        this.$sortType = string4;
        this.$with = bl;
        this.$isRefresh = bl2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomPostViewModel roomPostViewModel = this.this$0;
        String string2 = this.$groupId;
        String string3 = this.$page;
        int n8 = this.$perPage;
        String string4 = this.$sortType;
        boolean bl = this.$with;
        boolean bl2 = this.$isRefresh;
        object = new RoomPostViewModel$getPostNewest$1(roomPostViewModel, string2, string3, n8, string4, bl, bl2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostViewModel$getPostNewest$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$getPostNewest$1)object).invokeSuspend(object2);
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
            String string2 = this.$groupId;
            String string3 = this.$page;
            int n10 = this.$perPage;
            String string4 = this.$sortType;
            boolean bl = this.$with;
            object = new RoomPostViewModel$getPostNewest$1$1(roomPostViewModel, string2, string3, n10, string4, bl, null);
            object = d.s((Function2)object);
            Object object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new RoomPostViewModel$getPostNewest$1$2(null);
            object = d.f((b)object, (Function3)object3);
            boolean bl2 = this.$isRefresh;
            roomPostViewModel = this.this$0;
            object3 = new RoomPostViewModel$getPostNewest$1$a(bl2, roomPostViewModel);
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

