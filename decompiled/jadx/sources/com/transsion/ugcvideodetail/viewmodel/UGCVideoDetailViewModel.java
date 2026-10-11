package com.transsion.ugcvideodetail.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.UGCCollectionVideoGroupDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import zg.c;

/* compiled from: source */
public class UGCVideoDetailViewModel extends t0 {
    public static final a H = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public String A;
    /* access modifiers changed from: private */
    public int B;
    /* access modifiers changed from: private */
    public int C;
    /* access modifiers changed from: private */
    public final b0 D;
    private final LiveData E;
    /* access modifiers changed from: private */
    public final b0 F;
    private final LiveData G;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f68575a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f68576b = LazyKt.b(new c());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f68577c = LazyKt.b(new d());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f68578d = LazyKt.b(new e());

    /* renamed from: e  reason: collision with root package name */
    private String f68579e = "";

    /* renamed from: f  reason: collision with root package name */
    private String f68580f;

    /* renamed from: g  reason: collision with root package name */
    private String f68581g;

    /* renamed from: h  reason: collision with root package name */
    private final b0 f68582h = new b0();

    /* renamed from: i  reason: collision with root package name */
    private final b0 f68583i = new b0();

    /* renamed from: j  reason: collision with root package name */
    private final b0 f68584j = new b0();

    /* renamed from: k  reason: collision with root package name */
    private final b0 f68585k;

    /* renamed from: l  reason: collision with root package name */
    private final LiveData f68586l;

    /* renamed from: m  reason: collision with root package name */
    private final b0 f68587m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final b0 f68588n;

    /* renamed from: o  reason: collision with root package name */
    private final LiveData f68589o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public final b0 f68590p;

    /* renamed from: q  reason: collision with root package name */
    private final LiveData f68591q;

    /* renamed from: r  reason: collision with root package name */
    private final b0 f68592r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public final b0 f68593s;

    /* renamed from: t  reason: collision with root package name */
    private final LiveData f68594t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public final b0 f68595u;

    /* renamed from: v  reason: collision with root package name */
    private final LiveData f68596v;

    /* renamed from: w  reason: collision with root package name */
    private final b0 f68597w;

    /* renamed from: x  reason: collision with root package name */
    private final LiveData f68598x;

    /* renamed from: y  reason: collision with root package name */
    private String f68599y;

    /* renamed from: z  reason: collision with root package name */
    private final Set f68600z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final List f68601a;

        /* renamed from: b  reason: collision with root package name */
        private final String f68602b;

        public b(List list, String str) {
            Intrinsics.h(list, "videos");
            this.f68601a = list;
            this.f68602b = str;
        }

        public final String a() {
            return this.f68602b;
        }

        public final List b() {
            return this.f68601a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.c(this.f68601a, bVar.f68601a) && Intrinsics.c(this.f68602b, bVar.f68602b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i11;
            int hashCode = this.f68601a.hashCode() * 31;
            String str = this.f68602b;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            return hashCode + i11;
        }

        public String toString() {
            List list = this.f68601a;
            String str = this.f68602b;
            return "ReplacePlayListData(videos=" + list + ", clickedVideoId=" + str + ")";
        }
    }

    public UGCVideoDetailViewModel() {
        b0 b0Var = new b0();
        this.f68585k = b0Var;
        this.f68586l = b0Var;
        this.f68587m = new b0();
        b0 b0Var2 = new b0();
        this.f68588n = b0Var2;
        this.f68589o = b0Var2;
        b0 b0Var3 = new b0();
        this.f68590p = b0Var3;
        this.f68591q = b0Var3;
        this.f68592r = new b0();
        b0 b0Var4 = new b0();
        this.f68593s = b0Var4;
        this.f68594t = b0Var4;
        b0 b0Var5 = new b0();
        this.f68595u = b0Var5;
        this.f68596v = b0Var5;
        b0 b0Var6 = new b0();
        this.f68597w = b0Var6;
        this.f68598x = b0Var6;
        this.f68600z = new LinkedHashSet();
        b0 b0Var7 = new b0();
        this.D = b0Var7;
        this.E = b0Var7;
        b0 b0Var8 = new b0();
        this.F = b0Var8;
        this.G = b0Var8;
    }

