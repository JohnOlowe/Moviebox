package com.transsion.room.viewmodel;

import android.app.Application;
import android.content.Context;
import android.location.Address;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomTabBean;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import okio.Okio;
import sg.d;

/* compiled from: source */
public final class RoomViewModel extends androidx.lifecycle.b {

    /* renamed from: l  reason: collision with root package name */
    public static final a f60689l = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f60690b = LazyKt.b(new m());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f60691c = LazyKt.b(new n());
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final b0 f60692d = new b0();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final b0 f60693e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f60694f = LazyKt.b(new o());

    /* renamed from: g  reason: collision with root package name */
    private final b0 f60695g = new b0();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final b0 f60696h = new b0();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final b0 f60697i = new b0();
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final b0 f60698j = new b0();

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f60699k = LazyKt.b(new p());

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
        final /* synthetic */ RoomViewModel f60700d;

        b(RoomViewModel roomViewModel) {
            this.f60700d = roomViewModel;
        }

        public void a(String str, String str2) {
            this.f60700d.y().q((Object) null);
        }

        /* renamed from: e */
        public void c(RoomBean roomBean) {
            this.f60700d.y().q(roomBean);
        }
    }

    /* compiled from: source */
    public static final class c extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ RoomViewModel f60701d;

        c(RoomViewModel roomViewModel) {
            this.f60701d = roomViewModel;
        }

        public void a(String str, String str2) {
            this.f60701d.D().q((Object) null);
        }

        /* renamed from: e */
        public void c(RoomBean roomBean) {
            this.f60701d.D().q(roomBean);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RoomViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public final b0 D() {
        return (b0) this.f60691c.getValue();
    }

    /* access modifiers changed from: private */
    public final eq.a K() {
        return (eq.a) this.f60699k.getValue();
    }

    /* access modifiers changed from: private */
    public static final b0 L() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public final String M() {
        try {
            InputStream open = Utils.a().getAssets().open("room_top_tab.json");
            Intrinsics.e(open);
            return Okio.buffer(Okio.source(open)).readUtf8();
        } catch (Exception unused) {
            return null;
        }
    }

    private final void N() {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new RoomViewModel$loadRoomTabCache$1(this, (Continuation<? super RoomViewModel$loadRoomTabCache$1>) null), 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final b0 O() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public final void P(RoomTabBean roomTabBean) {
        try {
            Result.Companion companion = Result.Companion;
            com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
            bVar.b().putString("k_room_tab_cache_version", roomTabBean.getVersion());
            Result.m1constructorimpl(bVar.b().putString("k_room_tab_cache", o.j(roomTabBean)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final eq.a Q() {
        return (eq.a) zg.c.f2522e.a().h(eq.a.class);
    }

    /* access modifiers changed from: private */
    public static final mq.a r() {
        return new mq.a();
    }

    /* access modifiers changed from: private */
    public final mq.a s() {
        return (mq.a) this.f60694f.getValue();
    }

    public static /* synthetic */ void u(RoomViewModel roomViewModel, Context context, String str, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            str = "1";
        }
        if ((i12 & 4) != 0) {
            i11 = 16;
        }
        roomViewModel.t(context, str, i11);
    }

    /* access modifiers changed from: private */
    public final b0 y() {
        return (b0) this.f60690b.getValue();
    }

    public final b0 A() {
        return this.f60693e;
    }

    public final void B(String str, int i11, String str2) {
        Intrinsics.h(str, "page");
        if (str2 != null) {
            K().o(vg.a.f27554a.a(), str, i11, str2).f(d.f27513a.c()).subscribe(new c(this));
        }
    }

    public final LiveData C() {
        return D();
    }

    public final void E() {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomViewModel$getRoomFilterTabList$1(this, (Continuation<? super RoomViewModel$getRoomFilterTabList$1>) null), 3, (Object) null);
    }

    public final void F(boolean z10, int i11, String str, int i12, Double d11, Double d12, Address address) {
        Intrinsics.h(str, "page");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomViewModel$getRoomList$1(d12, d11, address, str, i12, i11, this, z10, (Continuation<? super RoomViewModel$getRoomList$1>) null), 3, (Object) null);
    }

    public final b0 G() {
        return this.f60692d;
    }

    public final void H() {
        N();
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomViewModel$getRoomTabs$1(this, (Continuation<? super RoomViewModel$getRoomTabs$1>) null), 3, (Object) null);
    }

    public final b0 I() {
        return this.f60696h;
    }

    public final b0 J() {
        return this.f60697i;
    }

    public final void t(Context context, String str, int i11) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "page");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomViewModel$getCommunityRooms$1(this, context, str, i11, (Continuation<? super RoomViewModel$getCommunityRooms$1>) null), 3, (Object) null);
    }

    public final b0 v() {
        return this.f60698j;
    }

    public final void w(String str, int i11) {
        Intrinsics.h(str, "page");
        K().f(vg.a.f27554a.a(), str, i11).f(d.f27513a.c()).subscribe(new b(this));
    }

    public final LiveData x() {
        return y();
    }

    public final void z(boolean z10, String str, int i11, String str2) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomViewModel$getMyRooms$1(this, str, i11, str2, z10, (Continuation<? super RoomViewModel$getMyRooms$1>) null), 3, (Object) null);
    }
}
