/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.postdetail.bean.CommentBody;
import com.transsion.postdetail.bean.CommentLikeBody;
import com.transsion.postdetail.viewmodel.CommentViewModel$a;
import com.transsion.postdetail.viewmodel.CommentViewModel$deleteComment$1;
import com.transsion.postdetail.viewmodel.CommentViewModel$getCommentList$1;
import com.transsion.postdetail.viewmodel.CommentViewModel$getSubCommentList$1;
import com.transsion.postdetail.viewmodel.CommentViewModel$likeComment$1;
import com.transsion.postdetail.viewmodel.CommentViewModel$postComment$1;
import com.transsion.postdetail.viewmodel.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a$a;
import zg.c;

public final class CommentViewModel
extends b {
    public static final CommentViewModel$a i;
    private final b0 b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final Lazy h;

    static {
        CommentViewModel$a commentViewModel$a;
        i = commentViewModel$a = new CommentViewModel$a(null);
    }

    public CommentViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object = new b0();
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = object = new b0();
        this.g = object = new b0();
        object = new a();
        this.h = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ xo.a c() {
        return CommentViewModel.f();
    }

    public static final /* synthetic */ xo.a d(CommentViewModel commentViewModel) {
        return commentViewModel.i();
    }

    public static final /* synthetic */ void e(CommentViewModel commentViewModel, String string2) {
        commentViewModel.r(string2);
    }

    private static final xo.a f() {
        return (xo.a)zg.c.e.a().h(xo.a.class);
    }

    private final xo.a i() {
        return (xo.a)this.h.getValue();
    }

    private final void r(String string2) {
        a$a.f(lg.a.a, "CommentViewModel", string2, false, 4, null);
    }

    public final void g(String string2, String string3) {
        Intrinsics.h(string2, "topicType");
        Intrinsics.h(string3, "commentId");
        n0 n02 = u0.a(this);
        CommentViewModel$deleteComment$1 commentViewModel$deleteComment$1 = new CommentViewModel$deleteComment$1(string2, this, string3, null);
        kotlinx.coroutines.i.d(n02, null, null, commentViewModel$deleteComment$1, 3, null);
    }

    public final void h(String object, String string2, String string3, String object2, int n8, String string4) {
        Intrinsics.h(object, "postId");
        Intrinsics.h(string2, "topicType");
        Intrinsics.h(string3, "rootCommentId");
        Intrinsics.h(object2, "page");
        Intrinsics.h(string4, "locCommentId");
        n0 n02 = u0.a(this);
        CommentViewModel$getCommentList$1 commentViewModel$getCommentList$1 = new CommentViewModel$getCommentList$1(this, (String)object, string2, string3, (String)object2, string4, n8, null);
        object = n02;
        object2 = commentViewModel$getCommentList$1;
        n8 = 3;
        kotlinx.coroutines.i.d(n02, null, null, commentViewModel$getCommentList$1, n8, null);
    }

    public final b0 j() {
        return this.f;
    }

    public final b0 k() {
        return this.c;
    }

    public final b0 l() {
        return this.d;
    }

    public final b0 m() {
        return this.e;
    }

    public final b0 n() {
        return this.b;
    }

    public final b0 o() {
        return this.g;
    }

    public final void p(qo.a a9, String string2, String string3, int n8) {
        Intrinsics.h(a9, "info");
        Intrinsics.h(string2, "topicType");
        Intrinsics.h(string3, "page");
        n0 n02 = u0.a(this);
        CommentViewModel$getSubCommentList$1 commentViewModel$getSubCommentList$1 = new CommentViewModel$getSubCommentList$1(this, a9, string2, string3, n8, null);
        kotlinx.coroutines.i.d(n02, null, null, commentViewModel$getSubCommentList$1, 3, null);
    }

    public final void q(CommentLikeBody commentLikeBody) {
        Intrinsics.h(commentLikeBody, "commentBody");
        n0 n02 = u0.a(this);
        CommentViewModel$likeComment$1 commentViewModel$likeComment$1 = new CommentViewModel$likeComment$1(commentLikeBody, this, null);
        kotlinx.coroutines.i.d(n02, null, null, commentViewModel$likeComment$1, 3, null);
    }

    public final void s(String string2, CommentBody commentBody) {
        Intrinsics.h(string2, "topicType");
        Intrinsics.h(commentBody, "commentBody");
        n0 n02 = u0.a(this);
        CommentViewModel$postComment$1 commentViewModel$postComment$1 = new CommentViewModel$postComment$1(commentBody, string2, this, null);
        kotlinx.coroutines.i.d(n02, null, null, commentViewModel$postComment$1, 3, null);
    }

    public final void t(String string2) {
        Intrinsics.h(string2, "commentId");
        this.g.q(string2);
    }
}

