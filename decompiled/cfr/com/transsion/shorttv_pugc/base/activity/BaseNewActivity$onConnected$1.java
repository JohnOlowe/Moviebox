/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.activity;

import com.transsion.shorttv_pugc.base.activity.BaseNewActivity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BaseNewActivity$onConnected$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ BaseNewActivity this$0;

    BaseNewActivity$onConnected$1(BaseNewActivity baseNewActivity, Continuation continuation) {
        this.this$0 = baseNewActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BaseNewActivity baseNewActivity = this.this$0;
        object = new BaseNewActivity$onConnected$1(baseNewActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseNewActivity$onConnected$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseNewActivity$onConnected$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 != 0) {
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        this.this$0.m0();
        object = this.this$0;
        try {
            // empty try
        }
        catch (Throwable throwable) {
            Object object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
            return Unit.a;
        }
        {
            ((BaseNewActivity)object).retryLoadData();
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
    }
}

