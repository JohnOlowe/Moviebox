package com.transsion.upload.log;

import cw.b;
import cw.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.transsion.upload.log.UploadLoggerManager$requestConfig$1", f = "UploadLoggerManager.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class UploadLoggerManager$requestConfig$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;

    UploadLoggerManager$requestConfig$1(Continuation<? super UploadLoggerManager$requestConfig$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadLoggerManager$requestConfig$1(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Unit unit;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            try {
                Result.Companion companion = Result.Companion;
                b c11 = c.f72861a.c();
                if (c11 != null) {
                    c11.e(UploadLoggerManager$requestConfig$1$1$1.INSTANCE);
                    unit = Unit.f74408a;
                } else {
                    unit = null;
                }
                Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UploadLoggerManager$requestConfig$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
