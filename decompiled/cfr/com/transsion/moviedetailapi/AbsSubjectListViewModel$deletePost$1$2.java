/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class AbsSubjectListViewModel$deletePost$1$2
extends SuspendLambda
implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    AbsSubjectListViewModel$deletePost$1$2(Continuation continuation) {
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable throwable, Continuation continuation) {
        AbsSubjectListViewModel$deletePost$1$2 absSubjectListViewModel$deletePost$1$2 = new AbsSubjectListViewModel$deletePost$1$2(continuation);
        absSubjectListViewModel$deletePost$1$2.L$0 = object;
        absSubjectListViewModel$deletePost$1$2.L$1 = throwable;
        object = Unit.a;
        return absSubjectListViewModel$deletePost$1$2.invokeSuspend(object);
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
            Throwable throwable = (Throwable)this.L$1;
            a$a a$a = a.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("deletePost ");
            stringBuilder.append(throwable);
            String string2 = stringBuilder.toString();
            int n10 = 4;
            String string3 = "AbsSubjectListViewModel";
            a$a.f(a$a, string3, string2, false, n10, null);
            n8 = 0;
            throwable = null;
            this.L$0 = null;
            this.label = n9;
            object = object.emit(null, this);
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

