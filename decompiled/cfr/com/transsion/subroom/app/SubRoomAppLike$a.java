/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.app;

import ak.h;
import com.transsion.mb.config.manager.ConfigBean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sm.f;
import zt.i;
import zt.j;
import zt.k;
import zt.l;
import zt.m;

public final class SubRoomAppLike$a {
    private SubRoomAppLike$a() {
    }

    public /* synthetic */ SubRoomAppLike$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ boolean a() {
        return SubRoomAppLike$a.l();
    }

    public static /* synthetic */ boolean b() {
        return SubRoomAppLike$a.p();
    }

    public static /* synthetic */ boolean c() {
        return SubRoomAppLike$a.r();
    }

    public static /* synthetic */ int d() {
        return SubRoomAppLike$a.n();
    }

    public static /* synthetic */ int e() {
        return SubRoomAppLike$a.t();
    }

    public static final /* synthetic */ Function0 f(SubRoomAppLike$a subRoomAppLike$a) {
        return subRoomAppLike$a.k();
    }

    public static final /* synthetic */ Function0 g(SubRoomAppLike$a subRoomAppLike$a) {
        return subRoomAppLike$a.m();
    }

    public static final /* synthetic */ Function0 h(SubRoomAppLike$a subRoomAppLike$a) {
        return subRoomAppLike$a.o();
    }

    public static final /* synthetic */ Function0 i(SubRoomAppLike$a subRoomAppLike$a) {
        return subRoomAppLike$a.q();
    }

    public static final /* synthetic */ Function0 j(SubRoomAppLike$a subRoomAppLike$a) {
        return subRoomAppLike$a.s();
    }

    private final Function0 k() {
        i i8 = new i();
        return i8;
    }

    private static final boolean l() {
        Object object = f.c.a();
        CharSequence charSequence = "brandwidth_redundancy_on";
        int n8 = 1;
        object = (object = ((f)object).c((String)charSequence, n8 != 0)) != null ? ((ConfigBean)object).getValue() : null;
        charSequence = new StringBuilder();
        String string2 = "getBrandWidthRedundancyOn API: ";
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append((String)object);
        boolean bl = false;
        charSequence = null;
        if (object != null && (n8 = object.length()) != 0 && (object = StringsKt.m1((String)object)) != null) {
            bl = (Boolean)object;
        }
        return bl;
    }

    private final Function0 m() {
        l l8 = new l();
        return l8;
    }

    private static final int n() {
        Object object = f.c.a();
        CharSequence charSequence = "sa_player_max_buffer_time";
        int n8 = 1;
        object = (object = ((f)object).c((String)charSequence, n8 != 0)) != null ? ((ConfigBean)object).getValue() : null;
        charSequence = new StringBuilder();
        String string2 = "getPlayerBufferingTime API: ";
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append((String)object);
        int n9 = 20000;
        if (object != null && (n8 = object.length()) != 0 && (object = StringsKt.v((String)object)) != null) {
            n9 = (Integer)object;
        }
        return n9;
    }

    private final Function0 o() {
        j j8 = new j();
        return j8;
    }

    private static final boolean p() {
        Object object = f.c.a();
        String string2 = "player_async";
        boolean bl = true;
        object = (object = ((f)object).c(string2, bl)) != null ? ((ConfigBean)object).getValue() : null;
        return Intrinsics.c(object, "false");
    }

    private final Function0 q() {
        k k8 = new k();
        return k8;
    }

    private static final boolean r() {
        return h.a.a() ^ true;
    }

    private final Function0 s() {
        m m8 = new m();
        return m8;
    }

    private static final int t() {
        int n8;
        Object object = f.c.a();
        String string2 = "sb_player_type";
        int n9 = 1;
        if ((object = (object = ((f)object).c(string2, n9 != 0)) != null ? ((ConfigBean)object).getValue() : null) != null && (n8 = object.length()) != 0) {
            n9 = (object = StringsKt.v((String)object)) != null ? (Integer)object : 0;
        }
        return n9;
    }
}

