/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;

final class RoomDetailFragment$showCover$2$onResourceReady$1$3
extends SuspendLambda
implements Function3 {
    int label;

    RoomDetailFragment$showCover$2$onResourceReady$1$3(Continuation continuation) {
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable object2, Continuation continuation) {
        object = new RoomDetailFragment$showCover$2$onResourceReady$1$3(continuation);
        object2 = Unit.a;
        return ((RoomDetailFragment$showCover$2$onResourceReady$1$3)object).invokeSuspend(object2);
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

