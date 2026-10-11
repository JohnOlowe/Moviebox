package com.transsion.moviedetail.viewmodel;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.PostRankType;
import com.transsion.moviedetailapi.p007enum.PostListSource;
import com.transsion.moviedetailapi.p007enum.ProfileSubSource;
import com.transsion.usercenter.profile.b;
import com.transsnet.flow.event.sync.event.PublishEvent;
import fn.a;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import zg.c;

/* compiled from: source */
public final class HotViewModel extends AbsSubjectListViewModel {

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f56327k = LazyKt.a(LazyThreadSafetyMode.NONE, new a());

    /* renamed from: l  reason: collision with root package name */
    private String f56328l;

    /* renamed from: m  reason: collision with root package name */
    private String f56329m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public String f56330n = "0";

    /* renamed from: o  reason: collision with root package name */
    private int f56331o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public final b0 f56332p = new b0();

    /* renamed from: q  reason: collision with root package name */
    private final Lazy f56333q = LazyKt.b(new b());

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HotViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public final b Y() {
        return (b) this.f56333q.getValue();
    }

    private final void a0(String str, String str2, int i11, String str3, boolean z10) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new HotViewModel$getPostSubject$1(this, str, str2, i11, str3, z10, (Continuation<? super HotViewModel$getPostSubject$1>) null), 3, (Object) null);
    }

    public static /* synthetic */ void c0(HotViewModel hotViewModel, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = "1";
        }
        if ((i12 & 2) != 0) {
            i11 = 3;
        }
        hotViewModel.b0(str, i11);
    }

    /* access modifiers changed from: private */
    public final a e0() {
        return (a) this.f56327k.getValue();
    }

    private final void g0(String str) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new HotViewModel$loadNewSubject$1(this, str, (Continuation<? super HotViewModel$loadNewSubject$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final b h0() {
        return (b) c.f2522e.a().h(b.class);
    }

    /* access modifiers changed from: private */
    public static final Unit i0(HotViewModel hotViewModel, PublishEvent publishEvent) {
        Intrinsics.h(publishEvent, "it");
        hotViewModel.g0(publishEvent.getPostId());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final a j0() {
        return (a) c.f2522e.a().h(a.class);
    }

    public PostListSource A() {
        return PostListSource.SUBJECT;
    }

    public ProfileSubSource B() {
        return ProfileSubSource.COMMENTS;
    }

    public void E(boolean z10) {
        a0(this.f56328l, this.f56330n, X(), t().getValue(), z10);
    }

    public void F(Bundle bundle) {
        if (bundle != null) {
            this.f56328l = bundle.getString("subject_id");
            this.f56329m = bundle.getString("ops");
            Serializable serializable = bundle.getSerializable("rank_type");
            Intrinsics.f(serializable, "null cannot be cast to non-null type com.transsion.moviedetailapi.PostRankType");
            M((PostRankType) serializable);
        }
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new HotViewModel$onCreate$$inlined$observeEvent$1(false, new c(this), (Continuation) null), 3, (Object) null);
    }

    public int X() {
        return this.f56331o;
    }

    public final String Z() {
        return this.f56329m;
    }

    public final void b0(String str, int i11) {
        Intrinsics.h(str, "page");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new HotViewModel$getRecommendRooms$1(this, str, i11, (Continuation<? super HotViewModel$getRecommendRooms$1>) null), 3, (Object) null);
    }

    public final b0 d0() {
        return this.f56332p;
    }

    public final String f0() {
        return this.f56328l;
    }

    public void k0(int i11) {
        this.f56331o = i11;
    }

    public String w(int i11) {
        if (i11 == PostRankType.POST_RANK_TYPE_NEW.ordinal()) {
            return "subjectdetail_new";
        }
        return "subjectdetail_hot";
    }
}
