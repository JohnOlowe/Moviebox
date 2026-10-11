/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import android.os.SystemClock;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.shorttv.order.PayLoadingVM$checkPayOrderId$1;
import com.transsion.shorttv.order.PayLoadingVM$createPayOrderId$1;
import com.transsion.shorttv.order.PayLoadingVM$retry$1;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.bean.HttpErrorBodyBean;
import com.transsion.shorttv.order.c;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class PayLoadingVM
extends t0 {
    private int a;
    private long b;
    private long c;
    private final b0 d;
    private final b0 e;
    private final b0 f;

    public PayLoadingVM() {
        b0 b02;
        long l8;
        this.b = l8 = 3000L;
        this.c = l8;
        this.d = b02 = new b0();
        this.e = b02 = new b0();
        this.f = b02 = new b0();
    }

    public static final /* synthetic */ b0 b(PayLoadingVM payLoadingVM) {
        return payLoadingVM.d;
    }

    public static final /* synthetic */ long c(PayLoadingVM payLoadingVM) {
        return payLoadingVM.c;
    }

    public static final /* synthetic */ b0 d(PayLoadingVM payLoadingVM) {
        return payLoadingVM.e;
    }

    public static final /* synthetic */ long e(PayLoadingVM payLoadingVM) {
        return payLoadingVM.b;
    }

    public static final /* synthetic */ b0 f(PayLoadingVM payLoadingVM) {
        return payLoadingVM.f;
    }

    public static final /* synthetic */ void g(PayLoadingVM payLoadingVM, String string2, String string3, String string4, String string5, boolean bl) {
        payLoadingVM.o(string2, string3, string4, string5, bl);
    }

    public static final /* synthetic */ void h(PayLoadingVM payLoadingVM, long l8) {
        payLoadingVM.c = l8;
    }

    private final String k() {
        String string2 = PayLoadingVM.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final void o(String string2, String string3, String string4, String string5, boolean bl) {
        PayLoadingVM$retry$1 payLoadingVM$retry$1;
        int n8 = this.a;
        int n9 = 3;
        if (n8 >= n9) {
            HttpErrorBodyBean httpErrorBodyBean;
            b0 b02 = this.f;
            HttpErrorBodyBean httpErrorBodyBean2 = httpErrorBodyBean;
            String string6 = string2;
            httpErrorBodyBean = new HttpErrorBodyBean(string3, string2, null, 4, null);
            b02.n(httpErrorBodyBean);
            return;
        }
        this.a = ++n8;
        Object object = com.transsion.shorttv.order.c.a;
        Object object2 = this.k();
        int n10 = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> retry() --> code = ");
        object2 = string2;
        stringBuilder.append(string2);
        stringBuilder.append(" -- msg = ");
        object2 = string3;
        stringBuilder.append(string3);
        stringBuilder.append(" --> retryCount = ");
        stringBuilder.append(n10);
        object2 = stringBuilder.toString();
        ((c)object).a((String)object2);
        long l8 = SystemClock.elapsedRealtime();
        n0 n02 = u0.a(this);
        object = payLoadingVM$retry$1;
        object2 = this;
        payLoadingVM$retry$1 = new PayLoadingVM$retry$1(this, l8, string4, string5, bl, null);
        i.d(n02, null, null, payLoadingVM$retry$1, 3, null);
    }

    public final void i(String string2, String string3, boolean bl) {
        n0 n02 = u0.a(this);
        PayLoadingVM$checkPayOrderId$1 payLoadingVM$checkPayOrderId$1 = new PayLoadingVM$checkPayOrderId$1(string2, string3, bl, this, null);
        i.d(n02, null, null, payLoadingVM$checkPayOrderId$1, 3, null);
    }

    public final void j(CreatePaynicornOrderReqBean createPaynicornOrderReqBean) {
        n0 n02 = u0.a(this);
        PayLoadingVM$createPayOrderId$1 payLoadingVM$createPayOrderId$1 = new PayLoadingVM$createPayOrderId$1(createPaynicornOrderReqBean, this, null);
        i.d(n02, null, null, payLoadingVM$createPayOrderId$1, 3, null);
    }

    public final b0 l() {
        return this.d;
    }

    public final b0 m() {
        return this.e;
    }

    public final b0 n() {
        return this.f;
    }
}

