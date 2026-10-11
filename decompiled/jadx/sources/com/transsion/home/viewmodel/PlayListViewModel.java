package com.transsion.home.viewmodel;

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
import ol.b;
import zg.c;

/* compiled from: source */
public final class PlayListViewModel extends t0 {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final b f54892a = ((b) c.f2522e.a().h(b.class));

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f54893b = LazyKt.b(new m());

    /* renamed from: c  reason: collision with root package name */
    private int f54894c = 1;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f54895d = 8;

    /* access modifiers changed from: private */
    public static final b0 h() {
        return new b0();
    }

    public final int e() {
        return this.f54894c;
    }

    public final void f(String str, String str2, String str3, String str4, int i11) {
        Intrinsics.h(str, "label");
        Intrinsics.h(str2, "category");
        Intrinsics.h(str3, "recType");
        Intrinsics.h(str4, "topIds");
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new PlayListViewModel$getPlayList$1(this, str, str2, str3, str4, i11, (Continuation<? super PlayListViewModel$getPlayList$1>) null), 2, (Object) null);
    }

    public final b0 g() {
        return (b0) this.f54893b.getValue();
    }

    public final void i(int i11) {
        this.f54894c = i11;
    }
}
