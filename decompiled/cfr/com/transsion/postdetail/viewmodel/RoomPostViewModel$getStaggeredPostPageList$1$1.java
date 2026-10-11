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
import kotlin.jvm.internal.Intrinsics;
import xo.c;
import xo.c$a;

final class RoomPostViewModel$getStaggeredPostPageList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $entryPostId;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $tabId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$getStaggeredPostPageList$1$1(RoomPostViewModel roomPostViewModel, String string2, String string3, int n8, String string4, Continuation continuation) {
        this.this$0 = roomPostViewModel;
        this.$tabId = string2;
        this.$page = string3;
        this.$perPage = n8;
        this.$entryPostId = string4;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomPostViewModel roomPostViewModel = this.this$0;
        String string2 = this.$tabId;
        String string3 = this.$page;
        int n8 = this.$perPage;
        String string4 = this.$entryPostId;
        RoomPostViewModel$getStaggeredPostPageList$1$1 roomPostViewModel$getStaggeredPostPageList$1$1 = new RoomPostViewModel$getStaggeredPostPageList$1$1(roomPostViewModel, string2, string3, n8, string4, continuation);
        roomPostViewModel$getStaggeredPostPageList$1$1.L$0 = object;
        return roomPostViewModel$getStaggeredPostPageList$1$1;
    }

    public final Object invoke(kotlinx.coroutines.flow.c object, Continuation object2) {
        object = (RoomPostViewModel$getStaggeredPostPageList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$getStaggeredPostPageList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            c c9;
            Object object2;
            int n8;
            int n9;
            int n10;
            Object object3;
            block9: {
                block6: {
                    block7: {
                        object3 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n10 = 3;
                        n9 = 2;
                        n8 = 1;
                        if (n11 == 0) break block6;
                        if (n11 == n8) break block7;
                        if (n11 != n9 && n11 != n10) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    object2 = (kotlinx.coroutines.flow.c)this.L$0;
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (kotlinx.coroutines.flow.c)object;
                c9 = RoomPostViewModel.p(this.this$0);
                String string2 = this.$tabId;
                String string3 = this.$page;
                int n12 = this.$perPage;
                String string4 = this.$entryPostId;
                this.L$0 = object2;
                this.label = n8;
                int n13 = 16;
                object = c$a.b(c9, string2, string3, n12, string4, null, this, n13, null);
                if (object == object3) {
                    return object3;
                }
            }
            object = (BaseDto)object;
            String string5 = ((BaseDto)object).getCode();
            n8 = Intrinsics.c(string5, "0") ? 1 : 0;
            c9 = null;
            if (n8 == 0) {
                this.L$0 = null;
                this.label = n9;
                object = object2.emit(null, this);
                if (object == object3) {
                    return object3;
                }
            } else {
                object = ((BaseDto)object).getData();
                this.L$0 = null;
                this.label = n10;
                if ((object = object2.emit(object, this)) == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

