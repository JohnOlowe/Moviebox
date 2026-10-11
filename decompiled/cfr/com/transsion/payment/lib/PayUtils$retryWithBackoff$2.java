/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PayUtils$retryWithBackoff$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $action;
    int label;

    PayUtils$retryWithBackoff$2(Function1 function1, Continuation continuation) {
        this.$action = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$action;
        object = new PayUtils$retryWithBackoff$2(function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PayUtils$retryWithBackoff$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PayUtils$retryWithBackoff$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$action;
            this.label = n9;
            object = object.invoke(this);
            if (object != object2) return object;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

