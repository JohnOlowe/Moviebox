/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv_pugc.factory;

import com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PugcShortTvDownloadProvider$getDownloadUGCVideo$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PugcShortTvDownloadProvider this$0;

    PugcShortTvDownloadProvider$getDownloadUGCVideo$1(PugcShortTvDownloadProvider pugcShortTvDownloadProvider, Continuation continuation) {
        this.this$0 = pugcShortTvDownloadProvider;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.e(null, this);
    }
}

