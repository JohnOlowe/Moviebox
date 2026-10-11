/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.scene;

import com.transsion.ad.scene.SceneInterceptManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class SceneInterceptManager$intercept$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SceneInterceptManager this$0;

    SceneInterceptManager$intercept$1(SceneInterceptManager sceneInterceptManager, Continuation continuation) {
        this.this$0 = sceneInterceptManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.a(null, this);
    }
}

