/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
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

final class UGCVideoDetailViewModel$getUGCDetailForYouList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ String $ugcVideoId;
    final /* synthetic */ String $videoTitle;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UGCVideoDetailViewModel this$0;

    UGCVideoDetailViewModel$getUGCDetailForYouList$1$1(boolean bl, UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2, String string3, Continuation continuation) {
        this.$isRefresh = bl;
        this.this$0 = uGCVideoDetailViewModel;
        this.$ugcVideoId = string2;
        this.$videoTitle = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isRefresh;
        UGCVideoDetailViewModel uGCVideoDetailViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        String string3 = this.$videoTitle;
        UGCVideoDetailViewModel$getUGCDetailForYouList$1$1 uGCVideoDetailViewModel$getUGCDetailForYouList$1$1 = new UGCVideoDetailViewModel$getUGCDetailForYouList$1$1(bl, uGCVideoDetailViewModel, string2, string3, continuation);
        uGCVideoDetailViewModel$getUGCDetailForYouList$1$1.L$0 = object;
        return uGCVideoDetailViewModel$getUGCDetailForYouList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (UGCVideoDetailViewModel$getUGCDetailForYouList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCVideoDetailViewModel$getUGCDetailForYouList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block10: {
            String string2;
            String string3;
            Object object2;
            Object object3;
            int n8;
            int n9;
            int n10;
            Object object4;
            block11: {
                int n11;
                UGCVideoDetailViewModel$getUGCDetailForYouList$1$1 uGCVideoDetailViewModel$getUGCDetailForYouList$1$1;
                block8: {
                    block9: {
                        uGCVideoDetailViewModel$getUGCDetailForYouList$1$1 = this;
                        object4 = IntrinsicsKt.f();
                        n11 = this.label;
                        n10 = 3;
                        n9 = 2;
                        n8 = 1;
                        if (n11 == 0) break block8;
                        if (n11 == n8) break block9;
                        if (n11 != n9 && n11 != n10) {
                            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw illegalStateException;
                        }
                        ResultKt.b(object);
                        break block10;
                    }
                    object3 = (c)this.L$0;
                    ResultKt.b(object);
                    object2 = object3;
                    object3 = object;
                    break block11;
                }
                ResultKt.b(object);
                object2 = object3 = this.L$0;
                object2 = (c)object3;
                n11 = this.$isRefresh ? 1 : 0;
                string3 = "";
                if (n11 != 0) {
                    object3 = this.this$0;
                    UGCVideoDetailViewModel.s((UGCVideoDetailViewModel)object3, string3);
                }
                object3 = UGCVideoDetailViewModel.h(uGCVideoDetailViewModel$getUGCDetailForYouList$1$1.this$0);
                String string4 = uGCVideoDetailViewModel$getUGCDetailForYouList$1$1.$ugcVideoId;
                String string5 = uGCVideoDetailViewModel$getUGCDetailForYouList$1$1.$videoTitle;
                String string6 = UGCVideoDetailViewModel.i(uGCVideoDetailViewModel$getUGCDetailForYouList$1$1.this$0);
                if (string6 == null) {
                    string6 = string3;
                }
                uGCVideoDetailViewModel$getUGCDetailForYouList$1$1.L$0 = object2;
                uGCVideoDetailViewModel$getUGCDetailForYouList$1$1.label = n8;
                int n12 = 10;
                string2 = string4;
                string3 = string5;
                string4 = string6;
                string6 = null;
                int n13 = 16;
                if ((object3 = a$a.c((a)object3, string2, string5, string4, n12, null, this, n13, null)) == object4) {
                    return object4;
                }
            }
            object3 = (BaseDto)object3;
            string2 = ((BaseDto)object3).getCode();
            n8 = Intrinsics.c(string2, "0") ? 1 : 0;
            string3 = null;
            if (n8 == 0) {
                uGCVideoDetailViewModel$getUGCDetailForYouList$1$1.L$0 = null;
                uGCVideoDetailViewModel$getUGCDetailForYouList$1$1.label = n9;
                object3 = object2.emit(null, this);
                if (object3 == object4) {
                    return object4;
                }
            } else {
                object3 = ((BaseDto)object3).getData();
                uGCVideoDetailViewModel$getUGCDetailForYouList$1$1.L$0 = null;
                uGCVideoDetailViewModel$getUGCDetailForYouList$1$1.label = n10;
                if ((object3 = object2.emit(object3, this)) == object4) {
                    return object4;
                }
            }
        }
        return Unit.a;
    }
}

