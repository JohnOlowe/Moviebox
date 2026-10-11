/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import com.tn.tranpay.a;
import com.tn.tranpay.c;
import com.transsion.payment.lib.PaymentClientHelper;
import com.transsion.payment.lib.PaymentClientHelper$realPay$1$onPurchasesUpdated$1;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.d;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class PaymentClientHelper$realPay$1
implements com.tn.tranpay.d {
    final /* synthetic */ b a;
    final /* synthetic */ CreateOrderRes b;
    final /* synthetic */ PaymentService c;

    PaymentClientHelper$realPay$1(b b9, CreateOrderRes createOrderRes, PaymentService paymentService) {
        this.a = b9;
        this.b = createOrderRes;
        this.c = paymentService;
    }

    public void a(com.tn.tranpay.b object, c object2) {
        Intrinsics.h(object, "result");
        Object object3 = d.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("onPurchasesUpdated ");
        ((StringBuilder)object4).append(object);
        String string2 = ", ";
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append(object2);
        object4 = ((StringBuilder)object4).toString();
        ((d)object3).a((String)object4);
        object4 = com.tn.tranpay.a.a;
        int n8 = ((com.tn.tranpay.b)object).b();
        boolean n9 = ((a)object4).a(n8);
        n8 = 1;
        if (n9 && object2 != null) {
            object = PaymentClientHelper.a(PaymentClientHelper.a);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(" --> realPay() --> paynicorn result --> \u8f6e\u8be2Paynicorn\u652f\u4ed8\u7ed3\u679c ....");
            object = ((StringBuilder)object2).toString();
            ((d)object3).a((String)object);
            this.a.b(n8 != 0);
            object3 = o0.a(y0.b());
            object = this.a;
            object2 = this.b;
            object4 = this.c;
            PaymentClientHelper$realPay$1$onPurchasesUpdated$1 stringBuilder = new PaymentClientHelper$realPay$1$onPurchasesUpdated$1((b)object, (CreateOrderRes)object2, (PaymentService)object4, null);
            i.d((n0)object3, null, null, stringBuilder, 3, null);
            return;
        }
        object2 = PaymentClientHelper.a;
        object4 = PaymentClientHelper.a((PaymentClientHelper)object2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append(" --> realPay() --> paynicorn result is cancel");
        object4 = stringBuilder.toString();
        ((d)object3).b((String)object4);
        object4 = this.a;
        stringBuilder = null;
        object4.b(false);
        int n10 = ((com.tn.tranpay.b)object).b();
        if (n10 != n8) {
            int n11 = 4;
            if (n10 != n11) {
                object = this.a;
                int n12 = 1004;
                object2 = n12;
                object3 = this.b.getTradingOrderId();
                object4 = "observe() --> \u652f\u4ed8\u5931\u8d25";
                object.a((Integer)object2, (String)object4, false, (String)object3);
            } else {
                object = PaymentClientHelper.a((PaymentClientHelper)object2);
                object2 = new StringBuilder();
                ((StringBuilder)object2).append((String)object);
                ((StringBuilder)object2).append(" --> processing--> paynicorn result --> \u8f6e\u8be2Paynicorn\u652f\u4ed8\u7ed3\u679c ....");
                object = ((StringBuilder)object2).toString();
                ((d)object3).a((String)object);
                object = this.a;
                int n12 = 1003;
                object2 = n12;
                object3 = this.b.getTradingOrderId();
                object4 = "orderCheck4Paynicorn() --> code = 400 -- \u652f\u4ed8\u672a\u5b8c\u6210";
                object.a((Integer)object2, (String)object4, false, (String)object3);
            }
        } else {
            object2 = this.a;
            int n13 = 1002;
            object3 = n13;
            object = ((com.tn.tranpay.b)object).a();
            object4 = this.b.getTradingOrderId();
            object2.a((Integer)object3, (String)object, false, (String)object4);
        }
    }
}

