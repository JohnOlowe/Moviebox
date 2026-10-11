/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.log;

import com.transsion.upload.log.UploadLoggerManager$requestConfig$1$1$1;
import cw.b;
import cw.c;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class UploadLoggerManager$requestConfig$1
extends SuspendLambda
implements Function2 {
    int label;

    UploadLoggerManager$requestConfig$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new UploadLoggerManager$requestConfig$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UploadLoggerManager$requestConfig$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UploadLoggerManager$requestConfig$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        block5: {
            block4: {
                block3: {
                    IntrinsicsKt.f();
                    int n8 = this.label;
                    if (n8 != 0) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    try {
                        object = Result.Companion;
                        object = c.a;
                        object = ((c)object).c();
                        if (object == null) break block3;
                        UploadLoggerManager$requestConfig$1$1$1 uploadLoggerManager$requestConfig$1$1$1 = UploadLoggerManager$requestConfig$1$1$1.INSTANCE;
                        ((b)object).e(uploadLoggerManager$requestConfig$1$1$1);
                        object = Unit.a;
                        break block4;
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                object = null;
            }
            Result.constructor-impl(object);
            return Unit.a;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object2 = ResultKt.a(throwable2);
        Result.constructor-impl(object2);
        return Unit.a;
    }
}

