package com.transsion.payment.lib.dialog;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1", f = "PaynicornDuringThePaymentDialog.kt", l = {189}, m = "invokeSuspend")
/* compiled from: source */
final class PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ PaynicornDuringThePaymentDialog this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, Continuation<? super PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1> continuation) {
        super(2, continuation);
        this.this$0 = paynicornDuringThePaymentDialog;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:63:0x0125  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r8.label
            r2 = 1
            r3 = 2
            r4 = 0
            r5 = 0
            if (r1 == 0) goto L_0x0021
            if (r1 != r2) goto L_0x0019
            java.lang.Object r0 = r8.L$0
            com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog r0 = (com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog) r0
            kotlin.ResultKt.b(r9)     // Catch:{ all -> 0x0016 }
            goto L_0x0045
        L_0x0016:
            r9 = move-exception
            goto L_0x0112
        L_0x0019:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0021:
            kotlin.ResultKt.b(r9)
            com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog r9 = r8.this$0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0016 }
            com.transsion.payment.lib.PaymentService r1 = r9.F0()     // Catch:{ all -> 0x0016 }
            com.transsion.payment.lib.bean.CreateOrderRes r6 = r9.f56669c     // Catch:{ all -> 0x0016 }
            if (r6 == 0) goto L_0x0037
            java.lang.String r6 = r6.getTradingOrderId()     // Catch:{ all -> 0x0016 }
            goto L_0x0038
        L_0x0037:
            r6 = r5
        L_0x0038:
            r8.L$0 = r9     // Catch:{ all -> 0x0016 }
            r8.label = r2     // Catch:{ all -> 0x0016 }
            java.lang.Object r1 = r1.e(r6, r8)     // Catch:{ all -> 0x0016 }
            if (r1 != r0) goto L_0x0043
            return r0
        L_0x0043:
            r0 = r9
            r9 = r1
        L_0x0045:
            com.tn.lib.net.bean.BaseDto r9 = (com.tn.lib.net.bean.BaseDto) r9     // Catch:{ all -> 0x0016 }
            if (r9 == 0) goto L_0x004e
            java.lang.String r1 = r9.getCode()     // Catch:{ all -> 0x0016 }
            goto L_0x004f
        L_0x004e:
            r1 = r5
        L_0x004f:
            if (r1 == 0) goto L_0x00cf
            int r2 = r1.hashCode()     // Catch:{ all -> 0x0016 }
            r6 = 48
            if (r2 == r6) goto L_0x00c2
            r6 = 51508(0xc934, float:7.2178E-41)
            if (r2 == r6) goto L_0x0077
            r6 = 52469(0xccf5, float:7.3525E-41)
            if (r2 == r6) goto L_0x0065
            goto L_0x00cf
        L_0x0065:
            java.lang.String r2 = "500"
            boolean r1 = r1.equals(r2)     // Catch:{ all -> 0x0016 }
            if (r1 != 0) goto L_0x006e
            goto L_0x00cf
        L_0x006e:
            java.lang.String r9 = "orderCheck4Paynicorn() --> 500 --> 服务器内部错误"
            r1 = 1005(0x3ed, float:1.408E-42)
            r0.J0(r1, r9)     // Catch:{ all -> 0x0016 }
            goto L_0x010b
        L_0x0077:
            java.lang.String r2 = "400"
            boolean r1 = r1.equals(r2)     // Catch:{ all -> 0x0016 }
            if (r1 != 0) goto L_0x0080
            goto L_0x00cf
        L_0x0080:
            java.lang.String r1 = r9.getReason()     // Catch:{ all -> 0x0016 }
            java.lang.String r2 = "PAY_PROCESSING"
            boolean r1 = android.text.TextUtils.equals(r1, r2)     // Catch:{ all -> 0x0016 }
            if (r1 == 0) goto L_0x0095
            java.lang.String r9 = "orderCheck4Paynicorn() --> code = 400 -- 支付未完成"
            r1 = 1003(0x3eb, float:1.406E-42)
            r0.Q0(r9, r1)     // Catch:{ all -> 0x0016 }
            goto L_0x010b
        L_0x0095:
            java.lang.String r1 = r9.getReason()     // Catch:{ all -> 0x0016 }
            java.lang.String r2 = "PAY_FAILED"
            boolean r1 = android.text.TextUtils.equals(r1, r2)     // Catch:{ all -> 0x0016 }
            if (r1 == 0) goto L_0x00a9
            java.lang.String r9 = "orderCheck4Paynicorn() --> 400 --> 支付失败: 就是付钱了，但是第三方渠道没有成功"
            r1 = 1004(0x3ec, float:1.407E-42)
            r0.J0(r1, r9)     // Catch:{ all -> 0x0016 }
            goto L_0x010b
        L_0x00a9:
            java.lang.String r9 = r9.getReason()     // Catch:{ all -> 0x0016 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0016 }
            r1.<init>()     // Catch:{ all -> 0x0016 }
            java.lang.String r2 = "orderCheck4Paynicorn() --> code = 400 -- reason = "
            r1.append(r2)     // Catch:{ all -> 0x0016 }
            r1.append(r9)     // Catch:{ all -> 0x0016 }
            java.lang.String r9 = r1.toString()     // Catch:{ all -> 0x0016 }
            com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog.R0(r0, r9, r4, r3, r5)     // Catch:{ all -> 0x0016 }
            goto L_0x010b
        L_0x00c2:
            java.lang.String r2 = "0"
            boolean r1 = r1.equals(r2)     // Catch:{ all -> 0x0016 }
            if (r1 != 0) goto L_0x00cb
            goto L_0x00cf
        L_0x00cb:
            r0.K0(r9)     // Catch:{ all -> 0x0016 }
            goto L_0x010b
        L_0x00cf:
            if (r9 == 0) goto L_0x00d6
            java.lang.String r1 = r9.getCode()     // Catch:{ all -> 0x0016 }
            goto L_0x00d7
        L_0x00d6:
            r1 = r5
        L_0x00d7:
            if (r9 == 0) goto L_0x00de
            java.lang.String r2 = r9.getMsg()     // Catch:{ all -> 0x0016 }
            goto L_0x00df
        L_0x00de:
            r2 = r5
        L_0x00df:
            if (r9 == 0) goto L_0x00e6
            java.lang.String r9 = r9.getReason()     // Catch:{ all -> 0x0016 }
            goto L_0x00e7
        L_0x00e6:
            r9 = r5
        L_0x00e7:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0016 }
            r6.<init>()     // Catch:{ all -> 0x0016 }
            java.lang.String r7 = "orderCheck4Paynicorn() --> code = "
            r6.append(r7)     // Catch:{ all -> 0x0016 }
            r6.append(r1)     // Catch:{ all -> 0x0016 }
            java.lang.String r1 = " -- msg = "
            r6.append(r1)     // Catch:{ all -> 0x0016 }
            r6.append(r2)     // Catch:{ all -> 0x0016 }
            java.lang.String r1 = " -- reason = "
            r6.append(r1)     // Catch:{ all -> 0x0016 }
            r6.append(r9)     // Catch:{ all -> 0x0016 }
            java.lang.String r9 = r6.toString()     // Catch:{ all -> 0x0016 }
            com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog.R0(r0, r9, r4, r3, r5)     // Catch:{ all -> 0x0016 }
        L_0x010b:
            kotlin.Unit r9 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0016 }
            java.lang.Object r9 = kotlin.Result.m1constructorimpl(r9)     // Catch:{ all -> 0x0016 }
            goto L_0x011c
        L_0x0112:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.a(r9)
            java.lang.Object r9 = kotlin.Result.m1constructorimpl(r9)
        L_0x011c:
            com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog r0 = r8.this$0
            java.lang.Throwable r9 = kotlin.Result.m4exceptionOrNullimpl(r9)
            if (r9 != 0) goto L_0x0125
            goto L_0x0139
        L_0x0125:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "orderCheck4Paynicorn() --> getOrElse() --> it = "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog.R0(r0, r9, r4, r3, r5)
        L_0x0139:
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
