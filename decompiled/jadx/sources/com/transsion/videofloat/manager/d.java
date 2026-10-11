package com.transsion.videofloat.manager;

import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import yj.c;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final px.a f70043a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f70044b;

    /* renamed from: c  reason: collision with root package name */
    private long f70045c;

    /* renamed from: d  reason: collision with root package name */
    private long f70046d;

    /* renamed from: e  reason: collision with root package name */
    private long f70047e;

    /* renamed from: f  reason: collision with root package name */
    private long f70048f;

    /* renamed from: g  reason: collision with root package name */
    private long f70049g;

    /* renamed from: h  reason: collision with root package name */
    private int f70050h;

    /* renamed from: i  reason: collision with root package name */
    private long f70051i;

    /* renamed from: j  reason: collision with root package name */
    private long f70052j;

    /* renamed from: k  reason: collision with root package name */
    private long f70053k;

    /* renamed from: l  reason: collision with root package name */
    private int f70054l;

    /* renamed from: m  reason: collision with root package name */
    private long f70055m;

    /* renamed from: n  reason: collision with root package name */
    private long f70056n;

    /* renamed from: o  reason: collision with root package name */
    private long f70057o;

    /* renamed from: p  reason: collision with root package name */
    private Integer f70058p;

    /* renamed from: q  reason: collision with root package name */
    private String f70059q = "";

    /* renamed from: r  reason: collision with root package name */
    private String f70060r;

    /* renamed from: s  reason: collision with root package name */
    private String f70061s;

    /* renamed from: t  reason: collision with root package name */
    private c f70062t;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f70063a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.videofloat.bean.FloatPlayType[] r0 = com.transsion.videofloat.bean.FloatPlayType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.videofloat.bean.FloatPlayType r1 = com.transsion.videofloat.bean.FloatPlayType.SHORT_TV     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.videofloat.bean.FloatPlayType r1 = com.transsion.videofloat.bean.FloatPlayType.STREAM     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.videofloat.bean.FloatPlayType r1 = com.transsion.videofloat.bean.FloatPlayType.LOCAL     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f70063a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.videofloat.manager.d.a.<clinit>():void");
        }
    }

    public d(px.a aVar, boolean z10) {
        Intrinsics.h(aVar, "floatBean");
        this.f70043a = aVar;
        this.f70044b = z10;
        if (z10) {
            q(aVar.f().getDuration());
        }
    }

    private final c c() {
        if (this.f70062t == null) {
            this.f70062t = (c) yj.a.f64358a.a(c.class);
        }
        return this.f70062t;
    }

    private final void o() {
        this.f70045c = 0;
        this.f70046d = 0;
        this.f70047e = 0;
        this.f70048f = 0;
        this.f70049g = 0;
        this.f70050h = 0;
        this.f70051i = 0;
        this.f70052j = 0;
        this.f70053k = 0;
        this.f70054l = 0;
        this.f70055m = 0;
        this.f70056n = 0;
        this.f70057o = 0;
        this.f70060r = null;
    }

    public final void a() {
        this.f70046d = System.currentTimeMillis();
        a.C0299a.f(lg.a.f27369a, "video_play", "addSurface", false, 4, (Object) null);
    }

    public final void b() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_positive", String.valueOf(this.f70043a.w()));
        String m11 = this.f70043a.m();
        String str7 = "";
        if (m11 == null) {
            m11 = str7;
        }
        linkedHashMap.put("post_id", m11);
        linkedHashMap.put("subject_id", this.f70043a.r());
        String str8 = this.f70061s;
        if (str8 != null) {
            str7 = str8;
        }
        linkedHashMap.put("play_type", str7);
        linkedHashMap.put("opt_type", "float");
        if (this.f70043a.q() > 0) {
            linkedHashMap.put("se", String.valueOf(this.f70043a.q()));
        }
        if (this.f70043a.c() > 0) {
            linkedHashMap.put("ep", String.valueOf(this.f70043a.c()));
        }
        String g11 = this.f70043a.g();
        if (!(g11 == null || g11.length() == 0)) {
            String g12 = this.f70043a.g();
            Intrinsics.e(g12);
            linkedHashMap.put(WebConstants.PAGE_FROM, g12);
        }
        String e11 = this.f70043a.e();
        if (!(e11 == null || e11.length() == 0)) {
            String e12 = this.f70043a.e();
            Intrinsics.e(e12);
            linkedHashMap.put("ops", e12);
        }
        if (this.f70043a.s() != null) {
            linkedHashMap.put("subject_type", String.valueOf(this.f70043a.s()));
        }
        String str9 = "0";
        if (this.f70047e > 0 || this.f70044b) {
            linkedHashMap.put("is_start", "1");
            long j11 = this.f70047e;
            if (j11 > 0) {
                long j12 = this.f70045c;
                if (j12 <= 0 || j11 <= 0) {
                    str3 = str9;
                } else {
                    str3 = String.valueOf(j11 - j12);
                }
                linkedHashMap.put("delay_v", str3);
                long j13 = this.f70046d;
                if (j13 > 0) {
                    long j14 = this.f70047e;
                    if (j14 > 0) {
                        str4 = String.valueOf(j14 - j13);
                        linkedHashMap.put("delay", str4);
                    }
                }
                str4 = str9;
                linkedHashMap.put("delay", str4);
            }
            linkedHashMap.put("buffer_time", String.valueOf(this.f70048f));
            linkedHashMap.put("buffer_count", String.valueOf(this.f70050h));
            linkedHashMap.put("play_complete", String.valueOf(((((float) this.f70051i) / ((float) this.f70057o)) * 100.0f) + (((float) this.f70054l) * 100.0f)));
            linkedHashMap.put("play_duration", String.valueOf(this.f70053k));
            linkedHashMap.put("pause_duration", String.valueOf(this.f70056n));
            linkedHashMap.put("completeCount", String.valueOf(this.f70054l));
            linkedHashMap.put("play_duration_float", String.valueOf(this.f70053k));
        } else {
            linkedHashMap.put("is_start", str9);
            if (this.f70045c > 0) {
                str5 = String.valueOf(System.currentTimeMillis() - this.f70045c);
            } else {
                str5 = str9;
            }
            linkedHashMap.put("delay_v", str5);
            if (this.f70046d > 0) {
                str6 = String.valueOf(System.currentTimeMillis() - this.f70046d);
            } else {
                str6 = str9;
            }
            linkedHashMap.put("delay", str6);
        }
        String str10 = this.f70060r;
        if (str10 != null) {
            linkedHashMap.put("is_preloaded", str10);
        }
        linkedHashMap.put("url", this.f70059q);
        if (this.f70043a.a()) {
            str9 = "1";
        }
        linkedHashMap.put("builtin", str9);
        long j15 = this.f70057o;
        if (j15 > 0) {
            linkedHashMap.put("total_duration", String.valueOf(j15));
        }
        linkedHashMap.put("player_type", "1");
        Integer num = this.f70058p;
        if (num != null) {
            linkedHashMap.put("error_code", String.valueOf(num));
        }
        c c11 = c();
        if (c11 != null) {
            c11.b(this.f70053k);
        }
        int i11 = a.f70063a[this.f70043a.i().ordinal()];
        if (i11 != 1) {
            str2 = "long_video_play";
            if (i11 == 2) {
                str = "stream_detail";
            } else if (i11 == 3) {
                str = "local_video_detail";
            } else {
                return;
            }
        } else {
            str = "minitv_play";
            str2 = "video_play";
        }
        i.f61672a.H(str, str2, this.f70053k, linkedHashMap);
        o();
    }

    public final void d() {
        this.f70045c = System.currentTimeMillis();
        a.C0299a.f(lg.a.f27369a, "video_play", "initView", false, 4, (Object) null);
    }

    public final void e() {
        h(this.f70057o);
    }

    public final void f() {
        this.f70049g = System.currentTimeMillis();
    }

    public final void g() {
        if (this.f70049g > 0) {
            this.f70048f += System.currentTimeMillis() - this.f70049g;
            this.f70050h++;
            this.f70049g = 0;
        }
    }

    public final void h(long j11) {
        long j12 = this.f70052j;
        long j13 = j11 - j12;
        if (1 <= j13 && j13 < 1000) {
            this.f70053k += j11 - j12;
        }
        this.f70052j = j11;
        if (j11 > this.f70051i) {
            this.f70051i = j11;
        }
        c c11 = c();
        if (c11 != null) {
            c11.a(this.f70053k);
        }
    }

    public final void i() {
        q(this.f70043a.f().getDuration());
        a.C0299a.f(lg.a.f27369a, "video_play", "onRenderFirstFrame", false, 4, (Object) null);
        this.f70047e = System.currentTimeMillis();
    }

    public final void j() {
        this.f70055m = System.currentTimeMillis();
    }

    public final void k() {
        if (this.f70055m != 0) {
            this.f70056n += System.currentTimeMillis() - this.f70055m;
            this.f70055m = 0;
        }
    }

    public final void l() {
        HashMap hashMap = new HashMap();
        hashMap.put("subject_id", this.f70043a.r());
        hashMap.put(EventConstants.KEY_ACTION, "float_back_to_detail");
        String e11 = this.f70043a.e();
        if (e11 == null) {
            e11 = "";
        }
        hashMap.put("ops", e11);
        i.f61672a.p(this.f70043a.h(), hashMap);
    }

    public final void m() {
        HashMap hashMap = new HashMap();
        hashMap.put("subject_id", this.f70043a.r());
        hashMap.put(EventConstants.KEY_ACTION, "float_close");
        String e11 = this.f70043a.e();
        if (e11 == null) {
            e11 = "";
        }
        hashMap.put("ops", e11);
        i.f61672a.p(this.f70043a.h(), hashMap);
    }

    public final void n() {
        HashMap hashMap = new HashMap();
        hashMap.put("subject_id", this.f70043a.r());
        hashMap.put(EventConstants.KEY_ACTION, "float_show");
        hashMap.put("is_positive", String.valueOf(this.f70043a.w()));
        String e11 = this.f70043a.e();
        if (e11 == null) {
            e11 = "";
        }
        hashMap.put("ops", e11);
        i.f61672a.D(this.f70043a.h(), hashMap);
    }

    public final void p(String str) {
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.f70061s = str;
    }

    public final void q(long j11) {
        this.f70057o = j11;
    }

    public final void r(String str) {
        Intrinsics.h(str, "url");
        this.f70059q = str;
    }
}
