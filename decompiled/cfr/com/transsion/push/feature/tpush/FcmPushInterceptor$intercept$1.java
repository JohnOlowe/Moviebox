/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.tpush;

import com.transsion.push.feature.tpush.FcmPushInterceptor;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class FcmPushInterceptor$intercept$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FcmPushInterceptor this$0;

    FcmPushInterceptor$intercept$1(FcmPushInterceptor fcmPushInterceptor, Continuation continuation) {
        this.this$0 = fcmPushInterceptor;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.intercept(null, null, this);
    }
}

