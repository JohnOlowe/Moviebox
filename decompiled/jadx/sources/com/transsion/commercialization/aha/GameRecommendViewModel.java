package com.transsion.commercialization.aha;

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
import zg.c;

/* compiled from: source */
public final class GameRecommendViewModel extends t0 {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final b0 f52939a = new b0();

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f52940b = LazyKt.b(new h());
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f52941c;

    /* access modifiers changed from: private */
    public final String j() {
        String simpleName = GameRecommendViewModel.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final g k() {
        return (g) this.f52940b.getValue();
    }

    /* access modifiers changed from: private */
    public static final g l() {
        return (g) c.f2522e.a().h(g.class);
    }

    public final b0 h() {
        return this.f52939a;
    }

    public final void i() {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new GameRecommendViewModel$getAllGame$1(this, (Continuation<? super GameRecommendViewModel$getAllGame$1>) null), 2, (Object) null);
    }
}
