/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import vg.a;
import xo.c;

final class RoomPostViewModel$getPostNewest$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $groupId;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $sortType;
    final /* synthetic */ boolean $with;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$getPostNewest$1$1(RoomPostViewModel roomPostViewModel, String string2, String string3, int n8, String string4, boolean bl, Continuation continuation) {
        this.this$0 = roomPostViewModel;
        this.$groupId = string2;
        this.$page = string3;
        this.$perPage = n8;
        this.$sortType = string4;
        this.$with = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomPostViewModel roomPostViewModel = this.this$0;
        String string2 = this.$groupId;
        String string3 = this.$page;
        int n8 = this.$perPage;
        String string4 = this.$sortType;
        boolean bl = this.$with;
        RoomPostViewModel$getPostNewest$1$1 roomPostViewModel$getPostNewest$1$1 = new RoomPostViewModel$getPostNewest$1$1(roomPostViewModel, string2, string3, n8, string4, bl, continuation);
        roomPostViewModel$getPostNewest$1$1.L$0 = object;
        return roomPostViewModel$getPostNewest$1$1;
    }

    public final Object invoke(kotlinx.coroutines.flow.c object, Continuation object2) {
        object = (RoomPostViewModel$getPostNewest$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$getPostNewest$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block8: {
                block4: {
                    block5: {
                        block6: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block4;
                            if (n10 == n8) break block5;
                            if (n10 != n9) break block6;
                            ResultKt.b(object);
                            break block7;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (kotlinx.coroutines.flow.c)this.L$0;
                    ResultKt.b(object);
                    break block8;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (kotlinx.coroutines.flow.c)object;
                c c9 = RoomPostViewModel.p(this.this$0);
                String string2 = a.a.a();
                object = this.$groupId;
                if (object == null) {
                    object = "";
                }
                Object object4 = object;
                object = this.$page;
                if (object == null) {
                    object = "0";
                }
                int n11 = this.$perPage;
                String string3 = this.$sortType;
                boolean bl = this.$with;
                this.L$0 = object2;
                this.label = n8;
                if ((object = c9.g(string2, (String)object4, (String)object, n11, string3, bl, this)) == object3) {
                    return object3;
                }
            }
            object = ((BaseDto)object).getData();
            n8 = 0;
            this.L$0 = null;
            this.label = n9;
            object = object2.emit(object, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

