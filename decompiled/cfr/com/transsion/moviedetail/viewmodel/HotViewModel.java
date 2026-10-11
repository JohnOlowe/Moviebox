/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import android.app.Application;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.moviedetail.viewmodel.HotViewModel$getPostSubject$1;
import com.transsion.moviedetail.viewmodel.HotViewModel$getRecommendRooms$1;
import com.transsion.moviedetail.viewmodel.HotViewModel$loadNewSubject$1;
import com.transsion.moviedetail.viewmodel.HotViewModel$onCreate$$inlined$observeEvent$1;
import com.transsion.moviedetail.viewmodel.a;
import com.transsion.moviedetail.viewmodel.c;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.PostRankType;
import com.transsion.moviedetailapi.enum.PostListSource;
import com.transsion.moviedetailapi.enum.ProfileSubSource;
import com.transsion.usercenter.profile.b;
import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class HotViewModel
extends AbsSubjectListViewModel {
    private final Lazy k;
    private String l;
    private String m;
    private String n;
    private int o;
    private final b0 p;
    private final Lazy q;

    public HotViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = LazyThreadSafetyMode.NONE;
        a a9 = new a();
        object = LazyKt.a((LazyThreadSafetyMode)((Object)object), a9);
        this.k = object;
        this.n = "0";
        super();
        this.p = object;
        super();
        object = LazyKt.b((Function0)object);
        this.q = object;
    }

    public static /* synthetic */ b O() {
        return HotViewModel.h0();
    }

    public static /* synthetic */ Unit P(HotViewModel hotViewModel, PublishEvent publishEvent) {
        return HotViewModel.i0(hotViewModel, publishEvent);
    }

    public static /* synthetic */ fn.a Q() {
        return HotViewModel.j0();
    }

    public static final /* synthetic */ b0 R(HotViewModel hotViewModel) {
        return hotViewModel.o();
    }

    public static final /* synthetic */ b S(HotViewModel hotViewModel) {
        return hotViewModel.Y();
    }

    public static final /* synthetic */ b0 T(HotViewModel hotViewModel) {
        return hotViewModel.y();
    }

    public static final /* synthetic */ b0 U(HotViewModel hotViewModel) {
        return hotViewModel.p;
    }

    public static final /* synthetic */ fn.a V(HotViewModel hotViewModel) {
        return hotViewModel.e0();
    }

    public static final /* synthetic */ void W(HotViewModel hotViewModel, String string2) {
        hotViewModel.n = string2;
    }

    private final b Y() {
        return (b)this.q.getValue();
    }

    private final void a0(String string2, String string3, int n8, String string4, boolean bl) {
        n0 n02 = u0.a(this);
        HotViewModel$getPostSubject$1 hotViewModel$getPostSubject$1 = new HotViewModel$getPostSubject$1(this, string2, string3, n8, string4, bl, null);
        i.d(n02, null, null, hotViewModel$getPostSubject$1, 3, null);
    }

    public static /* synthetic */ void c0(HotViewModel hotViewModel, String string2, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = "1";
        }
        if ((n9 &= 2) != 0) {
            n8 = 3;
        }
        hotViewModel.b0(string2, n8);
    }

    private final fn.a e0() {
        return (fn.a)this.k.getValue();
    }

    private final void g0(String string2) {
        n0 n02 = u0.a(this);
        HotViewModel$loadNewSubject$1 hotViewModel$loadNewSubject$1 = new HotViewModel$loadNewSubject$1(this, string2, null);
        i.d(n02, null, null, hotViewModel$loadNewSubject$1, 3, null);
    }

    private static final b h0() {
        return (b)zg.c.e.a().h(b.class);
    }

    private static final Unit i0(HotViewModel hotViewModel, PublishEvent object) {
        Intrinsics.h(object, "it");
        object = ((PublishEvent)object).getPostId();
        hotViewModel.g0((String)object);
        return Unit.a;
    }

    private static final fn.a j0() {
        return (fn.a)zg.c.e.a().h(fn.a.class);
    }

    public PostListSource A() {
        return PostListSource.SUBJECT;
    }

    public ProfileSubSource B() {
        return ProfileSubSource.COMMENTS;
    }

    public void E(boolean bl) {
        String string2 = this.l;
        String string3 = this.n;
        int n8 = this.X();
        String string4 = this.t().getValue();
        this.a0(string2, string3, n8, string4, bl);
    }

    public void F(Bundle object) {
        Object object2;
        if (object != null) {
            this.l = object2 = ((BaseBundle)object).getString("subject_id");
            this.m = object2 = ((BaseBundle)object).getString("ops");
            object = ((Bundle)object).getSerializable("rank_type");
            object2 = "null cannot be cast to non-null type com.transsion.moviedetailapi.PostRankType";
            Intrinsics.f(object, (String)object2);
            object = (PostRankType)((Object)object);
            this.M((PostRankType)((Object)object));
        }
        object2 = u0.a(this);
        object = new c(this);
        HotViewModel$onCreate$$inlined$observeEvent$1 hotViewModel$onCreate$$inlined$observeEvent$1 = new HotViewModel$onCreate$$inlined$observeEvent$1(false, (Function1)object, null);
        i.d((n0)object2, null, null, hotViewModel$onCreate$$inlined$observeEvent$1, 3, null);
    }

    public int X() {
        return this.o;
    }

    public final String Z() {
        return this.m;
    }

    public final void b0(String string2, int n8) {
        Intrinsics.h(string2, "page");
        n0 n02 = u0.a(this);
        HotViewModel$getRecommendRooms$1 hotViewModel$getRecommendRooms$1 = new HotViewModel$getRecommendRooms$1(this, string2, n8, null);
        i.d(n02, null, null, hotViewModel$getRecommendRooms$1, 3, null);
    }

    public final b0 d0() {
        return this.p;
    }

    public final String f0() {
        return this.l;
    }

    public void k0(int n8) {
        this.o = n8;
    }

    public String w(int n8) {
        PostRankType postRankType = PostRankType.POST_RANK_TYPE_NEW;
        int n9 = postRankType.ordinal();
        String string2 = n8 == n9 ? "subjectdetail_new" : "subjectdetail_hot";
        return string2;
    }
}

