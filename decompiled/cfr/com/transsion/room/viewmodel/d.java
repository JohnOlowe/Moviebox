/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import com.transsion.room.bean.CreateRoomRequestEntity;
import com.transsion.room.viewmodel.a;
import com.transsion.room.viewmodel.b;
import com.transsion.room.viewmodel.c;
import com.transsion.room.viewmodel.d$a;
import com.transsion.room.viewmodel.d$b;
import com.transsion.room.viewmodel.d$c;
import com.transsion.room.viewmodel.d$d;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;

public final class d {
    public static final d$a d;
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;

    static {
        d$a d$a;
        d = d$a = new d$a(null);
    }

    public d() {
        Object object = new a();
        this.a = object = LazyKt.b((Function0)object);
        object = new b();
        this.b = object = LazyKt.b((Function0)object);
        object = new c();
        this.c = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b0 a() {
        return com.transsion.room.viewmodel.d.m();
    }

    public static /* synthetic */ eq.a b() {
        return com.transsion.room.viewmodel.d.n();
    }

    public static /* synthetic */ b0 c() {
        return com.transsion.room.viewmodel.d.f();
    }

    public static final /* synthetic */ b0 d(d d9) {
        return d9.k();
    }

    private static final b0 f() {
        b0 b02 = new b0();
        return b02;
    }

    private final RequestBody i(String string2) {
        RequestBody$Companion requestBody$Companion = RequestBody.Companion;
        MediaType mediaType = MediaType.Companion.parse("application/json");
        return requestBody$Companion.create(string2, mediaType);
    }

    private final b0 k() {
        return (b0)this.a.getValue();
    }

    private final eq.a l() {
        return (eq.a)this.c.getValue();
    }

    private static final b0 m() {
        b0 b02 = new b0();
        return b02;
    }

    private static final eq.a n() {
        return (eq.a)zg.c.e.a().h(eq.a.class);
    }

    public final void e(String object) {
        Intrinsics.h(object, "name");
        Object object2 = this.l();
        String string2 = vg.a.a.a();
        object = object2.e(string2, (String)object);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new d$b(this);
        ((j)object).subscribe((o)object2);
    }

    public final void g(String object, String object2, String object3, String string2) {
        Intrinsics.h(object, "name");
        Intrinsics.h(object2, "avator");
        Intrinsics.h(object3, "desc");
        CreateRoomRequestEntity createRoomRequestEntity = new CreateRoomRequestEntity("", (String)object, (String)object2, (String)object3, string2);
        object = this.l();
        object2 = vg.a.a.a();
        object3 = com.blankj.utilcode.util.o.j(createRoomRequestEntity);
        Intrinsics.g(object3, "toJson(...)");
        object3 = this.i((String)object3);
        object = object.g((String)object2, (RequestBody)object3);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new d$c(this);
        ((j)object).subscribe((o)object2);
    }

    public final b0 h() {
        return (b0)this.b.getValue();
    }

    public final LiveData j() {
        return this.k();
    }

    public final void o(String object, String object2, String object3, String string2, String string3) {
        Intrinsics.h(object, "groupId");
        Intrinsics.h(object2, "name");
        Intrinsics.h(object3, "avator");
        Intrinsics.h(string2, "desc");
        CreateRoomRequestEntity createRoomRequestEntity = new CreateRoomRequestEntity((String)object, (String)object2, (String)object3, string2, string3);
        object = this.l();
        object2 = vg.a.a.a();
        object3 = com.blankj.utilcode.util.o.j(createRoomRequestEntity);
        Intrinsics.g(object3, "toJson(...)");
        object3 = this.i((String)object3);
        object = object.b((String)object2, (RequestBody)object3);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new d$d(this);
        ((j)object).subscribe((o)object2);
    }
}

