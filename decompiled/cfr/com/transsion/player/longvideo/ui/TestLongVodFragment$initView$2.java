/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class TestLongVodFragment$initView$2
extends SuspendLambda
implements Function2 {
    int label;

    TestLongVodFragment$initView$2(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new TestLongVodFragment$initView$2(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestLongVodFragment$initView$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestLongVodFragment$initView$2)object).invokeSuspend(object2);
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

