package com.transsion.play.detail.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import wn.a;
import zg.c;

/* compiled from: source */
public final class PlayDetailViewModel extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f56805a = LazyKt.a(LazyThreadSafetyMode.NONE, new a());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b0 f56806b = new b0();

    /* access modifiers changed from: private */
    public final a e() {
        return (a) this.f56805a.getValue();
    }

    /* access modifiers changed from: private */
    public static final a h() {
        return (a) c.f2522e.a().h(a.class);
    }

    public final void f(String str) {
        Intrinsics.h(str, "subjectId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new PlayDetailViewModel$getSubjectPostCount$1(this, str, (Continuation<? super PlayDetailViewModel$getSubjectPostCount$1>) null), 3, (Object) null);
    }

    public final b0 g() {
        return this.f56806b;
    }
}
