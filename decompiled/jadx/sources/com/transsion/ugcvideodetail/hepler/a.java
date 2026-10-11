package com.transsion.ugcvideodetail.hepler;

import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.g;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import yj.c;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f68429a;

    /* renamed from: b  reason: collision with root package name */
    private final String f68430b;

    /* renamed from: c  reason: collision with root package name */
    private final String f68431c = a.class.getSimpleName();

    /* renamed from: d  reason: collision with root package name */
    private g f68432d;

    /* renamed from: e  reason: collision with root package name */
    private UGCVideo f68433e;

    /* renamed from: f  reason: collision with root package name */
    private long f68434f;

    /* renamed from: g  reason: collision with root package name */
    private long f68435g;

    /* renamed from: h  reason: collision with root package name */
    private long f68436h;

    /* renamed from: i  reason: collision with root package name */
    private long f68437i;

    /* renamed from: j  reason: collision with root package name */
    private long f68438j;

    /* renamed from: k  reason: collision with root package name */
    private int f68439k;

    /* renamed from: l  reason: collision with root package name */
    private long f68440l;

    /* renamed from: m  reason: collision with root package name */
    private long f68441m;

    /* renamed from: n  reason: collision with root package name */
    private long f68442n;

    /* renamed from: o  reason: collision with root package name */
    private int f68443o;

    /* renamed from: p  reason: collision with root package name */
    private long f68444p;

    /* renamed from: q  reason: collision with root package name */
    private long f68445q;

    /* renamed from: r  reason: collision with root package name */
    private long f68446r;

    /* renamed from: s  reason: collision with root package name */
    private Integer f68447s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f68448t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f68449u = true;

    /* renamed from: v  reason: collision with root package name */
    private String f68450v = "";

    /* renamed from: w  reason: collision with root package name */
    private int f68451w = -1;

    /* renamed from: x  reason: collision with root package name */
    private c f68452x;

    /* renamed from: y  reason: collision with root package name */
    private String f68453y = "";

    /* renamed from: z  reason: collision with root package name */
    private int f68454z;

    public a(String str, String str2) {
        Intrinsics.h(str, "pageName");
        this.f68429a = str;
        this.f68430b = str2;
    }

    public static /* synthetic */ void d(a aVar, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        aVar.b(z10);
    }

    private final c e() {
        if (this.f68452x == null) {
            this.f68452x = (c) yj.a.f64358a.a(c.class);
        }
        return this.f68452x;
    }

    private final void q(boolean z10) {
        this.f68434f = 0;
        this.f68435g = 0;
        this.f68436h = 0;
        this.f68437i = 0;
        this.f68438j = 0;
        this.f68439k = 0;
        this.f68440l = 0;
        this.f68441m = 0;
        this.f68442n = 0;
        this.f68443o = 0;
        this.f68444p = 0;
        this.f68445q = 0;
        this.f68446r = 0;
        if (!z10) {
            this.f68451w = -1;
            this.f68448t = false;
        }
    }

    public final void a() {
        this.f68435g = System.currentTimeMillis();
        a.C0299a.f(lg.a.f27369a, "video_play", "addSurface", false, 4, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x00ea  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(boolean r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            long r2 = r0.f68434f
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            java.lang.String r3 = "TAG"
            if (r2 != 0) goto L_0x0022
            boolean r2 = r0.f68448t
            if (r2 != 0) goto L_0x0022
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r7 = r0.f68431c
            kotlin.jvm.internal.Intrinsics.g(r7, r3)
            r10 = 4
            r11 = 0
            java.lang.String r8 = "exitPlay, return"
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            return
        L_0x0022:
            boolean r2 = r0.f68448t
            if (r2 != 0) goto L_0x0046
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r7 = r0.f68431c
            kotlin.jvm.internal.Intrinsics.g(r7, r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "curVideoIsApp2Background = "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r8 = r2.toString()
            r10 = 4
            r11 = 0
            r9 = 0
            lg.a.C0299a.v(r6, r7, r8, r9, r10, r11)
            r0.f68448t = r1
        L_0x0046:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r3 = "ep"
            java.lang.String r6 = r0.f68453y
            r2.put(r3, r6)
            java.lang.String r3 = r0.f68430b
            if (r3 != 0) goto L_0x005c
            hj.i r3 = hj.i.f61672a
            java.lang.String r3 = r3.i()
        L_0x005c:
            java.lang.String r6 = "page_from"
            r2.put(r6, r3)
            com.transsion.ugcvideodetail.api.bean.UGCVideo r3 = r0.f68433e
            if (r3 == 0) goto L_0x006b
            java.lang.String r3 = r3.getOps()
            if (r3 != 0) goto L_0x006d
        L_0x006b:
            java.lang.String r3 = ""
        L_0x006d:
            java.lang.String r6 = "ops"
            r2.put(r6, r3)
            int r3 = r0.f68454z
            if (r3 <= 0) goto L_0x007f
            java.lang.String r6 = "subject_type"
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.put(r6, r3)
        L_0x007f:
            long r6 = r0.f68436h
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            java.lang.String r6 = "delay"
            java.lang.String r7 = "delay_v"
            java.lang.String r8 = "is_start"
            java.lang.String r9 = "1"
            java.lang.String r10 = "0"
            if (r3 > 0) goto L_0x00cb
            boolean r3 = r0.f68448t
            if (r3 == 0) goto L_0x009a
            long r11 = r0.f68442n
            int r3 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x009a
            goto L_0x00cb
        L_0x009a:
            r2.put(r8, r10)
            long r11 = r0.f68434f
            int r3 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x00af
            long r11 = java.lang.System.currentTimeMillis()
            long r13 = r0.f68434f
            long r11 = r11 - r13
            java.lang.String r3 = java.lang.String.valueOf(r11)
            goto L_0x00b0
        L_0x00af:
            r3 = r10
        L_0x00b0:
            r2.put(r7, r3)
            long r7 = r0.f68435g
            int r3 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x00c5
            long r7 = java.lang.System.currentTimeMillis()
            long r11 = r0.f68435g
            long r7 = r7 - r11
            java.lang.String r3 = java.lang.String.valueOf(r7)
            goto L_0x00c6
        L_0x00c5:
            r3 = r10
        L_0x00c6:
            r2.put(r6, r3)
            goto L_0x0149
        L_0x00cb:
            r2.put(r8, r9)
            long r11 = r0.f68434f
            int r3 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x00e0
            long r13 = r0.f68436h
            int r3 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x00e0
            long r13 = r13 - r11
            java.lang.String r3 = java.lang.String.valueOf(r13)
            goto L_0x00e1
        L_0x00e0:
            r3 = r10
        L_0x00e1:
            r2.put(r7, r3)
            long r7 = r0.f68435g
            int r3 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x00f6
            long r11 = r0.f68436h
            int r3 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x00f6
            long r11 = r11 - r7
            java.lang.String r3 = java.lang.String.valueOf(r11)
            goto L_0x00f7
        L_0x00f6:
            r3 = r10
        L_0x00f7:
            r2.put(r6, r3)
            long r6 = r0.f68437i
            java.lang.String r3 = java.lang.String.valueOf(r6)
            java.lang.String r6 = "buffer_time"
            r2.put(r6, r3)
            int r3 = r0.f68439k
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r6 = "buffer_count"
            r2.put(r6, r3)
            long r6 = r0.f68440l
            float r3 = (float) r6
            long r6 = r0.f68446r
            float r6 = (float) r6
            float r3 = r3 / r6
            r6 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3 * r6
            int r7 = r0.f68443o
            float r7 = (float) r7
            float r7 = r7 * r6
            float r3 = r3 + r7
            java.lang.String r6 = "play_complete"
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.put(r6, r3)
            long r6 = r0.f68442n
            java.lang.String r3 = java.lang.String.valueOf(r6)
            java.lang.String r6 = "play_duration"
            r2.put(r6, r3)
            long r6 = r0.f68445q
            java.lang.String r3 = java.lang.String.valueOf(r6)
            java.lang.String r6 = "pause_duration"
            r2.put(r6, r3)
            int r3 = r0.f68443o
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r6 = "completeCount"
            r2.put(r6, r3)
        L_0x0149:
            if (r1 == 0) goto L_0x014d
            r3 = r9
            goto L_0x014e
        L_0x014d:
            r3 = r10
        L_0x014e:
            java.lang.String r6 = "app_to_background"
            r2.put(r6, r3)
            com.transsion.player.orplayer.ORPlayerPreloadManager$a r3 = com.transsion.player.orplayer.ORPlayerPreloadManager.f57298i
            com.transsion.player.orplayer.ORPlayerPreloadManager r3 = r3.a()
            java.lang.String r6 = r0.f68450v
            boolean r3 = r3.e(r6)
            if (r3 == 0) goto L_0x0162
            goto L_0x0163
        L_0x0162:
            r9 = r10
        L_0x0163:
            java.lang.String r3 = "is_preloaded"
            r2.put(r3, r9)
            java.lang.String r3 = "url"
            java.lang.String r6 = r0.f68450v
            r2.put(r3, r6)
            long r6 = r0.f68446r
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x017e
            java.lang.String r3 = "total_duration"
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r2.put(r3, r6)
        L_0x017e:
            int r3 = r0.f68451w
            if (r3 < 0) goto L_0x018b
            java.lang.String r6 = "position"
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.put(r6, r3)
        L_0x018b:
            java.lang.Integer r3 = r0.f68447s
            if (r3 == 0) goto L_0x0198
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r6 = "error_code"
            r2.put(r6, r3)
        L_0x0198:
            boolean r3 = r0.f68448t
            if (r3 == 0) goto L_0x01a7
            long r6 = r0.f68442n
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 > 0) goto L_0x01a7
            boolean r3 = r0.f68449u
            if (r3 != 0) goto L_0x01a7
            return
        L_0x01a7:
            if (r1 == 0) goto L_0x01ac
            r3 = 0
            r0.f68449u = r3
        L_0x01ac:
            yj.c r3 = r18.e()
            if (r3 == 0) goto L_0x01b7
            long r4 = r0.f68442n
            r3.b(r4)
        L_0x01b7:
            hj.i r12 = hj.i.f61672a
            java.lang.String r13 = r0.f68429a
            java.lang.String r14 = "video_play"
            long r3 = r0.f68442n
            r15 = r3
            r17 = r2
            r12.H(r13, r14, r15, r17)
            r18.q(r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.hepler.a.b(boolean):void");
    }

    public final void c(boolean z10, boolean z11) {
        if (z10) {
            b(z11);
        } else {
            q(z11);
        }
    }

    public final void f() {
        this.f68434f = System.currentTimeMillis();
        this.f68449u = true;
        a.C0299a.f(lg.a.f27369a, "video_play", "initView", false, 4, (Object) null);
    }

    public final void g() {
        l(this.f68446r);
    }

    public final void h() {
        this.f68438j = System.currentTimeMillis();
    }

    public final void i() {
        if (this.f68438j > 0) {
            this.f68437i += System.currentTimeMillis() - this.f68438j;
            this.f68439k++;
            this.f68438j = 0;
        }
    }

    public final void j() {
        this.f68443o++;
        this.f68440l = 0;
    }

    public final void k(PlayError playError) {
        Intrinsics.h(playError, "errorInfo");
        this.f68447s = playError.getErrorCode();
    }

    public final void l(long j11) {
        long j12 = 0;
        if (this.f68446r <= 0) {
            g gVar = this.f68432d;
            if (gVar != null) {
                j12 = gVar.getDuration();
            }
            this.f68446r = j12;
        }
        long j13 = this.f68441m;
        long j14 = j11 - j13;
        if (1 <= j14 && j14 < 1000) {
            this.f68442n += j11 - j13;
        }
        this.f68441m = j11;
        if (j11 > this.f68440l) {
            this.f68440l = j11;
        }
        c e11 = e();
        if (e11 != null) {
            e11.a(this.f68442n);
        }
    }

    public final void m() {
        a.C0299a.f(lg.a.f27369a, "video_play", "onRenderFirstFrame", false, 4, (Object) null);
        this.f68436h = System.currentTimeMillis();
    }

    public final void n() {
        this.f68444p = System.currentTimeMillis();
    }

    public final void o() {
        if (this.f68444p != 0) {
            this.f68445q += System.currentTimeMillis() - this.f68444p;
            this.f68444p = 0;
        }
    }

    public final void p() {
        d(this, false, 1, (Object) null);
    }

    public final void r(Integer num) {
        int i11;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = -1;
        }
        this.f68451w = i11;
    }

    public final void s(UGCVideo uGCVideo) {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f68431c;
        Intrinsics.g(str, "TAG");
        a.C0299a.f(aVar, str, "setData----->", false, 4, (Object) null);
        this.f68433e = uGCVideo;
    }

    public final void t(g gVar) {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f68431c;
        Intrinsics.g(str, "TAG");
        a.C0299a.f(aVar, str, "setPlayer----->", false, 4, (Object) null);
        this.f68432d = gVar;
    }

    public final void u(String str) {
        Intrinsics.h(str, "url");
        this.f68450v = str;
    }
}
