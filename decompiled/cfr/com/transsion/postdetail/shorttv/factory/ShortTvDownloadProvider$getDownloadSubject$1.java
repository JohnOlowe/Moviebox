/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class ShortTvDownloadProvider$getDownloadSubject$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShortTvDownloadProvider this$0;

    ShortTvDownloadProvider$getDownloadSubject$1(ShortTvDownloadProvider shortTvDownloadProvider, Continuation continuation) {
        this.this$0 = shortTvDownloadProvider;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.k(null, this);
    }
}

