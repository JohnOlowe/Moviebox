/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import java.io.Serializable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

final class TimeUtilKt$countdownByFlow$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $onTick;
    /* synthetic */ int I$0;
    int label;

    TimeUtilKt$countdownByFlow$2(Function1 function1, Continuation continuation) {
        this.$onTick = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8;
        Function1 function1 = this.$onTick;
        TimeUtilKt$countdownByFlow$2 timeUtilKt$countdownByFlow$2 = new TimeUtilKt$countdownByFlow$2(function1, continuation);
        timeUtilKt$countdownByFlow$2.I$0 = n8 = ((Number)object).intValue();
        return timeUtilKt$countdownByFlow$2;
    }

    public final Object invoke(int n8, Continuation object) {
        Serializable serializable = Integer.valueOf(n8);
        serializable = (TimeUtilKt$countdownByFlow$2)this.create(serializable, (Continuation)object);
        object = Unit.a;
        return ((TimeUtilKt$countdownByFlow$2)serializable).invokeSuspend(object);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            int n9 = this.I$0;
            Function1 function1 = this.$onTick;
            object = Boxing.d(n9);
            function1.invoke(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

