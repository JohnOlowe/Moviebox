package com.transsion.postdetail.viewmodel;

import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import bh.b;
import com.blankj.utilcode.util.o;
import com.transsion.baselib.report.h;
import com.transsion.publish.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import nh.m;
import okhttp3.RequestBody;
import xo.b;
import zg.c;

/* compiled from: source */
public final class PostRecommendFragmentViewModel extends t0 {

    /* renamed from: d  reason: collision with root package name */
    public static final a f59111d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f59112a = LazyKt.b(new l());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b0 f59113b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f59114c = LazyKt.b(new m());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final b0 f() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public final b i() {
        return (b) this.f59112a.getValue();
    }

    /* access modifiers changed from: private */
    public static final b j() {
        return (b) c.f2522e.a().h(b.class);
    }

    public final void g(String str, int i11, int i12, int i13) {
        String str2;
        Intrinsics.h(str, "postId");
        if (!TextUtils.isEmpty(str)) {
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.upload_no_network);
                this.f59113b.n((Object) null);
                return;
            }
            ImmVideoRequestEntity immVideoRequestEntity = new ImmVideoRequestEntity();
            immVideoRequestEntity.setPage(String.valueOf(i12));
            immVideoRequestEntity.setPerPage(i13);
            immVideoRequestEntity.setSessionId(yg.b.f27678a.h());
            Uri c11 = h.f52571a.c();
            if (c11 == null || (str2 = c11.toString()) == null) {
                str2 = "";
            }
            immVideoRequestEntity.setDeepLink(str2);
            immVideoRequestEntity.setUserPrefer("");
            immVideoRequestEntity.setLatest_events(wj.b.f64003a.e());
            immVideoRequestEntity.setPostId(str);
            immVideoRequestEntity.setTabId(i11);
            b.a aVar = bh.b.f21719a;
            String j11 = o.j(immVideoRequestEntity);
            Intrinsics.g(j11, "toJson(...)");
            RequestBody a11 = aVar.a(j11);
            if (a11 != null) {
                t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new PostRecommendFragmentViewModel$getImmVideoList$1$1(this, a11, (Continuation<? super PostRecommendFragmentViewModel$getImmVideoList$1$1>) null), 3, (Object) null);
            }
        }
    }

    public final LiveData h() {
        return this.f59113b;
    }
}
