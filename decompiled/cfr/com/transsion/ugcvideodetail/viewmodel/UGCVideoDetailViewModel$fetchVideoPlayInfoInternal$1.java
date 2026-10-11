/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class UGCVideoDetailViewModel$fetchVideoPlayInfoInternal$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UGCVideoDetailViewModel this$0;

    UGCVideoDetailViewModel$fetchVideoPlayInfoInternal$1(UGCVideoDetailViewModel uGCVideoDetailViewModel, Continuation continuation) {
        this.this$0 = uGCVideoDetailViewModel;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return UGCVideoDetailViewModel.e(this.this$0, null, this);
    }
}

