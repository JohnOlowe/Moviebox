/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import com.transsion.audio.viewmodel.HistoryListManager$getResourcePosition$1$3;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class HistoryListManager$getResourcePosition$1$3$emit$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HistoryListManager$getResourcePosition$1$3 this$0;

    HistoryListManager$getResourcePosition$1$3$emit$1(HistoryListManager$getResourcePosition$1$3 var1_1, Continuation continuation) {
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

