/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveEntity;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import rv.a;
import rv.a$a;

final class UGCVideoDetailViewModel$toggleLike$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isLike;
    final /* synthetic */ String $ugcVideoId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UGCVideoDetailViewModel this$0;

    UGCVideoDetailViewModel$toggleLike$1$1(UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2, boolean bl, Continuation continuation) {
        this.this$0 = uGCVideoDetailViewModel;
        this.$ugcVideoId = string2;
        this.$isLike = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCVideoDetailViewModel uGCVideoDetailViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        boolean bl = this.$isLike;
        UGCVideoDetailViewModel$toggleLike$1$1 uGCVideoDetailViewModel$toggleLike$1$1 = new UGCVideoDetailViewModel$toggleLike$1$1(uGCVideoDetailViewModel, string2, bl, continuation);
        uGCVideoDetailViewModel$toggleLike$1$1.L$0 = object;
        return uGCVideoDetailViewModel$toggleLike$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (UGCVideoDetailViewModel$toggleLike$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCVideoDetailViewModel$toggleLike$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            a a9;
            Object object2;
            int n9;
            int n10;
            int n11;
            Object object3;
            block9: {
                block6: {
                    block7: {
                        object3 = IntrinsicsKt.f();
                        int n12 = this.label;
                        n11 = 3;
                        n10 = 2;
                        n9 = 1;
                        if (n12 == 0) break block6;
                        if (n12 == n9) break block7;
                        if (n12 != n10 && n12 != n11) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                UGCVideoInteractiveEntity uGCVideoInteractiveEntity = new UGCVideoInteractiveEntity();
                object = this.$ugcVideoId;
                int n8 = this.$isLike;
                uGCVideoInteractiveEntity.setUgcVideoId((String)object);
                int n12 = n8 ^ 1;
                uGCVideoInteractiveEntity.setReqType(n12);
                a9 = UGCVideoDetailViewModel.h(this.this$0);
                this.L$0 = object2;
                this.label = n9;
                int n13 = 2;
                object = a$a.g(a9, uGCVideoInteractiveEntity, null, this, n13, null);
                if (object == object3) {
                    return object3;
                }
            }
            object = (BaseDto)object;
            Object object4 = ((BaseDto)object).getCode();
            n9 = Intrinsics.c(object4, "0") ? 1 : 0;
            boolean bl = false;
            a9 = null;
            if (n9 != 0 && (object4 = ((BaseDto)object).getData()) != null) {
                object = ((BaseDto)object).getData();
                this.L$0 = null;
                this.label = n10;
                if ((object = object2.emit(object, this)) == object3) {
                    return object3;
                }
            } else {
                this.L$0 = null;
                this.label = n11;
                object = object2.emit(null, this);
                if (object == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

