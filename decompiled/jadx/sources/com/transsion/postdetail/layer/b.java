package com.transsion.postdetail.layer;

import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.g;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import yj.a;
import yj.c;

/* compiled from: source */
public final class b {
    private String A = "";
    private int B = -1;
    private c C;
    private String D = "";
    private String E = "";
    private int F;
    private String G = "postdetail";

    /* renamed from: a  reason: collision with root package name */
    private final String f57794a = b.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private g f57795b;

    /* renamed from: c  reason: collision with root package name */
    private String f57796c;

    /* renamed from: d  reason: collision with root package name */
    private PostSubjectItem f57797d;

    /* renamed from: e  reason: collision with root package name */
    private long f57798e;

    /* renamed from: f  reason: collision with root package name */
    private long f57799f;

    /* renamed from: g  reason: collision with root package name */
    private long f57800g;

    /* renamed from: h  reason: collision with root package name */
    private long f57801h;

    /* renamed from: i  reason: collision with root package name */
    private long f57802i;

    /* renamed from: j  reason: collision with root package name */
    private int f57803j;

    /* renamed from: k  reason: collision with root package name */
    private Double f57804k;

    /* renamed from: l  reason: collision with root package name */
    private long f57805l;

    /* renamed from: m  reason: collision with root package name */
    private long f57806m;

    /* renamed from: n  reason: collision with root package name */
    private long f57807n;

    /* renamed from: o  reason: collision with root package name */
    private int f57808o;

    /* renamed from: p  reason: collision with root package name */
    private long f57809p;

    /* renamed from: q  reason: collision with root package name */
    private long f57810q;

    /* renamed from: r  reason: collision with root package name */
    private Double f57811r;

    /* renamed from: s  reason: collision with root package name */
    private long f57812s;

    /* renamed from: t  reason: collision with root package name */
    private Integer f57813t;

    /* renamed from: u  reason: collision with root package name */
    private String f57814u;

    /* renamed from: v  reason: collision with root package name */
    private String f57815v;

    /* renamed from: w  reason: collision with root package name */
    private String f57816w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f57817x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f57818y = true;

    /* renamed from: z  reason: collision with root package name */
    private String f57819z = "";

    public static /* synthetic */ void e(b bVar, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        bVar.d(z10);
    }

    private final c f() {
        if (this.C == null) {
            this.C = (c) a.f64358a.a(c.class);
        }
        return this.C;
    }

    private final void q(boolean z10) {
        this.f57798e = 0;
        this.f57799f = 0;
        this.f57800g = 0;
        this.f57801h = 0;
        this.f57802i = 0;
        this.f57803j = 0;
        this.f57805l = 0;
        this.f57806m = 0;
        this.f57807n = 0;
        this.f57808o = 0;
        this.f57809p = 0;
        this.f57810q = 0;
        this.f57812s = 0;
        if (!z10) {
            this.B = -1;
            this.f57817x = false;
        }
    }

    public final void A(String str) {
        Intrinsics.h(str, "url");
        this.A = str;
    }

    public final void a(int i11, int i12) {
        this.f57799f = System.currentTimeMillis();
        a.C0299a.f(lg.a.f27369a, "video_play", "addSurface", false, 4, (Object) null);
    }

