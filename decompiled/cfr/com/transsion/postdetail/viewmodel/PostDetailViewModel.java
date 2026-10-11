/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.preload.VideoDataLoader;
import com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoaderV2;
import com.transsion.postdetail.viewmodel.PostDetailViewModel$deletePost$1;
import com.transsion.postdetail.viewmodel.PostDetailViewModel$getImmVideoList$1;
import com.transsion.postdetail.viewmodel.PostDetailViewModel$getPostDetail$1;
import com.transsion.postdetail.viewmodel.PostDetailViewModel$like$1;
import com.transsion.postdetail.viewmodel.d;
import com.transsion.postdetail.viewmodel.e;
import com.transsion.postdetail.viewmodel.f;
import com.transsion.postdetail.viewmodel.g;
import com.transsion.postdetail.viewmodel.h;
import com.transsion.postdetail.viewmodel.i;
import com.transsion.postdetail.viewmodel.j;
import com.transsion.postdetail.viewmodel.k;
import kn.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import qm.b;
import zg.c;

public final class PostDetailViewModel
extends t0 {
    private final String a;
    private final Lazy b;
    private final Lazy c;
    private VideoDataLoader d;
    private VideoImmersiveDataLoaderV2 e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private final Lazy j;
    private final Lazy k;

    public PostDetailViewModel() {
        this.a = "PostDetailViewModel";
        Object object = new d();
        this.b = object = LazyKt.b((Function0)object);
        object = LazyThreadSafetyMode.NONE;
        e e9 = new e();
        object = LazyKt.a((LazyThreadSafetyMode)((Object)object), e9);
        this.c = object;
        object = new f();
        object = LazyKt.b((Function0)object);
        this.f = object;
        object = new g();
        object = LazyKt.b((Function0)object);
        this.g = object;
        object = new h();
        object = LazyKt.b((Function0)object);
        this.h = object;
        object = new i();
        object = LazyKt.b((Function0)object);
        this.i = object;
        object = new j();
        object = LazyKt.b((Function0)object);
        this.j = object;
        object = new k();
        object = LazyKt.b((Function0)object);
        this.k = object;
    }

    private final xo.b D() {
        return (xo.b)this.b.getValue();
    }

    private static final b0 E() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 H() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 I() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 J() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 K() {
        b0 b02 = new b0();
        return b02;
    }

    private static final xo.b L() {
        return (xo.b)zg.c.e.a().h(xo.b.class);
    }

    public static /* synthetic */ b0 b() {
        return PostDetailViewModel.H();
    }

    public static /* synthetic */ a c() {
        return PostDetailViewModel.p();
    }

    public static /* synthetic */ b0 d() {
        return PostDetailViewModel.q();
    }

    public static /* synthetic */ xo.b e() {
        return PostDetailViewModel.L();
    }

    public static /* synthetic */ b0 f() {
        return PostDetailViewModel.K();
    }

    public static /* synthetic */ b0 g() {
        return PostDetailViewModel.I();
    }

    public static /* synthetic */ b0 h() {
        return PostDetailViewModel.E();
    }

    public static /* synthetic */ b0 i() {
        return PostDetailViewModel.J();
    }

    public static final /* synthetic */ a j(PostDetailViewModel postDetailViewModel) {
        return postDetailViewModel.s();
    }

    public static final /* synthetic */ b0 k(PostDetailViewModel postDetailViewModel) {
        return postDetailViewModel.w();
    }

    public static final /* synthetic */ b0 l(PostDetailViewModel postDetailViewModel) {
        return postDetailViewModel.z();
    }

    public static final /* synthetic */ xo.b m(PostDetailViewModel postDetailViewModel) {
        return postDetailViewModel.D();
    }

    public static final /* synthetic */ String n(PostDetailViewModel postDetailViewModel) {
        return postDetailViewModel.a;
    }

    public static final /* synthetic */ VideoDataLoader o(PostDetailViewModel postDetailViewModel) {
        return postDetailViewModel.d;
    }

    private static final a p() {
        return (a)zg.c.e.a().h(a.class);
    }

    private static final b0 q() {
        b0 b02 = new b0();
        return b02;
    }

    private final a s() {
        return (a)this.c.getValue();
    }

    private final b0 w() {
        return (b0)this.h.getValue();
    }

    private final b0 z() {
        return (b0)this.f.getValue();
    }

    public final LiveData A() {
        return this.z();
    }

    public final PostSubjectBean B() {
        Object object = this.e;
        object = object != null ? (PostSubjectBean)((b)object).a() : null;
        return object;
    }

    public final b0 C() {
        return (b0)this.k.getValue();
    }

    public final void F(Integer iterator, String string2) {
        int n8;
        boolean bl;
        b b9;
        Object object;
        boolean bl2;
        Object object2;
        int n9;
        Object object3 = null;
        if (iterator != null) {
            n9 = ((Number)((Object)iterator)).intValue();
            object2 = qm.e.a;
            iterator = ((qm.e)object2).a(n9);
        } else {
            n9 = 0;
            iterator = null;
        }
        if (iterator != null) {
            block9: {
                object2 = iterator;
                object2 = ((Iterable)((Object)iterator)).iterator();
                while (bl2 = object2.hasNext()) {
                    object = object2.next();
                    b9 = object;
                    b9 = (b)object;
                    bl = b9 instanceof VideoDataLoader;
                    if (!bl) continue;
                    break block9;
                }
                bl2 = false;
                object = null;
            }
            object = (b)object;
        } else {
            bl2 = false;
            object = null;
        }
        object = (VideoDataLoader)object;
        if (object == null) {
            n8 = 1;
            object = new VideoDataLoader(null, n8, null);
        }
        this.d = object;
        if (iterator != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object = object2 = iterator.next();
                object = (b)object2;
                bl2 = object instanceof VideoImmersiveDataLoaderV2;
                if (!bl2) continue;
                object3 = object2;
                break;
            }
            object3 = (b)object3;
        }
        if ((object3 = (VideoImmersiveDataLoaderV2)object3) == null) {
            int n10 = 14;
            bl = false;
            b9 = null;
            object2 = object3;
            object = string2;
            object3 = new VideoImmersiveDataLoaderV2(string2, null, null, 0, n10, null);
        }
        this.e = object3;
    }

    public void G(String string2, int n8) {
        n0 n02 = u0.a(this);
        PostDetailViewModel$like$1 postDetailViewModel$like$1 = new PostDetailViewModel$like$1(string2, n8, this, null);
        kotlinx.coroutines.i.d(n02, null, null, postDetailViewModel$like$1, 3, null);
    }

    public final void r(String string2) {
        Intrinsics.h(string2, "postId");
        n0 n02 = u0.a(this);
        PostDetailViewModel$deletePost$1 postDetailViewModel$deletePost$1 = new PostDetailViewModel$deletePost$1(string2, this, null);
        kotlinx.coroutines.i.d(n02, null, null, postDetailViewModel$deletePost$1, 3, null);
    }

    public final b0 t() {
        return (b0)this.j.getValue();
    }

    public final void u(String object, int n8, String string2, int n9, boolean bl, int n10) {
        Intrinsics.h(object, "postId");
        Object object2 = "nextPage";
        Intrinsics.h(string2, (String)object2);
        if (!bl) {
            n0 n02 = u0.a(this);
            PostDetailViewModel$getImmVideoList$1 postDetailViewModel$getImmVideoList$1 = new PostDetailViewModel$getImmVideoList$1(this, (String)object, null);
            kotlinx.coroutines.i.d(n02, null, null, postDetailViewModel$getImmVideoList$1, 3, null);
            return;
        }
        object2 = this.e;
        if (object2 != null) {
            ((VideoImmersiveDataLoaderV2)object2).u((String)object);
        }
        if ((object = this.e) != null) {
            ((VideoImmersiveDataLoaderV2)object).s(string2);
        }
        if ((object = this.e) != null) {
            ((VideoImmersiveDataLoaderV2)object).t(n9);
        }
        if ((object = this.e) != null) {
            object2 = this.w();
            ((b)object).f((b0)object2);
        }
    }

    public final LiveData v() {
        return this.w();
    }

    public final void x(String string2) {
        String string3 = "postId";
        Intrinsics.h(string2, string3);
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            return;
        }
        n0 n02 = u0.a(this);
        PostDetailViewModel$getPostDetail$1 postDetailViewModel$getPostDetail$1 = new PostDetailViewModel$getPostDetail$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, postDetailViewModel$getPostDetail$1, 3, null);
    }

    public final b0 y() {
        return (b0)this.g.getValue();
    }
}

