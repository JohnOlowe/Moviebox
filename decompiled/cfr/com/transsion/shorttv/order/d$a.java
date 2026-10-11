/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import com.tn.tranpay.a;
import com.tn.tranpay.b;
import com.transsion.shorttv.order.c;
import com.transsion.shorttv.order.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class d$a
implements com.tn.tranpay.d {
    final /* synthetic */ Function2 a;
    final /* synthetic */ Function0 b;

    d$a(Function2 function2, Function0 function0) {
        this.a = function2;
        this.b = function0;
    }

    public void a(b object, com.tn.tranpay.c object2) {
        Intrinsics.h(object, "result");
        Object object3 = c.a;
        d d9 = d.a;
        Object object4 = d.a(d9);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append(" --> onPurchasesUpdated() --> result = ");
        stringBuilder.append(object);
        stringBuilder.append(" -- purchase = ");
        stringBuilder.append(object2);
        object4 = stringBuilder.toString();
        ((c)object3).a((String)object4);
        object4 = com.tn.tranpay.a.a;
        int n8 = ((b)object).b();
        boolean bl = ((a)object4).a(n8);
        if (bl && object2 != null) {
            object = d.a(d9);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(" --> onPurchasesUpdated() --> paynicorn result --> \u8f6e\u8be2Paynicorn\u652f\u4ed8\u7ed3\u679c ....");
            object = ((StringBuilder)object2).toString();
            ((c)object3).a((String)object);
            object = this.b;
            object.invoke();
        } else {
            object2 = d.a(d9);
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object2);
            ((StringBuilder)object4).append(" --> onPurchasesUpdated() --> paynicorn result is cancel");
            object2 = ((StringBuilder)object4).toString();
            ((c)object3).b((String)object2);
            int n9 = ((b)object).b();
            int n10 = 1;
            if (n9 != n10) {
                n10 = 4;
                if (n9 != n10) {
                    object = this.a;
                    n10 = 1004;
                    object2 = n10;
                    object3 = "onPurchasesUpdated() --> \u652f\u4ed8\u5931\u8d25";
                    object.invoke(object2, object3);
                } else {
                    object = d.a(d9);
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append((String)object);
                    ((StringBuilder)object2).append(" --> onPurchasesUpdated() --> processing--> paynicorn result --> \u8f6e\u8be2Paynicorn\u652f\u4ed8\u7ed3\u679c ....");
                    object = ((StringBuilder)object2).toString();
                    ((c)object3).a((String)object);
                    object = this.a;
                    n10 = 1003;
                    object2 = n10;
                    object3 = "onPurchasesUpdated() --> \u652f\u4ed8\u8fdb\u884c\u4e2d";
                    object.invoke(object2, object3);
                }
            } else {
                object = this.a;
                n10 = 1002;
                object2 = n10;
                object3 = "onPurchasesUpdated() --> \u53d6\u6d88\u652f\u4ed8";
                object.invoke(object2, object3);
            }
        }
    }
}

