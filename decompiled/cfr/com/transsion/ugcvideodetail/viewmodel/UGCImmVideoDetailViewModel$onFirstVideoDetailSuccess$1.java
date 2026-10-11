/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class UGCImmVideoDetailViewModel$onFirstVideoDetailSuccess$1
extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$onFirstVideoDetailSuccess$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, Continuation continuation) {
        this.this$0 = uGCImmVideoDetailViewModel;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return UGCImmVideoDetailViewModel.z0(this.this$0, null, null, this);
    }
}

