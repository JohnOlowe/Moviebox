/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer;

import android.text.TextUtils;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.orplayer.ORPlayerPreloadManager;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.g;
import hj.i;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import ko.l0;
import kotlin.jvm.internal.Intrinsics;
import yj.a;
import yj.a$a;
import yj.c;

public final class b {
    private String A;
    private int B;
    private c C;
    private String D;
    private String E;
    private int F;
    private String G;
    private final String a;
    private g b;
    private String c;
    private PostSubjectItem d;
    private long e;
    private long f;
    private long g;
    private long h;
    private long i;
    private int j;
    private Double k;
    private long l;
    private long m;
    private long n;
    private int o;
    private long p;
    private long q;
    private Double r;
    private long s;
    private Integer t;
    private String u;
    private String v;
    private String w;
    private boolean x;
    private boolean y;
    private String z;

    public b() {
        String string2;
        this.a = string2 = b.class.getSimpleName();
        this.y = true;
        this.z = string2 = "";
        this.A = string2;
        this.B = -1;
        this.D = string2;
        this.E = string2;
        this.G = "postdetail";
    }

    public static /* synthetic */ void e(b b9, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        b9.d(bl);
    }

    private final c f() {
        Object object = this.C;
        if (object == null) {
            object = yj.a.a;
            Class<c> clazz = c.class;
            this.C = object = (c)((a$a)object).a(clazz);
        }
        return this.C;
    }

    private final void q(boolean bl) {
        long l8;
        this.e = l8 = 0L;
        this.f = l8;
        this.g = l8;
        this.h = l8;
        this.i = l8;
        this.j = 0;
        this.l = l8;
        this.m = l8;
        this.n = l8;
        this.o = 0;
        this.p = l8;
        this.q = l8;
        this.s = l8;
        if (!bl) {
            int n8;
            this.B = n8 = -1;
            this.x = false;
        }
    }

    public final void A(String string2) {
        Intrinsics.h(string2, "url");
        this.A = string2;
    }

    public final void a(int n8, int n9) {
        long l8;
        this.f = l8 = System.currentTimeMillis();
        lg.a$a.f(lg.a.a, "video_play", "addSurface", false, 4, null);
    }

    public final void b() {
        LinkedHashMap<String, String> linkedHashMap = lg.a.a;
        Object object = this.a;
        Intrinsics.g(object, "TAG");
        lg.a$a.f((lg.a$a)((Object)linkedHashMap), (String)object, "clickPause", false, 4, null);
        linkedHashMap = new LinkedHashMap<String, String>();
        String string2 = "module_name";
        linkedHashMap.put(string2, "pause");
        object = hj.i.a;
        String string3 = this.G;
        ((i)object).s(string3, string2, linkedHashMap);
    }

    public final void c() {
        LinkedHashMap<String, String> linkedHashMap = lg.a.a;
        Object object = this.a;
        Intrinsics.g(object, "TAG");
        lg.a$a.f((lg.a$a)((Object)linkedHashMap), (String)object, "clickPlay", false, 4, null);
        linkedHashMap = new LinkedHashMap<String, String>();
        String string2 = "module_name";
        linkedHashMap.put(string2, "play");
        object = hj.i.a;
        String string3 = this.G;
        ((i)object).s(string3, string2, linkedHashMap);
    }

