/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.UGCCollectionVideoGroupDao$DefaultImpls;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class UGCCollectionVideoGroupDao$addUgcVideoIds$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    UGCCollectionVideoGroupDao$addUgcVideoIds$1(Continuation continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return UGCCollectionVideoGroupDao$DefaultImpls.a(null, null, null, this);
    }
}

