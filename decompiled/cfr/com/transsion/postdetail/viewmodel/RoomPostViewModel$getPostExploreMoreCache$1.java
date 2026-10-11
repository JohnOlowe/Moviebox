/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostExploreMoreCache$1$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostExploreMoreCache$1$2;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostExploreMoreCache$1$a;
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

final class RoomPostViewModel$getPostExploreMoreCache$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $insertPostId;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$getPostExploreMoreCache$1(RoomPostViewModel roomPostViewModel, String string2, int n8, String string3, boolean bl, Continuation continuation) {
        this.this$0 = roomPostViewModel;
        this.$page = string2;
        this.$perPage = n8;
        this.$insertPostId = string3;
        this.$isRefresh = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomPostViewModel roomPostViewModel = this.this$0;
        String string2 = this.$page;
        int n8 = this.$perPage;
        String string3 = this.$insertPostId;
        boolean bl = this.$isRefresh;
        object = new RoomPostViewModel$getPostExploreMoreCache$1(roomPostViewModel, string2, n8, string3, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostViewModel$getPostExploreMoreCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$getPostExploreMoreCache$1)object).invokeSuspend(object2);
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
            String string2 = this.$page;
            int n10 = this.$perPage;
            String string3 = this.$insertPostId;
            object = new RoomPostViewModel$getPostExploreMoreCache$1$1(roomPostViewModel, string2, n10, string3, null);
            object = d.s((Function2)object);
            Object object3 = new RoomPostViewModel$getPostExploreMoreCache$1$2(null);
            object = d.f((b)object, (Function3)object3);
            boolean bl = this.$isRefresh;
            roomPostViewModel = this.this$0;
            object3 = new RoomPostViewModel$getPostExploreMoreCache$1$a(bl, roomPostViewModel);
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

