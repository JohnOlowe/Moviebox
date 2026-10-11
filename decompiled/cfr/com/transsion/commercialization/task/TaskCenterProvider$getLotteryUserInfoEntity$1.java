/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.transsion.commercialization.task.TaskCenterProvider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class TaskCenterProvider$getLotteryUserInfoEntity$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TaskCenterProvider this$0;

    TaskCenterProvider$getLotteryUserInfoEntity$1(TaskCenterProvider taskCenterProvider, Continuation continuation) {
        this.this$0 = taskCenterProvider;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.e(this);
    }
}

