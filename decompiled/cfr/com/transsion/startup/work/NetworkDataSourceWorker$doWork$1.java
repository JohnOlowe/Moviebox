/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.work;

import com.transsion.startup.work.NetworkDataSourceWorker;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class NetworkDataSourceWorker$doWork$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NetworkDataSourceWorker this$0;

    NetworkDataSourceWorker$doWork$1(NetworkDataSourceWorker networkDataSourceWorker, Continuation continuation) {
        this.this$0 = networkDataSourceWorker;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.n(this);
    }
}

