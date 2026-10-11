/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import rv.a;

final class UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$detailDeferred$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ String $ugcVideoId;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$detailDeferred$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, String string3, Continuation continuation) {
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$ugcVideoId = string2;
        this.$collectionId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        String string3 = this.$collectionId;
        object = new UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$detailDeferred$1(uGCImmVideoDetailViewModel, string2, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$detailDeferred$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$detailDeferred$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        int n8;
        String string2;
        String string3;
        Object object2;
        Object object3;
        Object object4;
        block8: {
            block7: {
                object4 = IntrinsicsKt.f();
                int n9 = this.label;
                object3 = null;
                int n10 = 1;
                if (n9 != 0) {
                    if (n9 != n10) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block7;
                }
                ResultKt.b(object);
                try {
                    object = this.this$0;
                    object2 = UGCImmVideoDetailViewModel.t0((UGCImmVideoDetailViewModel)object);
                    string3 = this.$ugcVideoId;
                    string2 = this.$collectionId;
                    this.label = n10;
                    n8 = 0;
                    int n11 = 4;
                    object = rv.a$a.d((a)object2, string3, string2, null, this, n11, null);
                    if (object != object4) break block7;
                    return object4;
                }
                catch (Throwable throwable2) {}
            }
            object = (BaseDto)object;
            object4 = ((BaseDto)object).getCode();
            String string4 = "0";
            boolean bl = Intrinsics.c(object4, string4);
            if (!bl) {
                return object3;
            }
            break block8;
            object = ((BaseDto)object).getData();
            return object = (UGCVideo)object;
        }
        a$a a$a = lg.a.a;
        object4 = new StringBuilder();
        String string5 = "getVideoDetail error:";
        ((StringBuilder)object4).append(string5);
        ((StringBuilder)object4).append(throwable2);
        string3 = ((StringBuilder)object4).toString();
        n8 = 4;
        object2 = "UGCImmVideoDetailViewModel";
        string2 = null;
        a$a.l(a$a, (String)object2, string3, false, n8, null);
        return object3;
    }
}

