package com.transsion.postdetail.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import xo.a;
import zg.c;

/* compiled from: source */
public final class PostDetailCommentsFragmentViewModel extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f59095a = LazyKt.b(new c());

    /* renamed from: b  reason: collision with root package name */
    private final b0 f59096b = new b0();

    /* access modifiers changed from: private */
    public static final a d() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* access modifiers changed from: private */
    public final a f() {
        return (a) this.f59095a.getValue();
    }

    public final void e(String str, String str2, String str3, int i11) {
        Intrinsics.h(str, "postId");
        Intrinsics.h(str2, "rootCommentId");
        Intrinsics.h(str3, "page");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new PostDetailCommentsFragmentViewModel$getCommentList$1(this, str, str2, str3, i11, (Continuation<? super PostDetailCommentsFragmentViewModel$getCommentList$1>) null), 3, (Object) null);
    }

    public final b0 g() {
        return this.f59096b;
    }
}
