package com.transsion.shorttv.order;

import android.content.Context;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.tn.tranpay.BillingParams;
import com.tn.tranpay.TranPayClient;
import com.tn.tranpay.b;
import com.tn.tranpay.c;
import com.transsion.shorttv.order.bean.CenterCreateTradingOrderRespEntity;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.bean.PrePayInfoBean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f65253a = new d();

    /* compiled from: source */
    public static final class a implements com.tn.tranpay.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function2 f65254a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function0 f65255b;

        a(Function2 function2, Function0 function0) {
            this.f65254a = function2;
            this.f65255b = function0;
        }

        public void a(b bVar, c cVar) {
            Intrinsics.h(bVar, "result");
            c cVar2 = c.f65252a;
            d dVar = d.f65253a;
            String a11 = dVar.b();
            cVar2.a(a11 + " --> onPurchasesUpdated() --> result = " + bVar + " -- purchase = " + cVar);
            if (!com.tn.tranpay.a.f33312a.a(bVar.b()) || cVar == null) {
                String a12 = dVar.b();
                cVar2.b(a12 + " --> onPurchasesUpdated() --> paynicorn result is cancel");
                int b11 = bVar.b();
                if (b11 == 1) {
                    this.f65254a.invoke(1002, "onPurchasesUpdated() --> 取消支付");
                } else if (b11 != 4) {
                    this.f65254a.invoke(1004, "onPurchasesUpdated() --> 支付失败");
                } else {
                    String a13 = dVar.b();
                    cVar2.a(a13 + " --> onPurchasesUpdated() --> processing--> paynicorn result --> 轮询Paynicorn支付结果 ....");
                    this.f65254a.invoke(1003, "onPurchasesUpdated() --> 支付进行中");
                }
            } else {
                String a14 = dVar.b();
                cVar2.a(a14 + " --> onPurchasesUpdated() --> paynicorn result --> 轮询Paynicorn支付结果 ....");
                this.f65255b.invoke();
            }
        }
    }

    private d() {
    }

    /* access modifiers changed from: private */
    public final String b() {
        String simpleName = d.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void c(Context context, CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity, Function2 function2, Function0 function0) {
        PrePayInfoBean prePayInfoBean;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z10;
        Boolean payByLocalCurrency;
        String txnId;
        String description;
        String orderId;
        Double price;
        Context context2 = context;
        Function2 function22 = function2;
        Function0 function02 = function0;
        Intrinsics.h(function22, "payFail");
        Intrinsics.h(function02, "orderCheck4Paynicorn");
        String str7 = null;
        if (centerCreateTradingOrderRespEntity != null) {
            prePayInfoBean = centerCreateTradingOrderRespEntity.getPrePayInfo();
        } else {
            prePayInfoBean = null;
        }
        if (prePayInfoBean == null || (price = prePayInfoBean.getPrice()) == null || (str = price.toString()) == null) {
            str = "0";
        }
        String str8 = str;
        if (prePayInfoBean == null || (orderId = prePayInfoBean.getOrderId()) == null) {
            str2 = "";
        } else {
            str2 = orderId;
        }
        if (prePayInfoBean == null || (description = prePayInfoBean.getDescription()) == null) {
            str3 = "";
        } else {
            str3 = description;
        }
        if (centerCreateTradingOrderRespEntity == null || (txnId = centerCreateTradingOrderRespEntity.getTxnId()) == null) {
            str4 = "";
        } else {
            str4 = txnId;
        }
        if (prePayInfoBean != null) {
            str5 = prePayInfoBean.getCurrency();
        } else {
            str5 = null;
        }
        if (prePayInfoBean != null) {
            str6 = prePayInfoBean.getReferenceNo();
        } else {
            str6 = null;
        }
        if (prePayInfoBean != null) {
            str7 = prePayInfoBean.getMemo();
        }
        String str9 = str7;
        if (prePayInfoBean == null || (payByLocalCurrency = prePayInfoBean.getPayByLocalCurrency()) == null) {
            z10 = false;
        } else {
            z10 = payByLocalCurrency.booleanValue();
        }
        BillingParams billingParams = new BillingParams(str4, str8, str2, str3, str5, str6, str9, (String) null, (String) null, false, z10, 384, (DefaultConstructorMarker) null);
        if (context2 != null) {
            TranPayClient.f33295a.b(context2, billingParams, new a(function22, function02));
        }
    }

    public final void d(Context context, CreatePaynicornOrderReqBean createPaynicornOrderReqBean, b bVar) {
        c cVar = c.f65252a;
        String b11 = b();
        cVar.a(b11 + " -->  --> purchase() --> 开始购买流程");
        if (context != null && createPaynicornOrderReqBean != null) {
            new PurchaseDialog().F0(createPaynicornOrderReqBean).p0(bVar).i0(context, "PurchaseDialog");
        } else if (bVar != null) {
            bVar.a(TmcConstants.COLD_OPEN_TYPE, "context == null || orderReq == null");
        }
    }
}
