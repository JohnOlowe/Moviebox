/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.sender;

import com.transsion.usercenter.setting.labelsfeedback.sender.FbSenderWorker;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class FbSenderWorker$doWork$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FbSenderWorker this$0;

    FbSenderWorker$doWork$1(FbSenderWorker fbSenderWorker, Continuation continuation) {
        this.this$0 = fbSenderWorker;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.n(this);
    }
}

