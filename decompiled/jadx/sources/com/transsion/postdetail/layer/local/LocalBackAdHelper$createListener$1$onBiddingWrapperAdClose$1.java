package com.transsion.postdetail.layer.local;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.layer.local.LocalBackAdHelper$createListener$1$onBiddingWrapperAdClose$1", f = "LocalBackAdHelper.kt", l = {80}, m = "invokeSuspend")
/* compiled from: source */
final class LocalBackAdHelper$createListener$1$onBiddingWrapperAdClose$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LocalBackAdHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocalBackAdHelper$createListener$1$onBiddingWrapperAdClose$1(LocalBackAdHelper localBackAdHelper, Continuation<? super LocalBackAdHelper$createListener$1$onBiddingWrapperAdClose$1> continuation) {
        super(2, continuation);
        this.this$0 = localBackAdHelper;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalBackAdHelper$createListener$1$onBiddingWrapperAdClose$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.label = 1;
            if (u0.a(300, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.f57823d.invoke();
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LocalBackAdHelper$createListener$1$onBiddingWrapperAdClose$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
