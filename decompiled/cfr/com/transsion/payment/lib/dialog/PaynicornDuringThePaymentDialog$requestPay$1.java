/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.dialog;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.bean.PrePayInfo;
import com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class PaynicornDuringThePaymentDialog$requestPay$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ PaynicornDuringThePaymentDialog this$0;

    PaynicornDuringThePaymentDialog$requestPay$1(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, Continuation continuation) {
        this.this$0 = paynicornDuringThePaymentDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog = this.this$0;
        object = new PaynicornDuringThePaymentDialog$requestPay$1(paynicornDuringThePaymentDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PaynicornDuringThePaymentDialog$requestPay$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PaynicornDuringThePaymentDialog$requestPay$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        String string2 = null;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            PaymentService paymentService = PaynicornDuringThePaymentDialog.x0(this.this$0);
            object = PaynicornDuringThePaymentDialog.v0(this.this$0);
            Object object3 = object != null ? (object = ((CreateOrderReq)object).getProductId()) : null;
            object = PaynicornDuringThePaymentDialog.v0(this.this$0);
            Object object4 = object != null ? (object = ((CreateOrderReq)object).getPayAmount()) : null;
            object = PaynicornDuringThePaymentDialog.v0(this.this$0);
            Object object5 = object != null ? (object = ((CreateOrderReq)object).getCpFrontPage()) : null;
            object = PaynicornDuringThePaymentDialog.v0(this.this$0);
            if (object == null || (object = ((CreateOrderReq)object).getExtStrJson()) == null) {
                object = MapsKt.h();
            }
            this.label = n9;
            if ((object = paymentService.i((String)object3, (Double)object4, (String)object5, (Map)object, this)) == object2) {
                return object2;
            }
        }
        object = (BaseDto)object;
        if (object != null) {
            object2 = ((BaseDto)object).getCode();
        } else {
            bl = false;
            object2 = null;
        }
        Object object6 = "0";
        bl = Intrinsics.c(object2, object6);
        if (bl && (object2 = ((BaseDto)object).getData()) != null) {
            object2 = PaynicornDuringThePaymentDialog.y0(this.this$0).c();
            if (object2 != null) {
                object6 = (CreateOrderRes)((BaseDto)object).getData();
                if (object6 == null || (object6 = ((CreateOrderRes)object6).getPrePayInfo()) == null || (object6 = ((PrePayInfo)object6).getOrderId()) == null) {
                    object6 = "";
                }
                object2.invoke(object6);
            }
            object2 = this.this$0;
            object = (CreateOrderRes)((BaseDto)object).getData();
            PaynicornDuringThePaymentDialog.C0((PaynicornDuringThePaymentDialog)object2, (CreateOrderRes)object);
            return Unit.a;
        }
        object2 = this.this$0;
        if (object != null) {
            string2 = ((BaseDto)object).getCode();
        }
        object = new StringBuilder();
        object6 = "requestPay() --> \u8bf7\u6c42\u63a5\u53e3\u521b\u5efa\u8ba2\u5355....\u5931\u8d25 --> code = ";
        ((StringBuilder)object).append((String)object6);
        ((StringBuilder)object).append(string2);
        object = ((StringBuilder)object).toString();
        n8 = 1001;
        PaynicornDuringThePaymentDialog.A0((PaynicornDuringThePaymentDialog)object2, n8, (String)object);
        return Unit.a;
    }
}

