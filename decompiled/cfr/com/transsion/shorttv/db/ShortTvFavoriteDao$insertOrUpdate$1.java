/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import com.transsion.shorttv.db.ShortTvFavoriteDao$DefaultImpls;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class ShortTvFavoriteDao$insertOrUpdate$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    ShortTvFavoriteDao$insertOrUpdate$1(Continuation continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return ShortTvFavoriteDao$DefaultImpls.a(null, null, this);
    }
}

