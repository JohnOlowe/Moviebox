package com.transsion.payment.lib;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.payment.lib.PayUtils", f = "PayUtils.kt", l = {26, 38}, m = "retryWithBackoff")
/* compiled from: source */
final class PayUtils$retryWithBackoff$1<T> extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PayUtils this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PayUtils$retryWithBackoff$1(PayUtils payUtils, Continuation<? super PayUtils$retryWithBackoff$1> continuation) {
        super(continuation);
        this.this$0 = payUtils;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(0, 0, (Function1) null, this);
    }
}
