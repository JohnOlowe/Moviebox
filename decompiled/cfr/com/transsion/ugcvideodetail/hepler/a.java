/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import com.transsion.player.orplayer.ORPlayerPreloadManager;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.g;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import hj.i;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import yj.a$a;
import yj.c;

public final class a {
    private final String a;
    private final String b;
    private final String c;
    private g d;
    private UGCVideo e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private int k;
    private long l;
    private long m;
    private long n;
    private int o;
    private long p;
    private long q;
    private long r;
    private Integer s;
    private boolean t;
    private boolean u;
    private String v;
    private int w;
    private c x;
    private String y;
    private int z;

    public a(String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.a = string2;
        this.b = string3;
        this.c = string2 = a.class.getSimpleName();
        this.u = true;
        this.v = string2 = "";
        this.w = -1;
        this.y = string2;
    }

    public static /* synthetic */ void d(a a9, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        a9.b(bl);
    }

    private final c e() {
        Object object = this.x;
        if (object == null) {
            object = yj.a.a;
            Class<c> clazz = c.class;
            this.x = object = (c)((a$a)object).a(clazz);
        }
        return this.x;
    }

    private final void q(boolean bl) {
        long l8;
        this.f = l8 = 0L;
        this.g = l8;
        this.h = l8;
        this.i = l8;
        this.j = l8;
        this.k = 0;
        this.l = l8;
        this.m = l8;
        this.n = l8;
        this.o = 0;
        this.p = l8;
        this.q = l8;
        this.r = l8;
        if (!bl) {
            int n8;
            this.w = n8 = -1;
            this.t = false;
        }
    }

    public final void a() {
        long l8;
        this.g = l8 = System.currentTimeMillis();
        lg.a$a.f(lg.a.a, "video_play", "addSurface", false, 4, null);
    }

