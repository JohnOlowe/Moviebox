package com.transsion.member.history;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import vm.a;
import zg.c;

/* compiled from: source */
public final class PointsHistoryViewModel extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f55488a = LazyKt.b(new e());

    /* renamed from: b  reason: collision with root package name */
    private final b0 f55489b = new b0();

    /* access modifiers changed from: private */
    public final a f() {
        return (a) this.f55488a.getValue();
    }

    /* access modifiers changed from: private */
    public static final a g() {
        return (a) c.f2522e.a().h(a.class);
    }

    public final void d(String str) {
        Intrinsics.h(str, "page");
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new PointsHistoryViewModel$fetchHistory$1(this, str, (Continuation<? super PointsHistoryViewModel$fetchHistory$1>) null), 2, (Object) null);
    }

    public final b0 e() {
        return this.f55489b;
    }
}
