package com.transsion.room.viewmodel;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.PostRankType;
import com.transsion.moviedetailapi.p007enum.PostListSource;
import com.transsion.usercenter.profile.b;
import com.transsnet.flow.event.sync.event.PublishEvent;
import eq.a;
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
public final class RoomHotViewModel extends AbsSubjectListViewModel {

    /* renamed from: k  reason: collision with root package name */
    private int f60683k = 10;

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f60684l = LazyKt.a(LazyThreadSafetyMode.NONE, new j());

    /* renamed from: m  reason: collision with root package name */
    private String f60685m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public String f60686n = "0";

    /* renamed from: o  reason: collision with root package name */
    private final Lazy f60687o = LazyKt.b(new k());

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RoomHotViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public final b X() {
        return (b) this.f60687o.getValue();
    }

    /* access modifiers changed from: private */
    public final a Z() {
        return (a) this.f60684l.getValue();
    }

    private final void a0(String str) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomHotViewModel$loadNewSubject$1(this, str, (Continuation<? super RoomHotViewModel$loadNewSubject$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final b b0() {
        return (b) c.f2522e.a().h(b.class);
    }

    /* access modifiers changed from: private */
    public static final Unit c0(RoomHotViewModel roomHotViewModel, PublishEvent publishEvent) {
        Intrinsics.h(publishEvent, "it");
        roomHotViewModel.a0(publishEvent.getPostId());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final a d0() {
        return (a) c.f2522e.a().h(a.class);
    }

    public PostListSource A() {
        return PostListSource.ROOM;
    }

    public void E(boolean z10) {
        Y(this.f60685m, this.f60686n, W(), t().getValue(), z10);
    }

    public void F(Bundle bundle) {
        if (bundle != null) {
            this.f60685m = bundle.getString("subject_id");
            Serializable serializable = bundle.getSerializable("rank_type");
            Intrinsics.f(serializable, "null cannot be cast to non-null type com.transsion.moviedetailapi.PostRankType");
            M((PostRankType) serializable);
        }
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomHotViewModel$onCreate$$inlined$observeEvent$1(false, new l(this), (Continuation) null), 3, (Object) null);
    }

    public int W() {
        return this.f60683k;
    }

    public final void Y(String str, String str2, int i11, String str3, boolean z10) {
        Intrinsics.h(str2, "page");
        Intrinsics.h(str3, "sortType");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomHotViewModel$getPostSubject$1(this, str, str2, i11, str3, z10, (Continuation<? super RoomHotViewModel$getPostSubject$1>) null), 3, (Object) null);
    }

    public void e0(int i11) {
        this.f60683k = i11;
    }

    public String w(int i11) {
        if (i11 == PostRankType.POST_RANK_TYPE_NEW.ordinal()) {
            return "roomdetail_new";
        }
        return "roomdetail_hot";
    }
}
