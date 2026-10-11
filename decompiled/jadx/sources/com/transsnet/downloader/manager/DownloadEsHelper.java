package com.transsnet.downloader.manager;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.e1;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.util.DownloadUtil;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lj.b;
import lj.c;
import lj.v0;

/* compiled from: source */
public final class DownloadEsHelper {

    /* renamed from: m  reason: collision with root package name */
    public static final a f2194m = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public static final Lazy f2195n = LazyKt.b(new d());

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap f2196a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap f2197b = new ConcurrentHashMap();

    /* renamed from: c  reason: collision with root package name */
    private final ConcurrentHashMap f2198c = new ConcurrentHashMap();

    /* renamed from: d  reason: collision with root package name */
    private final ConcurrentHashMap f2199d = new ConcurrentHashMap();

    /* renamed from: e  reason: collision with root package name */
    private final ConcurrentHashMap f2200e = new ConcurrentHashMap();

    /* renamed from: f  reason: collision with root package name */
    private final ConcurrentHashMap f2201f = new ConcurrentHashMap();

    /* renamed from: g  reason: collision with root package name */
    private String f2202g = "";

    /* renamed from: h  reason: collision with root package name */
    private String f2203h = "";

    /* renamed from: i  reason: collision with root package name */
    private int f2204i = 1;

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f2205j = LazyKt.b(new a());

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f2206k = LazyKt.b(new b());

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f2207l = LazyKt.b(new c());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadEsHelper a() {
            return (DownloadEsHelper) DownloadEsHelper.f2195n.getValue();
        }

