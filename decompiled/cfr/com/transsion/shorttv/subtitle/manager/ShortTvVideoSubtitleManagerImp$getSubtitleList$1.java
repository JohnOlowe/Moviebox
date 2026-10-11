/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle.manager;

import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class ShortTvVideoSubtitleManagerImp$getSubtitleList$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShortTvVideoSubtitleManagerImp this$0;

    ShortTvVideoSubtitleManagerImp$getSubtitleList$1(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp, Continuation continuation) {
        this.this$0 = shortTvVideoSubtitleManagerImp;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.a(null, this);
    }
}

