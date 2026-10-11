package com.transsion.moviedetail.preload;

import androidx.lifecycle.b0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import qm.b;
import qy.a;
import zg.c;

/* compiled from: source */
public final class MovieDetailResourcesSeasonLoader extends b {

    /* renamed from: f  reason: collision with root package name */
    private String f56189f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f56190g = LazyKt.b(new e());

    public MovieDetailResourcesSeasonLoader(String str) {
        Intrinsics.h(str, "subjectId");
        this.f56189f = str;
    }

    /* access modifiers changed from: private */
    public final a m() {
        return (a) this.f56190g.getValue();
    }

    /* access modifiers changed from: private */
    public static final a o() {
        return (a) c.f2522e.a().h(a.class);
    }

    public void h(b0 b0Var) {
        j(k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new MovieDetailResourcesSeasonLoader$loadDataFromService$1(this, (Continuation<? super MovieDetailResourcesSeasonLoader$loadDataFromService$1>) null), 3, (Object) null));
    }

    public final String n() {
        return this.f56189f;
    }

    public final void p(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f56189f = str;
    }
}
