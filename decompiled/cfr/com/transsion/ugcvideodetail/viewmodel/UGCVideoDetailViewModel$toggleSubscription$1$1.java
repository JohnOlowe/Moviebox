/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.ugcvideodetail.api.bean.UGCVideoSubscriptionEntity;
import com.transsion.ugcvideodetail.api.bean.UGCVideoSubscriptionResponse;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import rv.a;
import rv.a$a;

final class UGCVideoDetailViewModel$toggleSubscription$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $subscribe;
    final /* synthetic */ String $targetUID;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UGCVideoDetailViewModel this$0;

    UGCVideoDetailViewModel$toggleSubscription$1$1(UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2, boolean bl, Continuation continuation) {
        this.this$0 = uGCVideoDetailViewModel;
        this.$targetUID = string2;
        this.$subscribe = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCVideoDetailViewModel uGCVideoDetailViewModel = this.this$0;
        String string2 = this.$targetUID;
        boolean bl = this.$subscribe;
        UGCVideoDetailViewModel$toggleSubscription$1$1 uGCVideoDetailViewModel$toggleSubscription$1$1 = new UGCVideoDetailViewModel$toggleSubscription$1$1(uGCVideoDetailViewModel, string2, bl, continuation);
        uGCVideoDetailViewModel$toggleSubscription$1$1.L$0 = object;
        return uGCVideoDetailViewModel$toggleSubscription$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (UGCVideoDetailViewModel$toggleSubscription$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCVideoDetailViewModel$toggleSubscription$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            a a9;
            boolean bl;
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
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                UGCVideoSubscriptionEntity uGCVideoSubscriptionEntity = new UGCVideoSubscriptionEntity();
                object = this.$targetUID;
                bl = this.$subscribe;
                uGCVideoSubscriptionEntity.setTargetUID((String)object);
                uGCVideoSubscriptionEntity.setSubscribe(bl);
                a9 = UGCVideoDetailViewModel.h(this.this$0);
                this.L$0 = object2;
                this.label = n8;
                int n12 = 2;
                object = a$a.h(a9, uGCVideoSubscriptionEntity, null, this, n12, null);
                if (object == object3) {
                    return object3;
                }
            }
            object = (BaseDto)object;
            Object object4 = ((BaseDto)object).getCode();
            n8 = Intrinsics.c(object4, "0") ? 1 : 0;
            bl = false;
            a9 = null;
            if (n8 != 0 && (object4 = ((BaseDto)object).getData()) != null) {
                object = ((BaseDto)object).getData();
                String string2 = "null cannot be cast to non-null type com.transsion.ugcvideodetail.api.bean.UGCVideoSubscriptionResponse";
                Intrinsics.f(object, string2);
                boolean bl2 = ((UGCVideoSubscriptionResponse)object).isSubscribed();
                object = Boxing.a(bl2);
                this.L$0 = null;
                this.label = n9;
                object = object2.emit(object, this);
                if (object == object3) {
                    return object3;
                }
            } else {
                this.L$0 = null;
                this.label = n10;
                object = object2.emit(null, this);
                if (object == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

