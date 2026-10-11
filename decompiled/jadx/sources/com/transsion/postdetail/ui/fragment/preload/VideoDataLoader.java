package com.transsion.postdetail.ui.fragment.preload;

import androidx.lifecycle.b0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import qm.b;
import zg.c;

/* compiled from: source */
public final class VideoDataLoader extends b {

    /* renamed from: f  reason: collision with root package name */
    private String f58675f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f58676g;

    public VideoDataLoader() {
        this((String) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public final xo.b n() {
        return (xo.b) this.f58676g.getValue();
    }

    /* access modifiers changed from: private */
    public static final xo.b o() {
        return (xo.b) c.f2522e.a().h(xo.b.class);
    }

    public void h(b0 b0Var) {
        j(k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new VideoDataLoader$loadDataFromService$1(this, (Continuation<? super VideoDataLoader$loadDataFromService$1>) null), 3, (Object) null));
    }

    public final String m() {
        return this.f58675f;
    }

    public final void p(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f58675f = str;
    }

    public VideoDataLoader(String str) {
        Intrinsics.h(str, "postId");
        this.f58675f = str;
        this.f58676g = LazyKt.b(new b());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VideoDataLoader(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str);
    }
}
