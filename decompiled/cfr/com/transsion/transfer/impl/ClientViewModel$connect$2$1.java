/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ClientViewModel$connect$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function2 $callback;
    final /* synthetic */ String $error;
    final /* synthetic */ boolean $res;
    int label;

    ClientViewModel$connect$2$1(Function2 function2, boolean bl, String string2, Continuation continuation) {
        this.$callback = function2;
        this.$res = bl;
        this.$error = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function2 function2 = this.$callback;
        boolean bl = this.$res;
        String string2 = this.$error;
        object = new ClientViewModel$connect$2$1(function2, bl, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ClientViewModel$connect$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ClientViewModel$connect$2$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            ResultKt.b(object);
            object = this.$callback;
            if (object != null) {
                boolean bl2 = this.$res;
                Boolean bl3 = Boxing.a(bl2);
                String string2 = this.$error;
                object.invoke(bl3, string2);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

