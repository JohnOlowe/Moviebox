package com.transsion.shorttv.order;

import android.os.SystemClock;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.bean.HttpErrorBodyBean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class PayLoadingVM extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private int f65243a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public long f65244b = 3000;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public long f65245c = 3000;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final b0 f65246d = new b0();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final b0 f65247e = new b0();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final b0 f65248f = new b0();

    private final String k() {
        String simpleName = PayLoadingVM.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final void o(String str, String str2, String str3, String str4, boolean z10) {
        int i11 = this.f65243a;
        if (i11 >= 3) {
            this.f65248f.n(new HttpErrorBodyBean(str2, str, (String) null, 4, (DefaultConstructorMarker) null));
            return;
        }
        this.f65243a = i11 + 1;
        c cVar = c.f65252a;
        String k11 = k();
        int i12 = this.f65243a;
        cVar.a(k11 + " --> retry() --> code = " + str + " -- msg = " + str2 + " --> retryCount = " + i12);
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new PayLoadingVM$retry$1(this, SystemClock.elapsedRealtime(), str3, str4, z10, (Continuation<? super PayLoadingVM$retry$1>) null), 3, (Object) null);
    }

    public final void i(String str, String str2, boolean z10) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new PayLoadingVM$checkPayOrderId$1(str, str2, z10, this, (Continuation<? super PayLoadingVM$checkPayOrderId$1>) null), 3, (Object) null);
    }

    public final void j(CreatePaynicornOrderReqBean createPaynicornOrderReqBean) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new PayLoadingVM$createPayOrderId$1(createPaynicornOrderReqBean, this, (Continuation<? super PayLoadingVM$createPayOrderId$1>) null), 3, (Object) null);
    }

    public final b0 l() {
        return this.f65246d;
    }

    public final b0 m() {
        return this.f65247e;
    }

    public final b0 n() {
        return this.f65248f;
    }
}
