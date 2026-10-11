/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdShowError$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $onFail;
    int label;

    BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdShowError$1(Function0 function0, Continuation continuation) {
        this.$onFail = function0;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function0 function0 = this.$onFail;
        object = new BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdShowError$1(function0, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdShowError$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdShowError$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$onFail;
            if (object != null) {
                object.invoke();
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

