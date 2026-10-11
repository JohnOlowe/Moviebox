/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.UGCVideoDetailPlayDao$DefaultImpls;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class UGCVideoDetailPlayDao$insertOrUpdateProgress$1
extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    UGCVideoDetailPlayDao$insertOrUpdateProgress$1(Continuation continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return UGCVideoDetailPlayDao$DefaultImpls.e(null, null, null, 0L, 0L, this);
    }
}

