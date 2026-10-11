package com.transsion.postdetail.layer.local;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import yj.c;

/* compiled from: source */
public final class c0 {

    /* renamed from: g0  reason: collision with root package name */
    public static final a f57882g0 = new a((DefaultConstructorMarker) null);
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private int G = -1;
    private String H;
    private String I;
    private DownloadBean J;
    private String K;
    private int L;
    private boolean M;
    private int N;
    private int O;
    private int P = -1;
    private int Q = -1;
    private String R;
    private String S = "local_video_detail";
    private String T = "long_video_play";
    private UGCVideo U;
    private String V;
    private String W;

    /* renamed from: X  reason: collision with root package name */
    private String f57883X;
    private Map Y = new LinkedHashMap();
    private final List Z = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    private g f57884a;

    /* renamed from: a0  reason: collision with root package name */
    private boolean f57885a0;

    /* renamed from: b  reason: collision with root package name */
    private final String f57886b = "long_video_play";

    /* renamed from: b0  reason: collision with root package name */
    private TnPlayerType f57887b0;

    /* renamed from: c  reason: collision with root package name */
    private long f57888c;

    /* renamed from: c0  reason: collision with root package name */
    private boolean f57889c0;

    /* renamed from: d  reason: collision with root package name */
    private long f57890d;

    /* renamed from: d0  reason: collision with root package name */
    private boolean f57891d0;

    /* renamed from: e  reason: collision with root package name */
    private long f57892e;

    /* renamed from: e0  reason: collision with root package name */
    private c f57893e0;

    /* renamed from: f  reason: collision with root package name */
    private long f57894f;

    /* renamed from: f0  reason: collision with root package name */
    private boolean f57895f0;

    /* renamed from: g  reason: collision with root package name */
    private long f57896g;

    /* renamed from: h  reason: collision with root package name */
    private int f57897h;

    /* renamed from: i  reason: collision with root package name */
    private int f57898i;

    /* renamed from: j  reason: collision with root package name */
    private Double f57899j;

    /* renamed from: k  reason: collision with root package name */
    private Double f57900k;

    /* renamed from: l  reason: collision with root package name */
    private long f57901l;

    /* renamed from: m  reason: collision with root package name */
    private long f57902m;

    /* renamed from: n  reason: collision with root package name */
    private long f57903n;

    /* renamed from: o  reason: collision with root package name */
    private long f57904o;

    /* renamed from: p  reason: collision with root package name */
    private long f57905p;

    /* renamed from: q  reason: collision with root package name */
    private long f57906q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f57907r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f57908s = true;

    /* renamed from: t  reason: collision with root package name */
    private boolean f57909t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f57910u;

    /* renamed from: v  reason: collision with root package name */
    private long f57911v;

    /* renamed from: w  reason: collision with root package name */
    private long f57912w;

    /* renamed from: x  reason: collision with root package name */
    private int f57913x;

    /* renamed from: y  reason: collision with root package name */
    private long f57914y;

    /* renamed from: z  reason: collision with root package name */
    private Integer f57915z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static /* synthetic */ void c(c0 c0Var, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        c0Var.b(z10);
    }

    private final c f() {
        if (this.f57893e0 == null) {
            this.f57893e0 = (c) yj.a.f64358a.a(c.class);
        }
        return this.f57893e0;
    }

    private final void y(boolean z10) {
        this.f57888c = 0;
        this.f57890d = 0;
        this.f57892e = 0;
        this.f57894f = 0;
        this.f57896g = 0;
        this.f57897h = 0;
        this.f57902m = 0;
        this.f57903n = 0;
        this.f57911v = 0;
        this.f57912w = 0;
        this.f57913x = 0;
        this.f57904o = 0;
        this.f57905p = 0;
        this.f57906q = 0;
        this.f57898i = 0;
        this.f57907r = false;
        this.f57915z = null;
        this.A = null;
        this.L = 0;
        this.B = "";
        if (!z10) {
            this.f57901l = 0;
            this.f57914y = 0;
            this.f57887b0 = null;
            this.f57889c0 = false;
            this.f57891d0 = false;
            this.f57910u = false;
        }
    }

    public final void A(DownloadBean downloadBean, String str) {
        this.K = str;
        this.J = downloadBean;
        String str2 = null;
        if (downloadBean == null || !downloadBean.isInnerRes()) {
            this.H = "2";
            if (downloadBean != null) {
                str2 = downloadBean.getPath();
            }
            this.I = str2;
        } else if (downloadBean == null || downloadBean.getStatus() != 5) {
            this.H = "1";
            if (downloadBean != null) {
                str2 = downloadBean.getUrl();
            }
            this.I = str2;
        } else {
            this.H = "0";
            this.I = downloadBean.getPath();
        }
        a.C0299a.f(lg.a.f27369a, this.f57886b, "setData", false, 4, (Object) null);
    }

