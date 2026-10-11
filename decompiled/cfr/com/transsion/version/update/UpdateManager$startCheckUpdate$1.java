/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import com.transsion.version.update.UpdateManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class UpdateManager$startCheckUpdate$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UpdateManager this$0;

    UpdateManager$startCheckUpdate$1(UpdateManager updateManager, Continuation continuation) {
        this.this$0 = updateManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.i(null, null, null, null, false, this);
    }
}

