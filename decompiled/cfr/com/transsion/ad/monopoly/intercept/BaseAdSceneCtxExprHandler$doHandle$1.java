/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class BaseAdSceneCtxExprHandler$doHandle$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseAdSceneCtxExprHandler this$0;

    BaseAdSceneCtxExprHandler$doHandle$1(BaseAdSceneCtxExprHandler baseAdSceneCtxExprHandler, Continuation continuation) {
        this.this$0 = baseAdSceneCtxExprHandler;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return BaseAdSceneCtxExprHandler.i(this.this$0, null, null, null, this);
    }
}