    public final void B(int i11) {
        this.Q = i11;
    }

    public final void C(int i11) {
        this.P = i11;
    }

    public final void D(boolean z10) {
        this.f57909t = z10;
    }

    public final void E(String str) {
        Intrinsics.h(str, "<set-?>");
        this.T = str;
    }

    public final void F(boolean z10) {
        this.f57885a0 = z10;
    }

    public final void G(boolean z10) {
        this.f57895f0 = z10;
    }

    public final void H(int i11, String str) {
        String str2;
        if (i11 == 1 || this.L != 1 || (str2 = this.B) == null || str2.length() <= 0) {
            this.L = i11;
            this.B = str;
        }
    }

    public final void I(g gVar) {
        this.f57884a = gVar;
    }

    public final void J(String str) {
        Intrinsics.h(str, "<set-?>");
        this.S = str;
    }

    public final void K(String str) {
        this.H = str;
    }

    public final void L(String str) {
        this.R = str;
    }

    public final void M(boolean z10) {
        this.f57891d0 = z10;
    }

    public final void N(String str) {
        this.V = str;
    }

    public final void O(String str) {
        this.f57883X = str;
    }

    public final void P(String str) {
        this.W = str;
    }

    public final void Q(UGCVideo uGCVideo) {
        this.U = uGCVideo;
    }

