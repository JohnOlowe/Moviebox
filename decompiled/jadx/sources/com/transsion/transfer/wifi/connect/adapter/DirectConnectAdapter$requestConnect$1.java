package com.transsion.transfer.wifi.connect.adapter;

import com.transsion.transfer.wifi.util.g;
import com.transsion.transfer.wifi.util.i;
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
@DebugMetadata(c = "com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter$requestConnect$1", f = "DirectConnectAdapter.kt", l = {185}, m = "invokeSuspend")
/* compiled from: source */
final class DirectConnectAdapter$requestConnect$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DirectConnectAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DirectConnectAdapter$requestConnect$1(DirectConnectAdapter directConnectAdapter, Continuation<? super DirectConnectAdapter$requestConnect$1> continuation) {
        super(2, continuation);
        this.this$0 = directConnectAdapter;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DirectConnectAdapter$requestConnect$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            i.e(i.f68106a, this.this$0.y(), this.this$0.f67997g, false, false, false, false, 60, (Object) null);
            this.label = 1;
            if (u0.a(1000, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g gVar = g.f68105a;
        String e11 = this.this$0.e();
        int q11 = this.this$0.f68001k;
        int t11 = this.this$0.f68002l;
        g.b(gVar, e11 + " --> requestConnect() --> connectRetry = " + q11 + " --> retryCount = " + t11 + " --> delay 500", false, 2, (Object) null);
        this.this$0.x();
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DirectConnectAdapter$requestConnect$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
