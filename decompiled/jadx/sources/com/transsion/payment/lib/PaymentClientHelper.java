package com.transsion.payment.lib;

import android.app.Application;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.tn.tranpay.BillingParams;
import com.tn.tranpay.TranPay;
import com.tn.tranpay.TranPayClient;
import com.tn.tranpay.b;
import com.tn.tranpay.c;
import com.tn.tranpay.d;
import com.tn.tranpay.e;
import com.tn.tranpay.logger.LogLevel;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.bean.PrePayInfo;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import yg.b;

/* compiled from: source */
public final class PaymentClientHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final PaymentClientHelper f56658a = new PaymentClientHelper();

    /* compiled from: source */
    public static final class a implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function2 f56659a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function0 f56660b;

        a(Function2 function2, Function0 function0) {
            this.f56659a = function2;
            this.f56660b = function0;
        }

        public void a(b bVar, c cVar) {
            Intrinsics.h(bVar, "result");
            d dVar = d.f56668a;
            dVar.a("onPurchasesUpdated " + bVar + ", " + cVar);
            if (!com.tn.tranpay.a.f33312a.a(bVar.b()) || cVar == null) {
                PaymentClientHelper paymentClientHelper = PaymentClientHelper.f56658a;
                String a11 = paymentClientHelper.b();
                dVar.b(a11 + " --> realPay() --> paynicorn result is cancel");
                int b11 = bVar.b();
                if (b11 == 1) {
                    this.f56659a.invoke(1002, "observe() --> 取消支付");
                } else if (b11 != 4) {
                    this.f56659a.invoke(1004, "observe() --> 支付失败");
                } else {
                    String a12 = paymentClientHelper.b();
                    dVar.a(a12 + " --> processing--> paynicorn result --> 轮询Paynicorn支付结果 ....");
                    this.f56659a.invoke(1003, "observe() --> 支付进行中");
                }
            } else {
                String a13 = PaymentClientHelper.f56658a.b();
                dVar.a(a13 + " --> observe() --> paynicorn result --> 轮询Paynicorn支付结果 ....");
                this.f56660b.invoke();
            }
        }
    }

    private PaymentClientHelper() {
    }

    /* access modifiers changed from: private */
    public final String b() {
        String simpleName = PaymentClientHelper.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void c() {
        String str;
        String str2;
        String string;
        MMKV c11 = bh.a.f21717a.c();
        String str3 = null;
        if (c11 == null || (string = c11.getString("custom_local_iso", "")) == null) {
            str = null;
        } else {
            str = string.toUpperCase(Locale.ROOT);
            Intrinsics.g(str, "toUpperCase(...)");
        }
        if (TextUtils.isEmpty(str)) {
            String g11 = ih.b.f2362a.g();
            if (g11 != null) {
                str3 = g11.toUpperCase(Locale.ROOT);
                Intrinsics.g(str3, "toUpperCase(...)");
            }
            str2 = str3;
        } else {
            str2 = str;
        }
        b.a aVar = yg.b.f27678a;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        String e11 = aVar.e(a11);
        if (e11 == null) {
            e11 = "gp";
        }
        String str4 = e11;
        TranPay tranPay = TranPay.f33293a;
        Application a12 = Utils.a();
        Intrinsics.g(a12, "getApp(...)");
        TranPay.c(tranPay, a12, "3100484", c.f56665a.b(), str4, LogLevel.DEBUG, false, false, str2, (e) null, Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, (Object) null);
        tranPay.a(new PayLoggerPlugin());
    }

    public final void d(AppCompatActivity appCompatActivity, CreateOrderRes createOrderRes, b bVar, PaymentService paymentService) {
        String str;
        String str2;
        String str3;
        String str4;
        AppCompatActivity appCompatActivity2 = appCompatActivity;
        CreateOrderRes createOrderRes2 = createOrderRes;
        b bVar2 = bVar;
        PaymentService paymentService2 = paymentService;
        Intrinsics.h(appCompatActivity2, "activity");
        Intrinsics.h(createOrderRes2, "orderRequest");
        Intrinsics.h(bVar2, "payCallback");
        Intrinsics.h(paymentService2, "paymentService");
        d dVar = d.f56668a;
        String b11 = b();
        dVar.a(b11 + " --> requestPay() --> 请求到数据 --> realPay() --> 打开端内WebView --> 展示收银台");
        PrePayInfo prePayInfo = createOrderRes.getPrePayInfo();
        if (prePayInfo != null) {
            str = prePayInfo.getOrderId();
        } else {
            str = null;
        }
        if (str == null || prePayInfo.getDescription() == null) {
            b.a.a(bVar, 1001, "订单信息异常", false, (String) null, 8, (Object) null);
            return;
        }
        boolean z10 = false;
        bVar2.b(false);
        String price = prePayInfo.getPrice();
        if (price == null) {
            price = "0";
        }
        String str5 = price;
        String orderId = prePayInfo.getOrderId();
        if (orderId == null) {
            str2 = "";
        } else {
            str2 = orderId;
        }
        String description = prePayInfo.getDescription();
        if (description == null) {
            str3 = "";
        } else {
            str3 = description;
        }
        String txnId = createOrderRes.getTxnId();
        String currency = prePayInfo.getCurrency();
        String referenceNo = prePayInfo.getReferenceNo();
        if (referenceNo == null) {
            str4 = "";
        } else {
            str4 = referenceNo;
        }
        String memo = prePayInfo.getMemo();
        Boolean payByLocalCurrency = prePayInfo.getPayByLocalCurrency();
        if (payByLocalCurrency != null) {
            z10 = payByLocalCurrency.booleanValue();
        }
        TranPayClient.f33295a.c(appCompatActivity2, new BillingParams(txnId, str5, str2, str3, currency, str4, memo, (String) null, (String) null, false, z10, 384, (DefaultConstructorMarker) null), new PaymentClientHelper$realPay$1(bVar2, createOrderRes2, paymentService2));
    }

    public final void e(AppCompatActivity appCompatActivity, CreateOrderRes createOrderRes, Function2 function2, Function0 function0) {
        PrePayInfo prePayInfo;
        String str;
        String str2;
        boolean z10;
        AppCompatActivity appCompatActivity2 = appCompatActivity;
        Function2 function22 = function2;
        Function0 function02 = function0;
        Intrinsics.h(function22, "payFail");
        Intrinsics.h(function02, "orderCheck4Paynicorn");
        d.f56668a.a(b() + " --> requestPay() --> 请求到数据 --> realPay() --> 打开端内WebView --> 展示收银台");
        String str3 = null;
        if (createOrderRes != null) {
            prePayInfo = createOrderRes.getPrePayInfo();
        } else {
            prePayInfo = null;
        }
        if (prePayInfo != null) {
            str3 = prePayInfo.getOrderId();
        }
        if (str3 == null || prePayInfo.getDescription() == null) {
            function22.invoke(1001, "realPay() --> 打开端内WebView --> 展示收银台 -- > activity == null");
            return;
        }
        String price = prePayInfo.getPrice();
        if (price == null) {
            price = "0";
        }
        String str4 = price;
        String orderId = prePayInfo.getOrderId();
        if (orderId == null) {
            str = "";
        } else {
            str = orderId;
        }
        String description = prePayInfo.getDescription();
        if (description == null) {
            str2 = "";
        } else {
            str2 = description;
        }
        String txnId = createOrderRes.getTxnId();
        String currency = prePayInfo.getCurrency();
        String referenceNo = prePayInfo.getReferenceNo();
        String memo = prePayInfo.getMemo();
        Boolean payByLocalCurrency = prePayInfo.getPayByLocalCurrency();
        if (payByLocalCurrency != null) {
            z10 = payByLocalCurrency.booleanValue();
        } else {
            z10 = false;
        }
        BillingParams billingParams = new BillingParams(txnId, str4, str, str2, currency, referenceNo, memo, (String) null, (String) null, false, z10, 384, (DefaultConstructorMarker) null);
        if (appCompatActivity2 != null) {
            TranPayClient.f33295a.c(appCompatActivity2, billingParams, new a(function22, function02));
        }
    }
}
