/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.consume;

import com.transsion.startup.pref.consume.AppStartReport;
import hj.i;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AppStartReport$report$1
extends SuspendLambda
implements Function2 {
    int label;

    AppStartReport$report$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new AppStartReport$report$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AppStartReport$report$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AppStartReport$report$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = AppStartReport.b(AppStartReport.a);
            if (object != null) {
                i i8 = i.a;
                String string2 = "start";
                String string3 = "app_perf";
                i8.s(string2, string3, (Map)object);
            }
            AppStartReport.c().clear();
            AppStartReport.d().clear();
            AppStartReport.e(true);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

