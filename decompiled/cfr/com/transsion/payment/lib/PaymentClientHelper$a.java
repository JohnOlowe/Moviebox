/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import com.tn.tranpay.a;
import com.tn.tranpay.b;
import com.tn.tranpay.c;
import com.transsion.payment.lib.PaymentClientHelper;
import com.transsion.payment.lib.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class PaymentClientHelper$a
implements com.tn.tranpay.d {
    final /* synthetic */ Function2 a;
    final /* synthetic */ Function0 b;

    PaymentClientHelper$a(Function2 function2, Function0 function0) {
        this.a = function2;
        this.b = function0;
    }

    public void a(b object, c object2) {
        Intrinsics.h(object, "result");
        Object object3 = d.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("onPurchasesUpdated ");
        ((StringBuilder)object4).append(object);
        CharSequence charSequence = ", ";
        ((StringBuilder)object4).append((String)charSequence);
        ((StringBuilder)object4).append(object2);
        object4 = ((StringBuilder)object4).toString();
        ((d)object3).a((String)object4);
        object4 = com.tn.tranpay.a.a;
        int n8 = ((b)object).b();
        boolean n9 = ((a)object4).a(n8);
        if (n9 && object2 != null) {
            object = PaymentClientHelper.a(PaymentClientHelper.a);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(" --> observe() --> paynicorn result --> \u8f6e\u8be2Paynicorn\u652f\u4ed8\u7ed3\u679c ....");
            object = ((StringBuilder)object2).toString();
            ((d)object3).a((String)object);
            object = this.b;
            object.invoke();
        } else {
            object2 = PaymentClientHelper.a;
            object4 = PaymentClientHelper.a((PaymentClientHelper)object2);
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object4);
            ((StringBuilder)charSequence).append(" --> realPay() --> paynicorn result is cancel");
            object4 = ((StringBuilder)charSequence).toString();
            ((d)object3).b((String)object4);
            int n10 = ((b)object).b();
            int n11 = 1;
            if (n10 != n11) {
                int n12 = 4;
                if (n10 != n12) {
                    object = this.a;
                    int n13 = 1004;
                    object2 = n13;
                    object3 = "observe() --> \u652f\u4ed8\u5931\u8d25";
                    object.invoke(object2, object3);
                } else {
                    object = PaymentClientHelper.a((PaymentClientHelper)object2);
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append((String)object);
                    ((StringBuilder)object2).append(" --> processing--> paynicorn result --> \u8f6e\u8be2Paynicorn\u652f\u4ed8\u7ed3\u679c ....");
                    object = ((StringBuilder)object2).toString();
                    ((d)object3).a((String)object);
                    object = this.a;
                    int n13 = 1003;
                    object2 = n13;
                    object3 = "observe() --> \u652f\u4ed8\u8fdb\u884c\u4e2d";
                    object.invoke(object2, object3);
                }
            } else {
                object = this.a;
                int n14 = 1002;
                object2 = n14;
                object3 = "observe() --> \u53d6\u6d88\u652f\u4ed8";
                object.invoke(object2, object3);
            }
        }
    }
}

