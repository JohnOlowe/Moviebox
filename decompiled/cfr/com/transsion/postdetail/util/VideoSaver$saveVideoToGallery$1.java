/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.transsion.postdetail.util.VideoSaver;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class VideoSaver$saveVideoToGallery$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoSaver this$0;

    VideoSaver$saveVideoToGallery$1(VideoSaver videoSaver, Continuation continuation) {
        this.this$0 = videoSaver;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.c(null, null, null, this);
    }
}

