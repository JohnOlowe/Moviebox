package com.transsion.member;

import android.content.Context;
import com.transsion.member.dialog.PayFailedDialog;
import com.transsion.memberapi.SkuCategory;
import com.transsion.memberapi.SkuItem;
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
@DebugMetadata(c = "com.transsion.member.MemberFragment$startPay$1$1$error$3", f = "MemberFragment.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class MemberFragment$startPay$1$1$error$3 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MemberFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MemberFragment$startPay$1$1$error$3(MemberFragment memberFragment, Continuation<? super MemberFragment$startPay$1$1$error$3> continuation) {
        super(2, continuation);
        this.this$0 = memberFragment;
    }

    /* access modifiers changed from: private */
    public static final Unit g(MemberFragment memberFragment) {
        SkuItem B0 = memberFragment.f1957p;
        if (B0 != null) {
            memberFragment.q1(B0.getSkuId(), Intrinsics.c(B0.getCategory(), SkuCategory.AUTO_RENEW.getValue()));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(MemberFragment memberFragment) {
        memberFragment.c1();
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemberFragment$startPay$1$1$error$3(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            PayFailedDialog a11 = PayFailedDialog.f55417k.a();
            Context context = this.this$0.getContext();
            String str4 = null;
            if (context != null) {
                str = context.getString(R$string.member_pay_failed);
            } else {
                str = null;
            }
            PayFailedDialog y02 = a11.y0(str);
            Context context2 = this.this$0.getContext();
            if (context2 != null) {
                str2 = context2.getString(R$string.member_pay_failed_dialog_content);
            } else {
                str2 = null;
            }
            PayFailedDialog u02 = y02.u0(str2);
            Context context3 = this.this$0.getContext();
            if (context3 != null) {
                str3 = context3.getString(R$string.member_pay_failed_dialog_retry);
            } else {
                str3 = null;
            }
            PayFailedDialog x02 = u02.x0(str3);
            Context context4 = this.this$0.getContext();
            if (context4 != null) {
                str4 = context4.getString(R$string.member_pay_failed_dialog_feedback);
            }
            x02.t0(str4).w0(new z(this.this$0)).v0(new a0(this.this$0)).l0(this.this$0, "PayFailedDialog");
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MemberFragment$startPay$1$1$error$3) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
