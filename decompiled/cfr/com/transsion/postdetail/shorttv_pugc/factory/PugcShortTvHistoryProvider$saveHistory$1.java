/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv_pugc.factory;

import com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PugcShortTvHistoryProvider$saveHistory$1
extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PugcShortTvHistoryProvider this$0;

    PugcShortTvHistoryProvider$saveHistory$1(PugcShortTvHistoryProvider pugcShortTvHistoryProvider, Continuation continuation) {
        this.this$0 = pugcShortTvHistoryProvider;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.b(null, 0L, this);
    }
}

