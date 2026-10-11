/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.work;

import com.transsion.startup.work.NetworkDataSourceWorker$Companion;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class NetworkDataSourceWorker$Companion$realWork$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NetworkDataSourceWorker$Companion this$0;

    NetworkDataSourceWorker$Companion$realWork$1(NetworkDataSourceWorker$Companion companion, Continuation continuation) {
        this.this$0 = companion;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.a(this);
    }
}

