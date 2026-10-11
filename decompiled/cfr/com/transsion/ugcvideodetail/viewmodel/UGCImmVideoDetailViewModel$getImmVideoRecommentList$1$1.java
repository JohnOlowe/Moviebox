/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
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

final class UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ String $ugcVideoId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$1(boolean bl, UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, Continuation continuation) {
        this.$isRefresh = bl;
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$ugcVideoId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isRefresh;
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$1 uGCImmVideoDetailViewModel$getImmVideoRecommentList$1$1 = new UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$1(bl, uGCImmVideoDetailViewModel, string2, continuation);
        uGCImmVideoDetailViewModel$getImmVideoRecommentList$1$1.L$0 = object;
        return uGCImmVideoDetailViewModel$getImmVideoRecommentList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            Object object2;
            Object object3;
            boolean bl;
            Object object4;
            int n8;
            int n9;
            Object object5;
            block8: {
                block4: {
                    block5: {
                        block6: {
                            object5 = IntrinsicsKt.f();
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
                    object4 = (c)this.L$0;
                    ResultKt.b(object);
                    break block8;
                }
                ResultKt.b(object);
                object4 = object = this.L$0;
                object4 = (c)object;
                bl = this.$isRefresh;
                object3 = "";
                if (bl) {
                    object = this.this$0;
                    UGCImmVideoDetailViewModel.D0((UGCImmVideoDetailViewModel)object, (String)object3);
                }
                a a9 = UGCImmVideoDetailViewModel.t0(this.this$0);
                String string2 = this.$ugcVideoId;
                String string3 = this.this$0.V0();
                object = UGCImmVideoDetailViewModel.u0(this.this$0);
                Object object6 = object == null ? object3 : object;
                this.L$0 = object4;
                this.label = n8;
                int n11 = 24;
                object = a$a.b(a9, string2, string3, (String)object6, 0, null, this, n11, null);
                if (object == object5) {
                    return object5;
                }
            }
            object = (BaseDto)object;
            object3 = object2 = ((BaseDto)object).getData();
            object3 = (UGCContentList)object2;
            object = ((BaseDto)object).getCode();
            bl = Intrinsics.c(object, "0");
            object3 = null;
            if (!bl) {
                n8 = 0;
                object2 = null;
            }
            this.L$0 = null;
            this.label = n9;
            object = object4.emit(object2, this);
            if (object == object5) {
                return object5;
            }
        }
        return Unit.a;
    }
}

