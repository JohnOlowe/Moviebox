/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import com.transsion.shorttv.db.ShortTvAdUnlockDao$DefaultImpls;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class ShortTvAdUnlockDao$insertOrUpdate$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    ShortTvAdUnlockDao$insertOrUpdate$1(Continuation continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return ShortTvAdUnlockDao$DefaultImpls.a(null, null, this);
    }
}

