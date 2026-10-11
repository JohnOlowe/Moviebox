/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class AbsPermanentNotificationRenderer$loadImages$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbsPermanentNotificationRenderer this$0;

    AbsPermanentNotificationRenderer$loadImages$1(AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Continuation continuation) {
        this.this$0 = absPermanentNotificationRenderer;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return AbsPermanentNotificationRenderer.H(this.this$0, null, null, this);
    }
}

