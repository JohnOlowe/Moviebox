package com.transsion.payment.lib.strategy;

import android.app.Application;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.b0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.payment.lib.PaymentClientHelper;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.d;
import com.transsion.payment.lib.strategy.g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class PaynicornStrategy implements g {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final b0 f56704a = new b0();

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f56705b = LazyKt.b(new h());

    /* renamed from: c  reason: collision with root package name */
    private n0 f56706c = o0.a(y0.b());

    /* access modifiers changed from: private */
    public final PaymentService i() {
        return (PaymentService) this.f56705b.getValue();
    }

    /* access modifiers changed from: private */
    public static final PaymentService j() {
        return new PaymentService();
    }

    /* access modifiers changed from: private */
    public final void k(AppCompatActivity appCompatActivity, CreateOrderRes createOrderRes, b bVar) {
        PaymentClientHelper.f56658a.d(appCompatActivity, createOrderRes, bVar, i());
    }

    public void a(Boolean bool, b bVar, Function0 function0) {
        g();
    }

    public void b(AppCompatActivity appCompatActivity, CreateOrderReq createOrderReq, boolean z10, b bVar, Function1 function1) {
        Intrinsics.h(appCompatActivity, "activity");
        Intrinsics.h(createOrderReq, "orderRequest");
        Intrinsics.h(bVar, "payCallback");
        d dVar = d.f56668a;
        String h11 = h();
        dVar.a(h11 + " --> requestPay() --> 请求接口创建订单....");
        bVar.b(true);
        t1 unused = k.d(this.f56706c, (CoroutineContext) null, (CoroutineStart) null, new PaynicornStrategy$requestPay$1(this, createOrderReq, appCompatActivity, bVar, function1, (Continuation<? super PaynicornStrategy$requestPay$1>) null), 3, (Object) null);
    }

    public void g() {
        t1 unused = k.d(this.f56706c, (CoroutineContext) null, (CoroutineStart) null, new PaynicornStrategy$fetchSkuList$1(this, (Continuation<? super PaynicornStrategy$fetchSkuList$1>) null), 3, (Object) null);
    }

    public String h() {
        return g.a.a(this);
    }

    public void init(Application application) {
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
        PaymentClientHelper.f56658a.c();
    }
}
