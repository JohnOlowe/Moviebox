/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import com.transsion.version.update.UpdateVersionRequest;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class UpdateVersionRequest$startCheckUpdate$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UpdateVersionRequest this$0;

    UpdateVersionRequest$startCheckUpdate$1(UpdateVersionRequest updateVersionRequest, Continuation continuation) {
        this.this$0 = updateVersionRequest;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.q(null, null, null, null, false, this);
    }
}

