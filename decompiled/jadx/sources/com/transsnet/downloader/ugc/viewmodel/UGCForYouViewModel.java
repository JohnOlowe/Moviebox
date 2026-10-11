package com.transsnet.downloader.ugc.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import sy.a;
import zg.c;

/* compiled from: source */
public final class UGCForYouViewModel extends t0 {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f71858a = UGCForYouViewModel.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f71859b = LazyKt.b(new c());

    /* renamed from: c  reason: collision with root package name */
    private String f71860c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final b0 f71861d = new b0();

    /* access modifiers changed from: private */
    public final a f() {
        return (a) this.f71859b.getValue();
    }

    /* access modifiers changed from: private */
    public static final a j() {
        return (a) c.f2522e.a().h(a.class);
    }

    public final void g(boolean z10) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCForYouViewModel$getUGCDownloadForYouList$1(z10, this, (Continuation<? super UGCForYouViewModel$getUGCDownloadForYouList$1>) null), 3, (Object) null);
    }

    public final b0 h() {
        return this.f71861d;
    }

    public final String i() {
        return this.f71860c;
    }

    public final void k(String str) {
        this.f71860c = str;
    }
}
