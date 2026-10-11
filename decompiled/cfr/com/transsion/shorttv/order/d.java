/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import android.content.Context;
import com.tn.tranpay.BillingParams;
import com.tn.tranpay.TranPayClient;
import com.transsion.shorttv.order.PurchaseDialog;
import com.transsion.shorttv.order.b;
import com.transsion.shorttv.order.bean.CenterCreateTradingOrderRespEntity;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.bean.PrePayInfoBean;
import com.transsion.shorttv.order.c;
import com.transsion.shorttv.order.d$a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class d {
    public static final d a;

    static {
        d d9;
        a = d9 = new d();
    }

    private d() {
    }

    public static final /* synthetic */ String a(d d9) {
        return d9.b();
    }

    private final String b() {
        String string2 = d.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void c(Context context, CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity, Function2 function2, Function0 function0) {
        Object object;
        Object object2;
        Context context2 = context;
        Function2 function22 = function2;
        Function0 function02 = function0;
        Intrinsics.h(function2, "payFail");
        Intrinsics.h(function0, "orderCheck4Paynicorn");
        boolean bl = false;
        Object object3 = null;
        Object object4 = centerCreateTradingOrderRespEntity != null ? centerCreateTradingOrderRespEntity.getPrePayInfo() : null;
        if (object4 == null || (object2 = ((PrePayInfoBean)object4).getPrice()) == null || (object2 = ((Double)object2).toString()) == null) {
            object2 = "0";
        }
        Object object5 = object2;
        object2 = "";
        Object object6 = object4 != null && (object = ((PrePayInfoBean)object4).getOrderId()) != null ? object : object2;
        Object object7 = object4 != null && (object = ((PrePayInfoBean)object4).getDescription()) != null ? object : object2;
        Object object8 = centerCreateTradingOrderRespEntity != null && (object = centerCreateTradingOrderRespEntity.getTxnId()) != null ? object : object2;
        Object object9 = object4 != null ? (object2 = ((PrePayInfoBean)object4).getCurrency()) : null;
        Object object10 = object4 != null ? (object2 = ((PrePayInfoBean)object4).getReferenceNo()) : null;
        if (object4 != null) {
            object3 = ((PrePayInfoBean)object4).getMemo();
        }
        String string2 = object3;
        if (object4 != null && (object3 = ((PrePayInfoBean)object4).getPayByLocalCurrency()) != null) {
            bl = (Boolean)object3;
        } else {
            bl = false;
            object3 = null;
        }
        int n8 = 384;
        object = object3;
        object3 = new BillingParams((String)object8, (String)object5, (String)object6, (String)object7, (String)object9, (String)object10, string2, null, null, false, bl, n8, null);
        if (context2 != null) {
            object4 = TranPayClient.a;
            object2 = new d$a(function22, function02);
            ((TranPayClient)object4).b(context2, (BillingParams)object3, (com.tn.tranpay.d)object2);
        }
    }

    public final void d(Context object, CreatePaynicornOrderReqBean object2, b b9) {
        Object object3 = c.a;
        String string2 = this.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" -->  --> purchase() --> \u5f00\u59cb\u8d2d\u4e70\u6d41\u7a0b");
        string2 = stringBuilder.toString();
        ((c)object3).a(string2);
        if (object != null && object2 != null) {
            object3 = new PurchaseDialog();
            ((PurchaseDialog)object3).F0((CreatePaynicornOrderReqBean)object2).p0(b9).i0((Context)object, "PurchaseDialog");
            return;
        }
        if (b9 != null) {
            object = "-1";
            object2 = "context == null || orderReq == null";
            b9.a((String)object, (String)object2);
        }
    }
}

