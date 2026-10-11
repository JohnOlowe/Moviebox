package com.transsion.member.view;

import com.transsion.memberapi.MemberPriceItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.member.view.MemberBasicView$startPay$1$error$1", f = "MemberBasicView.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class MemberBasicView$startPay$1$error$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $errorCode;
    final /* synthetic */ String $message;
    int label;
    final /* synthetic */ MemberBasicView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MemberBasicView$startPay$1$error$1(MemberBasicView memberBasicView, Integer num, String str, Continuation<? super MemberBasicView$startPay$1$error$1> continuation) {
        super(2, continuation);
        this.this$0 = memberBasicView;
        this.$errorCode = num;
        this.$message = str;
    }

    /* access modifiers changed from: private */
    public static final Unit g(MemberBasicView memberBasicView) {
        MemberPriceItem access$getSelectedSkuItem$p = memberBasicView.f55688i;
        if (access$getSelectedSkuItem$p != null) {
            String skuId = access$getSelectedSkuItem$p.getSkuId();
            if (skuId == null) {
                skuId = "";
            }
            MemberBasicView.v(memberBasicView, skuId, false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(MemberBasicView memberBasicView) {
        memberBasicView.j();
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemberBasicView$startPay$1$error$1(this.this$0, this.$errorCode, this.$message, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v20, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: android.app.Activity} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r3.label
            if (r0 != 0) goto L_0x009d
            kotlin.ResultKt.b(r4)
            com.transsion.member.dialog.PayFailedDialog$a r4 = com.transsion.member.dialog.PayFailedDialog.f55417k
            com.transsion.member.dialog.PayFailedDialog r4 = r4.a()
            com.transsion.member.view.MemberBasicView r0 = r3.this$0
            android.content.Context r0 = r0.getContext()
            r1 = 0
            if (r0 == 0) goto L_0x0020
            int r2 = com.transsion.member.R$string.member_pay_failed
            java.lang.String r0 = r0.getString(r2)
            goto L_0x0021
        L_0x0020:
            r0 = r1
        L_0x0021:
            com.transsion.member.dialog.PayFailedDialog r4 = r4.y0(r0)
            com.transsion.member.view.MemberBasicView r0 = r3.this$0
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto L_0x0034
            int r2 = com.transsion.member.R$string.member_pay_failed_dialog_content
            java.lang.String r0 = r0.getString(r2)
            goto L_0x0035
        L_0x0034:
            r0 = r1
        L_0x0035:
            com.transsion.member.dialog.PayFailedDialog r4 = r4.u0(r0)
            com.transsion.member.view.MemberBasicView r0 = r3.this$0
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto L_0x0048
            int r2 = com.transsion.member.R$string.member_pay_failed_dialog_retry
            java.lang.String r0 = r0.getString(r2)
            goto L_0x0049
        L_0x0048:
            r0 = r1
        L_0x0049:
            com.transsion.member.dialog.PayFailedDialog r4 = r4.x0(r0)
            com.transsion.member.view.MemberBasicView r0 = r3.this$0
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto L_0x005c
            int r2 = com.transsion.member.R$string.member_pay_failed_dialog_feedback
            java.lang.String r0 = r0.getString(r2)
            goto L_0x005d
        L_0x005c:
            r0 = r1
        L_0x005d:
            com.transsion.member.dialog.PayFailedDialog r4 = r4.t0(r0)
            com.transsion.member.view.MemberBasicView r0 = r3.this$0
            com.transsion.member.view.n r2 = new com.transsion.member.view.n
            r2.<init>(r0)
            com.transsion.member.dialog.PayFailedDialog r4 = r4.w0(r2)
            com.transsion.member.view.MemberBasicView r0 = r3.this$0
            com.transsion.member.view.o r2 = new com.transsion.member.view.o
            r2.<init>(r0)
            com.transsion.member.dialog.PayFailedDialog r4 = r4.v0(r2)
            com.transsion.member.view.MemberBasicView r0 = r3.this$0
            java.lang.ref.WeakReference r0 = r0.f55705z
            if (r0 == 0) goto L_0x0086
            java.lang.Object r0 = r0.get()
            r1 = r0
            android.app.Activity r1 = (android.app.Activity) r1
        L_0x0086:
            java.lang.String r0 = "PayFailedDialog"
            r4.k0(r1, r0)
            com.transsion.member.view.MemberBasicView r4 = r3.this$0
            zm.f r4 = r4.f55704y
            if (r4 == 0) goto L_0x009a
            java.lang.Integer r0 = r3.$errorCode
            java.lang.String r1 = r3.$message
            r4.a(r0, r1)
        L_0x009a:
            kotlin.Unit r4 = kotlin.Unit.f74408a
            return r4
        L_0x009d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.view.MemberBasicView$startPay$1$error$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MemberBasicView$startPay$1$error$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
