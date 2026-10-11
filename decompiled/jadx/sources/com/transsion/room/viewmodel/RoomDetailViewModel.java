package com.transsion.room.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.room.R$string;
import com.transsion.room.bean.CheckInEntity;
import eq.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* compiled from: source */
public final class RoomDetailViewModel extends t0 {

    /* renamed from: f  reason: collision with root package name */
    public static final a f60671f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f60672a = LazyKt.a(LazyThreadSafetyMode.NONE, new e());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f60673b = LazyKt.b(new f());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f60674c = LazyKt.b(new g());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f60675d = LazyKt.b(new h());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f60676e = LazyKt.b(new i());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ RoomDetailViewModel f60677d;

        b(RoomDetailViewModel roomDetailViewModel) {
            this.f60677d = roomDetailViewModel;
        }

        public void a(String str, String str2) {
            this.f60677d.r().q((Object) null);
        }

        /* renamed from: e */
        public void c(RoomItem roomItem) {
            this.f60677d.r().q(roomItem);
        }
    }

    /* compiled from: source */
    public static final class c extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f60678d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ RoomDetailViewModel f60679e;

        c(String str, RoomDetailViewModel roomDetailViewModel) {
            this.f60678d = str;
            this.f60679e = roomDetailViewModel;
        }

        public void a(String str, String str2) {
            this.f60679e.m().q((Object) null);
            uh.b.f35468a.d(R$string.join_room_fail);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "RoomModel", "onFailure message.." + str2, false, 4, (Object) null);
        }

        /* renamed from: e */
        public void c(RoomNet roomNet) {
            String str;
            uh.b.f35468a.d(R$string.join_room_success);
            ty.b.f77254a.a().f(1, this.f60678d);
            this.f60679e.m().q(new RoomNet(NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS));
            a.C0299a aVar = lg.a.f27369a;
            if (roomNet != null) {
                str = roomNet.getGroupId();
            } else {
                str = null;
            }
            a.C0299a.f(aVar, "RoomModel", "onSuccess groupId.." + str, false, 4, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class d extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f60680d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ RoomDetailViewModel f60681e;

        d(String str, RoomDetailViewModel roomDetailViewModel) {
            this.f60680d = str;
            this.f60681e = roomDetailViewModel;
        }

        public void a(String str, String str2) {
            this.f60681e.n().q((Object) null);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "RoomModel", "checkOutRoom onFailure message.." + str2, false, 4, (Object) null);
        }

        /* renamed from: e */
        public void c(RoomNet roomNet) {
            String str;
            ty.b.f77254a.a().f(0, this.f60680d);
            this.f60681e.n().q(new RoomNet(NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS));
            a.C0299a aVar = lg.a.f27369a;
            if (roomNet != null) {
                str = roomNet.getGroupId();
            } else {
                str = null;
            }
            a.C0299a.f(aVar, "RoomModel", "checkOutRoom onSuccess groupId.." + str, false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final rj.a A() {
        Application a11 = Utils.a();
        if (a11 != null) {
            return AppDatabase.f1616p.b(a11).w1();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final b0 B() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final eq.a D() {
        return (eq.a) zg.c.f2522e.a().h(eq.a.class);
    }

    private final RequestBody l(String str) {
        return RequestBody.Companion.create(str, MediaType.Companion.parse("application/json"));
    }

    /* access modifiers changed from: private */
    public final b0 m() {
        return (b0) this.f60675d.getValue();
    }

    /* access modifiers changed from: private */
    public final b0 n() {
        return (b0) this.f60676e.getValue();
    }

    /* access modifiers changed from: private */
    public final rj.a o() {
        return (rj.a) this.f60673b.getValue();
    }

    /* access modifiers changed from: private */
    public final b0 r() {
        return (b0) this.f60674c.getValue();
    }

    /* access modifiers changed from: private */
    public final eq.a u() {
        return (eq.a) this.f60672a.getValue();
    }

    /* access modifiers changed from: private */
    public static final b0 y() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 z() {
        return new b0();
    }

    public final void C(String str) {
        Intrinsics.h(str, "groupId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomDetailViewModel$roomVisit$1(str, this, (Continuation<? super RoomDetailViewModel$roomVisit$1>) null), 3, (Object) null);
    }

    public final void p(String str) {
        Intrinsics.h(str, "groupId");
        a.C0703a.b(u(), vg.a.f27554a.a(), str, 0, 4, (Object) null).f(sg.d.f27513a.c()).subscribe(new b(this));
    }

    public final LiveData q() {
        return r();
    }

    public final LiveData s() {
        return m();
    }

    public final LiveData t() {
        return n();
    }

    public final void v(RoomItem roomItem) {
        Intrinsics.h(roomItem, "roomItem");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomDetailViewModel$insertRecentlyRoom$1(roomItem, this, (Continuation<? super RoomDetailViewModel$insertRecentlyRoom$1>) null), 3, (Object) null);
    }

    public final void w(String str) {
        Intrinsics.h(str, "groupId");
        eq.a u11 = u();
        String a11 = vg.a.f27554a.a();
        String j11 = o.j(new CheckInEntity(str));
        Intrinsics.g(j11, "toJson(...)");
        u11.i(a11, l(j11)).f(sg.d.f27513a.c()).subscribe(new c(str, this));
    }

    public final void x(String str) {
        Intrinsics.h(str, "groupId");
        eq.a u11 = u();
        String a11 = vg.a.f27554a.a();
        String j11 = o.j(new CheckInEntity(str));
        Intrinsics.g(j11, "toJson(...)");
        u11.k(a11, l(j11)).f(sg.d.f27513a.c()).subscribe(new d(str, this));
    }
}
