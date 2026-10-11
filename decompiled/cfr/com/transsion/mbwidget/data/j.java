/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.R$mipmap;
import com.transsion.mbwidget.data.f;
import com.transsion.mbwidget.data.g;
import com.transsion.mbwidget.data.h;
import com.transsion.mbwidget.data.i;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;

public final class j {
    public static final j a;
    private static final Map b;
    private static final Lazy c;
    private static final Lazy d;
    private static final Lazy e;
    private static final Lazy f;

    static {
        Object object = new j();
        a = object;
        object = R$mipmap.img_widget_subject_default_1;
        object = TuplesKt.a("img_default_1", object);
        Serializable serializable = R$mipmap.img_widget_subject_default_2;
        serializable = TuplesKt.a("img_default_2", serializable);
        Serializable serializable2 = R$mipmap.img_widget_subject_default_3;
        serializable2 = TuplesKt.a("img_default_3", serializable2);
        Serializable serializable3 = R$mipmap.img_widget_subject_default_4;
        serializable3 = TuplesKt.a("img_default_4", serializable3);
        Pair[] pairArray = new Pair[]{object, serializable, serializable2, serializable3};
        b = MapsKt.l(pairArray);
        object = new f();
        c = LazyKt.b((Function0)object);
        object = new g();
        d = LazyKt.b((Function0)object);
        object = new h();
        e = LazyKt.b((Function0)object);
        object = new i();
        f = LazyKt.b((Function0)object);
    }

    private j() {
    }

    public static /* synthetic */ Subject a() {
        return j.g();
    }

    public static /* synthetic */ Subject b() {
        return j.f();
    }

    public static /* synthetic */ Subject c() {
        return j.e();
    }

    public static /* synthetic */ Subject d() {
        return j.h();
    }

    private static final Subject e() {
        Cover cover = new Cover(null, null, null, "img_default_1", null, null, null, null, null, 503, null);
        Subject subject = new Subject("8906247916759695608", null, "Avatar", null, cover, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, -22, -1 >>> 5, null);
        return subject;
    }

    private static final Subject f() {
        Cover cover = new Cover(null, null, null, "img_default_2", null, null, null, null, null, 503, null);
        Subject subject = new Subject("4191963760367656968", null, "Avengers: Endgame", null, cover, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, -22, -1 >>> 5, null);
        return subject;
    }

    private static final Subject g() {
        Cover cover = new Cover(null, null, null, "img_default_3", null, null, null, null, null, 503, null);
        Subject subject = new Subject("5390197429792821032", null, "Titanic", null, cover, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, -22, -1 >>> 5, null);
        return subject;
    }

    private static final Subject h() {
        Cover cover = new Cover(null, null, null, "img_default_4", null, null, null, null, null, 503, null);
        Subject subject = new Subject("9155478106520576008", null, "The Lion King", null, cover, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, -22, -1 >>> 5, null);
        return subject;
    }

    private final Subject i() {
        return (Subject)c.getValue();
    }

    private final Subject j() {
        return (Subject)d.getValue();
    }

    private final Subject k() {
        return (Subject)e.getValue();
    }

    private final Subject l() {
        return (Subject)f.getValue();
    }

    public final List m() {
        Subject subject = this.i();
        Subject subject2 = this.j();
        Subject subject3 = this.k();
        Subject subject4 = this.l();
        Object[] objectArray = new Subject[]{subject, subject2, subject3, subject4};
        return CollectionsKt.q(objectArray);
    }

    public final Integer n(String string2) {
        return (Integer)b.get(string2);
    }
}

