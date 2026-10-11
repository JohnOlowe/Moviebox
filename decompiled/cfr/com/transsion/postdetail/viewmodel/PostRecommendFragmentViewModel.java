/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.o;
import com.transsion.baselib.report.h;
import com.transsion.postdetail.viewmodel.ImmVideoRequestEntity;
import com.transsion.postdetail.viewmodel.PostRecommendFragmentViewModel$a;
import com.transsion.postdetail.viewmodel.PostRecommendFragmentViewModel$getImmVideoList$1$1;
import com.transsion.postdetail.viewmodel.l;
import com.transsion.postdetail.viewmodel.m;
import com.transsion.publish.R$string;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import okhttp3.RequestBody;
import uh.b;
import uh.b$a;
import zg.c;

public final class PostRecommendFragmentViewModel
extends t0 {
    public static final PostRecommendFragmentViewModel$a d;
    private final Lazy a;
    private final b0 b;
    private final Lazy c;

    static {
        PostRecommendFragmentViewModel$a postRecommendFragmentViewModel$a;
        d = postRecommendFragmentViewModel$a = new PostRecommendFragmentViewModel$a(null);
    }

    public PostRecommendFragmentViewModel() {
        Object object = new l();
        this.a = object = LazyKt.b((Function0)object);
        this.b = object = new b0();
        object = new m();
        this.c = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b0 b() {
        return PostRecommendFragmentViewModel.f();
    }

    public static /* synthetic */ xo.b c() {
        return PostRecommendFragmentViewModel.j();
    }

    public static final /* synthetic */ b0 d(PostRecommendFragmentViewModel postRecommendFragmentViewModel) {
        return postRecommendFragmentViewModel.b;
    }

    public static final /* synthetic */ xo.b e(PostRecommendFragmentViewModel postRecommendFragmentViewModel) {
        return postRecommendFragmentViewModel.i();
    }

    private static final b0 f() {
        b0 b02 = new b0();
        return b02;
    }

    private final xo.b i() {
        return (xo.b)this.a.getValue();
    }

    private static final xo.b j() {
        return (xo.b)zg.c.e.a().h(xo.b.class);
    }

    public final void g(String object, int n8, int n9, int n10) {
        Object object2 = "postId";
        Intrinsics.h(object, (String)object2);
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            return;
        }
        object2 = nh.m.a;
        bl = ((nh.m)object2).e();
        if (!bl) {
            object = uh.b.a;
            n8 = R$string.upload_no_network;
            ((b$a)object).d(n8);
            this.b.n(null);
            return;
        }
        object2 = new ImmVideoRequestEntity();
        Object object3 = String.valueOf(n9);
        ((ImmVideoRequestEntity)object2).setPage((String)object3);
        ((ImmVideoRequestEntity)object2).setPerPage(n10);
        object3 = yg.b.a.h();
        ((ImmVideoRequestEntity)object2).setSessionId((String)object3);
        object3 = h.a.c();
        String string2 = "";
        if (object3 == null || (object3 = ((Uri)object3).toString()) == null) {
            object3 = string2;
        }
        ((ImmVideoRequestEntity)object2).setDeepLink((String)object3);
        ((ImmVideoRequestEntity)object2).setUserPrefer(string2);
        object3 = wj.b.a.e();
        ((ImmVideoRequestEntity)object2).setLatest_events((Queue)object3);
        ((ImmVideoRequestEntity)object2).setPostId((String)object);
        ((ImmVideoRequestEntity)object2).setTabId(n8);
        object = bh.b.a;
        String string3 = o.j(object2);
        object3 = "toJson(...)";
        Intrinsics.g(string3, (String)object3);
        object = ((bh.b$a)object).a(string3);
        if (object != null) {
            n0 n02 = u0.a(this);
            PostRecommendFragmentViewModel$getImmVideoList$1$1 postRecommendFragmentViewModel$getImmVideoList$1$1 = new PostRecommendFragmentViewModel$getImmVideoList$1$1(this, (RequestBody)object, null);
            int n11 = 3;
            i.d(n02, null, null, postRecommendFragmentViewModel$getImmVideoList$1$1, n11, null);
        }
    }

    public final LiveData h() {
        return this.b;
    }
}

