/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;

final class ShortTvDownloadViewModel$startDownloadResource$1$2
extends SuspendLambda
implements Function3 {
    int label;

    ShortTvDownloadViewModel$startDownloadResource$1$2(Continuation continuation) {
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable object2, Continuation continuation) {
        object = new ShortTvDownloadViewModel$startDownloadResource$1$2(continuation);
        object2 = Unit.a;
        return ((ShortTvDownloadViewModel$startDownloadResource$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

