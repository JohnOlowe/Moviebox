/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.transsion.videofloat.manager.d$a;
import hj.i;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import px.a;
import yj.a$a;
import yj.c;

public final class d {
    private final a a;
    private final boolean b;
    private long c;
    private long d;
    private long e;
    private long f;
    private long g;
    private int h;
    private long i;
    private long j;
    private long k;
    private int l;
    private long m;
    private long n;
    private long o;
    private Integer p;
    private String q;
    private String r;
    private String s;
    private c t;

    public d(a object, boolean bl) {
        String string2;
        Intrinsics.h(object, "floatBean");
        this.a = object;
        this.b = bl;
        this.q = string2 = "";
        if (bl) {
            object = ((a)object).f();
            long l8 = object.getDuration();
            this.q(l8);
        }
    }

    private final c c() {
        Object object = this.t;
        if (object == null) {
            object = yj.a.a;
            Class<c> clazz = c.class;
            this.t = object = (c)((a$a)object).a(clazz);
        }
        return this.t;
    }

    private final void o() {
        long l8;
        this.c = l8 = 0L;
        this.d = l8;
        this.e = l8;
        this.f = l8;
        this.g = l8;
        this.h = 0;
        this.i = l8;
        this.j = l8;
        this.k = l8;
        this.l = 0;
        this.m = l8;
        this.n = l8;
        this.o = l8;
        this.r = null;
    }

    public final void a() {
        long l8;
        this.d = l8 = System.currentTimeMillis();
        lg.a$a.f(lg.a.a, "video_play", "addSurface", false, 4, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b() {
        int n8;
        float f9;
        boolean bl;
        int n9;
        int n10;
        int n11;
        LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
        boolean bl2 = this.a.w();
        Object object = String.valueOf(bl2);
        linkedHashMap.put("is_positive", object);
        object = this.a.m();
        Object object2 = "";
        if (object == null) {
            object = object2;
        }
        linkedHashMap.put("post_id", object);
        object = this.a.r();
        Object object3 = "subject_id";
        linkedHashMap.put(object3, object);
        object = this.s;
        if (object != null) {
            object2 = object;
        }
        linkedHashMap.put("play_type", object2);
        object2 = "float";
        linkedHashMap.put("opt_type", object2);
        object = this.a;
        int n12 = ((a)object).q();
        if (n12 > 0) {
            int n13 = this.a.q();
            object = String.valueOf(n13);
            object2 = "se";
            linkedHashMap.put(object2, object);
        }
        if ((n11 = ((a)(object = this.a)).c()) > 0) {
            int n14 = this.a.c();
            object = String.valueOf(n14);
            object2 = "ep";
            linkedHashMap.put(object2, object);
        }
        if ((object = this.a.g()) != null && (n10 = object.length()) != 0) {
            object = this.a.g();
            Intrinsics.e(object);
            object2 = "page_from";
            linkedHashMap.put(object2, object);
        }
        if ((object = this.a.e()) != null && (n9 = object.length()) != 0) {
            object = this.a.e();
            Intrinsics.e(object);
            object2 = "ops";
            linkedHashMap.put(object2, object);
        }
        if ((object = this.a.s()) != null) {
            object = String.valueOf(this.a.s());
            object2 = "subject_type";
            linkedHashMap.put(object2, object);
        }
        long l8 = this.e;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        object2 = "delay";
        String string2 = "delay_v";
        String string3 = "is_start";
        String string4 = "1";
        String string5 = "0";
        if (l10 <= 0 && !(bl = this.b)) {
            long l11;
            linkedHashMap.put(string3, string5);
            long l12 = this.c;
            long l13 = l12 == l9 ? 0 : (l12 < l9 ? -1 : 1);
            if (l13 > 0) {
                l12 = System.currentTimeMillis();
                l11 = this.c;
                object = String.valueOf(l12 -= l11);
            } else {
                object = string5;
            }
            linkedHashMap.put(string2, object);
            l12 = this.d;
            long l14 = l12 == l9 ? 0 : (l12 < l9 ? -1 : 1);
            if (l14 > 0) {
                l12 = System.currentTimeMillis();
                l11 = this.d;
                object = String.valueOf(l12 -= l11);
            } else {
                object = string5;
            }
            linkedHashMap.put(object2, object);
        } else {
            linkedHashMap.put(string3, string4);
            long l15 = this.e;
            long l16 = l15 == l9 ? 0 : (l15 < l9 ? -1 : 1);
            if (l16 > 0) {
                long l17;
                long l18;
                long l19;
                long l20 = this.c;
                long l21 = l20 - l9;
                long l22 = l21 == 0L ? 0 : (l21 < 0L ? -1 : 1);
                object = l22 > 0 && (l19 = l15 == l9 ? 0 : (l15 < l9 ? -1 : 1)) > 0 ? String.valueOf(l15 -= l20) : string5;
                linkedHashMap.put(string2, object);
                l15 = this.d;
                long l23 = l15 == l9 ? 0 : (l15 < l9 ? -1 : 1);
                object = l23 > 0 && (l18 = (l17 = (l20 = this.e) - l9) == 0L ? 0 : (l17 < 0L ? -1 : 1)) > 0 ? String.valueOf(l20 -= l15) : string5;
                linkedHashMap.put(object2, object);
            }
            object = String.valueOf(this.f);
            linkedHashMap.put("buffer_time", object);
            object = String.valueOf(this.h);
            linkedHashMap.put("buffer_count", object);
            float f10 = this.i;
            l15 = this.o;
            f9 = l15;
            f10 /= f9;
            n8 = 1120403456;
            f9 = 100.0f;
            f10 *= f9;
            int n15 = this.l;
            float f11 = (float)n15 * f9;
            object = String.valueOf(f10 += f11);
            linkedHashMap.put("play_complete", object);
            object = String.valueOf(this.k);
            linkedHashMap.put("play_duration", object);
            object = String.valueOf(this.n);
            linkedHashMap.put("pause_duration", object);
            int n16 = this.l;
            object = String.valueOf(n16);
            linkedHashMap.put("completeCount", object);
            l8 = this.k;
            object = String.valueOf(l8);
            object2 = "play_duration_float";
            linkedHashMap.put(object2, object);
        }
        object = this.r;
        if (object != null) {
            object2 = "is_preloaded";
            linkedHashMap.put(object2, object);
        }
        object2 = this.q;
        linkedHashMap.put("url", object2);
        object = this.a;
        boolean bl3 = ((a)object).a();
        if (bl3) {
            string5 = string4;
        }
        object = "builtin";
        linkedHashMap.put(object, string5);
        l8 = this.o;
        long l24 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l24 > 0) {
            object3 = "total_duration";
            object = String.valueOf(l8);
            linkedHashMap.put(object3, object);
        }
        linkedHashMap.put("player_type", string4);
        object = this.p;
        if (object != null) {
            object = String.valueOf(object);
            object2 = "error_code";
            linkedHashMap.put(object2, object);
        }
        if ((object = this.c()) != null) {
            long l25 = this.k;
            object.b(l25);
        }
        object = this.a.i();
        object2 = d$a.a;
        int n17 = ((Enum)object).ordinal();
        Object object4 = object2[n17];
        n8 = 1;
        f9 = Float.MIN_VALUE;
        if (object4 != n8) {
            n8 = 2;
            f9 = 2.8E-45f;
            object3 = "long_video_play";
            if (object4 != n8) {
                n8 = 3;
                f9 = 4.2E-45f;
                if (object4 != n8) {
                    return;
                }
                object = "local_video_detail";
            } else {
                object = "stream_detail";
            }
        } else {
            object = "minitv_play";
            object3 = object2 = "video_play";
        }
        object2 = object;
        object = hj.i.a;
        long l26 = this.k;
        ((i)object).H((String)object2, (String)object3, l26, linkedHashMap);
        this.o();
    }

    public final void d() {
        long l8;
        this.c = l8 = System.currentTimeMillis();
        lg.a$a.f(lg.a.a, "video_play", "initView", false, 4, null);
    }

    public final void e() {
        long l8 = this.o;
        this.h(l8);
    }

    public final void f() {
        long l8;
        this.g = l8 = System.currentTimeMillis();
    }

    public final void g() {
        long l8 = this.g;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = System.currentTimeMillis();
            long l12 = this.g;
            l8 -= l12;
            this.f = l12 = this.f + l8;
            l11 = this.h + 1;
            this.h = (int)l11;
            this.g = l9;
        }
    }

