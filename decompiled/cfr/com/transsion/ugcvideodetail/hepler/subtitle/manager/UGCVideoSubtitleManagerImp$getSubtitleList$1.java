/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle.manager;

import com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class UGCVideoSubtitleManagerImp$getSubtitleList$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UGCVideoSubtitleManagerImp this$0;

    UGCVideoSubtitleManagerImp$getSubtitleList$1(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp, Continuation continuation) {
        this.this$0 = uGCVideoSubtitleManagerImp;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.a(null, this);
    }
}

