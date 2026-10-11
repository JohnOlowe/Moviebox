/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.VideoDetailPlayDao$DefaultImpls;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class VideoDetailPlayDao$insertOrUpdateProgress$1
extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    VideoDetailPlayDao$insertOrUpdateProgress$1(Continuation continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return VideoDetailPlayDao$DefaultImpls.c(null, null, 0, 0, 0L, 0L, this);
    }
}