        private a() {
        }
    }

    public static /* synthetic */ Object B(DownloadEsHelper downloadEsHelper, boolean z10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        return downloadEsHelper.A(z10, continuation);
    }

    public static /* synthetic */ Object F(DownloadEsHelper downloadEsHelper, String str, boolean z10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return downloadEsHelper.E(str, z10, continuation);
    }

    private final v0 L() {
        return (v0) this.f2206k.getValue();
    }

    public static /* synthetic */ Object O(DownloadEsHelper downloadEsHelper, boolean z10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        return downloadEsHelper.N(z10, continuation);
    }

    /* access modifiers changed from: private */
    public static final DownloadEsHelper U() {
        return new DownloadEsHelper();
    }

    private final void V(String str, DownloadBean downloadBean) {
        int i11;
        Integer num;
        DownloadBean downloadBean2 = (DownloadBean) this.f2200e.get(str);
        if (downloadBean2 != null) {
            i11 = downloadBean2.getResolution();
        } else {
            i11 = 0;
        }
        if (i11 < downloadBean.getResolution()) {
            ConcurrentHashMap concurrentHashMap = this.f2200e;
            int se2 = downloadBean.getSe();
            if (downloadBean2 != null) {
                num = Integer.valueOf(downloadBean2.getEp());
            } else {
                num = null;
            }
            concurrentHashMap.put(str + se2 + num, downloadBean);
        }
    }

    private final void W(String str, DownloadBean downloadBean) {
        this.f2201f.put(str, downloadBean);
    }

    /* access modifiers changed from: private */
    public static final v0 a0() {
        Application a11 = Utils.a();
        if (a11 != null) {
            return AppDatabase.f1616p.b(a11).z1();
        }
        return null;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object j(com.transsion.baselib.db.download.DownloadBean r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.transsnet.downloader.manager.DownloadEsHelper$checkSubtitle$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.transsnet.downloader.manager.DownloadEsHelper$checkSubtitle$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$checkSubtitle$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$checkSubtitle$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$checkSubtitle$1
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x004c
            if (r2 == r5) goto L_0x0044
            if (r2 == r4) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            java.lang.Object r8 = r0.L$0
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8
            kotlin.ResultKt.b(r9)
            goto L_0x0111
        L_0x0034:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003c:
            java.lang.Object r8 = r0.L$0
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8
            kotlin.ResultKt.b(r9)
            goto L_0x00a7
        L_0x0044:
            java.lang.Object r8 = r0.L$0
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8
            kotlin.ResultKt.b(r9)
            goto L_0x008b
        L_0x004c:
            kotlin.ResultKt.b(r9)
            java.util.List r9 = r8.getSubtitleList()
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L_0x005e
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        L_0x005e:
            java.lang.String r9 = r8.getSubjectId()
            r2 = 0
            if (r9 == 0) goto L_0x00aa
            boolean r9 = r8.isSeries()
            if (r9 == 0) goto L_0x008f
            lj.v0 r9 = r7.L()
            if (r9 == 0) goto L_0x00aa
            java.lang.String r2 = r8.getSubjectId()
            kotlin.jvm.internal.Intrinsics.e(r2)
            int r4 = r8.getEp()
            int r6 = r8.getSe()
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r9 = r9.e(r2, r4, r6, r0)
            if (r9 != r1) goto L_0x008b
            return r1
        L_0x008b:
            r2 = r9
            java.util.List r2 = (java.util.List) r2
            goto L_0x00aa
        L_0x008f:
            lj.v0 r9 = r7.L()
            if (r9 == 0) goto L_0x00aa
            java.lang.String r2 = r8.getSubjectId()
            kotlin.jvm.internal.Intrinsics.e(r2)
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r9.c(r2, r0)
            if (r9 != r1) goto L_0x00a7
            return r1
        L_0x00a7:
            r2 = r9
            java.util.List r2 = (java.util.List) r2
        L_0x00aa:
            r9 = r2
            java.util.Collection r9 = (java.util.Collection) r9
            if (r9 == 0) goto L_0x00fa
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L_0x00b6
            goto L_0x00fa
        L_0x00b6:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r9 = r2.iterator()
        L_0x00bc:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L_0x0159
            java.lang.Object r0 = r9.next()
            com.transsion.baselib.db.download.SubtitleBean r0 = (com.transsion.baselib.db.download.SubtitleBean) r0
            java.util.concurrent.ConcurrentHashMap r1 = r7.f2197b
            java.lang.String r2 = r0.getResourceId()
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L_0x00e9
            java.util.List r1 = r8.getSubtitleList()
            java.util.concurrent.ConcurrentHashMap r2 = r7.f2197b
            java.lang.String r0 = r0.getResourceId()
            java.lang.Object r0 = r2.get(r0)
            kotlin.jvm.internal.Intrinsics.e(r0)
            r1.add(r0)
            goto L_0x00bc
        L_0x00e9:
            java.util.concurrent.ConcurrentHashMap r1 = r7.f2197b
            java.lang.String r2 = r0.getResourceId()
            r1.put(r2, r0)
            java.util.List r1 = r8.getSubtitleList()
            r1.add(r0)
            goto L_0x00bc
        L_0x00fa:
            java.lang.String r9 = r8.getPostId()
            if (r9 == 0) goto L_0x0159
            lj.v0 r2 = r7.L()
            if (r2 == 0) goto L_0x0159
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r9 = r2.f(r9, r0)
            if (r9 != r1) goto L_0x0111
            return r1
        L_0x0111:
            java.util.List r9 = (java.util.List) r9
            if (r9 == 0) goto L_0x0159
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L_0x011b:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L_0x0159
            java.lang.Object r0 = r9.next()
            com.transsion.baselib.db.download.SubtitleBean r0 = (com.transsion.baselib.db.download.SubtitleBean) r0
            java.util.concurrent.ConcurrentHashMap r1 = r7.f2197b
            java.lang.String r2 = r0.getResourceId()
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L_0x0148
            java.util.List r1 = r8.getSubtitleList()
            java.util.concurrent.ConcurrentHashMap r2 = r7.f2197b
            java.lang.String r0 = r0.getResourceId()
            java.lang.Object r0 = r2.get(r0)
            kotlin.jvm.internal.Intrinsics.e(r0)
            r1.add(r0)
            goto L_0x011b
        L_0x0148:
            java.util.concurrent.ConcurrentHashMap r1 = r7.f2197b
            java.lang.String r2 = r0.getResourceId()
            r1.put(r2, r0)
            java.util.List r1 = r8.getSubtitleList()
            r1.add(r0)
            goto L_0x011b
        L_0x0159:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.j(com.transsion.baselib.db.download.DownloadBean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final e1 j0() {
        Application a11 = Utils.a();
        if (a11 != null) {
            return AppDatabase.f1616p.b(a11).E1();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final c n() {
        Application a11 = Utils.a();
        if (a11 != null) {
            return AppDatabase.f1616p.b(a11).p1();
        }
        return null;
    }

    private final c r() {
        return (c) this.f2205j.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x008a A[Catch:{ all -> 0x0037 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x008b A[Catch:{ all -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x009a A[Catch:{ all -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object A(boolean r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getListComplete$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsnet.downloader.manager.DownloadEsHelper$getListComplete$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getListComplete$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getListComplete$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getListComplete$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x004e
            if (r2 == r5) goto L_0x0048
            if (r2 == r4) goto L_0x0042
            if (r2 != r3) goto L_0x003a
            java.lang.Object r9 = r0.L$1
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0037 }
            goto L_0x0094
        L_0x0037:
            r9 = move-exception
            goto L_0x0120
        L_0x003a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0042:
            boolean r9 = r0.Z$0
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0037 }
            goto L_0x0080
        L_0x0048:
            boolean r9 = r0.Z$0
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0037 }
            goto L_0x006b
        L_0x004e:
            kotlin.ResultKt.b(r10)
            ak.o r10 = ak.o.f50104a     // Catch:{ all -> 0x0037 }
            java.lang.String r10 = r10.d()     // Catch:{ all -> 0x0037 }
            r2 = 0
            if (r10 == 0) goto L_0x006f
            lj.c r4 = r8.r()     // Catch:{ all -> 0x0037 }
            if (r4 == 0) goto L_0x0083
            r0.Z$0 = r9     // Catch:{ all -> 0x0037 }
            r0.label = r5     // Catch:{ all -> 0x0037 }
            java.lang.Object r10 = r4.u(r10, r0)     // Catch:{ all -> 0x0037 }
            if (r10 != r1) goto L_0x006b
            return r1
        L_0x006b:
            r2 = r10
            java.util.List r2 = (java.util.List) r2     // Catch:{ all -> 0x0037 }
            goto L_0x0083
        L_0x006f:
            lj.c r10 = r8.r()     // Catch:{ all -> 0x0037 }
            if (r10 == 0) goto L_0x0083
            r0.Z$0 = r9     // Catch:{ all -> 0x0037 }
            r0.label = r4     // Catch:{ all -> 0x0037 }
            java.lang.Object r10 = r10.i(r0)     // Catch:{ all -> 0x0037 }
            if (r10 != r1) goto L_0x0080
            return r1
        L_0x0080:
            r2 = r10
            java.util.List r2 = (java.util.List) r2     // Catch:{ all -> 0x0037 }
        L_0x0083:
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ all -> 0x0037 }
            r10.<init>()     // Catch:{ all -> 0x0037 }
            if (r9 == 0) goto L_0x008b
            return r2
        L_0x008b:
            if (r2 == 0) goto L_0x011f
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch:{ all -> 0x0037 }
            java.util.Iterator r9 = r2.iterator()     // Catch:{ all -> 0x0037 }
            r2 = r10
        L_0x0094:
            boolean r10 = r9.hasNext()     // Catch:{ all -> 0x0037 }
            if (r10 == 0) goto L_0x011e
            java.lang.Object r10 = r9.next()     // Catch:{ all -> 0x0037 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0037 }
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2196a     // Catch:{ all -> 0x0037 }
            java.lang.String r5 = r10.getResourceId()     // Catch:{ all -> 0x0037 }
            if (r5 != 0) goto L_0x00ac
            java.lang.String r5 = r10.getUrl()     // Catch:{ all -> 0x0037 }
        L_0x00ac:
            boolean r4 = r4.containsKey(r5)     // Catch:{ all -> 0x0037 }
            if (r4 == 0) goto L_0x00cb
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2196a     // Catch:{ all -> 0x0037 }
            java.lang.String r5 = r10.getResourceId()     // Catch:{ all -> 0x0037 }
            if (r5 != 0) goto L_0x00be
            java.lang.String r5 = r10.getUrl()     // Catch:{ all -> 0x0037 }
        L_0x00be:
            java.lang.Object r10 = r4.get(r5)     // Catch:{ all -> 0x0037 }
            kotlin.jvm.internal.Intrinsics.e(r10)     // Catch:{ all -> 0x0037 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0037 }
            r2.add(r10)     // Catch:{ all -> 0x0037 }
            goto L_0x0111
        L_0x00cb:
            boolean r4 = r10.isShotTV()     // Catch:{ all -> 0x0037 }
            if (r4 == 0) goto L_0x00ed
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2199d     // Catch:{ all -> 0x0037 }
            java.lang.String r5 = r10.getSubjectId()     // Catch:{ all -> 0x0037 }
            int r6 = r10.getEp()     // Catch:{ all -> 0x0037 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0037 }
            r7.<init>()     // Catch:{ all -> 0x0037 }
            r7.append(r5)     // Catch:{ all -> 0x0037 }
            r7.append(r6)     // Catch:{ all -> 0x0037 }
            java.lang.String r5 = r7.toString()     // Catch:{ all -> 0x0037 }
            r4.put(r5, r10)     // Catch:{ all -> 0x0037 }
        L_0x00ed:
            java.lang.String r4 = r10.getSubjectId()     // Catch:{ all -> 0x0037 }
            if (r4 == 0) goto L_0x00f6
            r8.V(r4, r10)     // Catch:{ all -> 0x0037 }
        L_0x00f6:
            java.lang.String r4 = r10.getUgcVideoId()     // Catch:{ all -> 0x0037 }
            if (r4 == 0) goto L_0x00ff
            r8.W(r4, r10)     // Catch:{ all -> 0x0037 }
        L_0x00ff:
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2196a     // Catch:{ all -> 0x0037 }
            java.lang.String r5 = r10.getResourceId()     // Catch:{ all -> 0x0037 }
            if (r5 != 0) goto L_0x010b
            java.lang.String r5 = r10.getUrl()     // Catch:{ all -> 0x0037 }
        L_0x010b:
            r4.put(r5, r10)     // Catch:{ all -> 0x0037 }
            r2.add(r10)     // Catch:{ all -> 0x0037 }
        L_0x0111:
            r0.L$0 = r2     // Catch:{ all -> 0x0037 }
            r0.L$1 = r9     // Catch:{ all -> 0x0037 }
            r0.label = r3     // Catch:{ all -> 0x0037 }
            java.lang.Object r10 = r8.j(r10, r0)     // Catch:{ all -> 0x0037 }
            if (r10 != r1) goto L_0x0094
            return r1
        L_0x011e:
            r10 = r2
        L_0x011f:
            return r10
        L_0x0120:
            r9.printStackTrace()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.A(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0082 A[Catch:{ all -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x008f A[Catch:{ all -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object C(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getListUnComplete$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsnet.downloader.manager.DownloadEsHelper$getListUnComplete$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getListUnComplete$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getListUnComplete$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getListUnComplete$1
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x004a
            if (r2 == r5) goto L_0x0046
            if (r2 == r4) goto L_0x0042
            if (r2 != r3) goto L_0x003a
            java.lang.Object r2 = r0.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$0
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0037 }
            goto L_0x0089
        L_0x0037:
            r10 = move-exception
            goto L_0x0113
        L_0x003a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0042:
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0037 }
            goto L_0x0078
        L_0x0046:
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0037 }
            goto L_0x0065
        L_0x004a:
            kotlin.ResultKt.b(r10)
            ak.o r10 = ak.o.f50104a     // Catch:{ all -> 0x0037 }
            java.lang.String r10 = r10.d()     // Catch:{ all -> 0x0037 }
            r2 = 0
            if (r10 == 0) goto L_0x0069
            lj.c r4 = r9.r()     // Catch:{ all -> 0x0037 }
            if (r4 == 0) goto L_0x007b
            r0.label = r5     // Catch:{ all -> 0x0037 }
            java.lang.Object r10 = r4.w(r10, r0)     // Catch:{ all -> 0x0037 }
            if (r10 != r1) goto L_0x0065
            return r1
        L_0x0065:
            r2 = r10
            java.util.List r2 = (java.util.List) r2     // Catch:{ all -> 0x0037 }
            goto L_0x007b
        L_0x0069:
            lj.c r10 = r9.r()     // Catch:{ all -> 0x0037 }
            if (r10 == 0) goto L_0x007b
            r0.label = r4     // Catch:{ all -> 0x0037 }
            java.lang.Object r10 = r10.m(r0)     // Catch:{ all -> 0x0037 }
            if (r10 != r1) goto L_0x0078
            return r1
        L_0x0078:
            r2 = r10
            java.util.List r2 = (java.util.List) r2     // Catch:{ all -> 0x0037 }
        L_0x007b:
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ all -> 0x0037 }
            r10.<init>()     // Catch:{ all -> 0x0037 }
            if (r2 == 0) goto L_0x0112
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch:{ all -> 0x0037 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0037 }
            r4 = r10
        L_0x0089:
            boolean r10 = r2.hasNext()     // Catch:{ all -> 0x0037 }
            if (r10 == 0) goto L_0x0111
            java.lang.Object r10 = r2.next()     // Catch:{ all -> 0x0037 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0037 }
            java.util.concurrent.ConcurrentHashMap r5 = r9.f2196a     // Catch:{ all -> 0x0037 }
            java.lang.String r6 = r10.getResourceId()     // Catch:{ all -> 0x0037 }
            if (r6 != 0) goto L_0x00a1
            java.lang.String r6 = r10.getUrl()     // Catch:{ all -> 0x0037 }
        L_0x00a1:
            boolean r5 = r5.containsKey(r6)     // Catch:{ all -> 0x0037 }
            if (r5 == 0) goto L_0x00be
            java.util.concurrent.ConcurrentHashMap r5 = r9.f2196a     // Catch:{ all -> 0x0037 }
            java.lang.String r6 = r10.getResourceId()     // Catch:{ all -> 0x0037 }
            if (r6 != 0) goto L_0x00b3
            java.lang.String r6 = r10.getUrl()     // Catch:{ all -> 0x0037 }
        L_0x00b3:
            java.lang.Object r5 = r5.get(r6)     // Catch:{ all -> 0x0037 }
            kotlin.jvm.internal.Intrinsics.e(r5)     // Catch:{ all -> 0x0037 }
            r4.add(r5)     // Catch:{ all -> 0x0037 }
            goto L_0x0104
        L_0x00be:
            boolean r5 = r10.isShotTV()     // Catch:{ all -> 0x0037 }
            if (r5 == 0) goto L_0x00e0
            java.util.concurrent.ConcurrentHashMap r5 = r9.f2199d     // Catch:{ all -> 0x0037 }
            java.lang.String r6 = r10.getSubjectId()     // Catch:{ all -> 0x0037 }
            int r7 = r10.getEp()     // Catch:{ all -> 0x0037 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0037 }
            r8.<init>()     // Catch:{ all -> 0x0037 }
            r8.append(r6)     // Catch:{ all -> 0x0037 }
            r8.append(r7)     // Catch:{ all -> 0x0037 }
            java.lang.String r6 = r8.toString()     // Catch:{ all -> 0x0037 }
            r5.put(r6, r10)     // Catch:{ all -> 0x0037 }
        L_0x00e0:
            java.lang.String r5 = r10.getSubjectId()     // Catch:{ all -> 0x0037 }
            if (r5 == 0) goto L_0x00e9
            r9.V(r5, r10)     // Catch:{ all -> 0x0037 }
        L_0x00e9:
            java.lang.String r5 = r10.getUgcVideoId()     // Catch:{ all -> 0x0037 }
            if (r5 == 0) goto L_0x00f2
            r9.W(r5, r10)     // Catch:{ all -> 0x0037 }
        L_0x00f2:
            java.util.concurrent.ConcurrentHashMap r5 = r9.f2196a     // Catch:{ all -> 0x0037 }
            java.lang.String r6 = r10.getResourceId()     // Catch:{ all -> 0x0037 }
            if (r6 != 0) goto L_0x00fe
            java.lang.String r6 = r10.getUrl()     // Catch:{ all -> 0x0037 }
        L_0x00fe:
            r5.put(r6, r10)     // Catch:{ all -> 0x0037 }
            r4.add(r10)     // Catch:{ all -> 0x0037 }
        L_0x0104:
            r0.L$0 = r4     // Catch:{ all -> 0x0037 }
            r0.L$1 = r2     // Catch:{ all -> 0x0037 }
            r0.label = r3     // Catch:{ all -> 0x0037 }
            java.lang.Object r10 = r9.j(r10, r0)     // Catch:{ all -> 0x0037 }
            if (r10 != r1) goto L_0x0089
            return r1
        L_0x0111:
            r10 = r4
        L_0x0112:
            return r10
        L_0x0113:
            r10.printStackTrace()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.C(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object D(Continuation continuation) {
        c r11 = r();
        if (r11 != null) {
            return r11.C(continuation);
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object E(java.lang.String r6, boolean r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getOutsideVideoHistoricalPlayRecord$3
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.downloader.manager.DownloadEsHelper$getOutsideVideoHistoricalPlayRecord$3 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getOutsideVideoHistoricalPlayRecord$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getOutsideVideoHistoricalPlayRecord$3 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getOutsideVideoHistoricalPlayRecord$3
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.b(r8)
            goto L_0x005c
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            kotlin.ResultKt.b(r8)
            java.util.concurrent.ConcurrentHashMap r8 = r5.f2196a
            boolean r8 = r8.containsKey(r6)
            if (r8 == 0) goto L_0x004b
            if (r7 != 0) goto L_0x004b
            java.util.concurrent.ConcurrentHashMap r7 = r5.f2196a
            java.lang.Object r6 = r7.get(r6)
            com.transsion.baselib.db.download.DownloadBean r6 = (com.transsion.baselib.db.download.DownloadBean) r6
            goto L_0x006c
        L_0x004b:
            lj.c r7 = r5.r()
            if (r7 == 0) goto L_0x0061
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r8 = r7.G(r6, r0)
            if (r8 != r1) goto L_0x005c
            return r1
        L_0x005c:
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8
            r7 = r6
            r6 = r8
            goto L_0x0065
        L_0x0061:
            r7 = 0
            r4 = r7
            r7 = r6
            r6 = r4
        L_0x0065:
            if (r6 == 0) goto L_0x006c
            java.util.concurrent.ConcurrentHashMap r8 = r5.f2196a
            r8.put(r7, r6)
        L_0x006c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.E(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0060 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006e A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object G(int r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getRecentlyByNum$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsnet.downloader.manager.DownloadEsHelper$getRecentlyByNum$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getRecentlyByNum$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getRecentlyByNum$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getRecentlyByNum$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0043
            if (r2 == r4) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r9 = r0.L$1
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x0068
        L_0x0034:
            r9 = move-exception
            goto L_0x00f4
        L_0x0037:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003f:
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x0055
        L_0x0043:
            kotlin.ResultKt.b(r10)
            lj.c r10 = r8.r()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x0058
            r0.label = r4     // Catch:{ all -> 0x0034 }
            java.lang.Object r10 = r10.r(r9, r0)     // Catch:{ all -> 0x0034 }
            if (r10 != r1) goto L_0x0055
            return r1
        L_0x0055:
            java.util.List r10 = (java.util.List) r10     // Catch:{ all -> 0x0034 }
            goto L_0x0059
        L_0x0058:
            r10 = 0
        L_0x0059:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ all -> 0x0034 }
            r9.<init>()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x00f3
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch:{ all -> 0x0034 }
            java.util.Iterator r10 = r10.iterator()     // Catch:{ all -> 0x0034 }
            r2 = r9
            r9 = r10
        L_0x0068:
            boolean r10 = r9.hasNext()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x00f2
            java.lang.Object r10 = r9.next()     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0034 }
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x0080
            java.lang.String r5 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x0080:
            boolean r4 = r4.containsKey(r5)     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x009f
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x0092
            java.lang.String r5 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x0092:
            java.lang.Object r10 = r4.get(r5)     // Catch:{ all -> 0x0034 }
            kotlin.jvm.internal.Intrinsics.e(r10)     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0034 }
            r2.add(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x00e5
        L_0x009f:
            boolean r4 = r10.isShotTV()     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x00c1
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2199d     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r10.getSubjectId()     // Catch:{ all -> 0x0034 }
            int r6 = r10.getEp()     // Catch:{ all -> 0x0034 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r7.<init>()     // Catch:{ all -> 0x0034 }
            r7.append(r5)     // Catch:{ all -> 0x0034 }
            r7.append(r6)     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r7.toString()     // Catch:{ all -> 0x0034 }
            r4.put(r5, r10)     // Catch:{ all -> 0x0034 }
        L_0x00c1:
            java.lang.String r4 = r10.getSubjectId()     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x00ca
            r8.V(r4, r10)     // Catch:{ all -> 0x0034 }
        L_0x00ca:
            java.lang.String r4 = r10.getUgcVideoId()     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x00d3
            r8.W(r4, r10)     // Catch:{ all -> 0x0034 }
        L_0x00d3:
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x00df
            java.lang.String r5 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x00df:
            r4.put(r5, r10)     // Catch:{ all -> 0x0034 }
            r2.add(r10)     // Catch:{ all -> 0x0034 }
        L_0x00e5:
            r0.L$0 = r2     // Catch:{ all -> 0x0034 }
            r0.L$1 = r9     // Catch:{ all -> 0x0034 }
            r0.label = r3     // Catch:{ all -> 0x0034 }
            java.lang.Object r10 = r8.j(r10, r0)     // Catch:{ all -> 0x0034 }
            if (r10 != r1) goto L_0x0068
            return r1
        L_0x00f2:
            r9 = r2
        L_0x00f3:
            return r9
        L_0x00f4:
            r9.printStackTrace()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.G(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0060 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006e A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object H(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getSeries$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsnet.downloader.manager.DownloadEsHelper$getSeries$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getSeries$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getSeries$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getSeries$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0043
            if (r2 == r4) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r9 = r0.L$1
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x0068
        L_0x0034:
            r9 = move-exception
            goto L_0x00e2
        L_0x0037:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003f:
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x0055
        L_0x0043:
            kotlin.ResultKt.b(r10)
            lj.c r10 = r8.r()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x0058
            r0.label = r4     // Catch:{ all -> 0x0034 }
            java.lang.Object r10 = r10.e(r9, r0)     // Catch:{ all -> 0x0034 }
            if (r10 != r1) goto L_0x0055
            return r1
        L_0x0055:
            java.util.List r10 = (java.util.List) r10     // Catch:{ all -> 0x0034 }
            goto L_0x0059
        L_0x0058:
            r10 = 0
        L_0x0059:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ all -> 0x0034 }
            r9.<init>()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x00e1
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch:{ all -> 0x0034 }
            java.util.Iterator r10 = r10.iterator()     // Catch:{ all -> 0x0034 }
            r2 = r9
            r9 = r10
        L_0x0068:
            boolean r10 = r9.hasNext()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x00e0
            java.lang.Object r10 = r9.next()     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0034 }
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x0080
            java.lang.String r5 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x0080:
            boolean r4 = r4.containsKey(r5)     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x009f
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x0092
            java.lang.String r5 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x0092:
            java.lang.Object r10 = r4.get(r5)     // Catch:{ all -> 0x0034 }
            kotlin.jvm.internal.Intrinsics.e(r10)     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0034 }
            r2.add(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x00d3
        L_0x009f:
            boolean r4 = r10.isShotTV()     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x00c1
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2199d     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r10.getSubjectId()     // Catch:{ all -> 0x0034 }
            int r6 = r10.getEp()     // Catch:{ all -> 0x0034 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r7.<init>()     // Catch:{ all -> 0x0034 }
            r7.append(r5)     // Catch:{ all -> 0x0034 }
            r7.append(r6)     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r7.toString()     // Catch:{ all -> 0x0034 }
            r4.put(r5, r10)     // Catch:{ all -> 0x0034 }
        L_0x00c1:
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x00cd
            java.lang.String r5 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x00cd:
            r4.put(r5, r10)     // Catch:{ all -> 0x0034 }
            r2.add(r10)     // Catch:{ all -> 0x0034 }
        L_0x00d3:
            r0.L$0 = r2     // Catch:{ all -> 0x0034 }
            r0.L$1 = r9     // Catch:{ all -> 0x0034 }
            r0.label = r3     // Catch:{ all -> 0x0034 }
            java.lang.Object r10 = r8.j(r10, r0)     // Catch:{ all -> 0x0034 }
            if (r10 != r1) goto L_0x0068
            return r1
        L_0x00e0:
            r9 = r2
        L_0x00e1:
            return r9
        L_0x00e2:
            r9.printStackTrace()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.H(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0060 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006e A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object I(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getSeriesCompleted$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsnet.downloader.manager.DownloadEsHelper$getSeriesCompleted$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getSeriesCompleted$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getSeriesCompleted$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getSeriesCompleted$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0043
            if (r2 == r4) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r9 = r0.L$1
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x0068
        L_0x0034:
            r9 = move-exception
            goto L_0x00e2
        L_0x0037:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003f:
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x0055
        L_0x0043:
            kotlin.ResultKt.b(r10)
            lj.c r10 = r8.r()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x0058
            r0.label = r4     // Catch:{ all -> 0x0034 }
            java.lang.Object r10 = r10.g(r9, r0)     // Catch:{ all -> 0x0034 }
            if (r10 != r1) goto L_0x0055
            return r1
        L_0x0055:
            java.util.List r10 = (java.util.List) r10     // Catch:{ all -> 0x0034 }
            goto L_0x0059
        L_0x0058:
            r10 = 0
        L_0x0059:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ all -> 0x0034 }
            r9.<init>()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x00e1
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch:{ all -> 0x0034 }
            java.util.Iterator r10 = r10.iterator()     // Catch:{ all -> 0x0034 }
            r2 = r9
            r9 = r10
        L_0x0068:
            boolean r10 = r9.hasNext()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x00e0
            java.lang.Object r10 = r9.next()     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0034 }
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x0080
            java.lang.String r5 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x0080:
            boolean r4 = r4.containsKey(r5)     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x009f
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x0092
            java.lang.String r5 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x0092:
            java.lang.Object r10 = r4.get(r5)     // Catch:{ all -> 0x0034 }
            kotlin.jvm.internal.Intrinsics.e(r10)     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0034 }
            r2.add(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x00d3
        L_0x009f:
            boolean r4 = r10.isShotTV()     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x00c1
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2199d     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r10.getSubjectId()     // Catch:{ all -> 0x0034 }
            int r6 = r10.getEp()     // Catch:{ all -> 0x0034 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r7.<init>()     // Catch:{ all -> 0x0034 }
            r7.append(r5)     // Catch:{ all -> 0x0034 }
            r7.append(r6)     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r7.toString()     // Catch:{ all -> 0x0034 }
            r4.put(r5, r10)     // Catch:{ all -> 0x0034 }
        L_0x00c1:
            java.util.concurrent.ConcurrentHashMap r4 = r8.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x00cd
            java.lang.String r5 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x00cd:
            r4.put(r5, r10)     // Catch:{ all -> 0x0034 }
            r2.add(r10)     // Catch:{ all -> 0x0034 }
        L_0x00d3:
            r0.L$0 = r2     // Catch:{ all -> 0x0034 }
            r0.L$1 = r9     // Catch:{ all -> 0x0034 }
            r0.label = r3     // Catch:{ all -> 0x0034 }
            java.lang.Object r10 = r8.j(r10, r0)     // Catch:{ all -> 0x0034 }
            if (r10 != r1) goto L_0x0068
            return r1
        L_0x00e0:
            r9 = r2
        L_0x00e1:
            return r9
        L_0x00e2:
            r9.printStackTrace()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.I(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004a A[Catch:{ all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x004b A[Catch:{ all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object J(java.lang.String r6, int r7, int r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getSubjectDownloadBean$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.transsnet.downloader.manager.DownloadEsHelper$getSubjectDownloadBean$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getSubjectDownloadBean$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getSubjectDownloadBean$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getSubjectDownloadBean$1
            r0.<init>(r5, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r4) goto L_0x002c
            kotlin.ResultKt.b(r9)     // Catch:{ all -> 0x002a }
            goto L_0x0046
        L_0x002a:
            r6 = move-exception
            goto L_0x0083
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            kotlin.ResultKt.b(r9)
            lj.c r9 = r5.r()     // Catch:{ all -> 0x002a }
            if (r9 == 0) goto L_0x0082
            r0.label = r4     // Catch:{ all -> 0x002a }
            java.lang.Object r9 = r9.F(r6, r7, r8, r0)     // Catch:{ all -> 0x002a }
            if (r9 != r1) goto L_0x0046
            return r1
        L_0x0046:
            com.transsion.baselib.db.download.DownloadBean r9 = (com.transsion.baselib.db.download.DownloadBean) r9     // Catch:{ all -> 0x002a }
            if (r9 != 0) goto L_0x004b
            goto L_0x0082
        L_0x004b:
            java.util.concurrent.ConcurrentHashMap r6 = r5.f2196a     // Catch:{ all -> 0x002a }
            java.lang.String r7 = r9.getResourceId()     // Catch:{ all -> 0x002a }
            if (r7 != 0) goto L_0x0057
            java.lang.String r7 = r9.getUrl()     // Catch:{ all -> 0x002a }
        L_0x0057:
            boolean r6 = r6.containsKey(r7)     // Catch:{ all -> 0x002a }
            if (r6 == 0) goto L_0x0071
            java.util.concurrent.ConcurrentHashMap r6 = r5.f2196a     // Catch:{ all -> 0x002a }
            java.lang.String r7 = r9.getResourceId()     // Catch:{ all -> 0x002a }
            if (r7 != 0) goto L_0x0069
            java.lang.String r7 = r9.getUrl()     // Catch:{ all -> 0x002a }
        L_0x0069:
            java.lang.Object r6 = r6.get(r7)     // Catch:{ all -> 0x002a }
            com.transsion.baselib.db.download.DownloadBean r6 = (com.transsion.baselib.db.download.DownloadBean) r6     // Catch:{ all -> 0x002a }
            r3 = r6
            goto L_0x0086
        L_0x0071:
            java.util.concurrent.ConcurrentHashMap r6 = r5.f2196a     // Catch:{ all -> 0x002a }
            java.lang.String r7 = r9.getResourceId()     // Catch:{ all -> 0x002a }
            if (r7 != 0) goto L_0x007d
            java.lang.String r7 = r9.getUrl()     // Catch:{ all -> 0x002a }
        L_0x007d:
            r6.put(r7, r9)     // Catch:{ all -> 0x002a }
            r3 = r9
            goto L_0x0086
        L_0x0082:
            return r3
        L_0x0083:
            r6.printStackTrace()
        L_0x0086:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.J(java.lang.String, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final DownloadBean K(String str, int i11, int i12) {
        Intrinsics.h(str, "subjectId");
        ConcurrentHashMap concurrentHashMap = this.f2200e;
        return (DownloadBean) concurrentHashMap.get(str + i11 + i12);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0060 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006e A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object M(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getTotalList$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsnet.downloader.manager.DownloadEsHelper$getTotalList$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getTotalList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getTotalList$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getTotalList$1
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0043
            if (r2 == r4) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r2 = r0.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$0
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x0068
        L_0x0034:
            r10 = move-exception
            goto L_0x00f4
        L_0x0037:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x003f:
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x0055
        L_0x0043:
            kotlin.ResultKt.b(r10)
            lj.c r10 = r9.r()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x0058
            r0.label = r4     // Catch:{ all -> 0x0034 }
            java.lang.Object r10 = r10.p(r0)     // Catch:{ all -> 0x0034 }
            if (r10 != r1) goto L_0x0055
            return r1
        L_0x0055:
            java.util.List r10 = (java.util.List) r10     // Catch:{ all -> 0x0034 }
            goto L_0x0059
        L_0x0058:
            r10 = 0
        L_0x0059:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0034 }
            r2.<init>()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x00f3
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch:{ all -> 0x0034 }
            java.util.Iterator r10 = r10.iterator()     // Catch:{ all -> 0x0034 }
            r4 = r2
            r2 = r10
        L_0x0068:
            boolean r10 = r2.hasNext()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x00f2
            java.lang.Object r10 = r2.next()     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0034 }
            java.util.concurrent.ConcurrentHashMap r5 = r9.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r6 != 0) goto L_0x0080
            java.lang.String r6 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x0080:
            boolean r5 = r5.containsKey(r6)     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x009f
            java.util.concurrent.ConcurrentHashMap r5 = r9.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r6 != 0) goto L_0x0092
            java.lang.String r6 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x0092:
            java.lang.Object r10 = r5.get(r6)     // Catch:{ all -> 0x0034 }
            kotlin.jvm.internal.Intrinsics.e(r10)     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0034 }
            r4.add(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x00e5
        L_0x009f:
            boolean r5 = r10.isShotTV()     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x00c1
            java.util.concurrent.ConcurrentHashMap r5 = r9.f2199d     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r10.getSubjectId()     // Catch:{ all -> 0x0034 }
            int r7 = r10.getEp()     // Catch:{ all -> 0x0034 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r8.<init>()     // Catch:{ all -> 0x0034 }
            r8.append(r6)     // Catch:{ all -> 0x0034 }
            r8.append(r7)     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r8.toString()     // Catch:{ all -> 0x0034 }
            r5.put(r6, r10)     // Catch:{ all -> 0x0034 }
        L_0x00c1:
            java.lang.String r5 = r10.getSubjectId()     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x00ca
            r9.V(r5, r10)     // Catch:{ all -> 0x0034 }
        L_0x00ca:
            java.lang.String r5 = r10.getUgcVideoId()     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x00d3
            r9.W(r5, r10)     // Catch:{ all -> 0x0034 }
        L_0x00d3:
            java.util.concurrent.ConcurrentHashMap r5 = r9.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r6 != 0) goto L_0x00df
            java.lang.String r6 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x00df:
            r5.put(r6, r10)     // Catch:{ all -> 0x0034 }
            r4.add(r10)     // Catch:{ all -> 0x0034 }
        L_0x00e5:
            r0.L$0 = r4     // Catch:{ all -> 0x0034 }
            r0.L$1 = r2     // Catch:{ all -> 0x0034 }
            r0.label = r3     // Catch:{ all -> 0x0034 }
            java.lang.Object r10 = r9.j(r10, r0)     // Catch:{ all -> 0x0034 }
            if (r10 != r1) goto L_0x0068
            return r1
        L_0x00f2:
            r2 = r4
        L_0x00f3:
            return r2
        L_0x00f4:
            r10.printStackTrace()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.M(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.util.List} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: java.util.List} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: java.util.List} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: java.util.List} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v22, resolved type: java.util.List} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v23, resolved type: java.util.List} */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0034, code lost:
        r7 = th;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0065, code lost:
        r7 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0066, code lost:
        r0 = r8;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:10:0x0030, B:16:0x0047] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006d A[Catch:{ all -> 0x0065, all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object N(boolean r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getTransferReceivedList$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.downloader.manager.DownloadEsHelper$getTransferReceivedList$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getTransferReceivedList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getTransferReceivedList$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getTransferReceivedList$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r4) goto L_0x0037
            boolean r7 = r0.Z$0
            java.lang.Object r1 = r0.L$1
            com.transsnet.downloader.manager.DownloadEsHelper r1 = (com.transsnet.downloader.manager.DownloadEsHelper) r1
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0034 }
            goto L_0x0062
        L_0x0034:
            r7 = move-exception
            goto L_0x00c8
        L_0x0037:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003f:
            kotlin.ResultKt.b(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x0065 }
            lj.c r2 = r6.r()     // Catch:{ all -> 0x0065 }
            if (r2 == 0) goto L_0x0068
            r0.L$0 = r8     // Catch:{ all -> 0x0065 }
            r0.L$1 = r6     // Catch:{ all -> 0x0065 }
            r0.Z$0 = r7     // Catch:{ all -> 0x0065 }
            r0.label = r4     // Catch:{ all -> 0x0065 }
            java.lang.Object r0 = r2.l(r0)     // Catch:{ all -> 0x0065 }
            if (r0 != r1) goto L_0x005e
            return r1
        L_0x005e:
            r1 = r6
            r5 = r0
            r0 = r8
            r8 = r5
        L_0x0062:
            java.util.List r8 = (java.util.List) r8     // Catch:{ all -> 0x0034 }
            goto L_0x006b
        L_0x0065:
            r7 = move-exception
            r0 = r8
            goto L_0x00c8
        L_0x0068:
            r1 = r6
            r0 = r8
            r8 = r3
        L_0x006b:
            if (r8 == 0) goto L_0x00c4
            java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch:{ all -> 0x0034 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ all -> 0x0034 }
        L_0x0073:
            boolean r2 = r8.hasNext()     // Catch:{ all -> 0x0034 }
            if (r2 == 0) goto L_0x00c2
            java.lang.Object r2 = r8.next()     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r2 = (com.transsion.baselib.db.download.DownloadBean) r2     // Catch:{ all -> 0x0034 }
            java.util.concurrent.ConcurrentHashMap r3 = r1.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r4 = r2.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r4 != 0) goto L_0x008b
            java.lang.String r4 = r2.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x008b:
            boolean r3 = r3.containsKey(r4)     // Catch:{ all -> 0x0034 }
            if (r3 == 0) goto L_0x00ab
            if (r7 != 0) goto L_0x00ab
            java.util.concurrent.ConcurrentHashMap r3 = r1.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r4 = r2.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r4 != 0) goto L_0x009f
            java.lang.String r4 = r2.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x009f:
            java.lang.Object r2 = r3.get(r4)     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r2 = (com.transsion.baselib.db.download.DownloadBean) r2     // Catch:{ all -> 0x0034 }
            if (r2 == 0) goto L_0x0073
            r0.add(r2)     // Catch:{ all -> 0x0034 }
            goto L_0x0073
        L_0x00ab:
            java.util.concurrent.ConcurrentHashMap r3 = r1.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r4 = r2.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r4 != 0) goto L_0x00b7
            java.lang.String r4 = r2.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x00b7:
            r3.put(r4, r2)     // Catch:{ all -> 0x0034 }
            boolean r2 = r0.add(r2)     // Catch:{ all -> 0x0034 }
            kotlin.coroutines.jvm.internal.Boxing.a(r2)     // Catch:{ all -> 0x0034 }
            goto L_0x0073
        L_0x00c2:
            kotlin.Unit r3 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0034 }
        L_0x00c4:
            kotlin.Result.m1constructorimpl(r3)     // Catch:{ all -> 0x0034 }
            goto L_0x00d1
        L_0x00c8:
            kotlin.Result$Companion r8 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.a(r7)
            kotlin.Result.m1constructorimpl(r7)
        L_0x00d1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.N(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0060 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006e A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object P(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getUGCCollectionList$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.downloader.manager.DownloadEsHelper$getUGCCollectionList$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getUGCCollectionList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getUGCCollectionList$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getUGCCollectionList$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0043
            if (r2 == r4) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r7 = r0.L$1
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0034 }
            goto L_0x0068
        L_0x0034:
            r7 = move-exception
            goto L_0x00c0
        L_0x0037:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003f:
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0034 }
            goto L_0x0055
        L_0x0043:
            kotlin.ResultKt.b(r8)
            lj.c r8 = r6.r()     // Catch:{ all -> 0x0034 }
            if (r8 == 0) goto L_0x0058
            r0.label = r4     // Catch:{ all -> 0x0034 }
            java.lang.Object r8 = r8.A(r7, r0)     // Catch:{ all -> 0x0034 }
            if (r8 != r1) goto L_0x0055
            return r1
        L_0x0055:
            java.util.List r8 = (java.util.List) r8     // Catch:{ all -> 0x0034 }
            goto L_0x0059
        L_0x0058:
            r8 = 0
        L_0x0059:
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ all -> 0x0034 }
            r7.<init>()     // Catch:{ all -> 0x0034 }
            if (r8 == 0) goto L_0x00bf
            java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch:{ all -> 0x0034 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ all -> 0x0034 }
            r2 = r7
            r7 = r8
        L_0x0068:
            boolean r8 = r7.hasNext()     // Catch:{ all -> 0x0034 }
            if (r8 == 0) goto L_0x00be
            java.lang.Object r8 = r7.next()     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8     // Catch:{ all -> 0x0034 }
            java.util.concurrent.ConcurrentHashMap r4 = r6.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r8.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x0080
            java.lang.String r5 = r8.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x0080:
            boolean r4 = r4.containsKey(r5)     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x009f
            java.util.concurrent.ConcurrentHashMap r4 = r6.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r8.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x0092
            java.lang.String r5 = r8.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x0092:
            java.lang.Object r8 = r4.get(r5)     // Catch:{ all -> 0x0034 }
            kotlin.jvm.internal.Intrinsics.e(r8)     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8     // Catch:{ all -> 0x0034 }
            r2.add(r8)     // Catch:{ all -> 0x0034 }
            goto L_0x00b1
        L_0x009f:
            java.util.concurrent.ConcurrentHashMap r4 = r6.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r8.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r5 != 0) goto L_0x00ab
            java.lang.String r5 = r8.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x00ab:
            r4.put(r5, r8)     // Catch:{ all -> 0x0034 }
            r2.add(r8)     // Catch:{ all -> 0x0034 }
        L_0x00b1:
            r0.L$0 = r2     // Catch:{ all -> 0x0034 }
            r0.L$1 = r7     // Catch:{ all -> 0x0034 }
            r0.label = r3     // Catch:{ all -> 0x0034 }
            java.lang.Object r8 = r6.j(r8, r0)     // Catch:{ all -> 0x0034 }
            if (r8 != r1) goto L_0x0068
            return r1
        L_0x00be:
            r7 = r2
        L_0x00bf:
            return r7
        L_0x00c0:
            r7.printStackTrace()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.P(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0052 A[Catch:{ all -> 0x002d }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0054 A[Catch:{ all -> 0x002d }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x006e A[Catch:{ all -> 0x002d }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x006f A[Catch:{ all -> 0x002d }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Q(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getUGCCollectionListByResourceId$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.downloader.manager.DownloadEsHelper$getUGCCollectionListByResourceId$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getUGCCollectionListByResourceId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getUGCCollectionListByResourceId$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getUGCCollectionListByResourceId$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x003c
            if (r2 == r4) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x002d }
            goto L_0x006a
        L_0x002d:
            r7 = move-exception
            goto L_0x00c8
        L_0x0030:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0038:
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x002d }
            goto L_0x004e
        L_0x003c:
            kotlin.ResultKt.b(r8)
            lj.c r8 = r6.r()     // Catch:{ all -> 0x002d }
            if (r8 == 0) goto L_0x00c7
            r0.label = r4     // Catch:{ all -> 0x002d }
            java.lang.Object r8 = r8.f(r7, r0)     // Catch:{ all -> 0x002d }
            if (r8 != r1) goto L_0x004e
            return r1
        L_0x004e:
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8     // Catch:{ all -> 0x002d }
            if (r8 != 0) goto L_0x0054
            goto L_0x00c7
        L_0x0054:
            java.lang.String r7 = r8.getUgcVideoCollectionId()     // Catch:{ all -> 0x002d }
            if (r7 != 0) goto L_0x005b
            return r5
        L_0x005b:
            lj.c r8 = r6.r()     // Catch:{ all -> 0x002d }
            if (r8 == 0) goto L_0x00c7
            r0.label = r3     // Catch:{ all -> 0x002d }
            java.lang.Object r8 = r8.A(r7, r0)     // Catch:{ all -> 0x002d }
            if (r8 != r1) goto L_0x006a
            return r1
        L_0x006a:
            java.util.List r8 = (java.util.List) r8     // Catch:{ all -> 0x002d }
            if (r8 != 0) goto L_0x006f
            goto L_0x00c7
        L_0x006f:
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ all -> 0x002d }
            r7.<init>()     // Catch:{ all -> 0x002d }
            java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch:{ all -> 0x002d }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ all -> 0x002d }
        L_0x007a:
            boolean r0 = r8.hasNext()     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x00d0
            java.lang.Object r0 = r8.next()     // Catch:{ all -> 0x002d }
            com.transsion.baselib.db.download.DownloadBean r0 = (com.transsion.baselib.db.download.DownloadBean) r0     // Catch:{ all -> 0x002d }
            java.util.concurrent.ConcurrentHashMap r1 = r6.f2196a     // Catch:{ all -> 0x002d }
            java.lang.String r2 = r0.getResourceId()     // Catch:{ all -> 0x002d }
            if (r2 != 0) goto L_0x0092
            java.lang.String r2 = r0.getUrl()     // Catch:{ all -> 0x002d }
        L_0x0092:
            boolean r1 = r1.containsKey(r2)     // Catch:{ all -> 0x002d }
            if (r1 == 0) goto L_0x00b0
            java.util.concurrent.ConcurrentHashMap r1 = r6.f2196a     // Catch:{ all -> 0x002d }
            java.lang.String r2 = r0.getResourceId()     // Catch:{ all -> 0x002d }
            if (r2 != 0) goto L_0x00a4
            java.lang.String r2 = r0.getUrl()     // Catch:{ all -> 0x002d }
        L_0x00a4:
            java.lang.Object r0 = r1.get(r2)     // Catch:{ all -> 0x002d }
            com.transsion.baselib.db.download.DownloadBean r0 = (com.transsion.baselib.db.download.DownloadBean) r0     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x007a
            r7.add(r0)     // Catch:{ all -> 0x002d }
            goto L_0x007a
        L_0x00b0:
            java.util.concurrent.ConcurrentHashMap r1 = r6.f2196a     // Catch:{ all -> 0x002d }
            java.lang.String r2 = r0.getResourceId()     // Catch:{ all -> 0x002d }
            if (r2 != 0) goto L_0x00bc
            java.lang.String r2 = r0.getUrl()     // Catch:{ all -> 0x002d }
        L_0x00bc:
            r1.put(r2, r0)     // Catch:{ all -> 0x002d }
            boolean r0 = r7.add(r0)     // Catch:{ all -> 0x002d }
            kotlin.coroutines.jvm.internal.Boxing.a(r0)     // Catch:{ all -> 0x002d }
            goto L_0x007a
        L_0x00c7:
            return r5
        L_0x00c8:
            r7.printStackTrace()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L_0x00d0:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.Q(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004a A[Catch:{ all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x004b A[Catch:{ all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object R(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getUGCVideoDownloadBean$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsnet.downloader.manager.DownloadEsHelper$getUGCVideoDownloadBean$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getUGCVideoDownloadBean$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getUGCVideoDownloadBean$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getUGCVideoDownloadBean$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r4) goto L_0x002c
            kotlin.ResultKt.b(r7)     // Catch:{ all -> 0x002a }
            goto L_0x0046
        L_0x002a:
            r6 = move-exception
            goto L_0x0083
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            kotlin.ResultKt.b(r7)
            lj.c r7 = r5.r()     // Catch:{ all -> 0x002a }
            if (r7 == 0) goto L_0x0082
            r0.label = r4     // Catch:{ all -> 0x002a }
            java.lang.Object r7 = r7.k(r6, r0)     // Catch:{ all -> 0x002a }
            if (r7 != r1) goto L_0x0046
            return r1
        L_0x0046:
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7     // Catch:{ all -> 0x002a }
            if (r7 != 0) goto L_0x004b
            goto L_0x0082
        L_0x004b:
            java.util.concurrent.ConcurrentHashMap r6 = r5.f2196a     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r7.getResourceId()     // Catch:{ all -> 0x002a }
            if (r0 != 0) goto L_0x0057
            java.lang.String r0 = r7.getUrl()     // Catch:{ all -> 0x002a }
        L_0x0057:
            boolean r6 = r6.containsKey(r0)     // Catch:{ all -> 0x002a }
            if (r6 == 0) goto L_0x0071
            java.util.concurrent.ConcurrentHashMap r6 = r5.f2196a     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r7.getResourceId()     // Catch:{ all -> 0x002a }
            if (r0 != 0) goto L_0x0069
            java.lang.String r0 = r7.getUrl()     // Catch:{ all -> 0x002a }
        L_0x0069:
            java.lang.Object r6 = r6.get(r0)     // Catch:{ all -> 0x002a }
            com.transsion.baselib.db.download.DownloadBean r6 = (com.transsion.baselib.db.download.DownloadBean) r6     // Catch:{ all -> 0x002a }
            r3 = r6
            goto L_0x0086
        L_0x0071:
            java.util.concurrent.ConcurrentHashMap r6 = r5.f2196a     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r7.getResourceId()     // Catch:{ all -> 0x002a }
            if (r0 != 0) goto L_0x007d
            java.lang.String r0 = r7.getUrl()     // Catch:{ all -> 0x002a }
        L_0x007d:
            r6.put(r0, r7)     // Catch:{ all -> 0x002a }
            r3 = r7
            goto L_0x0086
        L_0x0082:
            return r3
        L_0x0083:
            r6.printStackTrace()
        L_0x0086:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.R(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final DownloadBean S(String str) {
        Intrinsics.h(str, "ugcVideoId");
        return (DownloadBean) this.f2201f.get(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object T(com.transsion.baselib.db.download.DownloadBean r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.transsnet.downloader.manager.DownloadEsHelper$insert$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.downloader.manager.DownloadEsHelper$insert$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$insert$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$insert$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$insert$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0029 }
            goto L_0x0080
        L_0x0029:
            r7 = move-exception
            goto L_0x0083
        L_0x002b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0033:
            kotlin.ResultKt.b(r8)
            int r8 = r7.getStatus()     // Catch:{ all -> 0x0029 }
            r2 = 7
            if (r8 != r2) goto L_0x0040
            kotlin.Unit r7 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0029 }
            return r7
        L_0x0040:
            boolean r8 = r7.isShotTV()     // Catch:{ all -> 0x0029 }
            if (r8 == 0) goto L_0x0062
            java.util.concurrent.ConcurrentHashMap r8 = r6.f2199d     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = r7.getSubjectId()     // Catch:{ all -> 0x0029 }
            int r4 = r7.getEp()     // Catch:{ all -> 0x0029 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0029 }
            r5.<init>()     // Catch:{ all -> 0x0029 }
            r5.append(r2)     // Catch:{ all -> 0x0029 }
            r5.append(r4)     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = r5.toString()     // Catch:{ all -> 0x0029 }
            r8.put(r2, r7)     // Catch:{ all -> 0x0029 }
        L_0x0062:
            java.util.concurrent.ConcurrentHashMap r8 = r6.f2196a     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = r7.getResourceId()     // Catch:{ all -> 0x0029 }
            if (r2 != 0) goto L_0x006e
            java.lang.String r2 = r7.getUrl()     // Catch:{ all -> 0x0029 }
        L_0x006e:
            r8.put(r2, r7)     // Catch:{ all -> 0x0029 }
            lj.c r8 = r6.r()     // Catch:{ all -> 0x0029 }
            if (r8 == 0) goto L_0x0080
            r0.label = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r7 = r8.v(r7, r0)     // Catch:{ all -> 0x0029 }
            if (r7 != r1) goto L_0x0080
            return r1
        L_0x0080:
            kotlin.Unit r7 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0029 }
            return r7
        L_0x0083:
            r7.printStackTrace()
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.T(com.transsion.baselib.db.download.DownloadBean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void X(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f2202g = str;
    }

    public final void Y(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f2203h = str;
    }

    public final void Z(int i11) {
        this.f2204i = i11;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0073 A[Catch:{ all -> 0x002d }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0095 A[Catch:{ all -> 0x002d }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x008f A[SYNTHETIC] */
    public final java.lang.Object b0(com.transsion.baselib.db.download.DownloadBean r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.transsnet.downloader.manager.DownloadEsHelper$update$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.transsnet.downloader.manager.DownloadEsHelper$update$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$update$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$update$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$update$1
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0044
            if (r2 == r4) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            kotlin.ResultKt.b(r9)     // Catch:{ all -> 0x002d }
            goto L_0x00a3
        L_0x002d:
            r8 = move-exception
            goto L_0x00a6
        L_0x0030:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0038:
            java.lang.Object r8 = r0.L$1
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r2 = r0.L$0
            com.transsion.baselib.db.download.DownloadBean r2 = (com.transsion.baselib.db.download.DownloadBean) r2
            kotlin.ResultKt.b(r9)     // Catch:{ all -> 0x002d }
            goto L_0x008d
        L_0x0044:
            kotlin.ResultKt.b(r9)
            int r9 = r8.getStatus()     // Catch:{ all -> 0x002d }
            r2 = 7
            if (r9 != r2) goto L_0x0051
            kotlin.Unit r8 = kotlin.Unit.f74408a     // Catch:{ all -> 0x002d }
            return r8
        L_0x0051:
            java.util.concurrent.ConcurrentHashMap r9 = r7.f2196a     // Catch:{ all -> 0x002d }
            java.lang.String r2 = r8.getResourceId()     // Catch:{ all -> 0x002d }
            if (r2 != 0) goto L_0x005d
            java.lang.String r2 = r8.getUrl()     // Catch:{ all -> 0x002d }
        L_0x005d:
            r9.put(r2, r8)     // Catch:{ all -> 0x002d }
            java.util.List r9 = r8.getSubtitleList()     // Catch:{ all -> 0x002d }
            java.lang.Iterable r9 = (java.lang.Iterable) r9     // Catch:{ all -> 0x002d }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ all -> 0x002d }
            r6 = r9
            r9 = r8
            r8 = r6
        L_0x006d:
            boolean r2 = r8.hasNext()     // Catch:{ all -> 0x002d }
            if (r2 == 0) goto L_0x008f
            java.lang.Object r2 = r8.next()     // Catch:{ all -> 0x002d }
            com.transsion.baselib.db.download.SubtitleBean r2 = (com.transsion.baselib.db.download.SubtitleBean) r2     // Catch:{ all -> 0x002d }
            lj.v0 r5 = r7.L()     // Catch:{ all -> 0x002d }
            if (r5 == 0) goto L_0x006d
            r0.L$0 = r9     // Catch:{ all -> 0x002d }
            r0.L$1 = r8     // Catch:{ all -> 0x002d }
            r0.label = r4     // Catch:{ all -> 0x002d }
            java.lang.Object r2 = r5.a(r2, r0)     // Catch:{ all -> 0x002d }
            if (r2 != r1) goto L_0x008c
            return r1
        L_0x008c:
            r2 = r9
        L_0x008d:
            r9 = r2
            goto L_0x006d
        L_0x008f:
            lj.c r8 = r7.r()     // Catch:{ all -> 0x002d }
            if (r8 == 0) goto L_0x00a3
            r2 = 0
            r0.L$0 = r2     // Catch:{ all -> 0x002d }
            r0.L$1 = r2     // Catch:{ all -> 0x002d }
            r0.label = r3     // Catch:{ all -> 0x002d }
            java.lang.Object r8 = r8.z(r9, r0)     // Catch:{ all -> 0x002d }
            if (r8 != r1) goto L_0x00a3
            return r1
        L_0x00a3:
            kotlin.Unit r8 = kotlin.Unit.f74408a     // Catch:{ all -> 0x002d }
            return r8
        L_0x00a6:
            r8.printStackTrace()
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.b0(com.transsion.baselib.db.download.DownloadBean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c0(java.lang.String r5, long r6, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.transsnet.downloader.manager.DownloadEsHelper$updateDuration$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.downloader.manager.DownloadEsHelper$updateDuration$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$updateDuration$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$updateDuration$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$updateDuration$1
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0029 }
            goto L_0x0056
        L_0x0029:
            r5 = move-exception
            goto L_0x0059
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.ResultKt.b(r8)
            java.util.concurrent.ConcurrentHashMap r8 = r4.f2196a     // Catch:{ all -> 0x0029 }
            java.lang.Object r8 = r8.get(r5)     // Catch:{ all -> 0x0029 }
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8     // Catch:{ all -> 0x0029 }
            if (r8 == 0) goto L_0x0047
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.e(r6)     // Catch:{ all -> 0x0029 }
            r8.setDuration(r2)     // Catch:{ all -> 0x0029 }
        L_0x0047:
            lj.c r8 = r4.r()     // Catch:{ all -> 0x0029 }
            if (r8 == 0) goto L_0x0056
            r0.label = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r5 = r8.D(r5, r6, r0)     // Catch:{ all -> 0x0029 }
            if (r5 != r1) goto L_0x0056
            return r1
        L_0x0056:
            kotlin.Unit r5 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0029 }
            return r5
        L_0x0059:
            r5.printStackTrace()
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.c0(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0078 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00d5 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d9 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ea A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0101 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d0(java.lang.String r25, int r26, long r27, kotlin.coroutines.Continuation r29) {
        /*
            r24 = this;
            r1 = r24
            r0 = r29
            boolean r2 = r0 instanceof com.transsnet.downloader.manager.DownloadEsHelper$updateReadProgress$3
            if (r2 == 0) goto L_0x0017
            r2 = r0
            com.transsnet.downloader.manager.DownloadEsHelper$updateReadProgress$3 r2 = (com.transsnet.downloader.manager.DownloadEsHelper$updateReadProgress$3) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            com.transsnet.downloader.manager.DownloadEsHelper$updateReadProgress$3 r2 = new com.transsnet.downloader.manager.DownloadEsHelper$updateReadProgress$3
            r2.<init>(r1, r0)
        L_0x001c:
            java.lang.Object r0 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r2.label
            r6 = 3
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L_0x0050
            if (r4 == r8) goto L_0x004a
            if (r4 == r7) goto L_0x003f
            if (r4 != r6) goto L_0x0037
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x0034 }
            goto L_0x010e
        L_0x0034:
            r0 = move-exception
            goto L_0x0111
        L_0x0037:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x003f:
            long r7 = r2.J$0
            java.lang.Object r4 = r2.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x0034 }
            goto L_0x00fa
        L_0x004a:
            long r8 = r2.J$0
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x0034 }
            goto L_0x006b
        L_0x0050:
            kotlin.ResultKt.b(r0)
            lj.c r0 = r24.r()     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x006e
            r9 = r27
            r2.J$0 = r9     // Catch:{ all -> 0x0034 }
            r2.label = r8     // Catch:{ all -> 0x0034 }
            r4 = r25
            r8 = r26
            java.lang.Object r0 = r0.B(r4, r8, r2)     // Catch:{ all -> 0x0034 }
            if (r0 != r3) goto L_0x006a
            return r3
        L_0x006a:
            r8 = r9
        L_0x006b:
            com.transsion.baselib.db.download.DownloadBean r0 = (com.transsion.baselib.db.download.DownloadBean) r0     // Catch:{ all -> 0x0034 }
            goto L_0x0072
        L_0x006e:
            r9 = r27
            r8 = r9
            r0 = 0
        L_0x0072:
            long r14 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x00d5
            java.util.concurrent.ConcurrentHashMap r4 = r1.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r10 = r0.getResourceId()     // Catch:{ all -> 0x0034 }
            java.lang.Object r4 = r4.get(r10)     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x008c
            r4.setReadProgress(r8)     // Catch:{ all -> 0x0034 }
            r4.setLastPlayTimeStamp(r14)     // Catch:{ all -> 0x0034 }
        L_0x008c:
            com.transsnet.flow.event.sync.event.LocalVideoEvent r4 = new com.transsnet.flow.event.sync.event.LocalVideoEvent     // Catch:{ all -> 0x0034 }
            java.lang.String r10 = r0.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r10 != 0) goto L_0x0096
            java.lang.String r10 = ""
        L_0x0096:
            r11 = r10
            java.lang.Long r10 = r0.getDuration()     // Catch:{ all -> 0x0034 }
            r12 = 0
            if (r10 == 0) goto L_0x00a4
            long r16 = r10.longValue()     // Catch:{ all -> 0x0034 }
            goto L_0x00a6
        L_0x00a4:
            r16 = r12
        L_0x00a6:
            r18 = 16
            r19 = 0
            r20 = 1
            r21 = 0
            r10 = r4
            r5 = r12
            r12 = r8
            r22 = r14
            r14 = r16
            r16 = r20
            r17 = r21
            r10.<init>(r11, r12, r14, r16, r17, r18, r19)     // Catch:{ all -> 0x0034 }
            com.transsnet.flow.event.AppScopeVMlProvider r10 = com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE     // Catch:{ all -> 0x0034 }
            java.lang.Class<com.transsnet.flow.event.FlowEventBus> r11 = com.transsnet.flow.event.FlowEventBus.class
            androidx.lifecycle.t0 r10 = r10.getApplicationScopeViewModel(r11)     // Catch:{ all -> 0x0034 }
            com.transsnet.flow.event.FlowEventBus r10 = (com.transsnet.flow.event.FlowEventBus) r10     // Catch:{ all -> 0x0034 }
            java.lang.Class<com.transsnet.flow.event.sync.event.LocalVideoEvent> r11 = com.transsnet.flow.event.sync.event.LocalVideoEvent.class
            java.lang.String r11 = r11.getName()     // Catch:{ all -> 0x0034 }
            java.lang.String r12 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.g(r11, r12)     // Catch:{ all -> 0x0034 }
            r10.postEvent(r11, r4, r5)     // Catch:{ all -> 0x0034 }
            goto L_0x00d7
        L_0x00d5:
            r22 = r14
        L_0x00d7:
            if (r0 == 0) goto L_0x00dc
            r0.setReadProgress(r8)     // Catch:{ all -> 0x0034 }
        L_0x00dc:
            if (r0 == 0) goto L_0x010e
            java.lang.String r4 = r0.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x010e
            lj.c r0 = r24.r()     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x00fb
            r2.L$0 = r4     // Catch:{ all -> 0x0034 }
            r2.J$0 = r8     // Catch:{ all -> 0x0034 }
            r2.label = r7     // Catch:{ all -> 0x0034 }
            r5 = r22
            java.lang.Object r0 = r0.x(r4, r5, r2)     // Catch:{ all -> 0x0034 }
            if (r0 != r3) goto L_0x00f9
            return r3
        L_0x00f9:
            r7 = r8
        L_0x00fa:
            r8 = r7
        L_0x00fb:
            lj.c r0 = r24.r()     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x010e
            r5 = 0
            r2.L$0 = r5     // Catch:{ all -> 0x0034 }
            r5 = 3
            r2.label = r5     // Catch:{ all -> 0x0034 }
            java.lang.Object r0 = r0.t(r4, r8, r2)     // Catch:{ all -> 0x0034 }
            if (r0 != r3) goto L_0x010e
            return r3
        L_0x010e:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0034 }
            return r0
        L_0x0111:
            r0.printStackTrace()
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.d0(java.lang.String, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e0(java.lang.String r5, long r6, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.transsnet.downloader.manager.DownloadEsHelper$updateReadProgress$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.downloader.manager.DownloadEsHelper$updateReadProgress$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$updateReadProgress$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$updateReadProgress$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$updateReadProgress$1
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0029 }
            goto L_0x0052
        L_0x0029:
            r5 = move-exception
            goto L_0x0055
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.ResultKt.b(r8)
            java.util.concurrent.ConcurrentHashMap r8 = r4.f2196a     // Catch:{ all -> 0x0029 }
            java.lang.Object r8 = r8.get(r5)     // Catch:{ all -> 0x0029 }
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8     // Catch:{ all -> 0x0029 }
            if (r8 == 0) goto L_0x0043
            r8.setReadProgress(r6)     // Catch:{ all -> 0x0029 }
        L_0x0043:
            lj.c r8 = r4.r()     // Catch:{ all -> 0x0029 }
            if (r8 == 0) goto L_0x0052
            r0.label = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r5 = r8.t(r5, r6, r0)     // Catch:{ all -> 0x0029 }
            if (r5 != r1) goto L_0x0052
            return r1
        L_0x0052:
            kotlin.Unit r5 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0029 }
            return r5
        L_0x0055:
            r5.printStackTrace()
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.e0(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f0(java.lang.String r5, int r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.transsnet.downloader.manager.DownloadEsHelper$updateStatus$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsnet.downloader.manager.DownloadEsHelper$updateStatus$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$updateStatus$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$updateStatus$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$updateStatus$1
            r0.<init>(r4, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.ResultKt.b(r7)     // Catch:{ all -> 0x0029 }
            goto L_0x0052
        L_0x0029:
            r5 = move-exception
            goto L_0x0055
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.ResultKt.b(r7)
            java.util.concurrent.ConcurrentHashMap r7 = r4.f2196a     // Catch:{ all -> 0x0029 }
            java.lang.Object r7 = r7.get(r5)     // Catch:{ all -> 0x0029 }
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7     // Catch:{ all -> 0x0029 }
            if (r7 == 0) goto L_0x0043
            r7.setStatus(r6)     // Catch:{ all -> 0x0029 }
        L_0x0043:
            lj.c r7 = r4.r()     // Catch:{ all -> 0x0029 }
            if (r7 == 0) goto L_0x0052
            r0.label = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r5 = r7.c(r5, r6, r0)     // Catch:{ all -> 0x0029 }
            if (r5 != r1) goto L_0x0052
            return r1
        L_0x0052:
            kotlin.Unit r5 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0029 }
            return r5
        L_0x0055:
            r5.printStackTrace()
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.f0(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final File g() {
        File file = new File(b.f62524a.c(), "builtIn");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g0(java.lang.String r12, com.transsion.moviedetailapi.bean.Subject r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.transsnet.downloader.manager.DownloadEsHelper$updateSubjectIfo$1
            if (r0 == 0) goto L_0x0014
            r0 = r14
            com.transsnet.downloader.manager.DownloadEsHelper$updateSubjectIfo$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$updateSubjectIfo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r10 = r0
            goto L_0x001a
        L_0x0014:
            com.transsnet.downloader.manager.DownloadEsHelper$updateSubjectIfo$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$updateSubjectIfo$1
            r0.<init>(r11, r14)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r14 = r10.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L_0x0035
            if (r1 != r2) goto L_0x002d
            kotlin.ResultKt.b(r14)     // Catch:{ all -> 0x002b }
            goto L_0x009f
        L_0x002b:
            r12 = move-exception
            goto L_0x00a2
        L_0x002d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0035:
            kotlin.ResultKt.b(r14)
            java.util.concurrent.ConcurrentHashMap r14 = r11.f2196a     // Catch:{ all -> 0x002b }
            java.lang.Object r14 = r14.get(r12)     // Catch:{ all -> 0x002b }
            com.transsion.baselib.db.download.DownloadBean r14 = (com.transsion.baselib.db.download.DownloadBean) r14     // Catch:{ all -> 0x002b }
            if (r14 == 0) goto L_0x0073
            java.lang.String r1 = r13.getRestrictLevel()     // Catch:{ all -> 0x002b }
            r14.setRestrictLevel(r1)     // Catch:{ all -> 0x002b }
            java.lang.String r1 = r13.getReleaseDate()     // Catch:{ all -> 0x002b }
            r14.setReleaseDate(r1)     // Catch:{ all -> 0x002b }
            java.lang.String r1 = r13.getCountryName()     // Catch:{ all -> 0x002b }
            r14.setCountryName(r1)     // Catch:{ all -> 0x002b }
            java.lang.Integer r1 = r13.getSeNum()     // Catch:{ all -> 0x002b }
            r14.setSeNum(r1)     // Catch:{ all -> 0x002b }
            java.lang.String r1 = r13.getGenre()     // Catch:{ all -> 0x002b }
            r14.setGenre(r1)     // Catch:{ all -> 0x002b }
            java.lang.String r1 = r13.getSubtitles()     // Catch:{ all -> 0x002b }
            r14.setSubtitles(r1)     // Catch:{ all -> 0x002b }
            java.lang.String r1 = r13.getImdbRate()     // Catch:{ all -> 0x002b }
            r14.setImdbRate(r1)     // Catch:{ all -> 0x002b }
        L_0x0073:
            lj.c r1 = r11.r()     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x009f
            java.lang.String r3 = r13.getRestrictLevel()     // Catch:{ all -> 0x002b }
            java.lang.String r4 = r13.getReleaseDate()     // Catch:{ all -> 0x002b }
            java.lang.String r5 = r13.getCountryName()     // Catch:{ all -> 0x002b }
            java.lang.Integer r6 = r13.getSeNum()     // Catch:{ all -> 0x002b }
            java.lang.String r7 = r13.getGenre()     // Catch:{ all -> 0x002b }
            java.lang.String r8 = r13.getSubtitles()     // Catch:{ all -> 0x002b }
            java.lang.String r9 = r13.getImdbRate()     // Catch:{ all -> 0x002b }
            r10.label = r2     // Catch:{ all -> 0x002b }
            r2 = r12
            java.lang.Object r12 = r1.I(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x002b }
            if (r12 != r0) goto L_0x009f
            return r0
        L_0x009f:
            kotlin.Unit r12 = kotlin.Unit.f74408a     // Catch:{ all -> 0x002b }
            return r12
        L_0x00a2:
            r12.printStackTrace()
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.g0(java.lang.String, com.transsion.moviedetailapi.bean.Subject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final File h() {
        i();
        File file = new File(b.f62524a.e());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object h0(java.lang.String r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.transsnet.downloader.manager.DownloadEsHelper$updateSubtitleSelectId$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsnet.downloader.manager.DownloadEsHelper$updateSubtitleSelectId$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$updateSubtitleSelectId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$updateSubtitleSelectId$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$updateSubtitleSelectId$1
            r0.<init>(r4, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.ResultKt.b(r7)     // Catch:{ all -> 0x0029 }
            goto L_0x0052
        L_0x0029:
            r5 = move-exception
            goto L_0x0055
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.ResultKt.b(r7)
            java.util.concurrent.ConcurrentHashMap r7 = r4.f2196a     // Catch:{ all -> 0x0029 }
            java.lang.Object r7 = r7.get(r5)     // Catch:{ all -> 0x0029 }
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7     // Catch:{ all -> 0x0029 }
            if (r7 == 0) goto L_0x0043
            r7.setSubtitleSelectId(r6)     // Catch:{ all -> 0x0029 }
        L_0x0043:
            lj.c r7 = r4.r()     // Catch:{ all -> 0x0029 }
            if (r7 == 0) goto L_0x0052
            r0.label = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r5 = r7.b(r5, r6, r0)     // Catch:{ all -> 0x0029 }
            if (r5 != r1) goto L_0x0052
            return r1
        L_0x0052:
            kotlin.Unit r5 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0029 }
            return r5
        L_0x0055:
            r5.printStackTrace()
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.h0(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void i() {
        String e11 = b.f62524a.e();
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        String string = bVar.b().getString("download_root_path", e11);
        String string2 = bVar.b().getString("download_root_path_name", (String) null);
        if (string2 == null) {
            string2 = Utils.a().getString(R$string.str_download_dialog_path_moviebox_folder);
            Intrinsics.g(string2, "getString(...)");
        }
        int i11 = bVar.b().getInt("download_root_path_type", 1);
        if (!DownloadUtil.f2283a.D()) {
            String string3 = Utils.a().getString(R$string.str_download_dialog_path_moviebox_folder);
            Intrinsics.g(string3, "getString(...)");
            this.f2203h = string3;
            this.f2202g = e11;
            this.f2204i = 1;
            return;
        }
        this.f2203h = string2;
        this.f2204i = i11;
        if (string == null || string.length() == 0) {
            string = e11;
        }
        this.f2202g = string;
        try {
            File file = new File(this.f2202g);
            if (!file.exists()) {
                file.mkdirs();
            }
        } catch (Throwable th2) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f2203h;
            aVar.i("DownloadEsHelper", "path error, path = " + str + ", error = " + th2, true);
            String string4 = Utils.a().getString(R$string.str_download_dialog_path_moviebox_folder);
            Intrinsics.g(string4, "getString(...)");
            this.f2203h = string4;
            this.f2202g = e11;
            this.f2204i = 1;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object i0(java.lang.String r5, int r6, int r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.transsnet.downloader.manager.DownloadEsHelper$updateWH$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.downloader.manager.DownloadEsHelper$updateWH$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$updateWH$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$updateWH$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$updateWH$1
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0029 }
            goto L_0x0055
        L_0x0029:
            r5 = move-exception
            goto L_0x0058
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.ResultKt.b(r8)
            java.util.concurrent.ConcurrentHashMap r8 = r4.f2196a     // Catch:{ all -> 0x0029 }
            java.lang.Object r8 = r8.get(r5)     // Catch:{ all -> 0x0029 }
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8     // Catch:{ all -> 0x0029 }
            if (r8 == 0) goto L_0x0046
            r8.setVideoWidth(r6)     // Catch:{ all -> 0x0029 }
            r8.setVideoHeight(r7)     // Catch:{ all -> 0x0029 }
        L_0x0046:
            lj.c r8 = r4.r()     // Catch:{ all -> 0x0029 }
            if (r8 == 0) goto L_0x0055
            r0.label = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r5 = r8.j(r5, r6, r7, r0)     // Catch:{ all -> 0x0029 }
            if (r5 != r1) goto L_0x0055
            return r1
        L_0x0055:
            kotlin.Unit r5 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0029 }
            return r5
        L_0x0058:
            r5.printStackTrace()
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.i0(java.lang.String, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object k(java.lang.String r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.transsnet.downloader.manager.DownloadEsHelper$deleteByUrl$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsnet.downloader.manager.DownloadEsHelper$deleteByUrl$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$deleteByUrl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$deleteByUrl$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$deleteByUrl$1
            r0.<init>(r4, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.ResultKt.b(r7)     // Catch:{ all -> 0x0029 }
            goto L_0x0052
        L_0x0029:
            r5 = move-exception
            goto L_0x0055
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.ResultKt.b(r7)
            java.util.concurrent.ConcurrentHashMap r7 = r4.f2196a     // Catch:{ all -> 0x0029 }
            boolean r7 = r7.containsKey(r6)     // Catch:{ all -> 0x0029 }
            if (r7 == 0) goto L_0x0043
            java.util.concurrent.ConcurrentHashMap r7 = r4.f2196a     // Catch:{ all -> 0x0029 }
            r7.remove(r6)     // Catch:{ all -> 0x0029 }
        L_0x0043:
            lj.c r6 = r4.r()     // Catch:{ all -> 0x0029 }
            if (r6 == 0) goto L_0x0052
            r0.label = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r5 = r6.o(r5, r0)     // Catch:{ all -> 0x0029 }
            if (r5 != r1) goto L_0x0052
            return r1
        L_0x0052:
            kotlin.Unit r5 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0029 }
            return r5
        L_0x0055:
            r5.printStackTrace()
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.k(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0071 A[Catch:{ all -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object l(java.lang.String r6, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.transsnet.downloader.manager.DownloadEsHelper$deleteItem$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.transsnet.downloader.manager.DownloadEsHelper$deleteItem$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$deleteItem$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$deleteItem$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$deleteItem$1
            r0.<init>(r5, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            kotlin.ResultKt.b(r9)     // Catch:{ all -> 0x002c }
            goto L_0x007d
        L_0x002c:
            r6 = move-exception
            goto L_0x0080
        L_0x002e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0036:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.b(r9)     // Catch:{ all -> 0x002c }
            goto L_0x006b
        L_0x003e:
            kotlin.ResultKt.b(r9)
            java.util.concurrent.ConcurrentHashMap r9 = r5.f2196a     // Catch:{ all -> 0x002c }
            boolean r9 = r9.containsKey(r6)     // Catch:{ all -> 0x002c }
            if (r9 == 0) goto L_0x004e
            java.util.concurrent.ConcurrentHashMap r9 = r5.f2196a     // Catch:{ all -> 0x002c }
            r9.remove(r6)     // Catch:{ all -> 0x002c }
        L_0x004e:
            if (r7 == 0) goto L_0x0058
            java.util.concurrent.ConcurrentHashMap r9 = r5.f2201f     // Catch:{ all -> 0x002c }
            java.lang.Object r7 = r9.remove(r7)     // Catch:{ all -> 0x002c }
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7     // Catch:{ all -> 0x002c }
        L_0x0058:
            if (r8 == 0) goto L_0x006b
            lj.v0 r7 = r5.L()     // Catch:{ all -> 0x002c }
            if (r7 == 0) goto L_0x006b
            r0.L$0 = r6     // Catch:{ all -> 0x002c }
            r0.label = r4     // Catch:{ all -> 0x002c }
            java.lang.Object r7 = r7.d(r8, r0)     // Catch:{ all -> 0x002c }
            if (r7 != r1) goto L_0x006b
            return r1
        L_0x006b:
            lj.c r7 = r5.r()     // Catch:{ all -> 0x002c }
            if (r7 == 0) goto L_0x007d
            r8 = 0
            r0.L$0 = r8     // Catch:{ all -> 0x002c }
            r0.label = r3     // Catch:{ all -> 0x002c }
            java.lang.Object r6 = r7.d(r6, r0)     // Catch:{ all -> 0x002c }
            if (r6 != r1) goto L_0x007d
            return r1
        L_0x007d:
            kotlin.Unit r6 = kotlin.Unit.f74408a     // Catch:{ all -> 0x002c }
            return r6
        L_0x0080:
            r6.printStackTrace()
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.l(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0071 A[SYNTHETIC, Splitter:B:32:0x0071] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m(com.transsion.baselib.db.download.DownloadBean r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.transsnet.downloader.manager.DownloadEsHelper$deleteTransferReceived$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.transsnet.downloader.manager.DownloadEsHelper$deleteTransferReceived$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$deleteTransferReceived$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$deleteTransferReceived$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$deleteTransferReceived$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r5 = r0.L$0
            com.transsion.baselib.db.download.DownloadBean r5 = (com.transsion.baselib.db.download.DownloadBean) r5
            kotlin.ResultKt.b(r6)     // Catch:{ all -> 0x002d }
            goto L_0x0055
        L_0x002d:
            r6 = move-exception
            goto L_0x005e
        L_0x002f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0037:
            kotlin.ResultKt.b(r6)
            if (r5 == 0) goto L_0x0093
            java.lang.String r6 = r5.getResourceId()
            if (r6 == 0) goto L_0x006b
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x002d }
            lj.c r2 = r4.r()     // Catch:{ all -> 0x002d }
            if (r2 == 0) goto L_0x0058
            r0.L$0 = r5     // Catch:{ all -> 0x002d }
            r0.label = r3     // Catch:{ all -> 0x002d }
            java.lang.Object r6 = r2.n(r6, r0)     // Catch:{ all -> 0x002d }
            if (r6 != r1) goto L_0x0055
            return r1
        L_0x0055:
            kotlin.Unit r6 = kotlin.Unit.f74408a     // Catch:{ all -> 0x002d }
            goto L_0x0059
        L_0x0058:
            r6 = 0
        L_0x0059:
            java.lang.Object r6 = kotlin.Result.m1constructorimpl(r6)     // Catch:{ all -> 0x002d }
            goto L_0x0068
        L_0x005e:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.a(r6)
            java.lang.Object r6 = kotlin.Result.m1constructorimpl(r6)
        L_0x0068:
            kotlin.Result.m0boximpl(r6)
        L_0x006b:
            java.lang.String r5 = r5.getPath()
            if (r5 == 0) goto L_0x0093
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch:{ all -> 0x0085 }
            java.io.File r6 = new java.io.File     // Catch:{ all -> 0x0085 }
            r6.<init>(r5)     // Catch:{ all -> 0x0085 }
            boolean r5 = r6.delete()     // Catch:{ all -> 0x0085 }
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r5)     // Catch:{ all -> 0x0085 }
            java.lang.Object r5 = kotlin.Result.m1constructorimpl(r5)     // Catch:{ all -> 0x0085 }
            goto L_0x0090
        L_0x0085:
            r5 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.a(r5)
            java.lang.Object r5 = kotlin.Result.m1constructorimpl(r5)
        L_0x0090:
            kotlin.Result.m0boximpl(r5)
        L_0x0093:
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.m(com.transsion.baselib.db.download.DownloadBean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.transsnet.downloader.manager.DownloadEsHelper$findDownloadBySubjectId$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.transsnet.downloader.manager.DownloadEsHelper$findDownloadBySubjectId$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$findDownloadBySubjectId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$findDownloadBySubjectId$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$findDownloadBySubjectId$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r6)
            goto L_0x0046
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            kotlin.ResultKt.b(r6)
            r6 = 0
            if (r5 == 0) goto L_0x0048
            lj.c r2 = r4.r()
            if (r2 == 0) goto L_0x0048
            r0.label = r3
            java.lang.Object r6 = r2.q(r5, r0)
            if (r6 != r1) goto L_0x0046
            return r1
        L_0x0046:
            java.util.List r6 = (java.util.List) r6
        L_0x0048:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            if (r6 == 0) goto L_0x0093
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x0055:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x0093
            java.lang.Object r0 = r6.next()
            com.transsion.baselib.db.download.DownloadBean r0 = (com.transsion.baselib.db.download.DownloadBean) r0
            java.util.concurrent.ConcurrentHashMap r1 = r4.f2196a
            java.lang.String r2 = r0.getResourceId()
            if (r2 != 0) goto L_0x006d
            java.lang.String r2 = r0.getUrl()
        L_0x006d:
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L_0x008b
            java.util.concurrent.ConcurrentHashMap r1 = r4.f2196a
            java.lang.String r2 = r0.getResourceId()
            if (r2 != 0) goto L_0x007f
            java.lang.String r2 = r0.getUrl()
        L_0x007f:
            java.lang.Object r0 = r1.get(r2)
            com.transsion.baselib.db.download.DownloadBean r0 = (com.transsion.baselib.db.download.DownloadBean) r0
            if (r0 == 0) goto L_0x0055
            r5.add(r0)
            goto L_0x0055
        L_0x008b:
            boolean r0 = r5.add(r0)
            kotlin.coroutines.jvm.internal.Boxing.a(r0)
            goto L_0x0055
        L_0x0093:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.o(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006e A[Catch:{ all -> 0x0031 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0076 A[Catch:{ all -> 0x0031 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object p(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.transsnet.downloader.manager.DownloadEsHelper$findDownloadedByResourceId$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.downloader.manager.DownloadEsHelper$findDownloadedByResourceId$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$findDownloadedByResourceId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$findDownloadedByResourceId$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$findDownloadedByResourceId$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0043
            if (r2 == r5) goto L_0x003b
            if (r2 != r4) goto L_0x0033
            java.lang.Object r7 = r0.L$0
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0031 }
            goto L_0x0081
        L_0x0031:
            r7 = move-exception
            goto L_0x0082
        L_0x0033:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003b:
            java.lang.Object r7 = r0.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0031 }
            goto L_0x0068
        L_0x0043:
            kotlin.ResultKt.b(r8)
            java.util.concurrent.ConcurrentHashMap r8 = r6.f2196a     // Catch:{ all -> 0x0031 }
            boolean r8 = r8.containsKey(r7)     // Catch:{ all -> 0x0031 }
            if (r8 == 0) goto L_0x0057
            java.util.concurrent.ConcurrentHashMap r8 = r6.f2196a     // Catch:{ all -> 0x0031 }
            java.lang.Object r7 = r8.get(r7)     // Catch:{ all -> 0x0031 }
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7     // Catch:{ all -> 0x0031 }
            goto L_0x0074
        L_0x0057:
            lj.c r8 = r6.r()     // Catch:{ all -> 0x0031 }
            if (r8 == 0) goto L_0x006b
            r0.L$0 = r7     // Catch:{ all -> 0x0031 }
            r0.label = r5     // Catch:{ all -> 0x0031 }
            java.lang.Object r8 = r8.f(r7, r0)     // Catch:{ all -> 0x0031 }
            if (r8 != r1) goto L_0x0068
            return r1
        L_0x0068:
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8     // Catch:{ all -> 0x0031 }
            goto L_0x006c
        L_0x006b:
            r8 = r3
        L_0x006c:
            if (r8 == 0) goto L_0x0073
            java.util.concurrent.ConcurrentHashMap r2 = r6.f2196a     // Catch:{ all -> 0x0031 }
            r2.put(r7, r8)     // Catch:{ all -> 0x0031 }
        L_0x0073:
            r7 = r8
        L_0x0074:
            if (r7 == 0) goto L_0x0081
            r0.L$0 = r7     // Catch:{ all -> 0x0031 }
            r0.label = r4     // Catch:{ all -> 0x0031 }
            java.lang.Object r8 = r6.j(r7, r0)     // Catch:{ all -> 0x0031 }
            if (r8 != r1) goto L_0x0081
            return r1
        L_0x0081:
            return r7
        L_0x0082:
            r7.printStackTrace()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.p(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final DownloadBean q(String str) {
        Intrinsics.h(str, "resourceId");
        if (this.f2196a.containsKey(str)) {
            return (DownloadBean) this.f2196a.get(str);
        }
        return null;
    }

    public final File s() {
        i();
        return new File(b.f62524a.e());
    }

    public final String t() {
        return this.f2202g;
    }

    public final int u() {
        return this.f2204i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006a A[Catch:{ all -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0078 A[Catch:{ all -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object v(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getEpisode$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsnet.downloader.manager.DownloadEsHelper$getEpisode$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getEpisode$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getEpisode$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getEpisode$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x004b
            if (r2 == r4) goto L_0x0043
            if (r2 != r3) goto L_0x003b
            java.lang.Object r9 = r0.L$2
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r2 = r0.L$1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r0.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0038 }
            goto L_0x0072
        L_0x0038:
            r9 = move-exception
            goto L_0x00e3
        L_0x003b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0043:
            java.lang.Object r9 = r0.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0038 }
            goto L_0x005f
        L_0x004b:
            kotlin.ResultKt.b(r10)
            lj.c r10 = r8.r()     // Catch:{ all -> 0x0038 }
            if (r10 == 0) goto L_0x0062
            r0.L$0 = r9     // Catch:{ all -> 0x0038 }
            r0.label = r4     // Catch:{ all -> 0x0038 }
            java.lang.Object r10 = r10.H(r9, r0)     // Catch:{ all -> 0x0038 }
            if (r10 != r1) goto L_0x005f
            return r1
        L_0x005f:
            java.util.List r10 = (java.util.List) r10     // Catch:{ all -> 0x0038 }
            goto L_0x0063
        L_0x0062:
            r10 = 0
        L_0x0063:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0038 }
            r2.<init>()     // Catch:{ all -> 0x0038 }
            if (r10 == 0) goto L_0x00e2
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch:{ all -> 0x0038 }
            java.util.Iterator r10 = r10.iterator()     // Catch:{ all -> 0x0038 }
            r4 = r9
            r9 = r10
        L_0x0072:
            boolean r10 = r9.hasNext()     // Catch:{ all -> 0x0038 }
            if (r10 == 0) goto L_0x00e2
            java.lang.Object r10 = r9.next()     // Catch:{ all -> 0x0038 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0038 }
            java.util.concurrent.ConcurrentHashMap r5 = r8.f2196a     // Catch:{ all -> 0x0038 }
            java.lang.String r6 = r10.getResourceId()     // Catch:{ all -> 0x0038 }
            if (r6 != 0) goto L_0x008a
            java.lang.String r6 = r10.getUrl()     // Catch:{ all -> 0x0038 }
        L_0x008a:
            boolean r5 = r5.containsKey(r6)     // Catch:{ all -> 0x0038 }
            if (r5 == 0) goto L_0x00a9
            java.util.concurrent.ConcurrentHashMap r5 = r8.f2196a     // Catch:{ all -> 0x0038 }
            java.lang.String r6 = r10.getResourceId()     // Catch:{ all -> 0x0038 }
            if (r6 != 0) goto L_0x009c
            java.lang.String r6 = r10.getUrl()     // Catch:{ all -> 0x0038 }
        L_0x009c:
            java.lang.Object r10 = r5.get(r6)     // Catch:{ all -> 0x0038 }
            kotlin.jvm.internal.Intrinsics.e(r10)     // Catch:{ all -> 0x0038 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0038 }
            r2.add(r10)     // Catch:{ all -> 0x0038 }
            goto L_0x00d3
        L_0x00a9:
            java.util.concurrent.ConcurrentHashMap r5 = r8.f2199d     // Catch:{ all -> 0x0038 }
            int r6 = r10.getEp()     // Catch:{ all -> 0x0038 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0038 }
            r7.<init>()     // Catch:{ all -> 0x0038 }
            r7.append(r4)     // Catch:{ all -> 0x0038 }
            r7.append(r6)     // Catch:{ all -> 0x0038 }
            java.lang.String r6 = r7.toString()     // Catch:{ all -> 0x0038 }
            r5.put(r6, r10)     // Catch:{ all -> 0x0038 }
            java.util.concurrent.ConcurrentHashMap r5 = r8.f2196a     // Catch:{ all -> 0x0038 }
            java.lang.String r6 = r10.getResourceId()     // Catch:{ all -> 0x0038 }
            if (r6 != 0) goto L_0x00cd
            java.lang.String r6 = r10.getUrl()     // Catch:{ all -> 0x0038 }
        L_0x00cd:
            r5.put(r6, r10)     // Catch:{ all -> 0x0038 }
            r2.add(r10)     // Catch:{ all -> 0x0038 }
        L_0x00d3:
            r0.L$0 = r4     // Catch:{ all -> 0x0038 }
            r0.L$1 = r2     // Catch:{ all -> 0x0038 }
            r0.L$2 = r9     // Catch:{ all -> 0x0038 }
            r0.label = r3     // Catch:{ all -> 0x0038 }
            java.lang.Object r10 = r8.j(r10, r0)     // Catch:{ all -> 0x0038 }
            if (r10 != r1) goto L_0x0072
            return r1
        L_0x00e2:
            return r2
        L_0x00e3:
            r9.printStackTrace()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.v(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0055 A[Catch:{ all -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0056 A[Catch:{ all -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object w(java.lang.String r6, int r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getEpisodeBean$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.downloader.manager.DownloadEsHelper$getEpisodeBean$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getEpisodeBean$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getEpisodeBean$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getEpisodeBean$1
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 != r4) goto L_0x0033
            int r7 = r0.I$0
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0030 }
            goto L_0x0051
        L_0x0030:
            r6 = move-exception
            goto L_0x00a2
        L_0x0033:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003b:
            kotlin.ResultKt.b(r8)
            lj.c r8 = r5.r()     // Catch:{ all -> 0x0030 }
            if (r8 == 0) goto L_0x00a1
            r0.L$0 = r6     // Catch:{ all -> 0x0030 }
            r0.I$0 = r7     // Catch:{ all -> 0x0030 }
            r0.label = r4     // Catch:{ all -> 0x0030 }
            java.lang.Object r8 = r8.h(r6, r7, r0)     // Catch:{ all -> 0x0030 }
            if (r8 != r1) goto L_0x0051
            return r1
        L_0x0051:
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8     // Catch:{ all -> 0x0030 }
            if (r8 != 0) goto L_0x0056
            goto L_0x00a1
        L_0x0056:
            java.util.concurrent.ConcurrentHashMap r0 = r5.f2196a     // Catch:{ all -> 0x0030 }
            java.lang.String r1 = r8.getResourceId()     // Catch:{ all -> 0x0030 }
            if (r1 != 0) goto L_0x0062
            java.lang.String r1 = r8.getUrl()     // Catch:{ all -> 0x0030 }
        L_0x0062:
            boolean r0 = r0.containsKey(r1)     // Catch:{ all -> 0x0030 }
            if (r0 == 0) goto L_0x007c
            java.util.concurrent.ConcurrentHashMap r6 = r5.f2196a     // Catch:{ all -> 0x0030 }
            java.lang.String r7 = r8.getResourceId()     // Catch:{ all -> 0x0030 }
            if (r7 != 0) goto L_0x0074
            java.lang.String r7 = r8.getUrl()     // Catch:{ all -> 0x0030 }
        L_0x0074:
            java.lang.Object r6 = r6.get(r7)     // Catch:{ all -> 0x0030 }
            com.transsion.baselib.db.download.DownloadBean r6 = (com.transsion.baselib.db.download.DownloadBean) r6     // Catch:{ all -> 0x0030 }
            r3 = r6
            goto L_0x00a5
        L_0x007c:
            java.util.concurrent.ConcurrentHashMap r0 = r5.f2199d     // Catch:{ all -> 0x0030 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0030 }
            r1.<init>()     // Catch:{ all -> 0x0030 }
            r1.append(r6)     // Catch:{ all -> 0x0030 }
            r1.append(r7)     // Catch:{ all -> 0x0030 }
            java.lang.String r6 = r1.toString()     // Catch:{ all -> 0x0030 }
            r0.put(r6, r8)     // Catch:{ all -> 0x0030 }
            java.util.concurrent.ConcurrentHashMap r6 = r5.f2196a     // Catch:{ all -> 0x0030 }
            java.lang.String r7 = r8.getResourceId()     // Catch:{ all -> 0x0030 }
            if (r7 != 0) goto L_0x009c
            java.lang.String r7 = r8.getUrl()     // Catch:{ all -> 0x0030 }
        L_0x009c:
            r6.put(r7, r8)     // Catch:{ all -> 0x0030 }
            r3 = r8
            goto L_0x00a5
        L_0x00a1:
            return r3
        L_0x00a2:
            r6.printStackTrace()
        L_0x00a5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.w(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final DownloadBean x(String str, int i11) {
        Intrinsics.h(str, "subjectId");
        ConcurrentHashMap concurrentHashMap = this.f2199d;
        return (DownloadBean) concurrentHashMap.get(str + i11);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0060 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006e A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object y(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getFailedDownload$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsnet.downloader.manager.DownloadEsHelper$getFailedDownload$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getFailedDownload$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getFailedDownload$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getFailedDownload$1
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0043
            if (r2 == r4) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r2 = r0.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$0
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x0068
        L_0x0034:
            r10 = move-exception
            goto L_0x00f4
        L_0x0037:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x003f:
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x0055
        L_0x0043:
            kotlin.ResultKt.b(r10)
            lj.c r10 = r9.r()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x0058
            r0.label = r4     // Catch:{ all -> 0x0034 }
            java.lang.Object r10 = r10.s(r0)     // Catch:{ all -> 0x0034 }
            if (r10 != r1) goto L_0x0055
            return r1
        L_0x0055:
            java.util.List r10 = (java.util.List) r10     // Catch:{ all -> 0x0034 }
            goto L_0x0059
        L_0x0058:
            r10 = 0
        L_0x0059:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0034 }
            r2.<init>()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x00f3
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch:{ all -> 0x0034 }
            java.util.Iterator r10 = r10.iterator()     // Catch:{ all -> 0x0034 }
            r4 = r2
            r2 = r10
        L_0x0068:
            boolean r10 = r2.hasNext()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x00f2
            java.lang.Object r10 = r2.next()     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0034 }
            java.util.concurrent.ConcurrentHashMap r5 = r9.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r6 != 0) goto L_0x0080
            java.lang.String r6 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x0080:
            boolean r5 = r5.containsKey(r6)     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x009f
            java.util.concurrent.ConcurrentHashMap r5 = r9.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r6 != 0) goto L_0x0092
            java.lang.String r6 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x0092:
            java.lang.Object r10 = r5.get(r6)     // Catch:{ all -> 0x0034 }
            kotlin.jvm.internal.Intrinsics.e(r10)     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10     // Catch:{ all -> 0x0034 }
            r4.add(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x00e5
        L_0x009f:
            boolean r5 = r10.isShotTV()     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x00c1
            java.util.concurrent.ConcurrentHashMap r5 = r9.f2199d     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r10.getSubjectId()     // Catch:{ all -> 0x0034 }
            int r7 = r10.getEp()     // Catch:{ all -> 0x0034 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r8.<init>()     // Catch:{ all -> 0x0034 }
            r8.append(r6)     // Catch:{ all -> 0x0034 }
            r8.append(r7)     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r8.toString()     // Catch:{ all -> 0x0034 }
            r5.put(r6, r10)     // Catch:{ all -> 0x0034 }
        L_0x00c1:
            java.lang.String r5 = r10.getSubjectId()     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x00ca
            r9.V(r5, r10)     // Catch:{ all -> 0x0034 }
        L_0x00ca:
            java.lang.String r5 = r10.getUgcVideoId()     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x00d3
            r9.W(r5, r10)     // Catch:{ all -> 0x0034 }
        L_0x00d3:
            java.util.concurrent.ConcurrentHashMap r5 = r9.f2196a     // Catch:{ all -> 0x0034 }
            java.lang.String r6 = r10.getResourceId()     // Catch:{ all -> 0x0034 }
            if (r6 != 0) goto L_0x00df
            java.lang.String r6 = r10.getUrl()     // Catch:{ all -> 0x0034 }
        L_0x00df:
            r5.put(r6, r10)     // Catch:{ all -> 0x0034 }
            r4.add(r10)     // Catch:{ all -> 0x0034 }
        L_0x00e5:
            r0.L$0 = r4     // Catch:{ all -> 0x0034 }
            r0.L$1 = r2     // Catch:{ all -> 0x0034 }
            r0.label = r3     // Catch:{ all -> 0x0034 }
            java.lang.Object r10 = r9.j(r10, r0)     // Catch:{ all -> 0x0034 }
            if (r10 != r1) goto L_0x0068
            return r1
        L_0x00f2:
            r2 = r4
        L_0x00f3:
            return r2
        L_0x00f4:
            r10.printStackTrace()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.y(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0054 A[Catch:{ all -> 0x0077 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0059 A[Catch:{ all -> 0x0077 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0060 A[Catch:{ all -> 0x0077 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object z(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.transsnet.downloader.manager.DownloadEsHelper$getLatestDownloadVideo$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.transsnet.downloader.manager.DownloadEsHelper$getLatestDownloadVideo$1 r0 = (com.transsnet.downloader.manager.DownloadEsHelper$getLatestDownloadVideo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadEsHelper$getLatestDownloadVideo$1 r0 = new com.transsnet.downloader.manager.DownloadEsHelper$getLatestDownloadVideo$1
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.ResultKt.b(r6)     // Catch:{ all -> 0x0077 }
            goto L_0x0044
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0032:
            kotlin.ResultKt.b(r6)
            lj.c r6 = r5.r()     // Catch:{ all -> 0x0077 }
            if (r6 == 0) goto L_0x0047
            r0.label = r3     // Catch:{ all -> 0x0077 }
            java.lang.Object r6 = r6.y(r0)     // Catch:{ all -> 0x0077 }
            if (r6 != r1) goto L_0x0044
            return r1
        L_0x0044:
            com.transsion.baselib.db.download.DownloadBean r6 = (com.transsion.baselib.db.download.DownloadBean) r6     // Catch:{ all -> 0x0077 }
            goto L_0x0048
        L_0x0047:
            r6 = r4
        L_0x0048:
            java.util.concurrent.ConcurrentHashMap r0 = r5.f2196a     // Catch:{ all -> 0x0077 }
            if (r6 == 0) goto L_0x0052
            java.lang.String r1 = r6.getResourceId()     // Catch:{ all -> 0x0077 }
            if (r1 != 0) goto L_0x005a
        L_0x0052:
            if (r6 == 0) goto L_0x0059
            java.lang.String r1 = r6.getUrl()     // Catch:{ all -> 0x0077 }
            goto L_0x005a
        L_0x0059:
            r1 = r4
        L_0x005a:
            boolean r0 = r0.containsKey(r1)     // Catch:{ all -> 0x0077 }
            if (r0 == 0) goto L_0x0076
            java.util.concurrent.ConcurrentHashMap r0 = r5.f2196a     // Catch:{ all -> 0x0077 }
            if (r6 == 0) goto L_0x006a
            java.lang.String r1 = r6.getResourceId()     // Catch:{ all -> 0x0077 }
            if (r1 != 0) goto L_0x0072
        L_0x006a:
            if (r6 == 0) goto L_0x0071
            java.lang.String r1 = r6.getUrl()     // Catch:{ all -> 0x0077 }
            goto L_0x0072
        L_0x0071:
            r1 = r4
        L_0x0072:
            java.lang.Object r6 = r0.get(r1)     // Catch:{ all -> 0x0077 }
        L_0x0076:
            return r6
        L_0x0077:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadEsHelper.z(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
