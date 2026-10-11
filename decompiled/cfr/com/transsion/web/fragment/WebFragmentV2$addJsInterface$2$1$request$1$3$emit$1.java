/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1$request$1$3;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class WebFragmentV2$addJsInterface$2$1$request$1$3$emit$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WebFragmentV2$addJsInterface$2$1$request$1$3 this$0;

    WebFragmentV2$addJsInterface$2$1$request$1$3$emit$1(WebFragmentV2$addJsInterface$2$1$request$1$3 var1_1, Continuation continuation) {
        this.this$0 = var1_1;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.a(null, this);
    }
}

