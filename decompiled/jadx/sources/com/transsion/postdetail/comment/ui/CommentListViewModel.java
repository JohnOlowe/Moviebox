package com.transsion.postdetail.comment.ui;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;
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
public final class CommentListViewModel extends b {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f57675b = LazyKt.b(new c());

    /* renamed from: c  reason: collision with root package name */
    private final b0 f57676c = new b0();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final List f57677d = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f57678e = "1";
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f57679f = 20;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f57680g = true;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CommentListViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final a j() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* access modifiers changed from: private */
    public final a l() {
        return (a) this.f57675b.getValue();
    }

    public final void k(boolean z10) {
        if (z10) {
            this.f57678e = "1";
            this.f57677d.clear();
            this.f57680g = true;
        }
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new CommentListViewModel$getCommentList$1(this, (Continuation<? super CommentListViewModel$getCommentList$1>) null), 3, (Object) null);
    }

    public final b0 m() {
        return this.f57676c;
    }

    public final boolean n() {
        return this.f57680g;
    }
}
