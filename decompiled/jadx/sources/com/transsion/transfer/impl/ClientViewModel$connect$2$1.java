package com.transsion.transfer.impl;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.transfer.impl.ClientViewModel$connect$2$1", f = "ClientViewModel.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class ClientViewModel$connect$2$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<Boolean, String, Unit> $callback;
    final /* synthetic */ String $error;
    final /* synthetic */ boolean $res;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClientViewModel$connect$2$1(Function2<? super Boolean, ? super String, Unit> function2, boolean z10, String str, Continuation<? super ClientViewModel$connect$2$1> continuation) {
        super(2, continuation);
        this.$callback = function2;
        this.$res = z10;
        this.$error = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClientViewModel$connect$2$1(this.$callback, this.$res, this.$error, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            Function2<Boolean, String, Unit> function2 = this.$callback;
            if (function2 != null) {
                function2.invoke(Boxing.a(this.$res), this.$error);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ClientViewModel$connect$2$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
