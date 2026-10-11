/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $ugcVideoId;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, Continuation continuation) {
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$ugcVideoId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        object = new UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1(uGCImmVideoDetailViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        CharSequence charSequence;
        Object object2;
        block7: {
            object2 = IntrinsicsKt.f();
            int n8 = this.label;
            int n9 = 1;
            if (n8 != 0) {
                if (n8 != n9) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                try {
                    ResultKt.b(object);
                    return (UGCVideoPlayInfo)object;
                }
                finally {
                    break block7;
                }
            }
            ResultKt.b(object);
            try {
                object = this.this$0;
                charSequence = this.$ugcVideoId;
                this.label = n9;
                object = UGCImmVideoDetailViewModel.q0((UGCImmVideoDetailViewModel)object, (String)charSequence, this);
                if (object != object2) return (UGCVideoPlayInfo)object;
                return object2;
            }
            catch (Throwable throwable2) {}
        }
        object2 = a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("getVideoPlayInfo error:");
        ((StringBuilder)charSequence).append(throwable2);
        String string2 = ((StringBuilder)charSequence).toString();
        int n10 = 4;
        charSequence = "UGCImmVideoDetailViewModel";
        a$a.l((a$a)object2, (String)charSequence, string2, false, n10, null);
        return null;
    }
}

