package com.transsion.push.feature.tpush;

import android.content.Context;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.push.feature.tpush.FcmPushInterceptor", f = "FcmPushInterceptor.kt", l = {77}, m = "intercept")
/* compiled from: source */
final class FcmPushInterceptor$intercept$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FcmPushInterceptor this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FcmPushInterceptor$intercept$1(FcmPushInterceptor fcmPushInterceptor, Continuation<? super FcmPushInterceptor$intercept$1> continuation) {
        super(continuation);
        this.this$0 = fcmPushInterceptor;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.intercept((Context) null, (String) null, this);
    }
}
