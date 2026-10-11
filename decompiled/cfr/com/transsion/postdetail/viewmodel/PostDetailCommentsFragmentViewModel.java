/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.postdetail.viewmodel.PostDetailCommentsFragmentViewModel$getCommentList$1;
import com.transsion.postdetail.viewmodel.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import xo.a;

public final class PostDetailCommentsFragmentViewModel
extends t0 {
    private final Lazy a;
    private final b0 b;

    public PostDetailCommentsFragmentViewModel() {
        Object object = new c();
        this.a = object = LazyKt.b((Function0)object);
        this.b = object = new b0();
    }

    public static /* synthetic */ a b() {
        return PostDetailCommentsFragmentViewModel.d();
    }

    public static final /* synthetic */ a c(PostDetailCommentsFragmentViewModel postDetailCommentsFragmentViewModel) {
        return postDetailCommentsFragmentViewModel.f();
    }

    private static final a d() {
        return (a)zg.c.e.a().h(a.class);
    }

    private final a f() {
        return (a)this.a.getValue();
    }

    public final void e(String string2, String string3, String string4, int n8) {
        Intrinsics.h(string2, "postId");
        Intrinsics.h(string3, "rootCommentId");
        Intrinsics.h(string4, "page");
        n0 n02 = u0.a(this);
        PostDetailCommentsFragmentViewModel$getCommentList$1 postDetailCommentsFragmentViewModel$getCommentList$1 = new PostDetailCommentsFragmentViewModel$getCommentList$1(this, string2, string3, string4, n8, null);
        i.d(n02, null, null, postDetailCommentsFragmentViewModel$getCommentList$1, 3, null);
    }

    public final b0 g() {
        return this.b;
    }
}

