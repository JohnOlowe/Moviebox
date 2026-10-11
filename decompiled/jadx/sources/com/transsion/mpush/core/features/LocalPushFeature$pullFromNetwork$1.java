package com.transsion.mpush.core.features;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.mpush.core.features.LocalPushFeature", f = "LocalPushFeature.kt", l = {158, 163, 196, 198}, m = "pullFromNetwork")
/* compiled from: source */
final class LocalPushFeature$pullFromNetwork$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LocalPushFeature this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocalPushFeature$pullFromNetwork$1(LocalPushFeature localPushFeature, Continuation<? super LocalPushFeature$pullFromNetwork$1> continuation) {
        super(continuation);
        this.this$0 = localPushFeature;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.n(0, this);
    }
}
