/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad;

import com.transsion.wrapperad.WrapperAdProvider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class WrapperAdProvider$initAd$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WrapperAdProvider this$0;

    WrapperAdProvider$initAd$1(WrapperAdProvider wrapperAdProvider, Continuation continuation) {
        this.this$0 = wrapperAdProvider;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.a(this);
    }
}

