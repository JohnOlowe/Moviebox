package com.transsion.mpush.core.trigger;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.mpush.core.trigger.PushWorker", f = "PushWorker.kt", l = {29}, m = "doWork")
/* compiled from: source */
final class PushWorker$doWork$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PushWorker this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PushWorker$doWork$1(PushWorker pushWorker, Continuation<? super PushWorker$doWork$1> continuation) {
        super(continuation);
        this.this$0 = pushWorker;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.n(this);
    }
}