    public final void d(boolean bl) {
        long l8;
        long l9;
        float f9;
        int n8;
        String string2;
        Serializable serializable;
        Object object;
        Object object2;
        long l10;
        boolean bl2;
        b b9;
        block35: {
            String string3;
            block34: {
                double d9;
                double d10;
                double d11;
                int n9;
                float f10;
                long l11;
                long l12;
                String string4;
                String string5;
                b9 = this;
                bl2 = bl;
                long l13 = this.e;
                l10 = 0L;
                long l14 = l13 == l10 ? 0 : (l13 < l10 ? -1 : 1);
                object2 = "TAG";
                if (l14 == false && (l14 = (long)this.x) == false) {
                    lg.a$a a$a = lg.a.a;
                    String string6 = this.a;
                    Intrinsics.g(string6, (String)object2);
                    lg.a$a.f(a$a, string6, "exitPlay, return", false, 4, null);
                    return;
                }
                l14 = (long)b9.x;
                if (l14 == false) {
                    object = lg.a.a;
                    string5 = b9.a;
                    Intrinsics.g(string5, (String)object2);
                    serializable = new StringBuilder();
                    object2 = "curVideoIsApp2Background = ";
                    ((StringBuilder)serializable).append((String)object2);
                    ((StringBuilder)serializable).append(bl2);
                    string4 = ((StringBuilder)serializable).toString();
                    int n10 = 4;
                    string2 = null;
                    lg.a$a.v((lg.a$a)object, string5, string4, false, n10, null);
                    b9.x = bl2;
                }
                serializable = new LinkedHashMap();
                object2 = b9.d;
                object = "";
                if (object2 == null || (object2 = ((PostSubjectItem)object2).getPostId()) == null) {
                    object2 = object;
                }
                serializable.put("post_id", object2);
                string5 = b9.D;
                serializable.put("opt_type", string5);
                object2 = b9.d;
                if (object2 == null || (object2 = ((PostSubjectItem)object2).getSubject()) == null || (object2 = ((Subject)object2).getSubjectId()) == null) {
                    object2 = object;
                }
                string5 = "subject_id";
                serializable.put(string5, object2);
                object2 = b9.u;
                if (object2 == null) {
                    object2 = object;
                }
                string5 = "base_post_id";
                serializable.put(string5, object2);
                object2 = b9.d;
                if (object2 == null || (object2 = ((PostSubjectItem)object2).getItemType()) == null) {
                    object2 = object;
                }
                serializable.put("item_type", object2);
                string5 = b9.E;
                serializable.put("ep", string5);
                object2 = b9.v;
                if (object2 == null) {
                    object2 = object;
                }
                serializable.put("base_item_type", object2);
                object2 = b9.d;
                int n11 = 0;
                float f11 = 0.0f;
                string5 = null;
                if (object2 != null && (object2 = ((PostSubjectItem)object2).getSubject()) != null) {
                    object2 = ((Subject)object2).getHasResource();
                } else {
                    n8 = 0;
                    object2 = null;
                    f9 = 0.0f;
                }
                object2 = String.valueOf(object2);
                string4 = "has_resource";
                serializable.put(string4, object2);
                object2 = b9.z;
                int n12 = object2.length();
                if (n12 == 0) {
                    object2 = hj.i.a.i();
                }
                string4 = "page_from";
                serializable.put(string4, object2);
                object2 = b9.d;
                if (object2 != null) {
                    string5 = ((PostSubjectItem)object2).getRec_ops();
                }
                if ((n8 = TextUtils.isEmpty(string5)) == 0) {
                    object2 = b9.d;
                    if (object2 == null || (object2 = ((PostSubjectItem)object2).getRec_ops()) == null) {
                        object2 = object;
                    }
                    string5 = "ops";
                    serializable.put(string5, object2);
                }
                if ((n8 = ((l0)(object2 = l0.a)).i()) != 0) {
                    object2 = b9.w;
                    if (object2 != null && (n8 = object2.length()) != 0) {
                        object2 = b9.w;
                        if (object2 != null) {
                            object = object2;
                        }
                        object2 = "subpage_name";
                        serializable.put(object2, object);
                    }
                    if ((n8 = b9.F) > 0) {
                        object = "subject_type";
                        object2 = String.valueOf(n8);
                        serializable.put(object, object2);
                    }
                }
                l9 = b9.g;
                n8 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
                object = "delay";
                string5 = "delay_v";
                string4 = "is_start";
                string2 = "1";
                string3 = "0";
                if (n8 <= 0 && ((n8 = (int)(b9.x ? 1 : 0)) == 0 || (n8 = (int)((l12 = (l11 = b9.n) - l10) == 0L ? 0 : (l12 < 0L ? -1 : 1))) <= 0)) {
                    serializable.put(string4, string3);
                    l11 = b9.e;
                    n8 = l11 == l10 ? 0 : (l11 < l10 ? -1 : 1);
                    if (n8 > 0) {
                        l11 = System.currentTimeMillis();
                        long l15 = b9.e;
                        object2 = String.valueOf(l11 -= l15);
                    } else {
                        object2 = string3;
                    }
                    serializable.put(string5, object2);
                    long l16 = b9.f;
                    n8 = l16 == l10 ? 0 : (l16 < l10 ? -1 : 1);
                    if (n8 > 0) {
                        l16 = System.currentTimeMillis();
                        l11 = b9.f;
                        object2 = String.valueOf(l16 -= l11);
                    } else {
                        object2 = string3;
                    }
                    serializable.put(object, object2);
                } else {
                    long l17;
                    long l18;
                    long l19;
                    serializable.put(string4, string2);
                    l11 = b9.e;
                    n8 = l11 == l10 ? 0 : (l11 < l10 ? -1 : 1);
                    object2 = n8 > 0 && (n8 = (int)((l19 = (l18 = b9.g) - l10) == 0L ? 0 : (l19 < 0L ? -1 : 1))) > 0 ? String.valueOf(l18 -= l11) : string3;
                    serializable.put(string5, object2);
                    long l20 = b9.f;
                    n8 = l20 == l10 ? 0 : (l20 < l10 ? -1 : 1);
                    object2 = n8 > 0 && (n8 = (int)((l17 = (l11 = b9.g) - l10) == 0L ? 0 : (l17 < 0L ? -1 : 1))) > 0 ? String.valueOf(l11 -= l20) : string3;
                    serializable.put(object, object2);
                    object2 = String.valueOf(b9.h);
                    serializable.put("buffer_time", object2);
                    object2 = String.valueOf(b9.j);
                    serializable.put("buffer_count", object2);
                    f9 = b9.l;
                    f10 = b9.s;
                    f9 /= f10;
                    n9 = 1120403456;
                    f10 = 100.0f;
                    f9 *= f10;
                    n11 = b9.o;
                    f11 = (float)n11 * f10;
                    object2 = String.valueOf(f9 += f11);
                    serializable.put("play_complete", object2);
                    object2 = String.valueOf(b9.n);
                    serializable.put("play_duration", object2);
                    l9 = b9.q;
                    object2 = String.valueOf(l9);
                    serializable.put("pause_duration", object2);
                    n8 = b9.o;
                    object2 = String.valueOf(n8);
                    object = "completeCount";
                    serializable.put(object, object2);
                }
                object2 = b9.k;
                l9 = 0L;
                double d12 = 0.0;
                if (object2 != null && (n8 = (int)((d11 = (d10 = ((Number)object2).doubleValue()) - d12) == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1))) > 0) {
                    object2 = String.valueOf(b9.k);
                    string4 = "redundancyRate";
                    serializable.put(string4, object2);
                }
                if ((object2 = b9.r) != null && (n8 = (int)((d9 = (d10 = ((Number)object2).doubleValue()) - d12) == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1))) > 0) {
                    object2 = String.valueOf(b9.r);
                    object = "poolPercentDouble";
                    serializable.put(object, object2);
                }
                object2 = bl2 ? string2 : string3;
                serializable.put("app_to_background", object2);
                object2 = ORPlayerPreloadManager.i.a();
                object = b9.A;
                n8 = ((ORPlayerPreloadManager)object2).e((String)object) ? 1 : 0;
                object2 = n8 != 0 ? string2 : string3;
                serializable.put("is_preloaded", object2);
                object = b9.A;
                serializable.put("url", object);
                object2 = b9.d;
                if (object2 == null) break block34;
                n8 = ((PostSubjectItem)object2).getBuiltIn() ? 1 : 0;
                n9 = 1;
                f10 = Float.MIN_VALUE;
                if (n8 == n9) break block35;
            }
            string2 = string3;
        }
        object2 = "builtin";
        serializable.put(object2, string2);
        l9 = b9.s;
        n8 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        if (n8 > 0) {
            object2 = "total_duration";
            object = String.valueOf(l9);
            serializable.put(object2, object);
        }
        if ((n8 = b9.B) >= 0) {
            object = "position";
            object2 = String.valueOf(n8);
            serializable.put(object, object2);
        }
        if ((object2 = b9.t) != null) {
            object2 = String.valueOf(object2);
            object = "error_code";
            serializable.put(object, object2);
        }
        if ((n8 = (int)(b9.x ? 1 : 0)) != 0 && (n8 = (int)((l8 = (l9 = b9.n) - l10) == 0L ? 0 : (l8 < 0L ? -1 : 1))) <= 0 && (n8 = (int)(b9.y ? 1 : 0)) == 0) {
            return;
        }
        if (bl2) {
            n8 = 0;
            f9 = 0.0f;
            object2 = null;
            b9.y = false;
        }
        if ((object2 = this.f()) != null) {
            l10 = b9.n;
            object2.b(l10);
        }
        i i8 = hj.i.a;
        String string7 = b9.G;
        long l21 = b9.n;
        i8.H(string7, "video_play", l21, (Map)((Object)serializable));
        this.q(bl);
    }

    public final void g() {
        long l8;
        this.e = l8 = System.currentTimeMillis();
        this.y = true;
        lg.a$a.f(lg.a.a, "video_play", "initView", false, 4, null);
    }

    public final void h() {
        long l8;
        this.i = l8 = System.currentTimeMillis();
    }

    public final void i() {
        long l8 = this.i;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = System.currentTimeMillis();
            long l12 = this.i;
            l8 -= l12;
            this.h = l12 = this.h + l8;
            l11 = this.j + 1;
            this.j = (int)l11;
            this.i = l9;
        }
    }

    public final void j() {
        int n8;
        this.o = n8 = this.o + 1;
        this.l = 0L;
    }

    public final void k(PlayError object) {
        Intrinsics.h(object, "errorInfo");
        this.t = object = ((PlayError)object).getErrorCode();
    }

    public final void l(long l8) {
        c c9;
        long l9;
        long l10;
        g g9 = this.b;
        long l11 = g9 != null ? g9.getDuration() : 0L;
        this.s = l11;
        l11 = this.m;
        long l12 = l8 - l11;
        long l13 = 1L;
        long l14 = l13 == l12 ? 0 : (l13 < l12 ? -1 : 1);
        if (l14 <= 0 && (l10 = (l9 = l12 - (l13 = 1000L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            l12 = this.n;
            l11 = l8 - l11;
            this.n = l12 += l11;
        }
        this.m = l8;
        l11 = this.l;
        long l15 = l8 - l11;
        long l16 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
        if (l16 > 0) {
            this.l = l8;
        }
        if ((c9 = this.f()) != null) {
            l11 = this.n;
            c9.a(l11);
        }
    }

    public final void m() {
        long l8;
        lg.a$a.f(lg.a.a, "video_play", "onRenderFirstFrame", false, 4, null);
        this.g = l8 = System.currentTimeMillis();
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
        com.transsion.postdetail.layer.b.e(this, false, 1, null);
    }

    public final void r(String string2) {
        this.v = string2;
    }

    public final void s(String string2) {
        this.u = string2;
    }

    public final void t(String string2) {
        Intrinsics.h(string2, "pageFrom");
        this.z = string2;
    }

    public final void u(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.G = string2;
    }

    public final void v(g g9) {
        Intrinsics.h(g9, "orPlayer");
        lg.a$a a$a = lg.a.a;
        String string2 = this.a;
        Intrinsics.g(string2, "TAG");
        lg.a$a.f(a$a, string2, "setPlayer----->", false, 4, null);
        this.b = g9;
    }

    public final void w(Integer n8) {
        int n9 = n8 != null ? n8 : -1;
        this.B = n9;
    }

    public final void x(String string2, PostSubjectItem postSubjectItem) {
        lg.a$a a$a = lg.a.a;
        String string3 = this.a;
        Intrinsics.g(string3, "TAG");
        lg.a$a.f(a$a, string3, "setPostData----->", false, 4, null);
        this.c = string2;
        this.d = postSubjectItem;
    }

    public final void y(int n8) {
        this.F = n8;
    }

    public final void z(String string2) {
        Intrinsics.h(string2, "subpageName");
        this.w = string2;
    }
}

