/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class MainActivity$routerToDownloadsFragment$1$2
extends SuspendLambda
implements Function3 {
    int label;

    MainActivity$routerToDownloadsFragment$1$2(Continuation continuation) {
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable object2, Continuation continuation) {
        object = new MainActivity$routerToDownloadsFragment$1$2(continuation);
        object2 = Unit.a;
        return ((MainActivity$routerToDownloadsFragment$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            a$a.f(a.a, "MainActivity", "get download list error", false, 4, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

