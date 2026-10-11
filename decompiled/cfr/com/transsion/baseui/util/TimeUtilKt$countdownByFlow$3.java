/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;

final class TimeUtilKt$countdownByFlow$3
extends SuspendLambda
implements Function3 {
    final /* synthetic */ Function0 $onFinish;
    /* synthetic */ Object L$0;
    int label;

    TimeUtilKt$countdownByFlow$3(Function0 function0, Continuation continuation) {
        this.$onFinish = function0;
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable object2, Continuation continuation) {
        Function0 function0 = this.$onFinish;
        object = new TimeUtilKt$countdownByFlow$3(function0, continuation);
        ((TimeUtilKt$countdownByFlow$3)object).L$0 = object2;
        object2 = Unit.a;
        return ((TimeUtilKt$countdownByFlow$3)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (Throwable)this.L$0;
            if (object == null && (object = this.$onFinish) != null) {
                object.invoke();
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

