/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config;

import com.transsion.base.infras_config.InfraInitManager;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class InfraInitManager$init$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InfraInitManager this$0;

    InfraInitManager$init$1(InfraInitManager infraInitManager, Continuation continuation) {
        this.this$0 = infraInitManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        Object object2;
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        object = this.this$0.e(null, null, null, this);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Result.box-impl(object);
    }
}