    public final void b() {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f57794a;
        Intrinsics.g(str, "TAG");
        a.C0299a.f(aVar, str, "clickPause", false, 4, (Object) null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", "pause");
        i.f61672a.s(this.G, "module_name", linkedHashMap);
    }

    public final void c() {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f57794a;
        Intrinsics.g(str, "TAG");
        a.C0299a.f(aVar, str, "clickPlay", false, 4, (Object) null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", MediaItem.MUSIC_FLOAT_STATE_PLAY);
        i.f61672a.s(this.G, "module_name", linkedHashMap);
    }

    /* JADX WARNING: Removed duplicated region for block: B:88:0x0186  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(boolean r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            long r2 = r0.f57798e
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            java.lang.String r3 = "TAG"
            if (r2 != 0) goto L_0x0022
            boolean r2 = r0.f57817x
            if (r2 != 0) goto L_0x0022
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r7 = r0.f57794a
            kotlin.jvm.internal.Intrinsics.g(r7, r3)
            r10 = 4
            r11 = 0
            java.lang.String r8 = "exitPlay, return"
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            return
        L_0x0022:
            boolean r2 = r0.f57817x
            if (r2 != 0) goto L_0x0046
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r7 = r0.f57794a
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
            r0.f57817x = r1
        L_0x0046:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            com.transsion.moviedetailapi.bean.PostSubjectItem r3 = r0.f57797d
            java.lang.String r6 = ""
            if (r3 == 0) goto L_0x0057
            java.lang.String r3 = r3.getPostId()
            if (r3 != 0) goto L_0x0058
        L_0x0057:
            r3 = r6
        L_0x0058:
            java.lang.String r7 = "post_id"
            r2.put(r7, r3)
            java.lang.String r3 = "opt_type"
            java.lang.String r7 = r0.D
            r2.put(r3, r7)
            com.transsion.moviedetailapi.bean.PostSubjectItem r3 = r0.f57797d
            if (r3 == 0) goto L_0x0074
            com.transsion.moviedetailapi.bean.Subject r3 = r3.getSubject()
            if (r3 == 0) goto L_0x0074
            java.lang.String r3 = r3.getSubjectId()
            if (r3 != 0) goto L_0x0075
        L_0x0074:
            r3 = r6
        L_0x0075:
            java.lang.String r7 = "subject_id"
            r2.put(r7, r3)
            java.lang.String r3 = r0.f57814u
            if (r3 != 0) goto L_0x007f
            r3 = r6
        L_0x007f:
            java.lang.String r7 = "base_post_id"
            r2.put(r7, r3)
            com.transsion.moviedetailapi.bean.PostSubjectItem r3 = r0.f57797d
            if (r3 == 0) goto L_0x008e
            java.lang.String r3 = r3.getItemType()
            if (r3 != 0) goto L_0x008f
        L_0x008e:
            r3 = r6
        L_0x008f:
            java.lang.String r7 = "item_type"
            r2.put(r7, r3)
            java.lang.String r3 = "ep"
            java.lang.String r7 = r0.E
            r2.put(r3, r7)
            java.lang.String r3 = r0.f57815v
            if (r3 != 0) goto L_0x00a0
            r3 = r6
        L_0x00a0:
            java.lang.String r7 = "base_item_type"
            r2.put(r7, r3)
            com.transsion.moviedetailapi.bean.PostSubjectItem r3 = r0.f57797d
            r7 = 0
            if (r3 == 0) goto L_0x00b5
            com.transsion.moviedetailapi.bean.Subject r3 = r3.getSubject()
            if (r3 == 0) goto L_0x00b5
            java.lang.Boolean r3 = r3.getHasResource()
            goto L_0x00b6
        L_0x00b5:
            r3 = r7
        L_0x00b6:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r8 = "has_resource"
            r2.put(r8, r3)
            java.lang.String r3 = r0.f57819z
            int r8 = r3.length()
            if (r8 != 0) goto L_0x00cd
            hj.i r3 = hj.i.f61672a
            java.lang.String r3 = r3.i()
        L_0x00cd:
            java.lang.String r8 = "page_from"
            r2.put(r8, r3)
            com.transsion.moviedetailapi.bean.PostSubjectItem r3 = r0.f57797d
            if (r3 == 0) goto L_0x00da
            java.lang.String r7 = r3.getRec_ops()
        L_0x00da:
            boolean r3 = android.text.TextUtils.isEmpty(r7)
            if (r3 != 0) goto L_0x00f0
            com.transsion.moviedetailapi.bean.PostSubjectItem r3 = r0.f57797d
            if (r3 == 0) goto L_0x00ea
            java.lang.String r3 = r3.getRec_ops()
            if (r3 != 0) goto L_0x00eb
        L_0x00ea:
            r3 = r6
        L_0x00eb:
            java.lang.String r7 = "ops"
            r2.put(r7, r3)
        L_0x00f0:
            ko.l0 r3 = ko.l0.f2391a
            boolean r3 = r3.i()
            if (r3 == 0) goto L_0x011b
            java.lang.String r3 = r0.f57816w
            if (r3 == 0) goto L_0x010e
            int r3 = r3.length()
            if (r3 != 0) goto L_0x0103
            goto L_0x010e
        L_0x0103:
            java.lang.String r3 = r0.f57816w
            if (r3 != 0) goto L_0x0108
            goto L_0x0109
        L_0x0108:
            r6 = r3
        L_0x0109:
            java.lang.String r3 = "subpage_name"
            r2.put(r3, r6)
        L_0x010e:
            int r3 = r0.F
            if (r3 <= 0) goto L_0x011b
            java.lang.String r6 = "subject_type"
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.put(r6, r3)
        L_0x011b:
            long r6 = r0.f57800g
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            java.lang.String r6 = "delay"
            java.lang.String r7 = "delay_v"
            java.lang.String r8 = "is_start"
            java.lang.String r9 = "1"
            java.lang.String r10 = "0"
            if (r3 > 0) goto L_0x0167
            boolean r3 = r0.f57817x
            if (r3 == 0) goto L_0x0136
            long r11 = r0.f57807n
            int r3 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x0136
            goto L_0x0167
        L_0x0136:
            r2.put(r8, r10)
            long r11 = r0.f57798e
            int r3 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x014b
            long r11 = java.lang.System.currentTimeMillis()
            long r13 = r0.f57798e
            long r11 = r11 - r13
            java.lang.String r3 = java.lang.String.valueOf(r11)
            goto L_0x014c
        L_0x014b:
            r3 = r10
        L_0x014c:
            r2.put(r7, r3)
            long r7 = r0.f57799f
            int r3 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x0161
            long r7 = java.lang.System.currentTimeMillis()
            long r11 = r0.f57799f
            long r7 = r7 - r11
            java.lang.String r3 = java.lang.String.valueOf(r7)
            goto L_0x0162
        L_0x0161:
            r3 = r10
        L_0x0162:
            r2.put(r6, r3)
            goto L_0x01e5
        L_0x0167:
            r2.put(r8, r9)
            long r11 = r0.f57798e
            int r3 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x017c
            long r13 = r0.f57800g
            int r3 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x017c
            long r13 = r13 - r11
            java.lang.String r3 = java.lang.String.valueOf(r13)
            goto L_0x017d
        L_0x017c:
            r3 = r10
        L_0x017d:
            r2.put(r7, r3)
            long r7 = r0.f57799f
            int r3 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x0192
            long r11 = r0.f57800g
            int r3 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x0192
            long r11 = r11 - r7
            java.lang.String r3 = java.lang.String.valueOf(r11)
            goto L_0x0193
        L_0x0192:
            r3 = r10
        L_0x0193:
            r2.put(r6, r3)
            long r6 = r0.f57801h
            java.lang.String r3 = java.lang.String.valueOf(r6)
            java.lang.String r6 = "buffer_time"
            r2.put(r6, r3)
            int r3 = r0.f57803j
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r6 = "buffer_count"
            r2.put(r6, r3)
            long r6 = r0.f57805l
            float r3 = (float) r6
            long r6 = r0.f57812s
            float r6 = (float) r6
            float r3 = r3 / r6
            r6 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3 * r6
            int r7 = r0.f57808o
            float r7 = (float) r7
            float r7 = r7 * r6
            float r3 = r3 + r7
            java.lang.String r6 = "play_complete"
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.put(r6, r3)
            long r6 = r0.f57807n
            java.lang.String r3 = java.lang.String.valueOf(r6)
            java.lang.String r6 = "play_duration"
            r2.put(r6, r3)
            long r6 = r0.f57810q
            java.lang.String r3 = java.lang.String.valueOf(r6)
            java.lang.String r6 = "pause_duration"
            r2.put(r6, r3)
            int r3 = r0.f57808o
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r6 = "completeCount"
            r2.put(r6, r3)
        L_0x01e5:
            java.lang.Double r3 = r0.f57804k
            r6 = 0
            if (r3 == 0) goto L_0x01fe
            double r11 = r3.doubleValue()
            int r3 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r3 <= 0) goto L_0x01fe
            java.lang.Double r3 = r0.f57804k
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r8 = "redundancyRate"
            r2.put(r8, r3)
        L_0x01fe:
            java.lang.Double r3 = r0.f57811r
            if (r3 == 0) goto L_0x0215
            double r11 = r3.doubleValue()
            int r3 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r3 <= 0) goto L_0x0215
            java.lang.Double r3 = r0.f57811r
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r6 = "poolPercentDouble"
            r2.put(r6, r3)
        L_0x0215:
            if (r1 == 0) goto L_0x0219
            r3 = r9
            goto L_0x021a
        L_0x0219:
            r3 = r10
        L_0x021a:
            java.lang.String r6 = "app_to_background"
            r2.put(r6, r3)
            com.transsion.player.orplayer.ORPlayerPreloadManager$a r3 = com.transsion.player.orplayer.ORPlayerPreloadManager.f57298i
            com.transsion.player.orplayer.ORPlayerPreloadManager r3 = r3.a()
            java.lang.String r6 = r0.A
            boolean r3 = r3.e(r6)
            if (r3 == 0) goto L_0x022f
            r3 = r9
            goto L_0x0230
        L_0x022f:
            r3 = r10
        L_0x0230:
            java.lang.String r6 = "is_preloaded"
            r2.put(r6, r3)
            java.lang.String r3 = "url"
            java.lang.String r6 = r0.A
            r2.put(r3, r6)
            com.transsion.moviedetailapi.bean.PostSubjectItem r3 = r0.f57797d
            if (r3 == 0) goto L_0x0248
            boolean r3 = r3.getBuiltIn()
            r6 = 1
            if (r3 != r6) goto L_0x0248
            goto L_0x0249
        L_0x0248:
            r9 = r10
        L_0x0249:
            java.lang.String r3 = "builtin"
            r2.put(r3, r9)
            long r6 = r0.f57812s
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x025d
            java.lang.String r3 = "total_duration"
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r2.put(r3, r6)
        L_0x025d:
            int r3 = r0.B
            if (r3 < 0) goto L_0x026a
            java.lang.String r6 = "position"
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.put(r6, r3)
        L_0x026a:
            java.lang.Integer r3 = r0.f57813t
            if (r3 == 0) goto L_0x0277
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r6 = "error_code"
            r2.put(r6, r3)
        L_0x0277:
            boolean r3 = r0.f57817x
            if (r3 == 0) goto L_0x0286
            long r6 = r0.f57807n
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 > 0) goto L_0x0286
            boolean r3 = r0.f57818y
            if (r3 != 0) goto L_0x0286
            return
        L_0x0286:
            if (r1 == 0) goto L_0x028b
            r3 = 0
            r0.f57818y = r3
        L_0x028b:
            yj.c r3 = r18.f()
            if (r3 == 0) goto L_0x0296
            long r4 = r0.f57807n
            r3.b(r4)
        L_0x0296:
            hj.i r12 = hj.i.f61672a
            java.lang.String r13 = r0.G
            java.lang.String r14 = "video_play"
            long r3 = r0.f57807n
            r15 = r3
            r17 = r2
            r12.H(r13, r14, r15, r17)
            r18.q(r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.layer.b.d(boolean):void");
    }

    public final void g() {
        this.f57798e = System.currentTimeMillis();
        this.f57818y = true;
        a.C0299a.f(lg.a.f27369a, "video_play", "initView", false, 4, (Object) null);
    }

    public final void h() {
        this.f57802i = System.currentTimeMillis();
    }

    public final void i() {
        if (this.f57802i > 0) {
            this.f57801h += System.currentTimeMillis() - this.f57802i;
            this.f57803j++;
            this.f57802i = 0;
        }
    }

    public final void j() {
        this.f57808o++;
        this.f57805l = 0;
    }

    public final void k(PlayError playError) {
        Intrinsics.h(playError, "errorInfo");
        this.f57813t = playError.getErrorCode();
    }

    public final void l(long j11) {
        long j12;
        g gVar = this.f57795b;
        if (gVar != null) {
            j12 = gVar.getDuration();
        } else {
            j12 = 0;
        }
        this.f57812s = j12;
        long j13 = this.f57806m;
        long j14 = j11 - j13;
        if (1 <= j14 && j14 < 1000) {
            this.f57807n += j11 - j13;
        }
        this.f57806m = j11;
        if (j11 > this.f57805l) {
            this.f57805l = j11;
        }
        c f11 = f();
        if (f11 != null) {
            f11.a(this.f57807n);
        }
    }

    public final void m() {
        a.C0299a.f(lg.a.f27369a, "video_play", "onRenderFirstFrame", false, 4, (Object) null);
        this.f57800g = System.currentTimeMillis();
    }

    public final void n() {
        this.f57809p = System.currentTimeMillis();
    }

    public final void o() {
        if (this.f57809p != 0) {
            this.f57810q += System.currentTimeMillis() - this.f57809p;
            this.f57809p = 0;
        }
    }

    public final void p() {
        e(this, false, 1, (Object) null);
    }

    public final void r(String str) {
        this.f57815v = str;
    }

    public final void s(String str) {
        this.f57814u = str;
    }

    public final void t(String str) {
        Intrinsics.h(str, "pageFrom");
        this.f57819z = str;
    }

    public final void u(String str) {
        Intrinsics.h(str, "<set-?>");
        this.G = str;
    }

    public final void v(g gVar) {
        Intrinsics.h(gVar, "orPlayer");
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f57794a;
        Intrinsics.g(str, "TAG");
        a.C0299a.f(aVar, str, "setPlayer----->", false, 4, (Object) null);
        this.f57795b = gVar;
    }

    public final void w(Integer num) {
        int i11;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = -1;
        }
        this.B = i11;
    }

    public final void x(String str, PostSubjectItem postSubjectItem) {
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f57794a;
        Intrinsics.g(str2, "TAG");
        a.C0299a.f(aVar, str2, "setPostData----->", false, 4, (Object) null);
        this.f57796c = str;
        this.f57797d = postSubjectItem;
    }

    public final void y(int i11) {
        this.F = i11;
    }

    public final void z(String str) {
        Intrinsics.h(str, "subpageName");
        this.f57816w = str;
    }
}
