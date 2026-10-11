/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.bean.CheckInEntity;
import com.transsion.room.viewmodel.RoomDetailViewModel$a;
import com.transsion.room.viewmodel.RoomDetailViewModel$b;
import com.transsion.room.viewmodel.RoomDetailViewModel$c;
import com.transsion.room.viewmodel.RoomDetailViewModel$d;
import com.transsion.room.viewmodel.RoomDetailViewModel$insertRecentlyRoom$1;
import com.transsion.room.viewmodel.RoomDetailViewModel$roomVisit$1;
import com.transsion.room.viewmodel.e;
import eq.a;
import eq.a$a;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import sg.d;
import zg.c;

public final class RoomDetailViewModel
extends t0 {
    public static final RoomDetailViewModel$a f;
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;

    static {
        RoomDetailViewModel$a roomDetailViewModel$a;
        f = roomDetailViewModel$a = new RoomDetailViewModel$a(null);
    }

    public RoomDetailViewModel() {
        Object object = LazyThreadSafetyMode.NONE;
        e e9 = new e();
        object = LazyKt.a(object, e9);
        this.a = object;
        object = LazyKt.b((Function0)object);
        this.b = object;
        super();
        object = LazyKt.b((Function0)object);
        this.c = object;
        super();
        object = LazyKt.b((Function0)object);
        this.d = object;
        super();
        object = LazyKt.b((Function0)object);
        this.e = object;
    }

    private static final rj.a A() {
        Object object = Utils.a();
        if (object != null) {
            AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
            object = appDatabase$g1.b((Context)object).w1();
        } else {
            object = null;
        }
        return object;
    }

    private static final b0 B() {
        b0 b02 = new b0();
        return b02;
    }

    private static final a D() {
        return (a)zg.c.e.a().h(a.class);
    }

    public static /* synthetic */ b0 b() {
        return RoomDetailViewModel.z();
    }

    public static /* synthetic */ b0 c() {
        return RoomDetailViewModel.y();
    }

    public static /* synthetic */ a d() {
        return RoomDetailViewModel.D();
    }

    public static /* synthetic */ rj.a e() {
        return RoomDetailViewModel.A();
    }

    public static /* synthetic */ b0 f() {
        return RoomDetailViewModel.B();
    }

    public static final /* synthetic */ b0 g(RoomDetailViewModel roomDetailViewModel) {
        return roomDetailViewModel.m();
    }

    public static final /* synthetic */ b0 h(RoomDetailViewModel roomDetailViewModel) {
        return roomDetailViewModel.n();
    }

    public static final /* synthetic */ rj.a i(RoomDetailViewModel roomDetailViewModel) {
        return roomDetailViewModel.o();
    }

    public static final /* synthetic */ b0 j(RoomDetailViewModel roomDetailViewModel) {
        return roomDetailViewModel.r();
    }

    public static final /* synthetic */ a k(RoomDetailViewModel roomDetailViewModel) {
        return roomDetailViewModel.u();
    }

    private final RequestBody l(String string2) {
        RequestBody$Companion requestBody$Companion = RequestBody.Companion;
        MediaType mediaType = MediaType.Companion.parse("application/json");
        return requestBody$Companion.create(string2, mediaType);
    }

    private final b0 m() {
        return (b0)this.d.getValue();
    }

    private final b0 n() {
        return (b0)this.e.getValue();
    }

    private final rj.a o() {
        return (rj.a)this.b.getValue();
    }

    private final b0 r() {
        return (b0)this.c.getValue();
    }

    private final a u() {
        return (a)this.a.getValue();
    }

    private static final b0 y() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 z() {
        b0 b02 = new b0();
        return b02;
    }

    public final void C(String string2) {
        Intrinsics.h(string2, "groupId");
        n0 n02 = u0.a(this);
        RoomDetailViewModel$roomVisit$1 roomDetailViewModel$roomVisit$1 = new RoomDetailViewModel$roomVisit$1(string2, this, null);
        i.d(n02, null, null, roomDetailViewModel$roomVisit$1, 3, null);
    }

    public final void p(String object) {
        Intrinsics.h(object, "groupId");
        a a9 = this.u();
        String string2 = vg.a.a.a();
        object = a$a.b(a9, string2, (String)object, 0, 4, null);
        Object object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new RoomDetailViewModel$b(this);
        ((j)object).subscribe((o)object2);
    }

    public final LiveData q() {
        return this.r();
    }

    public final LiveData s() {
        return this.m();
    }

    public final LiveData t() {
        return this.n();
    }

    public final void v(RoomItem roomItem) {
        Intrinsics.h(roomItem, "roomItem");
        n0 n02 = u0.a(this);
        RoomDetailViewModel$insertRecentlyRoom$1 roomDetailViewModel$insertRecentlyRoom$1 = new RoomDetailViewModel$insertRecentlyRoom$1(roomItem, this, null);
        i.d(n02, null, null, roomDetailViewModel$insertRecentlyRoom$1, 3, null);
    }

    public final void w(String string2) {
        Intrinsics.h(string2, "groupId");
        Object object = this.u();
        Object object2 = vg.a.a.a();
        Object object3 = new CheckInEntity(string2);
        object3 = com.blankj.utilcode.util.o.j(object3);
        Intrinsics.g(object3, "toJson(...)");
        object3 = this.l((String)object3);
        object = object.i((String)object2, (RequestBody)object3);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new RoomDetailViewModel$c(string2, this);
        ((j)object).subscribe((o)object2);
    }

    public final void x(String string2) {
        Intrinsics.h(string2, "groupId");
        Object object = this.u();
        Object object2 = vg.a.a.a();
        Object object3 = new CheckInEntity(string2);
        object3 = com.blankj.utilcode.util.o.j(object3);
        Intrinsics.g(object3, "toJson(...)");
        object3 = this.l((String)object3);
        object = object.k((String)object2, (RequestBody)object3);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new RoomDetailViewModel$d(string2, this);
        ((j)object).subscribe((o)object2);
    }
}

