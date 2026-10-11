/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g0;
import androidx.lifecycle.t;
import com.transsion.ad.MBAd;
import com.transsion.ad.strategy.k;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.a;

final class MBAd$initAd$2$1$1
extends SuspendLambda
implements Function2 {
    int label;

    MBAd$initAd$2$1$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new MBAd$initAd$2$1$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MBAd$initAd$2$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MBAd$initAd$2$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = g0.i.a().getLifecycle();
            Object object2 = k.a;
            ((Lifecycle)object).a((t)object2);
            a a9 = a.a;
            object = MBAd.b(MBAd.a);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(" --> initAd() --> KtxAppLifeObserver \u6ce8\u518c\u5b8c\u6210");
            String string2 = ((StringBuilder)object2).toString();
            a.c(a9, string2, 0, false, 6, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

