/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.os.Process;
import com.transsion.baselib.report.l;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class NotAvailableActivity$welcomeMovieBox$1
extends SuspendLambda
implements Function2 {
    int label;

    NotAvailableActivity$welcomeMovieBox$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new NotAvailableActivity$welcomeMovieBox$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (NotAvailableActivity$welcomeMovieBox$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((NotAvailableActivity$welcomeMovieBox$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            this.label = n9;
            long l8 = 2000L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        l.a.l();
        Process.killProcess(Process.myPid());
        System.exit(0);
        object = new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        throw object;
    }
}

