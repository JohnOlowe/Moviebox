package com.transsion.startup.work;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.startup.work.NetworkDataSourceWorker", f = "NetworkDataSourceWorker.kt", l = {32}, m = "doWork")
/* compiled from: source */
final class NetworkDataSourceWorker$doWork$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NetworkDataSourceWorker this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkDataSourceWorker$doWork$1(NetworkDataSourceWorker networkDataSourceWorker, Continuation<? super NetworkDataSourceWorker$doWork$1> continuation) {
        super(continuation);
        this.this$0 = networkDataSourceWorker;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.n(this);
    }
}
