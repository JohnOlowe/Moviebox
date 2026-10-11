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
public final class VideoImmersiveDataLoaderV2 extends b {

    /* renamed from: f  reason: collision with root package name */
    private String f58681f;

    /* renamed from: g  reason: collision with root package name */
    private String f58682g;

    /* renamed from: h  reason: collision with root package name */
    private String f58683h;

    /* renamed from: i  reason: collision with root package name */
    private int f58684i;

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f58685j;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VideoImmersiveDataLoaderV2(String str, String str2, String str3, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i12 & 2) != 0 ? "0" : str2, (i12 & 4) != 0 ? "1" : str3, (i12 & 8) != 0 ? 8 : i11);
    }

    /* access modifiers changed from: private */
    public final xo.b q() {
        return (xo.b) this.f58685j.getValue();
    }

    /* access modifiers changed from: private */
    public static final xo.b r() {
        return (xo.b) c.f2522e.a().h(xo.b.class);
    }

    public void h(b0 b0Var) {
        j(k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new VideoImmersiveDataLoaderV2$loadDataFromService$1(this, (Continuation<? super VideoImmersiveDataLoaderV2$loadDataFromService$1>) null), 3, (Object) null));
    }

    public final String m() {
        return this.f58683h;
    }

    public final String n() {
        return this.f58681f;
    }

    public final int o() {
        return this.f58684i;
    }

    public final String p() {
        return this.f58682g;
    }

    public final void s(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f58683h = str;
    }

    public final void t(int i11) {
        this.f58684i = i11;
    }

    public final void u(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f58682g = str;
    }

    public VideoImmersiveDataLoaderV2(String str, String str2, String str3, int i11) {
        Intrinsics.h(str2, "postId");
        Intrinsics.h(str3, "page");
        this.f58681f = str;
        this.f58682g = str2;
        this.f58683h = str3;
        this.f58684i = i11;
        this.f58685j = LazyKt.b(new d());
    }
}
