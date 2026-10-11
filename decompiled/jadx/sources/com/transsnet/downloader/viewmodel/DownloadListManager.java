package com.transsnet.downloader.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.ad.utils.CommonLogUtil;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import hj.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import okhttp3.internal.http2.Settings;
import sg.d;
import zg.c;

/* compiled from: source */
public final class DownloadListManager {

    /* renamed from: m  reason: collision with root package name */
    public static final a f2287m = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public static final Lazy f2288n = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new c());

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f2289a = LazyKt.b(new d());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f2290b = LazyKt.b(new e());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f2291c = LazyKt.b(new f());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f2292d = LazyKt.b(new g());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f2293e = LazyKt.b(new h());

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f2294f = LazyKt.b(new i());

    /* renamed from: g  reason: collision with root package name */
    private b0 f2295g;

    /* renamed from: h  reason: collision with root package name */
    private b0 f2296h;

    /* renamed from: i  reason: collision with root package name */
    private ConcurrentHashMap f2297i = new ConcurrentHashMap();

    /* renamed from: j  reason: collision with root package name */
    private b0 f2298j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f2299k = true;

    /* renamed from: l  reason: collision with root package name */
    private Map f2300l = new LinkedHashMap();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadListManager a() {
            return (DownloadListManager) DownloadListManager.f2288n.getValue();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ DownloadListManager f71966d;

        b(DownloadListManager downloadListManager) {
            this.f71966d = downloadListManager;
        }

        public void a(String str, String str2) {
            boolean z10;
            a.C0299a aVar = lg.a.f27369a;
            if (this.f71966d.Q() == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            a.C0299a.f(aVar, "downloadAna", "url download, get config failure, liveData is null = " + z10, false, 4, (Object) null);
            b0 Q = this.f71966d.Q();
            if (Q != null) {
                Q.n((Object) null);
            }
        }

        /* renamed from: e */
        public void c(DownloadUrlBean downloadUrlBean) {
            boolean z10;
            a.C0299a aVar = lg.a.f27369a;
            if (this.f71966d.Q() == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            a.C0299a.v(aVar, "downloadAna", "url download, get config success, liveData is null = " + z10, false, 4, (Object) null);
            b0 Q = this.f71966d.Q();
            if (Q != null) {
                Q.n(downloadUrlBean);
            }
        }
    }

    public static /* synthetic */ void I(DownloadListManager downloadListManager, boolean z10, boolean z11, BiddingNativeManager biddingNativeManager, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            biddingNativeManager = null;
        }
        downloadListManager.H(z10, z11, biddingNativeManager);
    }

    /* access modifiers changed from: private */
    public final qy.a L() {
        return (qy.a) this.f2289a.getValue();
    }

    public static /* synthetic */ void N(DownloadListManager downloadListManager, String str, int i11, int i12, String str2, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 1;
        }
        int i15 = i11;
        if ((i14 & 4) != 0) {
            i12 = 20;
        }
        int i16 = i12;
        if ((i14 & 8) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i14 & 16) != 0) {
            i13 = com.transsion.baselib.report.launch.b.f1681a.b().getInt("download_last_resolution", 0);
        }
        downloadListManager.M(str, i15, i16, str3, i13);
    }

    private final List R(List list) {
        Iterator it;
        Iterator it2;
        long j11;
        long j12;
        int i11 = 0;
        int i12 = 1;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            DownloadBean downloadBean = (DownloadBean) it3.next();
            if (linkedHashMap.containsKey(downloadBean.getSubjectId())) {
                if (!downloadBean.isVideo() || !Intrinsics.c(downloadBean.getResourceId(), downloadBean.getUrl())) {
                    List list2 = (List) linkedHashMap.get(downloadBean.getSubjectId());
                    if (list2 != null) {
                        list2.add(downloadBean);
                    }
                } else {
                    arrayList.add(downloadBean);
                }
            } else if (downloadBean.getSubjectId() != null) {
                String subjectId = downloadBean.getSubjectId();
                Intrinsics.e(subjectId);
                linkedHashMap.put(subjectId, CollectionsKt.q(downloadBean));
            } else {
                arrayList.add(downloadBean);
            }
        }
        Iterator it4 = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((List) entry.getValue()).size() == i12) {
                arrayList.add(((List) entry.getValue()).get(i11));
            } else if (((List) entry.getValue()).size() > i12) {
                DownloadBean downloadBean2 = (DownloadBean) ((List) entry.getValue()).get(i11);
                DownloadBean downloadBean3 = r6;
                DownloadBean downloadBean4 = new DownloadBean("series", "series", "", downloadBean2.getCover(), 0L, (String) null, (String) null, (String) null, (Long) null, downloadBean2.getUpdateTimeStamp(), 0, 0, 0, 0, 0, downloadBean2.getCreateAt(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -33312, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
                downloadBean3.setStatus(10);
                List list3 = (List) entry.getValue();
                if (list3.size() > i12) {
                    CollectionsKt.A(list3, new DownloadListManager$handleDownloaded$lambda$14$$inlined$sortBy$1());
                }
                downloadBean3.getSeriesList().addAll((Collection) entry.getValue());
                DownloadBean downloadBean5 = downloadBean2;
                long j13 = 0;
                long j14 = 0;
                long j15 = 0;
                boolean z10 = false;
                int i13 = 0;
                boolean z11 = false;
                for (DownloadBean downloadBean6 : (List) entry.getValue()) {
                    Iterator it5 = it;
                    if (downloadBean6.getStatus() == 14) {
                        it = it5;
                        i13 = 1;
                    } else {
                        if (downloadBean6.isTransferFailed()) {
                            z10 = true;
                        }
                        if (!z11 && !downloadBean6.isTransferFailed() && downloadBean6.isFileExist()) {
                            downloadBean5 = downloadBean6;
                            z11 = true;
                        }
                        Long size = downloadBean6.getSize();
                        if (size != null) {
                            j11 = size.longValue();
                        } else {
                            j11 = 0;
                        }
                        j13 += j11;
                        Long duration = downloadBean6.getDuration();
                        if (duration != null) {
                            j12 = duration.longValue();
                        } else {
                            j12 = 0;
                        }
                        j14 += j12;
                        j15 += downloadBean6.getReadProgress();
                        it = it5;
                    }
                }
                it2 = it;
                downloadBean3.setTransferFailed(z10);
                downloadBean3.setThumbnail(downloadBean2.getThumbnail());
                downloadBean3.setCount(((List) entry.getValue()).size() - i13);
                downloadBean3.setSize(Long.valueOf(j13));
                downloadBean3.setDuration(Long.valueOf(j14));
                downloadBean3.setOps(downloadBean2.getOps());
                downloadBean3.setTotalEpisode(downloadBean2.getTotalEpisode());
                downloadBean3.setSubjectId(downloadBean2.getSubjectId());
                downloadBean3.setSubjectName(downloadBean2.getSubjectName());
                downloadBean3.setReadProgress(j15);
                downloadBean3.setRootPath(downloadBean5.getRootPath());
                downloadBean3.setRootPathType(downloadBean5.getRootPathType());
                downloadBean3.setType(downloadBean2.getType());
                downloadBean3.setSubjectType(downloadBean2.getSubjectType());
                c0(downloadBean3);
                arrayList.add(downloadBean3);
                it4 = it2;
                i11 = 0;
                i12 = 1;
            }
            it2 = it;
            it4 = it2;
            i11 = 0;
            i12 = 1;
        }
        if (arrayList.size() > 1) {
            CollectionsKt.A(arrayList, new DownloadListManager$handleDownloaded$$inlined$sortByDescending$1());
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final void S(List list) {
        if (this.f2300l == null) {
            this.f2300l = new LinkedHashMap();
        }
        this.f2300l.clear();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            String resourceId = ((DownloadBean) list.get(i11)).getResourceId();
            if (resourceId != null && resourceId.length() > 0) {
                this.f2300l.put(resourceId, Integer.valueOf(i11));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void T(List list, BiddingNativeManager biddingNativeManager) {
        Object obj;
        Object obj2;
        List list2 = list;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        if (biddingNativeManager2 != null) {
            try {
                Result.Companion companion = Result.Companion;
                DownloadBean downloadBean = new DownloadBean(CommonLogUtil.TAG_AD, CommonLogUtil.TAG_AD, CommonLogUtil.TAG_AD, "", 0L, (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -32, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
                downloadBean.setStatus(13);
                downloadBean.setWrapNativeManager(biddingNativeManager2);
                if (biddingNativeManager.V0()) {
                    if (2 >= list.size()) {
                        obj2 = Boolean.valueOf(list2.add(downloadBean));
                    } else {
                        list2.add(2, downloadBean);
                        obj2 = Unit.f74408a;
                    }
                    obj = Result.m1constructorimpl(obj2);
                    Result.m4exceptionOrNullimpl(obj);
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final DownloadListManager U() {
        return new DownloadListManager();
    }

    /* access modifiers changed from: private */
    public static final b0 W() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final qy.a X() {
        return (qy.a) c.f2522e.a().h(qy.a.class);
    }

    private final void c0(DownloadBean downloadBean) {
        String str;
        if (K().f() != null) {
            DownloadBean downloadBean2 = (DownloadBean) K().f();
            if (downloadBean2 != null) {
                str = downloadBean2.getSubjectId();
            } else {
                str = null;
            }
            if (Intrinsics.c(str, downloadBean.getSubjectId())) {
                K().n(downloadBean);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void q(List list) {
        boolean z10;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DownloadBean downloadBean = (DownloadBean) it.next();
                if (!TextUtils.isEmpty(downloadBean.getSubjectId()) && !TextUtils.isEmpty(downloadBean.getResourceId()) && !downloadBean.isShotTV()) {
                    DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                    String subjectId = downloadBean.getSubjectId();
                    String resourceId = downloadBean.getResourceId();
                    boolean isSeries = downloadBean.isSeries();
                    int totalEpisode = downloadBean.getTotalEpisode();
                    if (downloadBean.getResolution() > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    a11.T(subjectId, resourceId, isSeries, totalEpisode, false, z10);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void s(List list) {
        File[] listFiles;
        if (list.isEmpty()) {
            try {
                Result.Companion companion = Result.Companion;
                File s11 = DownloadEsHelper.f2194m.a().s();
                if (s11.exists() && s11.isDirectory() && (listFiles = s11.listFiles()) != null) {
                    if (listFiles.length != 0) {
                        i.f61672a.s("download", "app_perf", MapsKt.f(TuplesKt.a("download_ops", "delete_download_file")));
                    }
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final lj.c t() {
        Application a11 = Utils.a();
        if (a11 != null) {
            return AppDatabase.f1616p.b(a11).p1();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final b0 u() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public final Object v(List list, Continuation continuation) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(R(list));
        }
        a.C0299a aVar = lg.a.f27369a;
        int size = arrayList.size();
        a.C0299a.f(aVar, "DownloadPanel", "2-  get getDownloadedList success = " + size, false, 4, (Object) null);
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final b0 w() {
        return new b0();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object x(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.transsnet.downloader.viewmodel.DownloadListManager$downloadingList$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.transsnet.downloader.viewmodel.DownloadListManager$downloadingList$1 r0 = (com.transsnet.downloader.viewmodel.DownloadListManager$downloadingList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.viewmodel.DownloadListManager$downloadingList$1 r0 = new com.transsnet.downloader.viewmodel.DownloadListManager$downloadingList$1
            r0.<init>(r11, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r12)
            goto L_0x0043
        L_0x0029:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0031:
            kotlin.ResultKt.b(r12)
            com.transsnet.downloader.manager.DownloadEsHelper$a r12 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r12 = r12.a()
            r0.label = r3
            java.lang.Object r12 = r12.C(r0)
            if (r12 != r1) goto L_0x0043
            return r1
        L_0x0043:
            java.util.List r12 = (java.util.List) r12
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r12 == 0) goto L_0x007c
            r1 = r12
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L_0x007c
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        L_0x005b:
            if (r4 >= r2) goto L_0x0073
            java.lang.Object r5 = r12.get(r4)
            com.transsion.baselib.db.download.DownloadBean r5 = (com.transsion.baselib.db.download.DownloadBean) r5
            boolean r6 = r5.isDownloading()
            if (r6 == 0) goto L_0x0070
            boolean r5 = r5.isPreDownload()
            if (r5 != 0) goto L_0x0070
            goto L_0x0074
        L_0x0070:
            int r4 = r4 + 1
            goto L_0x005b
        L_0x0073:
            r4 = -1
        L_0x0074:
            if (r4 <= 0) goto L_0x0079
            java.util.Collections.swap(r12, r4, r3)
        L_0x0079:
            r0.addAll(r1)
        L_0x007c:
            lg.a$a r5 = lg.a.f27369a
            int r12 = r0.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "1 -- get getDownloadingList success = "
            r1.append(r2)
            r1.append(r12)
            java.lang.String r7 = r1.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "DownloadPanel"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.DownloadListManager.x(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final b0 y() {
        return new b0();
    }

    public final ConcurrentHashMap A() {
        return this.f2297i;
    }

    public final b0 B() {
        return (b0) this.f2291c.getValue();
    }

    public final Map C() {
        return this.f2300l;
    }

    public final b0 D() {
        return this.f2296h;
    }

    public final void E() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadListManager$getDownloadedList$1(this, (Continuation<? super DownloadListManager$getDownloadedList$1>) null), 3, (Object) null);
    }

    public final b0 F() {
        return (b0) this.f2292d.getValue();
    }

    public final b0 G() {
        return (b0) this.f2293e.getValue();
    }

    public final void H(boolean z10, boolean z11, BiddingNativeManager biddingNativeManager) {
        E();
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadListManager$getList$1(z11, this, z10, biddingNativeManager, (Continuation<? super DownloadListManager$getList$1>) null), 3, (Object) null);
    }

    public final Object J(int i11, Continuation continuation) {
        return DownloadEsHelper.f2194m.a().G(i11, continuation);
    }

    public final b0 K() {
        return (b0) this.f2294f.getValue();
    }

    public final void M(String str, int i11, int i12, String str2, int i13) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadListManager$getShortTVList$1(i13, this, str, i11, i12, str2, (Continuation<? super DownloadListManager$getShortTVList$1>) null), 3, (Object) null);
    }

    public final Object O(Continuation continuation) {
        return DownloadEsHelper.f2194m.a().M(continuation);
    }

    public final void P(String str, String str2) {
        Intrinsics.h(str2, "linkUrl");
        if (this.f2298j == null) {
            this.f2298j = new b0();
        }
        L().e(vg.a.f27554a.a(), str2, str).f(d.f27513a.c()).subscribe(new b(this));
    }

    public final b0 Q() {
        return this.f2298j;
    }

    public final boolean V() {
        return this.f2299k;
    }

    public final void Y(b0 b0Var) {
        this.f2295g = b0Var;
    }

    public final void Z(b0 b0Var) {
        this.f2296h = b0Var;
    }

    public final void a0(boolean z10) {
        this.f2299k = z10;
    }

    public final void b0(b0 b0Var) {
        this.f2298j = b0Var;
    }

    public final void p(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadBean");
        if (this.f2296h == null) {
            this.f2296h = new b0();
        }
        b0 b0Var = this.f2296h;
        if (b0Var != null) {
            b0Var.q(downloadBean);
        }
    }

    public final void r(int i11) {
        if (!this.f2297i.containsKey(Integer.valueOf(i11))) {
            this.f2297i.put(Integer.valueOf(i11), new b0());
        }
    }

    public final b0 z() {
        return this.f2295g;
    }
}
