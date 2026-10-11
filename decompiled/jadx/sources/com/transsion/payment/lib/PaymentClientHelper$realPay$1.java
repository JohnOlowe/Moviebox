package com.transsion.payment.lib;

import com.tn.tranpay.a;
import com.tn.tranpay.b;
import com.tn.tranpay.c;
import com.tn.tranpay.d;
import com.transsion.payment.lib.bean.CreateOrderRes;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class PaymentClientHelper$realPay$1 implements d {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ b f56661a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ CreateOrderRes f56662b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ PaymentService f56663c;

    PaymentClientHelper$realPay$1(b bVar, CreateOrderRes createOrderRes, PaymentService paymentService) {
        this.f56661a = bVar;
        this.f56662b = createOrderRes;
        this.f56663c = paymentService;
    }

    public void a(b bVar, c cVar) {
        Intrinsics.h(bVar, "result");
        d dVar = d.f56668a;
        dVar.a("onPurchasesUpdated " + bVar + ", " + cVar);
        if (!a.f33312a.a(bVar.b()) || cVar == null) {
            PaymentClientHelper paymentClientHelper = PaymentClientHelper.f56658a;
            String a11 = paymentClientHelper.b();
            dVar.b(a11 + " --> realPay() --> paynicorn result is cancel");
            this.f56661a.b(false);
            int b11 = bVar.b();
            if (b11 == 1) {
                this.f56661a.a(1002, bVar.a(), false, this.f56662b.getTradingOrderId());
            } else if (b11 != 4) {
                this.f56661a.a(1004, "observe() --> 支付失败", false, this.f56662b.getTradingOrderId());
            } else {
                String a12 = paymentClientHelper.b();
                dVar.a(a12 + " --> processing--> paynicorn result --> 轮询Paynicorn支付结果 ....");
                this.f56661a.a(1003, "orderCheck4Paynicorn() --> code = 400 -- 支付未完成", false, this.f56662b.getTradingOrderId());
            }
        } else {
            String a13 = PaymentClientHelper.f56658a.b();
            dVar.a(a13 + " --> realPay() --> paynicorn result --> 轮询Paynicorn支付结果 ....");
            this.f56661a.b(true);
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PaymentClientHelper$realPay$1$onPurchasesUpdated$1(this.f56661a, this.f56662b, this.f56663c, (Continuation<? super PaymentClientHelper$realPay$1$onPurchasesUpdated$1>) null), 3, (Object) null);
        }
    }
}
