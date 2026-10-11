package com.transsion.payment.lib.strategy;

import android.os.SystemClock;
import com.android.billingclient.api.j;
import com.android.billingclient.api.n;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.d;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class GoogleStrategy$startConnectPlatform$1 implements j {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ GoogleStrategy f56700a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Function0 f56701b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ Boolean f56702c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ b f56703d;

    GoogleStrategy$startConnectPlatform$1(GoogleStrategy googleStrategy, Function0 function0, Boolean bool, b bVar) {
        this.f56700a = googleStrategy;
        this.f56701b = function0;
        this.f56702c = bool;
        this.f56703d = bVar;
    }

    public void a(n nVar) {
        Intrinsics.h(nVar, "billingResult");
        this.f56700a.f56692g = false;
        this.f56700a.f56693h = true;
        this.f56700a.f56690e = 0;
        if (nVar.b() == 0) {
            d.f56668a.a("content Billing response OK");
            this.f56700a.w();
            Function0 function0 = this.f56701b;
            if (function0 != null) {
                function0.invoke();
            }
            this.f56700a.C();
        } else if (this.f56700a.y().contains(Integer.valueOf(nVar.b()))) {
            d dVar = d.f56668a;
            int b11 = nVar.b();
            String a11 = nVar.a();
            dVar.c("connect error code " + b11 + " msg " + a11);
            long j11 = ((long) this.f56700a.f56691f) - (SystemClock.elapsedRealtime() - this.f56700a.A());
            if (!Intrinsics.c(this.f56702c, Boolean.TRUE)) {
                b bVar = this.f56703d;
                if (bVar != null) {
                    b.a.a(bVar, Integer.valueOf(nVar.b()), nVar.a(), false, (String) null, 8, (Object) null);
                }
            } else if (this.f56700a.f56690e > this.f56700a.f56689d) {
                b bVar2 = this.f56703d;
                if (bVar2 != null) {
                    b.a.a(bVar2, Integer.valueOf(nVar.b()), nVar.a(), false, (String) null, 8, (Object) null);
                }
            } else {
                t1 unused = k.d(this.f56700a.f56694i, (CoroutineContext) null, (CoroutineStart) null, new GoogleStrategy$startConnectPlatform$1$onBillingSetupFinished$1(this.f56700a, j11, this.f56701b, (Continuation<? super GoogleStrategy$startConnectPlatform$1$onBillingSetupFinished$1>) null), 3, (Object) null);
            }
        } else {
            b bVar3 = this.f56703d;
            if (bVar3 != null) {
                b.a.a(bVar3, Integer.valueOf(nVar.b()), nVar.a(), false, (String) null, 8, (Object) null);
            }
        }
    }

    public void b() {
        this.f56700a.f56692g = false;
        this.f56700a.f56693h = false;
        d.f56668a.c("content Service disconnected");
        long j11 = ((long) this.f56700a.f56691f) - (SystemClock.elapsedRealtime() - this.f56700a.A());
        t1 unused = k.d(this.f56700a.f56694i, (CoroutineContext) null, (CoroutineStart) null, new GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1(this.f56700a, j11, this.f56701b, (Continuation<? super GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1>) null), 3, (Object) null);
    }
}
