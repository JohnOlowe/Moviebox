/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel.preload;

import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PreloadTrendingData$preloadMainOperation$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PreloadTrendingData this$0;

    PreloadTrendingData$preloadMainOperation$1(PreloadTrendingData preloadTrendingData, Continuation continuation) {
        this.this$0 = preloadTrendingData;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return PreloadTrendingData.p(this.this$0, null, this);
    }
}