    public final void a() {
        this.f57890d = System.currentTimeMillis();
        a.C0299a.f(lg.a.f27369a, this.f57886b, "addSurface", false, 4, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:159:0x02e2  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x02ed  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x02fa  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x0307  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0318  */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x0337  */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x0379  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x039e  */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x03d7  */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x0439  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x043c  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x045a  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x045d  */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x0467  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x046a  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x0474  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x0481  */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x0484  */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x048e  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x0491  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x04a3  */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x04d3  */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x04e4  */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x04f1  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x04f8 A[SYNTHETIC, Splitter:B:237:0x04f8] */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x05c3  */
    /* JADX WARNING: Removed duplicated region for block: B:265:0x05c5  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x05ea  */
    /* JADX WARNING: Removed duplicated region for block: B:273:0x0608  */
    /* JADX WARNING: Removed duplicated region for block: B:295:0x0687  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(boolean r27) {
        /*
            r26 = this;
            r0 = r26
            r1 = r27
            long r2 = r0.f57888c
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L_0x001d
            boolean r2 = r0.f57910u
            if (r2 != 0) goto L_0x001d
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r7 = r0.f57886b
            r10 = 4
            r11 = 0
            java.lang.String r8 = " exitPlay, return"
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            return
        L_0x001d:
            boolean r2 = r0.f57910u
            if (r2 != 0) goto L_0x003e
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r7 = r0.f57886b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = " curVideoIsApp2Background = "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r8 = r2.toString()
            r10 = 4
            r11 = 0
            r9 = 0
            lg.a.C0299a.v(r6, r7, r8, r9, r10, r11)
            r0.f57910u = r1
        L_0x003e:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            java.lang.String r6 = ""
            if (r3 == 0) goto L_0x004f
            java.lang.String r3 = r3.getPostId()
            if (r3 != 0) goto L_0x0050
        L_0x004f:
            r3 = r6
        L_0x0050:
            java.lang.String r7 = "post_id"
            r2.put(r7, r3)
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x005f
            java.lang.String r3 = r3.getSubjectId()
            if (r3 != 0) goto L_0x0060
        L_0x005f:
            r3 = r6
        L_0x0060:
            java.lang.String r7 = "subject_id"
            r2.put(r7, r3)
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x006f
            java.lang.String r3 = r3.getResourceId()
            if (r3 != 0) goto L_0x0070
        L_0x006f:
            r3 = r6
        L_0x0070:
            java.lang.String r8 = "resource_id"
            r2.put(r8, r3)
            java.lang.String r3 = r0.H
            if (r3 != 0) goto L_0x007a
            r3 = r6
        L_0x007a:
            java.lang.String r9 = "play_type"
            r2.put(r9, r3)
            java.lang.String r3 = r0.K
            if (r3 != 0) goto L_0x0089
            hj.i r3 = hj.i.f61672a
            java.lang.String r3 = r3.i()
        L_0x0089:
            java.lang.String r10 = "page_from"
            r2.put(r10, r3)
            java.lang.String r3 = r0.I
            if (r3 != 0) goto L_0x0093
            r3 = r6
        L_0x0093:
            java.lang.String r10 = "url"
            r2.put(r10, r3)
            com.transsion.baselib.helper.d r3 = com.transsion.baselib.helper.d.f52517a
            float r10 = r3.d()
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.String r11 = "speed"
            r2.put(r11, r10)
            com.transsion.player.enum.ScaleMode r3 = r3.c()
            int r3 = r3.getValue()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r10 = "scale_mode"
            r2.put(r10, r3)
            boolean r3 = r0.f57885a0
            java.lang.String r10 = "1"
            java.lang.String r11 = "0"
            if (r3 == 0) goto L_0x00c2
            r3 = r10
            goto L_0x00c3
        L_0x00c2:
            r3 = r11
        L_0x00c3:
            java.lang.String r12 = "lock"
            r2.put(r12, r3)
            ko.l0 r3 = ko.l0.f2391a
            boolean r3 = r3.i()
            if (r3 == 0) goto L_0x0100
            java.lang.Double r3 = r0.f57899j
            r12 = 0
            if (r3 == 0) goto L_0x00e9
            double r14 = r3.doubleValue()
            int r3 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r3 <= 0) goto L_0x00e9
            java.lang.Double r3 = r0.f57899j
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r14 = "redundancyRate"
            r2.put(r14, r3)
        L_0x00e9:
            java.lang.Double r3 = r0.f57900k
            if (r3 == 0) goto L_0x0100
            double r14 = r3.doubleValue()
            int r3 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r3 <= 0) goto L_0x0100
            java.lang.Double r3 = r0.f57900k
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r12 = "poolPercentDouble"
            r2.put(r12, r3)
        L_0x0100:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r3 = r0.U
            if (r3 == 0) goto L_0x010a
            java.lang.String r3 = r3.getUgcVideoId()
            if (r3 != 0) goto L_0x0114
        L_0x010a:
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x0113
            java.lang.String r3 = r3.getUgcVideoId()
            goto L_0x0114
        L_0x0113:
            r3 = 0
        L_0x0114:
            if (r3 == 0) goto L_0x015b
            int r13 = r3.length()
            if (r13 != 0) goto L_0x011d
            goto L_0x015b
        L_0x011d:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r13 = r0.U
            if (r13 == 0) goto L_0x012d
            com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r13 = r13.getBelongToCollection()
            if (r13 == 0) goto L_0x012d
            java.lang.String r13 = r13.getCollectionId()
            if (r13 != 0) goto L_0x013a
        L_0x012d:
            com.transsion.baselib.db.download.DownloadBean r13 = r0.J
            if (r13 == 0) goto L_0x0136
            java.lang.String r13 = r13.getUgcVideoCollectionId()
            goto L_0x0137
        L_0x0136:
            r13 = 0
        L_0x0137:
            if (r13 != 0) goto L_0x013a
            r13 = r6
        L_0x013a:
            java.lang.String r14 = "content_id"
            r2.put(r14, r3)
            java.lang.String r3 = "belong_to_collection_id"
            r2.put(r3, r13)
            java.lang.String r3 = "content_type"
            java.lang.String r13 = "ugc_video"
            r2.put(r3, r13)
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x0155
            java.lang.String r3 = r3.getSubjectId()
            if (r3 != 0) goto L_0x0156
        L_0x0155:
            r3 = r6
        L_0x0156:
            java.lang.String r13 = "refer_subject_id"
            r2.put(r13, r3)
        L_0x015b:
            java.lang.String r3 = r0.V
            if (r3 == 0) goto L_0x0164
            java.lang.String r13 = "parent_content_id"
            r2.put(r13, r3)
        L_0x0164:
            java.lang.String r3 = r0.W
            if (r3 == 0) goto L_0x016d
            java.lang.String r13 = "track_id"
            r2.put(r13, r3)
        L_0x016d:
            java.lang.String r3 = r0.f57883X
            if (r3 == 0) goto L_0x0176
            java.lang.String r13 = "parent_track_id"
            r2.put(r13, r3)
        L_0x0176:
            ox.e$a r3 = ox.e.f76209a
            ox.e r13 = r3.b()
            boolean r13 = r13.c()
            java.lang.String r13 = java.lang.String.valueOf(r13)
            java.lang.String r14 = "pip_feature"
            r2.put(r14, r13)
            ox.e r3 = r3.b()
            boolean r3 = r3.g()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r13 = "pip_system_feature"
            r2.put(r13, r3)
            java.lang.String r3 = r0.R
            if (r3 == 0) goto L_0x01ae
            int r3 = r3.length()
            if (r3 <= 0) goto L_0x01ae
            java.lang.String r3 = r0.R
            kotlin.jvm.internal.Intrinsics.e(r3)
            java.lang.String r13 = "resolution"
            r2.put(r13, r3)
        L_0x01ae:
            java.lang.String r3 = r0.H
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r11)
            if (r3 != 0) goto L_0x01be
            java.lang.String r3 = r0.H
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r10)
            if (r3 == 0) goto L_0x01d5
        L_0x01be:
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x01cb
            int r3 = r3.getType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x01cc
        L_0x01cb:
            r3 = 0
        L_0x01cc:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r13 = "item_type"
            r2.put(r13, r3)
        L_0x01d5:
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x01de
            java.lang.String r3 = r3.getOps()
            goto L_0x01df
        L_0x01de:
            r3 = 0
        L_0x01df:
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x01f5
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x01ef
            java.lang.String r3 = r3.getOps()
            if (r3 != 0) goto L_0x01f0
        L_0x01ef:
            r3 = r6
        L_0x01f0:
            java.lang.String r13 = "ops"
            r2.put(r13, r3)
        L_0x01f5:
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x020c
            java.lang.Long r3 = r3.getSize()
            if (r3 == 0) goto L_0x020c
            long r13 = r3.longValue()
            java.lang.String r3 = "resource_size"
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r2.put(r3, r13)
        L_0x020c:
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            r13 = 1120403456(0x42c80000, float:100.0)
            if (r3 == 0) goto L_0x023c
            long r14 = r3.getProgress()
            java.lang.String r3 = r0.H
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r10)
            if (r3 == 0) goto L_0x023c
            float r3 = (float) r14
            float r3 = r3 * r13
            com.transsion.baselib.db.download.DownloadBean r14 = r0.J
            if (r14 == 0) goto L_0x022f
            java.lang.Long r14 = r14.getSize()
            if (r14 == 0) goto L_0x022f
            long r14 = r14.longValue()
            goto L_0x0231
        L_0x022f:
            r14 = 1
        L_0x0231:
            float r14 = (float) r14
            float r3 = r3 / r14
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r14 = "downloaded_percent"
            r2.put(r14, r3)
        L_0x023c:
            java.util.Map r3 = r0.Y
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x0246:
            boolean r14 = r3.hasNext()
            if (r14 == 0) goto L_0x029d
            java.lang.Object r14 = r3.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            java.lang.Object r15 = r14.getKey()
            eu.a r15 = (eu.a) r15
            com.transsion.subtitle_download.db.SubtitleDownloadTable r15 = r15.b()
            int r15 = r15.getType()
            java.lang.Object r16 = r14.getKey()
            eu.a r16 = (eu.a) r16
            com.transsion.subtitle_download.db.SubtitleDownloadTable r16 = r16.b()
            java.lang.String r12 = r16.getLan()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r4 = "subtitle_use_time_"
            r13.append(r4)
            r13.append(r15)
            java.lang.String r4 = "_"
            r13.append(r4)
            r13.append(r12)
            java.lang.String r4 = r13.toString()
            java.lang.Object r5 = r14.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            long r12 = r5.longValue()
            java.lang.String r5 = java.lang.String.valueOf(r12)
            r2.put(r4, r5)
            r4 = 0
            r13 = 1120403456(0x42c80000, float:100.0)
            goto L_0x0246
        L_0x029d:
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            r4 = 1
            if (r3 == 0) goto L_0x02de
            boolean r3 = r3.isSeries()
            if (r3 != r4) goto L_0x02de
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x02b1
            int r3 = r3.getEp()
            goto L_0x02b2
        L_0x02b1:
            r3 = 0
        L_0x02b2:
            if (r3 <= 0) goto L_0x02c7
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x02bd
            int r3 = r3.getSe()
            goto L_0x02be
        L_0x02bd:
            r3 = 0
        L_0x02be:
            com.transsion.baselib.db.download.DownloadBean r12 = r0.J
            if (r12 == 0) goto L_0x02df
            int r12 = r12.getEp()
            goto L_0x02e0
        L_0x02c7:
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x02d2
            int r3 = r3.getEpse()
            int r3 = r3 / 100
            goto L_0x02d3
        L_0x02d2:
            r3 = 0
        L_0x02d3:
            com.transsion.baselib.db.download.DownloadBean r12 = r0.J
            if (r12 == 0) goto L_0x02df
            int r12 = r12.getEpse()
            int r12 = r12 % 100
            goto L_0x02e0
        L_0x02de:
            r3 = 0
        L_0x02df:
            r12 = 0
        L_0x02e0:
            if (r3 <= 0) goto L_0x02eb
            java.lang.String r13 = "seasons"
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.put(r13, r3)
        L_0x02eb:
            if (r12 <= 0) goto L_0x02f6
            java.lang.String r3 = "episode"
            java.lang.String r12 = java.lang.String.valueOf(r12)
            r2.put(r3, r12)
        L_0x02f6:
            int r3 = r0.P
            if (r3 < 0) goto L_0x0303
            java.lang.String r12 = "position"
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.put(r12, r3)
        L_0x0303:
            int r3 = r0.Q
            if (r3 < 0) goto L_0x0310
            java.lang.String r12 = "parent_position"
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.put(r12, r3)
        L_0x0310:
            long r12 = r0.f57911v
            r14 = 0
            int r3 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r3 == 0) goto L_0x0326
            long r12 = java.lang.System.currentTimeMillis()
            long r4 = r0.f57911v
            long r12 = r12 - r4
            long r4 = r0.f57912w
            long r4 = r4 + r12
            r0.f57912w = r4
            r0.f57911v = r14
        L_0x0326:
            long r4 = r0.f57892e
            int r4 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            java.lang.String r5 = "delay"
            java.lang.String r12 = "delay_v"
            java.lang.String r13 = "is_start"
            if (r4 > 0) goto L_0x0379
            boolean r4 = r0.f57910u
            if (r4 == 0) goto L_0x0337
            goto L_0x0379
        L_0x0337:
            r2.put(r13, r11)
            long r3 = r0.f57888c
            int r3 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r3 <= 0) goto L_0x034c
            long r3 = java.lang.System.currentTimeMillis()
            long r14 = r0.f57888c
            long r3 = r3 - r14
            java.lang.String r3 = java.lang.String.valueOf(r3)
            goto L_0x034d
        L_0x034c:
            r3 = r11
        L_0x034d:
            r2.put(r12, r3)
            long r3 = r0.f57890d
            r14 = 0
            int r3 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r3 <= 0) goto L_0x0364
            long r3 = java.lang.System.currentTimeMillis()
            long r14 = r0.f57890d
            long r3 = r3 - r14
            java.lang.String r3 = java.lang.String.valueOf(r3)
            goto L_0x0365
        L_0x0364:
            r3 = r11
        L_0x0365:
            r2.put(r5, r3)
            java.lang.String r3 = r0.B
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "not_play_error_msg"
            r2.put(r4, r3)
            r19 = r9
            r20 = r10
            goto L_0x0458
        L_0x0379:
            r2.put(r13, r10)
            long r3 = r0.f57888c
            r14 = 0
            int r18 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            r19 = r9
            r20 = r10
            if (r18 <= 0) goto L_0x0394
            long r9 = r0.f57892e
            int r18 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r18 <= 0) goto L_0x0394
            long r9 = r9 - r3
            java.lang.String r3 = java.lang.String.valueOf(r9)
            goto L_0x0395
        L_0x0394:
            r3 = r11
        L_0x0395:
            r2.put(r12, r3)
            long r3 = r0.f57890d
            int r9 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r9 <= 0) goto L_0x03aa
            long r9 = r0.f57892e
            int r12 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r12 <= 0) goto L_0x03aa
            long r9 = r9 - r3
            java.lang.String r3 = java.lang.String.valueOf(r9)
            goto L_0x03ab
        L_0x03aa:
            r3 = r11
        L_0x03ab:
            r2.put(r5, r3)
            long r3 = r0.f57894f
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "buffer_time"
            r2.put(r4, r3)
            int r3 = r0.f57897h
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "buffer_count"
            r2.put(r4, r3)
            int r3 = r0.f57898i
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "seek_count"
            r2.put(r4, r3)
            long r3 = r0.f57914y
            r9 = 0
            int r5 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r5 <= 0) goto L_0x03f3
            long r9 = r0.f57901l
            float r5 = (float) r9
            float r3 = (float) r3
            float r5 = r5 / r3
            r3 = 1120403456(0x42c80000, float:100.0)
            float r5 = r5 * r3
            java.lang.String r3 = "play_complete"
            java.lang.String r4 = java.lang.String.valueOf(r5)
            r2.put(r3, r4)
            long r3 = r0.f57914y
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "total_duration"
            r2.put(r4, r3)
        L_0x03f3:
            long r3 = r0.f57903n
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "play_duration"
            r2.put(r4, r3)
            long r3 = r0.f57905p
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "play_duration_middlepage"
            r2.put(r4, r3)
            long r3 = r0.f57904o
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "play_duration_fullscreen"
            r2.put(r4, r3)
            long r3 = r0.f57906q
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "play_duration_pip"
            r2.put(r4, r3)
            long r3 = r0.f57912w
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "pause_duration"
            r2.put(r4, r3)
            int r3 = r0.f57913x
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "pause_count"
            r2.put(r4, r3)
            boolean r3 = r0.f57907r
            if (r3 == 0) goto L_0x043c
            r3 = r20
            goto L_0x043d
        L_0x043c:
            r3 = r11
        L_0x043d:
            java.lang.String r4 = "complete"
            r2.put(r4, r3)
            int r3 = r0.N
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "video_bitrate"
            r2.put(r4, r3)
            int r3 = r0.O
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "audio_bitrate"
            r2.put(r4, r3)
        L_0x0458:
            if (r1 == 0) goto L_0x045d
            r3 = r20
            goto L_0x045e
        L_0x045d:
            r3 = r11
        L_0x045e:
            java.lang.String r4 = "app_to_background"
            r2.put(r4, r3)
            boolean r3 = r0.M
            if (r3 == 0) goto L_0x046a
            r3 = r20
            goto L_0x046b
        L_0x046a:
            r3 = r11
        L_0x046b:
            java.lang.String r4 = "is_replay"
            r2.put(r4, r3)
            com.transsion.player.orplayer.global.TnPlayerType r3 = r0.f57887b0
            if (r3 == 0) goto L_0x047d
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "error_player"
            r2.put(r4, r3)
        L_0x047d:
            boolean r3 = r0.f57889c0
            if (r3 == 0) goto L_0x0484
            r3 = r20
            goto L_0x0485
        L_0x0484:
            r3 = r11
        L_0x0485:
            java.lang.String r4 = "aliyun_2_sfotdecoder"
            r2.put(r4, r3)
            boolean r3 = r0.f57891d0
            if (r3 == 0) goto L_0x0491
            r10 = r20
            goto L_0x0492
        L_0x0491:
            r10 = r11
        L_0x0492:
            java.lang.String r3 = "timeout_replay"
            r2.put(r3, r10)
            com.transsnet.downloader.util.i r3 = com.transsnet.downloader.util.i.f71911a
            java.util.Map r3 = r3.a()
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L_0x04cf
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x04ab:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x04cf
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            long r9 = r4.longValue()
            java.lang.String r4 = java.lang.String.valueOf(r9)
            r2.put(r5, r4)
            goto L_0x04ab
        L_0x04cf:
            java.lang.Integer r3 = r0.f57915z
            if (r3 == 0) goto L_0x04e0
            int r3 = r3.intValue()
            java.lang.String r4 = "player_error_code"
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.put(r4, r3)
        L_0x04e0:
            java.lang.String r3 = r0.A
            if (r3 == 0) goto L_0x04e9
            java.lang.String r4 = "player_error_msg"
            r2.put(r4, r3)
        L_0x04e9:
            java.util.List r3 = r0.Z
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x04f8
            java.lang.String r3 = "subtitle_downloaded"
            r2.put(r3, r11)
            goto L_0x0593
        L_0x04f8:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap     // Catch:{ all -> 0x0540 }
            r3.<init>()     // Catch:{ all -> 0x0540 }
            java.util.List r4 = r0.Z     // Catch:{ all -> 0x0540 }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ all -> 0x0540 }
            r5.<init>()     // Catch:{ all -> 0x0540 }
            java.util.Collection r4 = (java.util.Collection) r4     // Catch:{ all -> 0x0540 }
            r5.addAll(r4)     // Catch:{ all -> 0x0540 }
            java.util.Iterator r4 = r5.iterator()     // Catch:{ all -> 0x0540 }
        L_0x050d:
            boolean r5 = r4.hasNext()     // Catch:{ all -> 0x0540 }
            if (r5 == 0) goto L_0x0540
            java.lang.Object r5 = r4.next()     // Catch:{ all -> 0x0540 }
            eu.a r5 = (eu.a) r5     // Catch:{ all -> 0x0540 }
            boolean r9 = r5.d()     // Catch:{ all -> 0x0540 }
            if (r9 == 0) goto L_0x050d
            com.transsion.subtitle_download.db.SubtitleDownloadTable r9 = r5.b()     // Catch:{ all -> 0x0540 }
            java.lang.String r9 = r9.getLan()     // Catch:{ all -> 0x0540 }
            kotlin.jvm.internal.Intrinsics.e(r9)     // Catch:{ all -> 0x0540 }
            boolean r9 = r3.containsKey(r9)     // Catch:{ all -> 0x0540 }
            if (r9 == 0) goto L_0x0531
            goto L_0x050d
        L_0x0531:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r5.b()     // Catch:{ all -> 0x0540 }
            java.lang.String r5 = r5.getLan()     // Catch:{ all -> 0x0540 }
            kotlin.jvm.internal.Intrinsics.e(r5)     // Catch:{ all -> 0x0540 }
            r3.put(r5, r6)     // Catch:{ all -> 0x0540 }
            goto L_0x050d
        L_0x0540:
            java.lang.String r3 = r0.E
            if (r3 != 0) goto L_0x0545
            r3 = r6
        L_0x0545:
            java.lang.String r4 = "subtitle_type"
            r2.put(r4, r3)
            java.lang.String r3 = r0.F
            if (r3 != 0) goto L_0x054f
            r3 = r6
        L_0x054f:
            java.lang.String r4 = "subtitle_lan"
            r2.put(r4, r3)
            int r3 = r0.G
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "subtitle_from"
            r2.put(r4, r3)
            lg.a$a r20 = lg.a.f27369a
            java.lang.String r3 = r0.E
            java.lang.String r4 = r0.F
            int r5 = r0.G
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "LanName= "
            r9.append(r10)
            r9.append(r3)
            java.lang.String r3 = ",Lan = "
            r9.append(r3)
            r9.append(r4)
            java.lang.String r3 = ", From = "
            r9.append(r3)
            r9.append(r5)
            java.lang.String r22 = r9.toString()
            r24 = 4
            r25 = 0
            java.lang.String r21 = "ORSubtitle"
            r23 = 0
            lg.a.C0299a.f(r20, r21, r22, r23, r24, r25)
        L_0x0593:
            java.lang.String r3 = r0.C
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L_0x05a3
            java.lang.String r3 = r0.D
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x05b8
        L_0x05a3:
            java.lang.String r3 = r0.C
            java.lang.String r4 = r0.D
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}
            java.util.List r3 = kotlin.collections.CollectionsKt.q(r3)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "subtitle_bilingual"
            r2.put(r4, r3)
        L_0x05b8:
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x05c5
            int r3 = r3.getSubjectType()
            r4 = 6
            if (r3 != r4) goto L_0x05c5
            r5 = 1
            goto L_0x05c6
        L_0x05c5:
            r5 = 0
        L_0x05c6:
            if (r5 != 0) goto L_0x05d3
            yj.c r3 = r26.f()
            if (r3 == 0) goto L_0x05d3
            long r4 = r0.f57903n
            r3.b(r4)
        L_0x05d3:
            lg.a$a r4 = lg.a.f27369a
            java.lang.String r3 = r0.f57886b
            r24 = 4
            r25 = 0
            java.lang.String r22 = "video exit， report and reset data"
            r23 = 0
            r20 = r4
            r21 = r3
            lg.a.C0299a.f(r20, r21, r22, r23, r24, r25)
            java.lang.Integer r3 = r0.f57915z
            if (r3 == 0) goto L_0x0608
            java.lang.String r3 = r0.f57886b
            hj.i r5 = hj.i.f61672a
            java.lang.String r5 = r5.o(r2)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "error "
            r9.append(r10)
            r9.append(r5)
            java.lang.String r5 = r9.toString()
            r9 = 1
            r4.i(r3, r5, r9)
            goto L_0x0651
        L_0x0608:
            java.lang.String r5 = r0.f57886b
            java.lang.Object r9 = r2.get(r13)
            com.transsion.baselib.db.download.DownloadBean r10 = r0.J
            if (r10 == 0) goto L_0x0617
            java.lang.String r10 = r10.getSubjectId()
            goto L_0x0618
        L_0x0617:
            r10 = 0
        L_0x0618:
            com.transsion.baselib.db.download.DownloadBean r11 = r0.J
            if (r11 == 0) goto L_0x0621
            java.lang.String r12 = r11.getResourceId()
            goto L_0x0622
        L_0x0621:
            r12 = 0
        L_0x0622:
            java.lang.String r11 = r0.I
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "is_start="
            r13.append(r14)
            r13.append(r9)
            java.lang.String r9 = " subject_id="
            r13.append(r9)
            r13.append(r10)
            java.lang.String r9 = " requestId="
            r13.append(r9)
            r13.append(r12)
            java.lang.String r9 = " urlOrPath="
            r13.append(r9)
            r13.append(r11)
            java.lang.String r9 = r13.toString()
            r3 = 1
            r4.i(r5, r9, r3)
        L_0x0651:
            hj.i r12 = hj.i.f61672a
            java.lang.String r13 = r0.S
            java.lang.String r14 = r0.T
            long r3 = r0.f57903n
            r15 = r3
            r17 = r2
            r12.H(r13, r14, r15, r17)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x066e
            java.lang.String r3 = r3.getSubjectId()
            if (r3 != 0) goto L_0x066f
        L_0x066e:
            r3 = r6
        L_0x066f:
            r2.putString(r7, r3)
            com.transsion.baselib.db.download.DownloadBean r3 = r0.J
            if (r3 == 0) goto L_0x067c
            java.lang.String r3 = r3.getResourceId()
            if (r3 != 0) goto L_0x067d
        L_0x067c:
            r3 = r6
        L_0x067d:
            r2.putString(r8, r3)
            java.lang.String r3 = r0.H
            if (r3 != 0) goto L_0x0687
        L_0x0684:
            r3 = r19
            goto L_0x0689
        L_0x0687:
            r6 = r3
            goto L_0x0684
        L_0x0689:
            r2.putString(r3, r6)
            java.lang.String r3 = "is_music_liked_fragment"
            boolean r4 = r0.f57895f0
            r2.putBoolean(r3, r4)
            com.transsion.baselib.report.e r3 = com.transsion.baselib.report.e.f1667a
            java.lang.String r4 = r0.T
            com.transsion.baselib.report.l r5 = com.transsion.baselib.report.l.f1671a
            android.app.Activity r5 = r5.o()
            r3.l(r4, r2, r5)
            r26.y(r27)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.layer.local.c0.b(boolean):void");
    }

    public final boolean d() {
        return this.f57885a0;
    }

    public final Map e() {
        return this.Y;
    }

    public final void g() {
        this.f57888c = System.currentTimeMillis();
        a.C0299a.f(lg.a.f27369a, this.f57886b, "initView", false, 4, (Object) null);
    }

    public final void h(Double d11, long j11, long j12, Double d12) {
        a.C0299a.f(lg.a.f27369a, this.f57886b, "onBandwidthRedundancyRate", false, 4, (Object) null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onBandwidthRedundancyRate: redundancyRate:");
        sb2.append(d11);
        sb2.append("，totalDownloadBytesAll : ");
        sb2.append(j11);
        sb2.append("，consumed:");
        sb2.append(j12);
        sb2.append(",poolPercent:");
        sb2.append(d12);
        this.f57899j = d11;
        this.f57900k = d12;
    }

    public final void i() {
        a.C0299a.f(lg.a.f27369a, this.f57886b, "onCompletion", false, 4, (Object) null);
        this.f57907r = true;
    }

    public final void j() {
        a.C0299a.f(lg.a.f27369a, this.f57886b, "onLoadingBegin", false, 4, (Object) null);
        this.f57896g = System.currentTimeMillis();
    }

    public final void k() {
        if (this.f57896g > 0) {
            this.f57894f += System.currentTimeMillis() - this.f57896g;
            this.f57897h++;
            this.f57896g = 0;
        }
    }

    public final void l(LocalUiType localUiType) {
        boolean z10;
        Intrinsics.h(localUiType, "uiType");
        if (localUiType == LocalUiType.MIDDLE) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f57908s = z10;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f57886b;
        a.C0299a.f(aVar, str, "onLocalUiChanged， uiType= " + localUiType, false, 4, (Object) null);
    }

    public final void m(PlayError playError) {
        Intrinsics.h(playError, "errorInfo");
        this.f57915z = playError.getErrorCode();
        String errorMessage = playError.getErrorMessage();
        this.A = errorMessage;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f57886b;
        Integer num = this.f57915z;
        a.C0299a.f(aVar, str, "onPlayError, playerErrorCode  =" + num + ", playerErrorMessage =" + errorMessage, false, 4, (Object) null);
        H(3, this.A);
    }

    public final void n(long j11) {
        c f11;
        long j12 = 0;
        if (this.f57914y <= 0) {
            g gVar = this.f57884a;
            if (gVar != null) {
                j12 = gVar.getDuration();
            }
            this.f57914y = j12;
        }
        long j13 = this.f57902m;
        long j14 = j11 - j13;
        if (1 <= j14 && j14 < 2000) {
            this.f57903n += j11 - j13;
            if (this.f57909t) {
                this.f57906q += j11 - j13;
            } else if (this.f57908s) {
                this.f57905p += j11 - j13;
            } else {
                this.f57904o += j11 - j13;
            }
        }
        this.f57902m = j11;
        if (j11 > this.f57901l) {
            this.f57901l = j11;
        }
        DownloadBean downloadBean = this.J;
        if ((downloadBean == null || downloadBean.getSubjectType() != 6) && (f11 = f()) != null) {
            f11.a(this.f57903n);
        }
    }

    public final void o() {
        a.C0299a.f(lg.a.f27369a, this.f57886b, "onRenderFirstFrame", false, 4, (Object) null);
        this.f57892e = System.currentTimeMillis();
    }

    public final void p() {
        a.C0299a.f(lg.a.f27369a, this.f57886b, "oonReplayonReplay", false, 4, (Object) null);
        this.M = true;
        this.f57910u = false;
    }

    public final void q() {
        this.f57898i++;
    }

    public final void r(List list) {
        Intrinsics.h(list, "list");
        this.Z.clear();
        this.Z.addAll(list);
    }

    public final void s(String str, String str2, int i11) {
        Intrinsics.h(str, "name");
        Intrinsics.h(str2, "lan");
        a.C0299a aVar = lg.a.f27369a;
        String str3 = this.f57886b;
        a.C0299a.f(aVar, str3, "onSubtitleSelected = " + str, false, 4, (Object) null);
        this.E = str;
        this.F = str2;
        this.G = i11;
    }

    public final void t(String str, String str2) {
        this.C = str;
        this.D = str2;
    }

    public final void u(int i11) {
        this.O = i11;
    }

    public final void v(int i11) {
        this.N = i11;
    }

    public final void w() {
        this.f57913x++;
        a.C0299a.f(lg.a.f27369a, this.f57886b, "onVideoPause", false, 4, (Object) null);
        this.f57911v = System.currentTimeMillis();
    }

    public final void x() {
        a.C0299a.f(lg.a.f27369a, this.f57886b, "onVideoStart", false, 4, (Object) null);
        if (this.f57911v != 0) {
            this.f57912w += System.currentTimeMillis() - this.f57911v;
            this.f57911v = 0;
        }
    }

    public final void z(boolean z10) {
        this.f57889c0 = z10;
    }
}
