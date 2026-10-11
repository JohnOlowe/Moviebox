package com.transsion.mpush.core.features;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.mpush.core.features.PermanentPushFeature", f = "PermanentPushFeature.kt", l = {136}, m = "fetchPushData")
/* compiled from: source */
final class PermanentPushFeature$fetchPushData$1 extends ContinuationImpl {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PermanentPushFeature this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PermanentPushFeature$fetchPushData$1(PermanentPushFeature permanentPushFeature, Continuation<? super PermanentPushFeature$fetchPushData$1> continuation) {
        super(continuation);
        this.this$0 = permanentPushFeature;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.k(this);
    }
}
