/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import com.transsion.ad.ps.activate.PSActivateRequest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AdObserveNetworkState$onConnected$1
extends SuspendLambda
implements Function2 {
    int label;

    AdObserveNetworkState$onConnected$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new AdObserveNetworkState$onConnected$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AdObserveNetworkState$onConnected$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AdObserveNetworkState$onConnected$1)object).invokeSuspend(object2);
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
            object = PSActivateRequest.a;
            this.label = n9;
            object = ((PSActivateRequest)object).g(this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

