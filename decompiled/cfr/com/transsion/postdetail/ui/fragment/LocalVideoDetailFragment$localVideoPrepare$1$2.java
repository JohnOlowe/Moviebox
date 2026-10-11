/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;

final class LocalVideoDetailFragment$localVideoPrepare$1$2
extends SuspendLambda
implements Function3 {
    private /* synthetic */ Object L$0;
    int label;

    LocalVideoDetailFragment$localVideoPrepare$1$2(Continuation continuation) {
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable serializable, Continuation continuation) {
        serializable = new LocalVideoDetailFragment$localVideoPrepare$1$2(continuation);
        ((LocalVideoDetailFragment$localVideoPrepare$1$2)serializable).L$0 = object;
        object = Unit.a;
        return ((LocalVideoDetailFragment$localVideoPrepare$1$2)serializable).invokeSuspend(object);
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
            object = (c)this.L$0;
            Integer n10 = Boxing.d(0);
            Integer n11 = Boxing.d(0);
            long l8 = 0L;
            Long l9 = Boxing.e(l8);
            Triple triple = new Triple(n10, n11, l9);
            this.label = n9;
            object = object.emit(triple, this);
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

