package com.transsion.member;

import android.content.Context;
import com.transsnet.loginapi.ILoginApi;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.member.MemberFragment$startPay$1$1$success$4", f = "MemberFragment.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class MemberFragment$startPay$1$1$success$4 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MemberFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MemberFragment$startPay$1$1$success$4(MemberFragment memberFragment, Continuation<? super MemberFragment$startPay$1$1$success$4> continuation) {
        super(2, continuation);
        this.this$0 = memberFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemberFragment$startPay$1$1$success$4(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            ILoginApi z02 = this.this$0.getMLoginApi();
            if (z02 == null || !z02.a()) {
                ILoginApi z03 = this.this$0.getMLoginApi();
                if (z03 != null) {
                    z03.g(this.this$0);
                }
                ILoginApi z04 = this.this$0.getMLoginApi();
                if (z04 != null) {
                    Context requireContext = this.this$0.requireContext();
                    Intrinsics.g(requireContext, "requireContext(...)");
                    z04.j(requireContext);
                }
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MemberFragment$startPay$1$1$success$4) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
