/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.location.Address;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.moviedetailapi.bean.RoomTabBean;
import com.transsion.room.viewmodel.RoomViewModel$a;
import com.transsion.room.viewmodel.RoomViewModel$b;
import com.transsion.room.viewmodel.RoomViewModel$c;
import com.transsion.room.viewmodel.RoomViewModel$getCommunityRooms$1;
import com.transsion.room.viewmodel.RoomViewModel$getMyRooms$1;
import com.transsion.room.viewmodel.RoomViewModel$getRoomFilterTabList$1;
import com.transsion.room.viewmodel.RoomViewModel$getRoomList$1;
import com.transsion.room.viewmodel.RoomViewModel$getRoomTabs$1;
import com.transsion.room.viewmodel.RoomViewModel$loadRoomTabCache$1;
import com.transsion.room.viewmodel.m;
import com.transsion.room.viewmodel.n;
import com.transsion.room.viewmodel.o;
import com.transsion.room.viewmodel.p;
import io.reactivex.rxjava3.core.j;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import mq.a;
import okio.Okio;
import okio.Source;
import sg.d;
import zg.c;

public final class RoomViewModel
extends b {
    public static final RoomViewModel$a l;
    private final Lazy b;
    private final Lazy c;
    private final b0 d;
    private final b0 e;
    private final Lazy f;
    private final b0 g;
    private final b0 h;
    private final b0 i;
    private final b0 j;
    private final Lazy k;

    static {
        RoomViewModel$a roomViewModel$a;
        l = roomViewModel$a = new RoomViewModel$a(null);
    }

    public RoomViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new m();
        this.b = object = LazyKt.b((Function0)object);
        object = new n();
        this.c = object = LazyKt.b((Function0)object);
        this.d = object = new b0();
        this.e = object = new b0();
        object = new o();
        this.f = object = LazyKt.b((Function0)object);
        this.g = object = new b0();
        this.h = object = new b0();
        this.i = object = new b0();
        this.j = object = new b0();
        object = new p();
        this.k = object = LazyKt.b((Function0)object);
    }

    private final b0 D() {
        return (b0)this.c.getValue();
    }

    private final eq.a K() {
        return (eq.a)this.k.getValue();
    }

    private static final b0 L() {
        b0 b02 = new b0();
        return b02;
    }

    private final String M() {
        Object object;
        try {
            object = Utils.a();
        }
        catch (Exception exception) {
            return null;
        }
        object = ((Context)object).getAssets();
        String string2 = "room_top_tab.json";
        object = ((AssetManager)object).open(string2);
        Intrinsics.e(object);
        object = Okio.source((InputStream)object);
        object = Okio.buffer((Source)object);
        return object.readUtf8();
    }

    private final void N() {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        RoomViewModel$loadRoomTabCache$1 roomViewModel$loadRoomTabCache$1 = new RoomViewModel$loadRoomTabCache$1(this, null);
        kotlinx.coroutines.i.d(n02, i02, null, roomViewModel$loadRoomTabCache$1, 2, null);
    }

    private static final b0 O() {
        b0 b02 = new b0();
        return b02;
    }

    private final void P(RoomTabBean object) {
        Object object2 = Result.Companion;
        object2 = com.transsion.baselib.report.launch.b.a;
        Object object3 = ((com.transsion.baselib.report.launch.b)object2).b();
        String string2 = "k_room_tab_cache_version";
        String string3 = ((RoomTabBean)object).getVersion();
        ((MMKV)object3).putString(string2, string3);
        object2 = ((com.transsion.baselib.report.launch.b)object2).b();
        object3 = "k_room_tab_cache";
        object = com.blankj.utilcode.util.o.j(object);
        object = ((MMKV)object2).putString((String)object3, (String)object);
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object4 = ResultKt.a(throwable);
            Result.constructor-impl(object4);
        }
    }

    private static final eq.a Q() {
        return (eq.a)zg.c.e.a().h(eq.a.class);
    }

    public static /* synthetic */ a c() {
        return RoomViewModel.r();
    }

    public static /* synthetic */ b0 d() {
        return RoomViewModel.L();
    }

    public static /* synthetic */ eq.a e() {
        return RoomViewModel.Q();
    }

    public static /* synthetic */ b0 f() {
        return RoomViewModel.O();
    }

    public static final /* synthetic */ a g(RoomViewModel roomViewModel) {
        return roomViewModel.s();
    }

    public static final /* synthetic */ b0 h(RoomViewModel roomViewModel) {
        return roomViewModel.j;
    }

    public static final /* synthetic */ b0 i(RoomViewModel roomViewModel) {
        return roomViewModel.y();
    }

    public static final /* synthetic */ b0 j(RoomViewModel roomViewModel) {
        return roomViewModel.e;
    }

    public static final /* synthetic */ b0 k(RoomViewModel roomViewModel) {
        return roomViewModel.D();
    }

    public static final /* synthetic */ b0 l(RoomViewModel roomViewModel) {
        return roomViewModel.d;
    }

    public static final /* synthetic */ b0 m(RoomViewModel roomViewModel) {
        return roomViewModel.h;
    }

    public static final /* synthetic */ b0 n(RoomViewModel roomViewModel) {
        return roomViewModel.i;
    }

    public static final /* synthetic */ eq.a o(RoomViewModel roomViewModel) {
        return roomViewModel.K();
    }

    public static final /* synthetic */ String p(RoomViewModel roomViewModel) {
        return roomViewModel.M();
    }

    public static final /* synthetic */ void q(RoomViewModel roomViewModel, RoomTabBean roomTabBean) {
        roomViewModel.P(roomTabBean);
    }

    private static final a r() {
        a a9 = new a();
        return a9;
    }

    private final a s() {
        return (a)this.f.getValue();
    }

    public static /* synthetic */ void u(RoomViewModel roomViewModel, Context context, String string2, int n8, int n9, Object object) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            string2 = "1";
        }
        if ((n9 &= 4) != 0) {
            n8 = 16;
        }
        roomViewModel.t(context, string2, n8);
    }

    private final b0 y() {
        return (b0)this.b.getValue();
    }

    public final b0 A() {
        return this.e;
    }

    public final void B(String object, int n8, String string2) {
        Object object2 = "page";
        Intrinsics.h(object, (String)object2);
        if (string2 != null) {
            object2 = this.K();
            String string3 = vg.a.a.a();
            object = object2.o(string3, (String)object, n8, string2);
            Object object3 = sg.d.a.c();
            object = ((j)object).f((io.reactivex.rxjava3.core.n)object3);
            object3 = new RoomViewModel$c(this);
            ((j)object).subscribe((io.reactivex.rxjava3.core.o)object3);
        }
    }

    public final LiveData C() {
        return this.D();
    }

    public final void E() {
        n0 n02 = u0.a(this);
        RoomViewModel$getRoomFilterTabList$1 roomViewModel$getRoomFilterTabList$1 = new RoomViewModel$getRoomFilterTabList$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, roomViewModel$getRoomFilterTabList$1, 3, null);
    }

    public final void F(boolean bl, int n8, String string2, int n9, Double d9, Double d10, Address address) {
        Intrinsics.h(string2, "page");
        n0 n02 = u0.a(this);
        RoomViewModel$getRoomList$1 roomViewModel$getRoomList$1 = new RoomViewModel$getRoomList$1(d10, d9, address, string2, n9, n8, this, bl, null);
        int n10 = 3;
        kotlinx.coroutines.i.d(n02, null, null, roomViewModel$getRoomList$1, n10, null);
    }

    public final b0 G() {
        return this.d;
    }

    public final void H() {
        this.N();
        n0 n02 = u0.a(this);
        RoomViewModel$getRoomTabs$1 roomViewModel$getRoomTabs$1 = new RoomViewModel$getRoomTabs$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, roomViewModel$getRoomTabs$1, 3, null);
    }

    public final b0 I() {
        return this.h;
    }

    public final b0 J() {
        return this.i;
    }

    public final void t(Context context, String string2, int n8) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "page");
        n0 n02 = u0.a(this);
        RoomViewModel$getCommunityRooms$1 roomViewModel$getCommunityRooms$1 = new RoomViewModel$getCommunityRooms$1(this, context, string2, n8, null);
        kotlinx.coroutines.i.d(n02, null, null, roomViewModel$getCommunityRooms$1, 3, null);
    }

    public final b0 v() {
        return this.j;
    }

    public final void w(String object, int n8) {
        Intrinsics.h(object, "page");
        eq.a a9 = this.K();
        String string2 = vg.a.a.a();
        object = a9.f(string2, (String)object, n8);
        Object object2 = sg.d.a.c();
        object = ((j)object).f((io.reactivex.rxjava3.core.n)object2);
        object2 = new RoomViewModel$b(this);
        ((j)object).subscribe((io.reactivex.rxjava3.core.o)object2);
    }

    public final LiveData x() {
        return this.y();
    }

    public final void z(boolean bl, String string2, int n8, String string3) {
        n0 n02 = u0.a(this);
        RoomViewModel$getMyRooms$1 roomViewModel$getMyRooms$1 = new RoomViewModel$getMyRooms$1(this, string2, n8, string3, bl, null);
        kotlinx.coroutines.i.d(n02, null, null, roomViewModel$getMyRooms$1, 3, null);
    }
}

