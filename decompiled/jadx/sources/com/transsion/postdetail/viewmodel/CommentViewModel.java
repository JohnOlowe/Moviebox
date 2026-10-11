package com.transsion.postdetail.viewmodel;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.postdetail.bean.CommentBody;
import com.transsion.postdetail.bean.CommentLikeBody;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import zg.c;

/* compiled from: source */
public final class CommentViewModel extends b {

    /* renamed from: i  reason: collision with root package name */
    public static final a f59074i = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final b0 f59075b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final b0 f59076c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f59077d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f59078e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f59079f = new b0();

    /* renamed from: g  reason: collision with root package name */
    private final b0 f59080g = new b0();

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f59081h = LazyKt.b(new a());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CommentViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final xo.a f() {
        return (xo.a) c.f2522e.a().h(xo.a.class);
    }

    /* access modifiers changed from: private */
    public final xo.a i() {
        return (xo.a) this.f59081h.getValue();
    }

    /* access modifiers changed from: private */
    public final void r(String str) {
        a.C0299a.f(lg.a.f27369a, "CommentViewModel", str, false, 4, (Object) null);
    }

    public final void g(String str, String str2) {
        Intrinsics.h(str, "topicType");
        Intrinsics.h(str2, "commentId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new CommentViewModel$deleteComment$1(str, this, str2, (Continuation<? super CommentViewModel$deleteComment$1>) null), 3, (Object) null);
    }

    public final void h(String str, String str2, String str3, String str4, int i11, String str5) {
        Intrinsics.h(str, "postId");
        Intrinsics.h(str2, "topicType");
        Intrinsics.h(str3, "rootCommentId");
        Intrinsics.h(str4, "page");
        String str6 = str5;
        Intrinsics.h(str6, "locCommentId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new CommentViewModel$getCommentList$1(this, str, str2, str3, str4, str6, i11, (Continuation<? super CommentViewModel$getCommentList$1>) null), 3, (Object) null);
    }

    public final b0 j() {
        return this.f59079f;
    }

    public final b0 k() {
        return this.f59076c;
    }

    public final b0 l() {
        return this.f59077d;
    }

    public final b0 m() {
        return this.f59078e;
    }

    public final b0 n() {
        return this.f59075b;
    }

    public final b0 o() {
        return this.f59080g;
    }

    public final void p(qo.a aVar, String str, String str2, int i11) {
        Intrinsics.h(aVar, "info");
        Intrinsics.h(str, "topicType");
        Intrinsics.h(str2, "page");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new CommentViewModel$getSubCommentList$1(this, aVar, str, str2, i11, (Continuation<? super CommentViewModel$getSubCommentList$1>) null), 3, (Object) null);
    }

    public final void q(CommentLikeBody commentLikeBody) {
        Intrinsics.h(commentLikeBody, "commentBody");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new CommentViewModel$likeComment$1(commentLikeBody, this, (Continuation<? super CommentViewModel$likeComment$1>) null), 3, (Object) null);
    }

    public final void s(String str, CommentBody commentBody) {
        Intrinsics.h(str, "topicType");
        Intrinsics.h(commentBody, "commentBody");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new CommentViewModel$postComment$1(commentBody, str, this, (Continuation<? super CommentViewModel$postComment$1>) null), 3, (Object) null);
    }

    public final void t(String str) {
        Intrinsics.h(str, "commentId");
        this.f59080g.q(str);
    }
}
