/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import dy.a;
import iy.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class WrapperAdProvider$initAd$2
extends SuspendLambda
implements Function2 {
    int label;

    WrapperAdProvider$initAd$2(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new WrapperAdProvider$initAd$2(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WrapperAdProvider$initAd$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WrapperAdProvider$initAd$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            a.a.c();
            object = b.a;
            Application application = Utils.a();
            Intrinsics.g(application, "getApp(...)");
            ((b)object).k(application);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

