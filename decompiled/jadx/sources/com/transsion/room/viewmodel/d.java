package com.transsion.room.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.room.bean.CheckNameBean;
import com.transsion.room.bean.CreateRoomRequestEntity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* compiled from: source */
public final class d {

    /* renamed from: d  reason: collision with root package name */
    public static final a f60711d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f60712a = LazyKt.b(new a());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f60713b = LazyKt.b(new b());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f60714c = LazyKt.b(new c());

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
        final /* synthetic */ d f60715d;

        b(d dVar) {
            this.f60715d = dVar;
        }

        public void a(String str, String str2) {
            this.f60715d.h().q((Object) null);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "RoomModel", "onFailure message.." + str2, false, 4, (Object) null);
        }

        /* renamed from: e */
        public void c(CheckNameBean checkNameBean) {
            String str;
            this.f60715d.h().q(checkNameBean);
            a.C0299a aVar = lg.a.f27369a;
            if (checkNameBean != null) {
                str = checkNameBean.getGroupId();
            } else {
                str = null;
            }
            a.C0299a.f(aVar, "RoomModel", "onSuccess groupId.." + str, false, 4, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class c extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d f60716d;

        c(d dVar) {
            this.f60716d = dVar;
        }

        public void a(String str, String str2) {
            this.f60716d.k().q((Object) null);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "RoomModel", "onFailure message.." + str2, false, 4, (Object) null);
        }

        /* renamed from: e */
        public void c(RoomNet roomNet) {
            String str;
            this.f60716d.k().q(roomNet);
            a.C0299a aVar = lg.a.f27369a;
            if (roomNet != null) {
                str = roomNet.getGroupId();
            } else {
                str = null;
            }
            a.C0299a.f(aVar, "RoomModel", "onSuccess groupId.." + str, false, 4, (Object) null);
        }
    }

    /* renamed from: com.transsion.room.viewmodel.d$d  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0700d extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d f60717d;

        C0700d(d dVar) {
            this.f60717d = dVar;
        }

        public void a(String str, String str2) {
            this.f60717d.k().q((Object) null);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "RoomModel", "onFailure message.." + str2, false, 4, (Object) null);
        }

        /* renamed from: e */
        public void c(RoomNet roomNet) {
            String str;
            this.f60717d.k().q(new RoomNet("update"));
            a.C0299a aVar = lg.a.f27369a;
            if (roomNet != null) {
                str = roomNet.getGroupId();
            } else {
                str = null;
            }
            a.C0299a.f(aVar, "RoomModel", "onSuccess groupId.." + str, false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final b0 f() {
        return new b0();
    }

    private final RequestBody i(String str) {
        return RequestBody.Companion.create(str, MediaType.Companion.parse("application/json"));
    }

    /* access modifiers changed from: private */
    public final b0 k() {
        return (b0) this.f60712a.getValue();
    }

    private final eq.a l() {
        return (eq.a) this.f60714c.getValue();
    }

    /* access modifiers changed from: private */
    public static final b0 m() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final eq.a n() {
        return (eq.a) zg.c.f2522e.a().h(eq.a.class);
    }

    public final void e(String str) {
        Intrinsics.h(str, "name");
        l().e(vg.a.f27554a.a(), str).f(sg.d.f27513a.c()).subscribe(new b(this));
    }

    public final void g(String str, String str2, String str3, String str4) {
        Intrinsics.h(str, "name");
        Intrinsics.h(str2, "avator");
        Intrinsics.h(str3, CampaignEx.JSON_KEY_DESC);
        CreateRoomRequestEntity createRoomRequestEntity = new CreateRoomRequestEntity("", str, str2, str3, str4);
        eq.a l11 = l();
        String a11 = vg.a.f27554a.a();
        String j11 = o.j(createRoomRequestEntity);
        Intrinsics.g(j11, "toJson(...)");
        l11.g(a11, i(j11)).f(sg.d.f27513a.c()).subscribe(new c(this));
    }

    public final b0 h() {
        return (b0) this.f60713b.getValue();
    }

    public final LiveData j() {
        return k();
    }

    public final void o(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.h(str, "groupId");
        Intrinsics.h(str2, "name");
        Intrinsics.h(str3, "avator");
        Intrinsics.h(str4, CampaignEx.JSON_KEY_DESC);
        CreateRoomRequestEntity createRoomRequestEntity = new CreateRoomRequestEntity(str, str2, str3, str4, str5);
        eq.a l11 = l();
        String a11 = vg.a.f27554a.a();
        String j11 = o.j(createRoomRequestEntity);
        Intrinsics.g(j11, "toJson(...)");
        l11.b(a11, i(j11)).f(sg.d.f27513a.c()).subscribe(new C0700d(this));
    }
}
