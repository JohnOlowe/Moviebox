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
public final class MovieDetailDownloadListLoader extends b {

    /* renamed from: f  reason: collision with root package name */
    private String f56186f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f56187g = LazyKt.b(new c());

    public MovieDetailDownloadListLoader(String str) {
        Intrinsics.h(str, "subjectId");
        this.f56186f = str;
    }

    /* access modifiers changed from: private */
    public final a m() {
        return (a) this.f56187g.getValue();
    }

    /* access modifiers changed from: private */
    public static final a o() {
        return (a) c.f2522e.a().h(a.class);
    }

    public void h(b0 b0Var) {
        j(k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new MovieDetailDownloadListLoader$loadDataFromService$1(this, (Continuation<? super MovieDetailDownloadListLoader$loadDataFromService$1>) null), 3, (Object) null));
    }

    public final String n() {
        return this.f56186f;
    }

    public final void p(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f56186f = str;
    }
}
