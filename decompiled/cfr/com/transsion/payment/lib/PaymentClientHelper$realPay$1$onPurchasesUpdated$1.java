/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import com.transsion.payment.lib.PayUtils;
import com.transsion.payment.lib.PaymentClientHelper;
import com.transsion.payment.lib.PaymentClientHelper$realPay$1$onPurchasesUpdated$1$1;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.d;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PaymentClientHelper$realPay$1$onPurchasesUpdated$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ CreateOrderRes $orderRequest;
    final /* synthetic */ b $payCallback;
    final /* synthetic */ PaymentService $paymentService;
    int label;

    PaymentClientHelper$realPay$1$onPurchasesUpdated$1(b b9, CreateOrderRes createOrderRes, PaymentService paymentService, Continuation continuation) {
        this.$payCallback = b9;
        this.$orderRequest = createOrderRes;
        this.$paymentService = paymentService;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        b b9 = this.$payCallback;
        CreateOrderRes createOrderRes = this.$orderRequest;
        PaymentService paymentService = this.$paymentService;
        object = new PaymentClientHelper$realPay$1$onPurchasesUpdated$1(b9, createOrderRes, paymentService, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PaymentClientHelper$realPay$1$onPurchasesUpdated$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PaymentClientHelper$realPay$1$onPurchasesUpdated$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            try {
                ResultKt.b(object);
                return Unit.a;
            }
            catch (Exception exception2) {}
        } else {
            ResultKt.b(object);
            {
                PayUtils payUtils = PayUtils.a;
                object = this.$paymentService;
                CreateOrderRes createOrderRes = this.$orderRequest;
                b b9 = this.$payCallback;
                PaymentClientHelper$realPay$1$onPurchasesUpdated$1$1 paymentClientHelper$realPay$1$onPurchasesUpdated$1$1 = new PaymentClientHelper$realPay$1$onPurchasesUpdated$1$1((PaymentService)object, createOrderRes, b9, null);
                this.label = n9;
                long l8 = 0L;
                b9 = null;
                int n10 = 3;
                object = PayUtils.b(payUtils, l8, 0, paymentClientHelper$realPay$1$onPurchasesUpdated$1$1, this, n10, null);
                if (object != object2) return Unit.a;
                return object2;
            }
        }
        object2 = d.a;
        String string2 = PaymentClientHelper.a(PaymentClientHelper.a);
        Object object3 = exception2.getMessage();
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" --> realPay() --> handlePurchase \u53d1\u8d27\u8fdb\u884c\u4e2ding --> e = ");
        charSequence.append((String)object3);
        string2 = charSequence.toString();
        ((d)object2).b(string2);
        object2 = this.$payCallback;
        n8 = 0;
        string2 = null;
        object2.b(false);
        object2 = this.$payCallback;
        n9 = -30;
        object3 = Boxing.d(n9);
        String string3 = exception2.getMessage();
        charSequence = this.$orderRequest.getTradingOrderId();
        object2.a((Integer)object3, string3, false, (String)charSequence);
        return Unit.a;
    }
}

