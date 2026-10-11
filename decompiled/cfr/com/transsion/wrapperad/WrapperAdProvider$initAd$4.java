/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad;

import com.transsion.baselib.report.l;
import com.transsion.wrapperad.WrapperAdProvider$initAd$4$a;
import hy.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class WrapperAdProvider$initAd$4
extends SuspendLambda
implements Function2 {
    int label;

    WrapperAdProvider$initAd$4(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new WrapperAdProvider$initAd$4(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WrapperAdProvider$initAd$4)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WrapperAdProvider$initAd$4)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = l.a;
            WrapperAdProvider$initAd$4$a wrapperAdProvider$initAd$4$a = new WrapperAdProvider$initAd$4$a();
            ((l)object).g(wrapperAdProvider$initAd$4$a);
            a.a.a();
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

