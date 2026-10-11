package com.transsion.upload.auth;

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
@DebugMetadata(c = "com.transsion.upload.auth.AuthCheckManager$requestAuth$1", f = "AuthCheckManager.kt", l = {105}, m = "invokeSuspend")
/* compiled from: source */
final class AuthCheckManager$requestAuth$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $callBack;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AuthCheckManager$requestAuth$1(a aVar, Continuation<? super AuthCheckManager$requestAuth$1> continuation) {
        super(2, continuation);
        this.$callBack = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthCheckManager$requestAuth$1(this.$callBack, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Unit unit;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a aVar = this.$callBack;
            Result.Companion companion = Result.Companion;
            b c11 = c.f72861a.c();
            if (c11 != null) {
                AuthCheckManager$requestAuth$1$1$1 authCheckManager$requestAuth$1$1$1 = new AuthCheckManager$requestAuth$1$1$1(aVar);
                AuthCheckManager$requestAuth$1$1$2 authCheckManager$requestAuth$1$1$2 = new AuthCheckManager$requestAuth$1$1$2(aVar);
                this.label = 1;
                if (c11.f(authCheckManager$requestAuth$1$1$1, authCheckManager$requestAuth$1$1$2, this) == f11) {
                    return f11;
                }
            } else {
                unit = null;
                Result.m1constructorimpl(unit);
                return Unit.f74408a;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        unit = Unit.f74408a;
        Result.m1constructorimpl(unit);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((AuthCheckManager$requestAuth$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
