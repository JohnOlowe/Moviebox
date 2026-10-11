/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import android.app.Application;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.b0;
import com.transsion.payment.lib.PaymentClientHelper;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.d;
import com.transsion.payment.lib.strategy.PaynicornStrategy$fetchSkuList$1;
import com.transsion.payment.lib.strategy.PaynicornStrategy$requestPay$1;
import com.transsion.payment.lib.strategy.g;
import com.transsion.payment.lib.strategy.g$a;
import com.transsion.payment.lib.strategy.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class PaynicornStrategy
implements g {
    private final b0 a;
    private final Lazy b;
    private n0 c;

    public PaynicornStrategy() {
        Object object = new b0();
        this.a = object;
        object = new h();
        this.b = object = LazyKt.b((Function0)object);
        this.c = object = o0.a(y0.b());
    }

    public static /* synthetic */ PaymentService c() {
        return PaynicornStrategy.j();
    }

    public static final /* synthetic */ PaymentService d(PaynicornStrategy paynicornStrategy) {
        return paynicornStrategy.i();
    }

    public static final /* synthetic */ b0 e(PaynicornStrategy paynicornStrategy) {
        return paynicornStrategy.a;
    }

    public static final /* synthetic */ void f(PaynicornStrategy paynicornStrategy, AppCompatActivity appCompatActivity, CreateOrderRes createOrderRes, b b9) {
        paynicornStrategy.k(appCompatActivity, createOrderRes, b9);
    }

    private final PaymentService i() {
        return (PaymentService)this.b.getValue();
    }

    private static final PaymentService j() {
        PaymentService paymentService = new PaymentService();
        return paymentService;
    }

    private final void k(AppCompatActivity appCompatActivity, CreateOrderRes createOrderRes, b b9) {
        PaymentClientHelper paymentClientHelper = PaymentClientHelper.a;
        PaymentService paymentService = this.i();
        paymentClientHelper.d(appCompatActivity, createOrderRes, b9, paymentService);
    }

    public void a(Boolean bl, b b9, Function0 function0) {
        this.g();
    }

    public void b(AppCompatActivity appCompatActivity, CreateOrderReq createOrderReq, boolean bl, b b9, Function1 function1) {
        Intrinsics.h(appCompatActivity, "activity");
        Intrinsics.h(createOrderReq, "orderRequest");
        Intrinsics.h(b9, "payCallback");
        Object object = d.a;
        Object object2 = this.h();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> requestPay() --> \u8bf7\u6c42\u63a5\u53e3\u521b\u5efa\u8ba2\u5355....");
        object2 = ((StringBuilder)object3).toString();
        ((d)object).a((String)object2);
        b9.b(true);
        object2 = this.c;
        object3 = object;
        object = new PaynicornStrategy$requestPay$1(this, createOrderReq, appCompatActivity, b9, function1, null);
        i.d((n0)object2, null, null, (Function2)object, 3, null);
    }

    public void g() {
        n0 n02 = this.c;
        PaynicornStrategy$fetchSkuList$1 paynicornStrategy$fetchSkuList$1 = new PaynicornStrategy$fetchSkuList$1(this, null);
        i.d(n02, null, null, paynicornStrategy$fetchSkuList$1, 3, null);
    }

    public String h() {
        return g$a.a(this);
    }

    public void init(Application application) {
        Intrinsics.h(application, "application");
        PaymentClientHelper.a.c();
    }
}

