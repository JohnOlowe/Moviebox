package com.transsion.wrapperad;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.wrapperad.WrapperAdProvider", f = "WrapperAdProvider.kt", l = {64, 69, 132}, m = "initAd")
/* compiled from: source */
final class WrapperAdProvider$initAd$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WrapperAdProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WrapperAdProvider$initAd$1(WrapperAdProvider wrapperAdProvider, Continuation<? super WrapperAdProvider$initAd$1> continuation) {
        super(continuation);
        this.this$0 = wrapperAdProvider;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
