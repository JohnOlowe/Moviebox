package com.transsion.shorttv._channel.ui.viewmodel;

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
import nr.a;
import zg.c;

/* compiled from: source */
public final class ShortTvPlayListViewModel extends t0 {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final a f64849a = ((a) c.f2522e.a().h(a.class));

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f64850b = LazyKt.b(new f());

    /* renamed from: c  reason: collision with root package name */
    private int f64851c = 1;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f64852d = 8;

    /* access modifiers changed from: private */
    public static final b0 h() {
        return new b0();
    }

    public final int e() {
        return this.f64851c;
    }

    public final void f(String str, String str2, String str3, String str4, int i11) {
        Intrinsics.h(str, "label");
        Intrinsics.h(str2, "category");
        Intrinsics.h(str3, "recType");
        Intrinsics.h(str4, "topIds");
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new ShortTvPlayListViewModel$getPlayList$1(this, str, str2, str3, str4, i11, (Continuation<? super ShortTvPlayListViewModel$getPlayList$1>) null), 2, (Object) null);
    }

    public final b0 g() {
        return (b0) this.f64850b.getValue();
    }

    public final void i(int i11) {
        this.f64851c = i11;
    }
}
