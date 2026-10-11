/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import android.app.Application;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.PostRankType;
import com.transsion.moviedetailapi.enum.PostListSource;
import com.transsion.room.viewmodel.RoomHotViewModel$getPostSubject$1;
import com.transsion.room.viewmodel.RoomHotViewModel$loadNewSubject$1;
import com.transsion.room.viewmodel.RoomHotViewModel$onCreate$$inlined$observeEvent$1;
import com.transsion.room.viewmodel.j;
import com.transsion.room.viewmodel.l;
import com.transsion.usercenter.profile.b;
import com.transsnet.flow.event.sync.event.PublishEvent;
import eq.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import zg.c;

public final class RoomHotViewModel
extends AbsSubjectListViewModel {
    private int k;
    private final Lazy l;
    private String m;
    private String n;
    private final Lazy o;

    public RoomHotViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.k = 10;
        object = LazyThreadSafetyMode.NONE;
        j j8 = new j();
        object = LazyKt.a((LazyThreadSafetyMode)((Object)object), j8);
        this.l = object;
        this.n = "0";
        super();
        object = LazyKt.b((Function0)object);
        this.o = object;
    }

    public static /* synthetic */ a O() {
        return RoomHotViewModel.d0();
    }

    public static /* synthetic */ Unit P(RoomHotViewModel roomHotViewModel, PublishEvent publishEvent) {
        return RoomHotViewModel.c0(roomHotViewModel, publishEvent);
    }

    public static /* synthetic */ b Q() {
        return RoomHotViewModel.b0();
    }

    public static final /* synthetic */ b0 R(RoomHotViewModel roomHotViewModel) {
        return roomHotViewModel.o();
    }

    public static final /* synthetic */ b S(RoomHotViewModel roomHotViewModel) {
        return roomHotViewModel.X();
    }

    public static final /* synthetic */ b0 T(RoomHotViewModel roomHotViewModel) {
        return roomHotViewModel.y();
    }

    public static final /* synthetic */ a U(RoomHotViewModel roomHotViewModel) {
        return roomHotViewModel.Z();
    }

    public static final /* synthetic */ void V(RoomHotViewModel roomHotViewModel, String string2) {
        roomHotViewModel.n = string2;
    }

    private final b X() {
        return (b)this.o.getValue();
    }

    private final a Z() {
        return (a)this.l.getValue();
    }

    private final void a0(String string2) {
        n0 n02 = u0.a(this);
        RoomHotViewModel$loadNewSubject$1 roomHotViewModel$loadNewSubject$1 = new RoomHotViewModel$loadNewSubject$1(this, string2, null);
        i.d(n02, null, null, roomHotViewModel$loadNewSubject$1, 3, null);
    }

    private static final b b0() {
        return (b)c.e.a().h(b.class);
    }

    private static final Unit c0(RoomHotViewModel roomHotViewModel, PublishEvent object) {
        Intrinsics.h(object, "it");
        object = ((PublishEvent)object).getPostId();
        roomHotViewModel.a0((String)object);
        return Unit.a;
    }

    private static final a d0() {
        return (a)c.e.a().h(a.class);
    }

    public PostListSource A() {
        return PostListSource.ROOM;
    }

    public void E(boolean bl) {
        String string2 = this.m;
        String string3 = this.n;
        int n8 = this.W();
        String string4 = this.t().getValue();
        this.Y(string2, string3, n8, string4, bl);
    }

    public void F(Bundle object) {
        Object object2;
        if (object != null) {
            this.m = object2 = ((BaseBundle)object).getString("subject_id");
            object = ((Bundle)object).getSerializable("rank_type");
            object2 = "null cannot be cast to non-null type com.transsion.moviedetailapi.PostRankType";
            Intrinsics.f(object, (String)object2);
            object = (PostRankType)((Object)object);
            this.M((PostRankType)((Object)object));
        }
        object2 = u0.a(this);
        object = new l(this);
        RoomHotViewModel$onCreate$$inlined$observeEvent$1 roomHotViewModel$onCreate$$inlined$observeEvent$1 = new RoomHotViewModel$onCreate$$inlined$observeEvent$1(false, (Function1)object, null);
        i.d((n0)object2, null, null, roomHotViewModel$onCreate$$inlined$observeEvent$1, 3, null);
    }

    public int W() {
        return this.k;
    }

    public final void Y(String string2, String string3, int n8, String string4, boolean bl) {
        Intrinsics.h(string3, "page");
        Intrinsics.h(string4, "sortType");
        n0 n02 = u0.a(this);
        RoomHotViewModel$getPostSubject$1 roomHotViewModel$getPostSubject$1 = new RoomHotViewModel$getPostSubject$1(this, string2, string3, n8, string4, bl, null);
        i.d(n02, null, null, roomHotViewModel$getPostSubject$1, 3, null);
    }

    public void e0(int n8) {
        this.k = n8;
    }

    public String w(int n8) {
        PostRankType postRankType = PostRankType.POST_RANK_TYPE_NEW;
        int n9 = postRankType.ordinal();
        String string2 = n8 == n9 ? "roomdetail_new" : "roomdetail_hot";
        return string2;
    }
}

