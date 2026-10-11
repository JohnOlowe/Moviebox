/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import bh.a;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.tn.tranpay.BillingParams;
import com.tn.tranpay.TranPay;
import com.tn.tranpay.TranPayClient;
import com.tn.tranpay.logger.LogLevel;
import com.tn.tranpay.logger.LoggerPlugin;
import com.transsion.payment.lib.PayLoggerPlugin;
import com.transsion.payment.lib.PaymentClientHelper$a;
import com.transsion.payment.lib.PaymentClientHelper$realPay$1;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.b$a;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.bean.PrePayInfo;
import com.transsion.payment.lib.c;
import com.transsion.payment.lib.d;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class PaymentClientHelper {
    public static final PaymentClientHelper a;

    static {
        PaymentClientHelper paymentClientHelper;
        a = paymentClientHelper = new PaymentClientHelper();
    }

    private PaymentClientHelper() {
    }

    public static final /* synthetic */ String a(PaymentClientHelper paymentClientHelper) {
        return paymentClientHelper.b();
    }

    private final String b() {
        String string2 = PaymentClientHelper.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void c() {
        Object object;
        String string2;
        Object object2;
        Object object3 = bh.a.a.c();
        Object object4 = null;
        Object object5 = "toUpperCase(...)";
        if (object3 != null && (object3 = ((MMKV)object3).getString((String)(object2 = "custom_local_iso"), string2 = "")) != null) {
            object2 = Locale.ROOT;
            object3 = ((String)object3).toUpperCase((Locale)object2);
            Intrinsics.g(object3, (String)object5);
        } else {
            object3 = null;
        }
        boolean bl = TextUtils.isEmpty((CharSequence)object3);
        if (bl) {
            object3 = ih.b.a.g();
            if (object3 != null) {
                object4 = Locale.ROOT;
                object4 = ((String)object3).toUpperCase((Locale)object4);
                Intrinsics.g(object4, (String)object5);
            }
            object = object4;
        } else {
            object = object3;
        }
        object3 = yg.b.a;
        object4 = Utils.a();
        object5 = "getApp(...)";
        Intrinsics.g(object4, (String)object5);
        object3 = ((yg.b$a)object3).e((Context)object4);
        if (object3 == null) {
            object3 = "gp";
        }
        Object object6 = object3;
        object3 = TranPay.a;
        object2 = Utils.a();
        Intrinsics.g(object2, (String)object5);
        String string3 = c.a.b();
        LogLevel logLevel = LogLevel.DEBUG;
        object5 = object3;
        TranPay.c((TranPay)object3, (Application)object2, "3100484", string3, (String)object6, logLevel, false, false, (String)object, null, 320, null);
        object4 = new PayLoggerPlugin();
        ((TranPay)object3).a((LoggerPlugin)object4);
    }

    public final void d(AppCompatActivity appCompatActivity, CreateOrderRes createOrderRes, b b9, PaymentService paymentService) {
        boolean bl;
        Object object = appCompatActivity;
        Object object2 = createOrderRes;
        Object object3 = b9;
        PaymentService paymentService2 = paymentService;
        Intrinsics.h(appCompatActivity, "activity");
        Intrinsics.h(createOrderRes, "orderRequest");
        Intrinsics.h(b9, "payCallback");
        Intrinsics.h(paymentService, "paymentService");
        Object object4 = d.a;
        Object object5 = this.b();
        Object object6 = new StringBuilder();
        ((StringBuilder)object6).append((String)object5);
        ((StringBuilder)object6).append(" --> requestPay() --> \u8bf7\u6c42\u5230\u6570\u636e --> realPay() --> \u6253\u5f00\u7aef\u5185WebView --> \u5c55\u793a\u6536\u94f6\u53f0");
        object5 = ((StringBuilder)object6).toString();
        ((d)object4).a((String)object5);
        object4 = createOrderRes.getPrePayInfo();
        if (object4 != null) {
            object5 = ((PrePayInfo)object4).getOrderId();
        } else {
            bl = false;
            object5 = null;
        }
        if (object5 != null && (object5 = ((PrePayInfo)object4).getDescription()) != null) {
            bl = false;
            object5 = null;
            object3.b(false);
            object6 = ((PrePayInfo)object4).getPrice();
            if (object6 == null) {
                object6 = "0";
            }
            CharSequence charSequence = object6;
            object6 = ((PrePayInfo)object4).getOrderId();
            Object object7 = "";
            Object object8 = object6 == null ? object7 : object6;
            object6 = ((PrePayInfo)object4).getDescription();
            Object object9 = object6 == null ? object7 : object6;
            String string2 = createOrderRes.getTxnId();
            String string3 = ((PrePayInfo)object4).getCurrency();
            object6 = ((PrePayInfo)object4).getReferenceNo();
            Object object10 = object6 == null ? object7 : object6;
            String string4 = ((PrePayInfo)object4).getMemo();
            if ((object4 = ((PrePayInfo)object4).getPayByLocalCurrency()) != null) {
                bl = (Boolean)object4;
            }
            object7 = object4;
            object4 = new BillingParams(string2, (String)charSequence, (String)object8, (String)object9, string3, (String)object10, string4, null, null, false, bl, 384, null);
            object5 = TranPayClient.a;
            object6 = new PaymentClientHelper$realPay$1((b)object3, (CreateOrderRes)object2, paymentService2);
            ((TranPayClient)object5).c((AppCompatActivity)object, (BillingParams)object4, (com.tn.tranpay.d)object6);
            return;
        }
        object2 = 1001;
        object = b9;
        object3 = "\u8ba2\u5355\u4fe1\u606f\u5f02\u5e38";
        b$a.a(b9, (Integer)object2, (String)object3, false, null, 8, null);
    }

    public final void e(AppCompatActivity appCompatActivity, CreateOrderRes createOrderRes, Function2 function2, Function0 function0) {
        Object object = appCompatActivity;
        Function2 function22 = function2;
        Function0 function02 = function0;
        Intrinsics.h(function2, "payFail");
        Intrinsics.h(function0, "orderCheck4Paynicorn");
        Object object2 = d.a;
        Object object3 = this.b();
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(" --> requestPay() --> \u8bf7\u6c42\u5230\u6570\u636e --> realPay() --> \u6253\u5f00\u7aef\u5185WebView --> \u5c55\u793a\u6536\u94f6\u53f0");
        object3 = ((StringBuilder)object4).toString();
        ((d)object2).a((String)object3);
        boolean bl = false;
        object2 = null;
        object3 = createOrderRes != null ? createOrderRes.getPrePayInfo() : null;
        if (object3 != null) {
            object2 = ((PrePayInfo)object3).getOrderId();
        }
        if (object2 != null && (object2 = ((PrePayInfo)object3).getDescription()) != null) {
            object2 = ((PrePayInfo)object3).getPrice();
            if (object2 == null) {
                object2 = "0";
            }
            Object object5 = object2;
            object2 = ((PrePayInfo)object3).getOrderId();
            object4 = "";
            Object object6 = object2 == null ? object4 : object2;
            object2 = ((PrePayInfo)object3).getDescription();
            Object object7 = object2 == null ? object4 : object2;
            String string2 = createOrderRes.getTxnId();
            String string3 = ((PrePayInfo)object3).getCurrency();
            String string4 = ((PrePayInfo)object3).getReferenceNo();
            String string5 = ((PrePayInfo)object3).getMemo();
            object2 = ((PrePayInfo)object3).getPayByLocalCurrency();
            if (object2 != null) {
                bl = (Boolean)object2;
            } else {
                bl = false;
                object2 = null;
            }
            int n8 = 384;
            object4 = object2;
            object2 = new BillingParams(string2, (String)object5, (String)object6, (String)object7, string3, string4, string5, null, null, false, bl, n8, null);
            if (object != null) {
                object3 = TranPayClient.a;
                object4 = new PaymentClientHelper$a(function22, function02);
                ((TranPayClient)object3).c((AppCompatActivity)object, (BillingParams)object2, (com.tn.tranpay.d)object4);
            }
            return;
        }
        object = 1001;
        function22.invoke(object, "realPay() --> \u6253\u5f00\u7aef\u5185WebView --> \u5c55\u793a\u6536\u94f6\u53f0 -- > activity == null");
    }
}