    public final void h(long l8) {
        c c9;
        long l9;
        long l10;
        long l11 = 1L;
        long l12 = this.j;
        long l13 = l8 - l12;
        long l14 = l11 - l13;
        long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
        if (l15 <= 0 && (l10 = (l9 = l13 - (l11 = 1000L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            l13 = this.k;
            l12 = l8 - l12;
            this.k = l13 += l12;
        }
        this.j = l8;
        l12 = this.i;
        long l16 = l8 - l12;
        long l17 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
        if (l17 > 0) {
            this.i = l8;
        }
        if ((c9 = this.c()) != null) {
            l12 = this.k;
            c9.a(l12);
        }
    }

    public final void i() {
        long l8 = this.a.f().getDuration();
        this.q(l8);
        lg.a$a.f(lg.a.a, "video_play", "onRenderFirstFrame", false, 4, null);
        this.e = l8 = System.currentTimeMillis();
    }

    public final void j() {
        long l8;
        this.m = l8 = System.currentTimeMillis();
    }

    public final void k() {
        long l8 = this.m;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            l8 = System.currentTimeMillis();
            long l12 = this.m;
            l8 -= l12;
            this.n = l12 = this.n + l8;
            this.m = l9;
        }
    }

    public final void l() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        Object object = this.a.r();
        hashMap.put("subject_id", (String)object);
        String string2 = "float_back_to_detail";
        hashMap.put("action", string2);
        object = this.a.e();
        if (object == null) {
            object = "";
        }
        hashMap.put("ops", (String)object);
        object = hj.i.a;
        string2 = this.a.h();
        ((i)object).p(string2, hashMap);
    }

    public final void m() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        Object object = this.a.r();
        hashMap.put("subject_id", (String)object);
        String string2 = "float_close";
        hashMap.put("action", string2);
        object = this.a.e();
        if (object == null) {
            object = "";
        }
        hashMap.put("ops", (String)object);
        object = hj.i.a;
        string2 = this.a.h();
        ((i)object).p(string2, hashMap);
    }

    public final void n() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        Object object = this.a.r();
        hashMap.put("subject_id", (String)object);
        hashMap.put("action", "float_show");
        boolean bl = this.a.w();
        object = String.valueOf(bl);
        String string2 = "is_positive";
        hashMap.put(string2, (String)object);
        object = this.a.e();
        if (object == null) {
            object = "";
        }
        hashMap.put("ops", (String)object);
        object = hj.i.a;
        string2 = this.a.h();
        ((i)object).D(string2, hashMap);
    }

    public final void p(String string2) {
        Intrinsics.h(string2, "type");
        this.s = string2;
    }

    public final void q(long l8) {
        this.o = l8;
    }

    public final void r(String string2) {
        Intrinsics.h(string2, "url");
        this.q = string2;
    }
}

