/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import com.transsion.postdetail.shorttv.factory.ShortTvHistoryProvider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class ShortTvHistoryProvider$saveHistory$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShortTvHistoryProvider this$0;

    ShortTvHistoryProvider$saveHistory$1(ShortTvHistoryProvider shortTvHistoryProvider, Continuation continuation) {
        this.this$0 = shortTvHistoryProvider;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.a(null, null, 0L, this);
    }
}

