/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.monopoly.intercept.SceneInWhitelistHandler;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class SceneInWhitelistHandler$doHandle$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SceneInWhitelistHandler this$0;

    SceneInWhitelistHandler$doHandle$1(SceneInWhitelistHandler sceneInWhitelistHandler, Continuation continuation) {
        this.this$0 = sceneInWhitelistHandler;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.b(null, null, null, this);
    }
}