    public final void b(boolean bl) {
        long l8;
        float f9;
        long l9;
        long l10;
        String string2;
        String string3;
        Serializable serializable;
        String string4;
        Object object;
        a a9 = this;
        boolean bl2 = bl;
        long l11 = this.f;
        long l12 = 0L;
        long l13 = l11 == l12 ? 0 : (l11 < l12 ? -1 : 1);
        Object object2 = "TAG";
        if (l13 == false && (l13 = (long)this.t) == false) {
            lg.a$a a$a = lg.a.a;
            String string5 = this.c;
            Intrinsics.g(string5, (String)object2);
            lg.a$a.f(a$a, string5, "exitPlay, return", false, 4, null);
            return;
        }
        l13 = (long)a9.t;
        if (l13 == false) {
            object = lg.a.a;
            string4 = a9.c;
            Intrinsics.g(string4, (String)object2);
            serializable = new StringBuilder();
            object2 = "curVideoIsApp2Background = ";
            ((StringBuilder)serializable).append((String)object2);
            ((StringBuilder)serializable).append(bl2);
            string3 = ((StringBuilder)serializable).toString();
            int n8 = 4;
            string2 = null;
            lg.a$a.v((lg.a$a)object, string4, string3, false, n8, null);
            a9.t = bl2;
        }
        serializable = new LinkedHashMap();
        object = a9.y;
        serializable.put("ep", object);
        object2 = a9.b;
        if (object2 == null) {
            object2 = hj.i.a.i();
        }
        object = "page_from";
        serializable.put(object, object2);
        object2 = a9.e;
        if (object2 == null || (object2 = ((UGCVideo)object2).getOps()) == null) {
            object2 = "";
        }
        object = "ops";
        serializable.put(object, object2);
        int n9 = a9.z;
        if (n9 > 0) {
            object = "subject_type";
            object2 = String.valueOf(n9);
            serializable.put(object, object2);
        }
        long l14 = a9.h;
        n9 = l14 == l12 ? 0 : (l14 < l12 ? -1 : 1);
        object = "delay";
        string4 = "delay_v";
        string3 = "is_start";
        string2 = "1";
        String string6 = "0";
        if (n9 <= 0 && ((n9 = (int)(a9.t ? 1 : 0)) == 0 || (n9 = (int)((l10 = (l9 = a9.n) - l12) == 0L ? 0 : (l10 < 0L ? -1 : 1))) <= 0)) {
            serializable.put(string3, string6);
            l9 = a9.f;
            n9 = l9 == l12 ? 0 : (l9 < l12 ? -1 : 1);
            if (n9 > 0) {
                l9 = System.currentTimeMillis();
                long l15 = a9.f;
                object2 = String.valueOf(l9 -= l15);
            } else {
                object2 = string6;
            }
            serializable.put(string4, object2);
            long l16 = a9.g;
            n9 = l16 == l12 ? 0 : (l16 < l12 ? -1 : 1);
            if (n9 > 0) {
                l16 = System.currentTimeMillis();
                l9 = a9.g;
                object2 = String.valueOf(l16 -= l9);
            } else {
                object2 = string6;
            }
            serializable.put(object, object2);
        } else {
            long l17;
            long l18;
            long l19;
            serializable.put(string3, string2);
            l9 = a9.f;
            n9 = l9 == l12 ? 0 : (l9 < l12 ? -1 : 1);
            object2 = n9 > 0 && (n9 = (int)((l19 = (l18 = a9.h) - l12) == 0L ? 0 : (l19 < 0L ? -1 : 1))) > 0 ? String.valueOf(l18 -= l9) : string6;
            serializable.put(string4, object2);
            long l20 = a9.g;
            n9 = l20 == l12 ? 0 : (l20 < l12 ? -1 : 1);
            object2 = n9 > 0 && (n9 = (int)((l17 = (l9 = a9.h) - l12) == 0L ? 0 : (l17 < 0L ? -1 : 1))) > 0 ? String.valueOf(l9 -= l20) : string6;
            serializable.put(object, object2);
            object2 = String.valueOf(a9.i);
            serializable.put("buffer_time", object2);
            object2 = String.valueOf(a9.k);
            serializable.put("buffer_count", object2);
            f9 = a9.l;
            float f10 = a9.r;
            f9 /= f10;
            f10 = 100.0f;
            f9 *= f10;
            int n10 = a9.o;
            float f11 = (float)n10 * f10;
            object2 = String.valueOf(f9 += f11);
            serializable.put("play_complete", object2);
            object2 = String.valueOf(a9.n);
            serializable.put("play_duration", object2);
            l14 = a9.q;
            object2 = String.valueOf(l14);
            serializable.put("pause_duration", object2);
            n9 = a9.o;
            object2 = String.valueOf(n9);
            object = "completeCount";
            serializable.put(object, object2);
        }
        object2 = bl2 ? string2 : string6;
        serializable.put("app_to_background", object2);
        object2 = ORPlayerPreloadManager.i.a();
        object = a9.v;
        n9 = ((ORPlayerPreloadManager)object2).e((String)object) ? 1 : 0;
        if (n9 == 0) {
            string2 = string6;
        }
        serializable.put("is_preloaded", string2);
        object2 = "url";
        object = a9.v;
        serializable.put(object2, object);
        l14 = a9.r;
        n9 = l14 == l12 ? 0 : (l14 < l12 ? -1 : 1);
        if (n9 > 0) {
            object2 = "total_duration";
            object = String.valueOf(l14);
            serializable.put(object2, object);
        }
        if ((n9 = a9.w) >= 0) {
            object = "position";
            object2 = String.valueOf(n9);
            serializable.put(object, object2);
        }
        if ((object2 = a9.s) != null) {
            object2 = String.valueOf(object2);
            object = "error_code";
            serializable.put(object, object2);
        }
        if ((n9 = (int)(a9.t ? 1 : 0)) != 0 && (n9 = (int)((l8 = (l14 = a9.n) - l12) == 0L ? 0 : (l8 < 0L ? -1 : 1))) <= 0 && (n9 = (int)(a9.u ? 1 : 0)) == 0) {
            return;
        }
        if (bl2) {
            n9 = 0;
            f9 = 0.0f;
            object2 = null;
            a9.u = false;
        }
        if ((object2 = this.e()) != null) {
            l12 = a9.n;
            object2.b(l12);
        }
        i i8 = hj.i.a;
        String string7 = a9.a;
        long l21 = a9.n;
        i8.H(string7, "video_play", l21, (Map)((Object)serializable));
        this.q(bl);
    }

