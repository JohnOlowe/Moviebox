package com.transsion.postdetail.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.preload.VideoDataLoader;
import com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoaderV2;
import kn.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import xo.b;
import zg.c;

/* compiled from: source */
public final class PostDetailViewModel extends t0 {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f59098a = "PostDetailViewModel";

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f59099b = LazyKt.b(new d());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f59100c = LazyKt.a(LazyThreadSafetyMode.NONE, new e());
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public VideoDataLoader f59101d;

    /* renamed from: e  reason: collision with root package name */
    private VideoImmersiveDataLoaderV2 f59102e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f59103f = LazyKt.b(new f());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f59104g = LazyKt.b(new g());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f59105h = LazyKt.b(new h());

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f59106i = LazyKt.b(new i());

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f59107j = LazyKt.b(new j());

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f59108k = LazyKt.b(new k());

    /* access modifiers changed from: private */
    public final b D() {
        return (b) this.f59099b.getValue();
    }

    /* access modifiers changed from: private */
    public static final b0 E() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 H() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 I() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 J() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 K() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b L() {
        return (b) c.f2522e.a().h(b.class);
    }

    /* access modifiers changed from: private */
    public static final a p() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* access modifiers changed from: private */
    public static final b0 q() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public final a s() {
        return (a) this.f59100c.getValue();
    }

    /* access modifiers changed from: private */
    public final b0 w() {
        return (b0) this.f59105h.getValue();
    }

    /* access modifiers changed from: private */
    public final b0 z() {
        return (b0) this.f59103f.getValue();
    }

    public final LiveData A() {
        return z();
    }

    public final PostSubjectBean B() {
        VideoImmersiveDataLoaderV2 videoImmersiveDataLoaderV2 = this.f59102e;
        if (videoImmersiveDataLoaderV2 != null) {
            return (PostSubjectBean) videoImmersiveDataLoaderV2.a();
        }
        return null;
    }

    public final b0 C() {
        return (b0) this.f59108k.getValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: qm.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: qm.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: qm.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: qm.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: qm.b} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void F(java.lang.Integer r9, java.lang.String r10) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L_0x000e
            int r9 = r9.intValue()
            qm.e r1 = qm.e.f62997a
            java.util.List r9 = r1.a(r9)
            goto L_0x000f
        L_0x000e:
            r9 = r0
        L_0x000f:
            if (r9 == 0) goto L_0x002e
            r1 = r9
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x0018:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x002a
            java.lang.Object r2 = r1.next()
            r3 = r2
            qm.b r3 = (qm.b) r3
            boolean r3 = r3 instanceof com.transsion.postdetail.ui.fragment.preload.VideoDataLoader
            if (r3 == 0) goto L_0x0018
            goto L_0x002b
        L_0x002a:
            r2 = r0
        L_0x002b:
            qm.b r2 = (qm.b) r2
            goto L_0x002f
        L_0x002e:
            r2 = r0
        L_0x002f:
            com.transsion.postdetail.ui.fragment.preload.VideoDataLoader r2 = (com.transsion.postdetail.ui.fragment.preload.VideoDataLoader) r2
            if (r2 != 0) goto L_0x0039
            com.transsion.postdetail.ui.fragment.preload.VideoDataLoader r2 = new com.transsion.postdetail.ui.fragment.preload.VideoDataLoader
            r1 = 1
            r2.<init>(r0, r1, r0)
        L_0x0039:
            r8.f59101d = r2
            if (r9 == 0) goto L_0x0057
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L_0x0043:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L_0x0055
            java.lang.Object r1 = r9.next()
            r2 = r1
            qm.b r2 = (qm.b) r2
            boolean r2 = r2 instanceof com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoaderV2
            if (r2 == 0) goto L_0x0043
            r0 = r1
        L_0x0055:
            qm.b r0 = (qm.b) r0
        L_0x0057:
            com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoaderV2 r0 = (com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoaderV2) r0
            if (r0 != 0) goto L_0x0068
            com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoaderV2 r0 = new com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoaderV2
            r6 = 14
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r0
            r2 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
        L_0x0068:
            r8.f59102e = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.viewmodel.PostDetailViewModel.F(java.lang.Integer, java.lang.String):void");
    }

    public void G(String str, int i11) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new PostDetailViewModel$like$1(str, i11, this, (Continuation<? super PostDetailViewModel$like$1>) null), 3, (Object) null);
    }

    public final void r(String str) {
        Intrinsics.h(str, "postId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new PostDetailViewModel$deletePost$1(str, this, (Continuation<? super PostDetailViewModel$deletePost$1>) null), 3, (Object) null);
    }

    public final b0 t() {
        return (b0) this.f59107j.getValue();
    }

    public final void u(String str, int i11, String str2, int i12, boolean z10, int i13) {
        Intrinsics.h(str, "postId");
        Intrinsics.h(str2, "nextPage");
        if (!z10) {
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new PostDetailViewModel$getImmVideoList$1(this, str, (Continuation<? super PostDetailViewModel$getImmVideoList$1>) null), 3, (Object) null);
            return;
        }
        VideoImmersiveDataLoaderV2 videoImmersiveDataLoaderV2 = this.f59102e;
        if (videoImmersiveDataLoaderV2 != null) {
            videoImmersiveDataLoaderV2.u(str);
        }
        VideoImmersiveDataLoaderV2 videoImmersiveDataLoaderV22 = this.f59102e;
        if (videoImmersiveDataLoaderV22 != null) {
            videoImmersiveDataLoaderV22.s(str2);
        }
        VideoImmersiveDataLoaderV2 videoImmersiveDataLoaderV23 = this.f59102e;
        if (videoImmersiveDataLoaderV23 != null) {
            videoImmersiveDataLoaderV23.t(i12);
        }
        VideoImmersiveDataLoaderV2 videoImmersiveDataLoaderV24 = this.f59102e;
        if (videoImmersiveDataLoaderV24 != null) {
            videoImmersiveDataLoaderV24.f(w());
        }
    }

    public final LiveData v() {
        return w();
    }

    public final void x(String str) {
        Intrinsics.h(str, "postId");
        if (!TextUtils.isEmpty(str)) {
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new PostDetailViewModel$getPostDetail$1(this, str, (Continuation<? super PostDetailViewModel$getPostDetail$1>) null), 3, (Object) null);
        }
    }

    public final b0 y() {
        return (b0) this.f59104g.getValue();
    }
}
