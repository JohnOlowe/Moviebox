/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config;

import com.transsion.base.infras_config.InfraInitManager;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class InfraInitManager$initIfNeeded$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InfraInitManager this$0;

    InfraInitManager$initIfNeeded$1(InfraInitManager infraInitManager, Continuation continuation) {
        this.this$0 = infraInitManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        this.result = object;
        int n8 = this.label;
        int n9 = -1 << -1;
        this.label = n8 |= n9;
        Object object2 = this.this$0;
        long l8 = 0L;
        object = ((InfraInitManager)object2).f(null, null, l8, null, this);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Result.box-impl(object);
    }
}