    public final void c(boolean bl, boolean bl2) {
        if (bl) {
            this.b(bl2);
        } else {
            this.q(bl2);
        }
    }

    public final void f() {
        long l8;
        this.f = l8 = System.currentTimeMillis();
        this.u = true;
        lg.a$a.f(lg.a.a, "video_play", "initView", false, 4, null);
    }

    public final void g() {
        long l8 = this.r;
        this.l(l8);
    }

    public final void h() {
        long l8;
        this.j = l8 = System.currentTimeMillis();
    }

    public final void i() {
        long l8 = this.j;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = System.currentTimeMillis();
            long l12 = this.j;
            l8 -= l12;
            this.i = l12 = this.i + l8;
            l11 = this.k + 1;
            this.k = (int)l11;
            this.j = l9;
        }
    }

    public final void j() {
        int n8;
        this.o = n8 = this.o + 1;
        this.l = 0L;
    }

    public final void k(PlayError object) {
        Intrinsics.h(object, "errorInfo");
        this.s = object = ((PlayError)object).getErrorCode();
    }

    public final void l(long l8) {
        c c9;
        long l9;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14 = this.r;
        long l15 = 0L;
        long l16 = l14 - l15;
        long l17 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
        if (l17 <= 0) {
            g g9 = this.d;
            if (g9 != null) {
                l15 = g9.getDuration();
            }
            this.r = l15;
        }
        if ((l13 = (l12 = (l11 = 1L) - (l15 = l8 - (l14 = this.m))) == 0L ? 0 : (l12 < 0L ? -1 : 1)) <= 0 && (l10 = (l9 = l15 - (l11 = 1000L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            l15 = this.n;
            l14 = l8 - l14;
            this.n = l15 += l14;
        }
        this.m = l8;
        l14 = this.l;
        long l18 = l8 - l14;
        l17 = l18 == 0L ? 0 : (l18 < 0L ? -1 : 1);
        if (l17 > 0) {
            this.l = l8;
        }
        if ((c9 = this.e()) != null) {
            l14 = this.n;
            c9.a(l14);
        }
    }

    public final void m() {
        long l8;
        lg.a$a.f(lg.a.a, "video_play", "onRenderFirstFrame", false, 4, null);
        this.h = l8 = System.currentTimeMillis();
    }

    public final void n() {
        long l8;
        this.p = l8 = System.currentTimeMillis();
    }

    public final void o() {
        long l8 = this.p;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            l8 = System.currentTimeMillis();
            long l12 = this.p;
            l8 -= l12;
            this.q = l12 = this.q + l8;
            this.p = l9;
        }
    }

    public final void p() {
        com.transsion.ugcvideodetail.hepler.a.d(this, false, 1, null);
    }

    public final void r(Integer n8) {
        int n9 = n8 != null ? n8 : -1;
        this.w = n9;
    }

    public final void s(UGCVideo uGCVideo) {
        lg.a$a a$a = lg.a.a;
        String string2 = this.c;
        Intrinsics.g(string2, "TAG");
        lg.a$a.f(a$a, string2, "setData----->", false, 4, null);
        this.e = uGCVideo;
    }

    public final void t(g g9) {
        lg.a$a a$a = lg.a.a;
        String string2 = this.c;
        Intrinsics.g(string2, "TAG");
        lg.a$a.f(a$a, string2, "setPlayer----->", false, 4, null);
        this.d = g9;
    }

    public final void u(String string2) {
        Intrinsics.h(string2, "url");
        this.v = string2;
    }
}

