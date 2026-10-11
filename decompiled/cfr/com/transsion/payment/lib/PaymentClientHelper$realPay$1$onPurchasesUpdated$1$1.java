/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.payment.lib.PaymentClientHelper;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CheckPaymentBean;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.d;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

final class PaymentClientHelper$realPay$1$onPurchasesUpdated$1$1
extends SuspendLambda
implements Function1 {
    final /* synthetic */ CreateOrderRes $orderRequest;
    final /* synthetic */ b $payCallback;
    final /* synthetic */ PaymentService $paymentService;
    int label;

    PaymentClientHelper$realPay$1$onPurchasesUpdated$1$1(PaymentService paymentService, CreateOrderRes createOrderRes, b b9, Continuation continuation) {
        this.$paymentService = paymentService;
        this.$orderRequest = createOrderRes;
        this.$payCallback = b9;
        super(1, continuation);
    }

    public final Continuation create(Continuation continuation) {
        PaymentService paymentService = this.$paymentService;
        CreateOrderRes createOrderRes = this.$orderRequest;
        b b9 = this.$payCallback;
        PaymentClientHelper$realPay$1$onPurchasesUpdated$1$1 paymentClientHelper$realPay$1$onPurchasesUpdated$1$1 = new PaymentClientHelper$realPay$1$onPurchasesUpdated$1$1(paymentService, createOrderRes, b9, continuation);
        return paymentClientHelper$realPay$1$onPurchasesUpdated$1$1;
    }

    public final Object invoke(Continuation continuation) {
        continuation = (PaymentClientHelper$realPay$1$onPurchasesUpdated$1$1)this.create(continuation);
        Unit unit = Unit.a;
        return ((PaymentClientHelper$realPay$1$onPurchasesUpdated$1$1)continuation).invokeSuspend(unit);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.$paymentService;
            object2 = this.$orderRequest.getTradingOrderId();
            this.label = n9;
            object = ((PaymentService)object).e((String)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        object = (BaseDto)object;
        object3 = null;
        if (object != null) {
            object2 = ((BaseDto)object).getCode();
        } else {
            n8 = 0;
            object2 = null;
        }
        Object object4 = "0";
        n8 = Intrinsics.c(object2, object4) ? 1 : 0;
        if (n8 != 0) {
            object3 = d.a;
            object2 = PaymentClientHelper.a(PaymentClientHelper.a);
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object2);
            ((StringBuilder)object4).append(" --> realPay() --> paynicorn \u53d1\u8d27\u6210\u529f");
            object2 = ((StringBuilder)object4).toString();
            ((d)object3).a((String)object2);
            object3 = this.$payCallback;
            n8 = 0;
            object2 = null;
            object3.b(false);
            object3 = this.$payCallback;
            object4 = (CheckPaymentBean)((BaseDto)object).getData();
            if (object4 != null && (object4 = ((CheckPaymentBean)object4).getAddCoin()) != null) {
                n8 = Integer.parseInt((String)object4);
            }
            if ((object = (CheckPaymentBean)((BaseDto)object).getData()) == null || (object = ((CheckPaymentBean)object).getBalanceCoin()) == null) {
                object = "";
            }
            object4 = this.$orderRequest.getTradingOrderId();
            object3.c(n8, (String)object, (String)object4);
            return Unit.a;
        }
        object2 = d.a;
        object4 = PaymentClientHelper.a(PaymentClientHelper.a);
        String string2 = object != null ? ((BaseDto)object).getCode() : null;
        String string3 = object != null ? ((BaseDto)object).getMsg() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append(" --> realPay() --> orderCheckResult?.code = ");
        stringBuilder.append(string2);
        stringBuilder.append(" -- orderCheckResult?.msg = ");
        stringBuilder.append(string3);
        stringBuilder.append(" -- \u63a5\u53e3\u8bf7\u6c42\u5931\u8d25");
        object4 = stringBuilder.toString();
        ((d)object2).b((String)object4);
        if (object != null) {
            object3 = ((BaseDto)object).getMsg();
        }
        object2 = new Exception((String)object3);
        throw object2;
    }
}

