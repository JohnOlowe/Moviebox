/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import com.transsion.subtitle.VideoSubtitleManagerImp;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class VideoSubtitleManagerImp$getSubtitleList$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoSubtitleManagerImp this$0;

    VideoSubtitleManagerImp$getSubtitleList$1(VideoSubtitleManagerImp videoSubtitleManagerImp, Continuation continuation) {
        this.this$0 = videoSubtitleManagerImp;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.a(null, this);
    }
}

