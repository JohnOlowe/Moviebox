/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import lg.a;
import lg.a$a;

final class UploadInit$init$1$reportUploadLogsResult$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    /* synthetic */ Object L$0;
    int label;

    UploadInit$init$1$reportUploadLogsResult$2(Function1 function1, Continuation continuation) {
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$callback;
        UploadInit$init$1$reportUploadLogsResult$2 uploadInit$init$1$reportUploadLogsResult$2 = new UploadInit$init$1$reportUploadLogsResult$2(function1, continuation);
        uploadInit$init$1$reportUploadLogsResult$2.L$0 = object;
        return uploadInit$init$1$reportUploadLogsResult$2;
    }

    public final Object invoke(Throwable serializable, Continuation object) {
        serializable = (UploadInit$init$1$reportUploadLogsResult$2)this.create(serializable, (Continuation)object);
        object = Unit.a;
        return ((UploadInit$init$1$reportUploadLogsResult$2)serializable).invokeSuspend(object);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (Throwable)this.L$0;
            a$a a$a = a.a;
            String string2 = ((Throwable)object).toString();
            a$a.f(a$a, "UploadLoggerManager", string2, false, 4, null);
            this.$callback.invoke(null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