    /* access modifiers changed from: private */
    public final rv.a F() {
        return (rv.a) this.f68576b.getValue();
    }

    private final void V(String str, String str2) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCVideoDetailViewModel$getVideoDetail$1(this, str, str2, (Continuation<? super UGCVideoDetailViewModel$getVideoDetail$1>) null), 3, (Object) null);
    }

    private final void W(String str) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCVideoDetailViewModel$getVideoDetailBySubject$1(this, str, (Continuation<? super UGCVideoDetailViewModel$getVideoDetailBySubject$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final UGCVideoDetailPlayDao Z() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).C1();
    }

    /* access modifiers changed from: private */
    public final boolean k0(String str, int i11, int i12) {
        int i13;
        int i14;
        if (!Intrinsics.c(str, this.A) || (i13 = this.B) <= 0 || (i14 = this.C) <= 0 || i11 < i13 || i12 > i14) {
            return true;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "UGCVideoDetailViewModel", "PlayList range already covered: requested[" + i11 + "-" + i12 + "], loaded[" + i13 + "-" + i14 + "]", false, 4, (Object) null);
        return false;
    }

    private final void v() {
        this.f68600z.clear();
    }

    /* access modifiers changed from: private */
    public static final UGCCollectionVideoGroupDao w() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).B1();
    }

    /* access modifiers changed from: private */
    public static final rv.a x() {
        return (rv.a) c.f2522e.a().h(rv.a.class);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006e A[Catch:{ all -> 0x0033 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x006f A[Catch:{ all -> 0x0033 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0082 A[Catch:{ all -> 0x0033 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0083 A[Catch:{ all -> 0x0033 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b4 A[Catch:{ all -> 0x0033 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00b5 A[Catch:{ all -> 0x0033 }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object y(java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$fetchVideoPlayInfoInternal$1
            if (r0 == 0) goto L_0x0014
            r0 = r11
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$fetchVideoPlayInfoInternal$1 r0 = (com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$fetchVideoPlayInfoInternal$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$fetchVideoPlayInfoInternal$1 r0 = new com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$fetchVideoPlayInfoInternal$1
            r0.<init>(r9, r11)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r11 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r7 = 0
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0046
            if (r1 == r3) goto L_0x003e
            if (r1 != r2) goto L_0x0036
            java.lang.Object r10 = r4.L$0
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10
            kotlin.ResultKt.b(r11)     // Catch:{ all -> 0x0033 }
            goto L_0x0072
        L_0x0033:
            r10 = move-exception
            goto L_0x00bd
        L_0x0036:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x003e:
            java.lang.Object r10 = r4.L$0
            java.lang.String r10 = (java.lang.String) r10
            kotlin.ResultKt.b(r11)     // Catch:{ all -> 0x0033 }
            goto L_0x005a
        L_0x0046:
            kotlin.ResultKt.b(r11)
            com.transsnet.downloader.manager.DownloadEsHelper$a r11 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m     // Catch:{ all -> 0x0033 }
            com.transsnet.downloader.manager.DownloadEsHelper r11 = r11.a()     // Catch:{ all -> 0x0033 }
            r4.L$0 = r10     // Catch:{ all -> 0x0033 }
            r4.label = r3     // Catch:{ all -> 0x0033 }
            java.lang.Object r11 = r11.R(r10, r4)     // Catch:{ all -> 0x0033 }
            if (r11 != r0) goto L_0x005a
            return r0
        L_0x005a:
            com.transsion.baselib.db.download.DownloadBean r11 = (com.transsion.baselib.db.download.DownloadBean) r11     // Catch:{ all -> 0x0033 }
            rv.a r1 = r9.F()     // Catch:{ all -> 0x0033 }
            r4.L$0 = r11     // Catch:{ all -> 0x0033 }
            r4.label = r2     // Catch:{ all -> 0x0033 }
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r10
            java.lang.Object r10 = rv.a.C0841a.i(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0033 }
            if (r10 != r0) goto L_0x006f
            return r0
        L_0x006f:
            r8 = r11
            r11 = r10
            r10 = r8
        L_0x0072:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ all -> 0x0033 }
            if (r10 == 0) goto L_0x00a8
            java.lang.String r0 = r10.getPath()     // Catch:{ all -> 0x0033 }
            if (r0 == 0) goto L_0x00a8
            int r0 = r0.length()     // Catch:{ all -> 0x0033 }
            if (r0 != 0) goto L_0x0083
            goto L_0x00a8
        L_0x0083:
            java.lang.Object r0 = r11.getData()     // Catch:{ all -> 0x0033 }
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r0 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo) r0     // Catch:{ all -> 0x0033 }
            if (r0 == 0) goto L_0x00a8
            java.util.List r0 = r0.getResources()     // Catch:{ all -> 0x0033 }
            if (r0 == 0) goto L_0x00a8
            java.lang.Object r0 = kotlin.collections.CollectionsKt.k0(r0)     // Catch:{ all -> 0x0033 }
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream r0 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream) r0     // Catch:{ all -> 0x0033 }
            if (r0 == 0) goto L_0x00a8
            java.lang.String r10 = r10.getPath()     // Catch:{ all -> 0x0033 }
            kotlin.jvm.internal.Intrinsics.e(r10)     // Catch:{ all -> 0x0033 }
            r0.setUrl(r10)     // Catch:{ all -> 0x0033 }
            java.lang.String r10 = "Mp4"
            r0.setFormat(r10)     // Catch:{ all -> 0x0033 }
        L_0x00a8:
            java.lang.String r10 = r11.getCode()     // Catch:{ all -> 0x0033 }
            java.lang.String r0 = "0"
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r10, r0)     // Catch:{ all -> 0x0033 }
            if (r10 != 0) goto L_0x00b5
            goto L_0x00d8
        L_0x00b5:
            java.lang.Object r10 = r11.getData()     // Catch:{ all -> 0x0033 }
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r10 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo) r10     // Catch:{ all -> 0x0033 }
            r7 = r10
            goto L_0x00d8
        L_0x00bd:
            lg.a$a r0 = lg.a.f27369a
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r1 = "fetchVideoPlayInfoInternal error:"
            r11.append(r1)
            r11.append(r10)
            java.lang.String r2 = r11.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "UGCVideoDetailViewModel"
            r3 = 0
            lg.a.C0299a.l(r0, r1, r2, r3, r4, r5)
        L_0x00d8:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel.y(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final b0 A() {
        return this.f68584j;
    }

    public final b0 B() {
        return this.f68583i;
    }

    public final b0 C() {
        return this.f68592r;
    }

    public final b0 D() {
        return this.f68582h;
    }

    public final String E() {
        return this.f68599y;
    }

    public final LiveData G() {
        return this.f68589o;
    }

    public final b0 H() {
        return this.f68587m;
    }

    public final LiveData I() {
        return this.E;
    }

    public final LiveData J() {
        return this.f68586l;
    }

    /* access modifiers changed from: protected */
    public final UGCVideoDetailPlayDao K() {
        return (UGCVideoDetailPlayDao) this.f68577c.getValue();
    }

    public final LiveData L() {
        return this.f68591q;
    }

    public final LiveData M() {
        return this.f68594t;
    }

    public final LiveData N() {
        return this.f68596v;
    }

    public String O() {
        return this.f68581g;
    }

    public String P() {
        return this.f68580f;
    }

    public final LiveData Q() {
        return this.f68598x;
    }

    public final LiveData R() {
        return this.G;
    }

    public final int S(int i11) {
        return (i11 - 1) / 50;
    }

    public String T() {
        return this.f68579e;
    }

    public final void U(boolean z10, String str, String str2) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCVideoDetailViewModel$getUGCDetailForYouList$1(z10, this, str, str2, (Continuation<? super UGCVideoDetailViewModel$getUGCDetailForYouList$1>) null), 3, (Object) null);
    }

    public final void X(String str, int i11, int i12, boolean z10) {
        Intrinsics.h(str, "collectionId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCVideoDetailViewModel$getVideoPlayList$1(this, str, i11, i12, z10, (Continuation<? super UGCVideoDetailViewModel$getVideoPlayList$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final b0 Y() {
        return this.f68585k;
    }

    public final boolean a0(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return this.f68600z.contains(str);
    }

    public final void b0(String str) {
        Intrinsics.h(str, "ugcVideoId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCVideoDetailViewModel$loadHistory$1(this, str, (Continuation<? super UGCVideoDetailViewModel$loadHistory$1>) null), 3, (Object) null);
    }

    public final void c0(String str, String str2) {
        Intrinsics.h(str, "ugcVideoId");
        v();
        if (!Intrinsics.c(str2, this.A)) {
            this.A = null;
            this.B = 0;
            this.C = 0;
        }
        V(str, str2);
    }

    public final void d0(String str) {
        Intrinsics.h(str, "subjectId");
        v();
        W(str);
    }

    public final void e0(String str) {
        if (str != null && str.length() != 0) {
            this.f68600z.add(str);
        }
    }

    public final void f0(String str) {
        this.f68599y = str;
    }

    public void g0(String str) {
        this.f68581g = str;
    }

    public void h0(String str) {
        this.f68580f = str;
    }

    public final void i0(List list, String str) {
        Collection collection = list;
        if (collection != null && !collection.isEmpty() && str != null && str.length() != 0) {
            this.f68597w.q(new b(list, str));
        }
    }

    public void j0(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f68579e = str;
    }

    public final void l0(String str, boolean z10) {
        Intrinsics.h(str, "ugcVideoId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCVideoDetailViewModel$toggleFavorite$1(this, str, z10, (Continuation<? super UGCVideoDetailViewModel$toggleFavorite$1>) null), 3, (Object) null);
    }

    public final void m0(String str, boolean z10) {
        Intrinsics.h(str, "ugcVideoId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCVideoDetailViewModel$toggleLike$1(this, str, z10, (Continuation<? super UGCVideoDetailViewModel$toggleLike$1>) null), 3, (Object) null);
    }

    public final void n0(String str, boolean z10) {
        Intrinsics.h(str, "targetUID");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCVideoDetailViewModel$toggleSubscription$1(this, str, z10, (Continuation<? super UGCVideoDetailViewModel$toggleSubscription$1>) null), 3, (Object) null);
    }

    public final void u(List list, boolean z10) {
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            Iterable<UGCVideo> iterable = (List) this.f68592r.f();
            if (iterable == null) {
                iterable = new ArrayList<>();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (UGCVideo uGCVideo : iterable) {
                String ugcVideoId = uGCVideo.getUgcVideoId();
                if (ugcVideoId != null) {
                    linkedHashMap.put(ugcVideoId, uGCVideo);
                }
            }
            if (z10) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    UGCVideo uGCVideo2 = (UGCVideo) it.next();
                    String ugcVideoId2 = uGCVideo2.getUgcVideoId();
                    if (ugcVideoId2 != null) {
                        linkedHashMap.put(ugcVideoId2, uGCVideo2);
                    }
                }
            } else {
                for (UGCVideo uGCVideo3 : CollectionsKt.T(list)) {
                    String ugcVideoId3 = uGCVideo3.getUgcVideoId();
                    if (ugcVideoId3 != null && !linkedHashMap.containsKey(ugcVideoId3)) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put(ugcVideoId3, uGCVideo3);
                        linkedHashMap2.putAll(linkedHashMap);
                        linkedHashMap.clear();
                        linkedHashMap.putAll(linkedHashMap2);
                    }
                }
            }
            b0 b0Var = this.f68592r;
            Collection values = linkedHashMap.values();
            Intrinsics.g(values, "<get-values>(...)");
            b0Var.q(CollectionsKt.U0(values));
        }
    }

    /* access modifiers changed from: protected */
    public final UGCCollectionVideoGroupDao z() {
        return (UGCCollectionVideoGroupDao) this.f68578d.getValue();
    }
}
