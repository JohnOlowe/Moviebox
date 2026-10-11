package com.transsion.member.view;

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
import zm.f;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.member.view.MemberBasicView$startPay$1$success$1", f = "MemberBasicView.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class MemberBasicView$startPay$1$success$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MemberBasicView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MemberBasicView$startPay$1$success$1(MemberBasicView memberBasicView, Continuation<? super MemberBasicView$startPay$1$success$1> continuation) {
        super(2, continuation);
        this.this$0 = memberBasicView;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemberBasicView$startPay$1$success$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            ILoginApi access$getMLoginApi = this.this$0.getMLoginApi();
            if (access$getMLoginApi == null || !access$getMLoginApi.a()) {
                ILoginApi access$getMLoginApi2 = this.this$0.getMLoginApi();
                if (access$getMLoginApi2 != null) {
                    access$getMLoginApi2.g(this.this$0);
                }
                ILoginApi access$getMLoginApi3 = this.this$0.getMLoginApi();
                if (access$getMLoginApi3 != null) {
                    Context context = this.this$0.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    access$getMLoginApi3.j(context);
                }
            }
            f access$getPurchaseListener$p = this.this$0.f55704y;
            if (access$getPurchaseListener$p != null) {
                access$getPurchaseListener$p.b();
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MemberBasicView$startPay$1$success$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
