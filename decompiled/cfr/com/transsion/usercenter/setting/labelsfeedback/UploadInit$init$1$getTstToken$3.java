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

final class UploadInit$init$1$getTstToken$3
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $failed;
    /* synthetic */ Object L$0;
    int label;

    UploadInit$init$1$getTstToken$3(Function1 function1, Continuation continuation) {
        this.$failed = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$failed;
        UploadInit$init$1$getTstToken$3 uploadInit$init$1$getTstToken$3 = new UploadInit$init$1$getTstToken$3(function1, continuation);
        uploadInit$init$1$getTstToken$3.L$0 = object;
        return uploadInit$init$1$getTstToken$3;
    }

    public final Object invoke(Throwable serializable, Continuation object) {
        serializable = (UploadInit$init$1$getTstToken$3)this.create(serializable, (Continuation)object);
        object = Unit.a;
        return ((UploadInit$init$1$getTstToken$3)serializable).invokeSuspend(object);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (Throwable)this.L$0;
            Object object2 = ((Throwable)object).getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("failed:");
            stringBuilder.append((String)object2);
            object2 = this.$failed;
            object = String.valueOf(((Throwable)object).getMessage());
            object2.invoke(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

