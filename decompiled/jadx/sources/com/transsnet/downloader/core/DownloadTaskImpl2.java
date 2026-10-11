package com.transsnet.downloader.core;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.cloud.config.utils.XLogUtil;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.task.DownloadFileInfoTask;
import com.transsnet.downloader.core.task.DownloadTaskUtil;
import com.transsnet.downloader.core.thread.DownloadExecutor;
import com.transsnet.downloader.core.thread.DownloadRunnable;
import com.transsnet.downloader.core.thread.d;
import com.transsnet.downloader.core.thread.e;
import com.transsnet.downloader.core.thread.f;
import com.transsnet.downloader.util.DownloadUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;

/* compiled from: source */
public final class DownloadTaskImpl2 implements com.transsnet.downloader.core.task.b, d {

    /* renamed from: n  reason: collision with root package name */
    public static final a f70678n = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final c f70679a;

    /* renamed from: b  reason: collision with root package name */
    private final com.transsnet.downloader.proxy.b f70680b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final DownloadBean f70681c;

    /* renamed from: d  reason: collision with root package name */
    private final oy.c f70682d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final com.transsnet.downloader.core.task.c f70683e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final long f70684f;

    /* renamed from: g  reason: collision with root package name */
    private AtomicInteger f70685g = new AtomicInteger(0);
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final List f70686h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private AtomicLong f70687i = new AtomicLong(System.currentTimeMillis());

    /* renamed from: j  reason: collision with root package name */
    private n0 f70688j = o0.a(y0.b());

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f70689k = LazyKt.b(new g());

    /* renamed from: l  reason: collision with root package name */
    private final AtomicInteger f70690l = new AtomicInteger(0);

    /* renamed from: m  reason: collision with root package name */
    private final c f70691m;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements com.transsnet.downloader.core.task.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadTaskImpl2 f70692a;

        b(DownloadTaskImpl2 downloadTaskImpl2) {
            this.f70692a = downloadTaskImpl2;
        }

        public Object a(boolean z10, long j11, Continuation continuation) {
            Object q11 = this.f70692a.z(continuation);
            if (q11 == IntrinsicsKt.f()) {
                return q11;
            }
            return Unit.f74408a;
        }
    }

    /* compiled from: source */
    public static final class c implements com.transsnet.downloader.proxy.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadTaskImpl2 f70693a;

        c(DownloadTaskImpl2 downloadTaskImpl2) {
            this.f70693a = downloadTaskImpl2;
        }

        /* access modifiers changed from: private */
        public static final Unit c(f fVar, DownloadTaskImpl2 downloadTaskImpl2, DownloadRange downloadRange, DownloadRange downloadRange2, int i11) {
            Integer num;
            Long l11;
            Long l12;
            fVar.removeBreakCallback();
            downloadTaskImpl2.f70686h.remove(fVar);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.v(aVar, "DownloadThread", "beak success, start new thread", false, 4, (Object) null);
            long progress = downloadTaskImpl2.f70681c.getProgress();
            Long l13 = null;
            if (downloadRange != null) {
                num = Integer.valueOf(downloadRange.getRangeId());
            } else {
                num = null;
            }
            if (downloadRange != null) {
                l11 = Long.valueOf(downloadRange.getStart());
            } else {
                l11 = null;
            }
            if (downloadRange != null) {
                l12 = Long.valueOf(downloadRange.getEnd());
            } else {
                l12 = null;
            }
            if (downloadRange != null) {
                l13 = Long.valueOf(downloadRange.getProgress());
            }
            aVar.u("download", StringsKt.n("download&play start new thread, totalProgress = " + progress + "\n                        oldRangeId:" + num + ", start:" + l11 + ", end:" + l12 + ", progress:" + l13 + " \n                        newRangeId:" + downloadRange2.getRangeId() + ", start:" + downloadRange2.getStart() + ", end:" + downloadRange2.getEnd() + ", progress:" + downloadRange2.getProgress() + " \n                    "), true);
            downloadTaskImpl2.y(downloadRange2, i11);
            return Unit.f74408a;
        }

        public void a(String str, int i11, DownloadRange downloadRange, DownloadRange downloadRange2) {
            Intrinsics.h(downloadRange2, "range");
            if (Intrinsics.c(str, this.f70693a.f70681c.getResourceId())) {
                if (downloadRange2.isRangeDownloadSuccess()) {
                    lg.a.f27369a.u("download", "download&play, range download success， do nothing", true);
                } else if (this.f70693a.f70686h.isEmpty()) {
                    a.C0299a.v(lg.a.f27369a, "DownloadThread", "download&play, thread null", false, 4, (Object) null);
                } else {
                    f fVar = (f) this.f70693a.f70686h.get(this.f70693a.f70686h.size() - 1);
                    fVar.pause(new h(fVar, this.f70693a, downloadRange, downloadRange2, i11));
                }
            }
        }
    }

    public DownloadTaskImpl2(c cVar, com.transsnet.downloader.proxy.b bVar, DownloadBean downloadBean, oy.c cVar2, com.transsnet.downloader.core.task.c cVar3) {
        Intrinsics.h(cVar, "downloadResponse");
        Intrinsics.h(bVar, "proxyHelper");
        Intrinsics.h(downloadBean, "downloadBean");
        Intrinsics.h(cVar2, XLogUtil.TAG);
        this.f70679a = cVar;
        this.f70680b = bVar;
        this.f70681c = downloadBean;
        this.f70682d = cVar2;
        this.f70683e = cVar3;
        this.f70684f = cVar2.g();
        c cVar4 = new c(this);
        this.f70691m = cVar4;
        String resourceId = downloadBean.getResourceId();
        bVar.a(resourceId == null ? downloadBean.getUrl() : resourceId, cVar4);
    }

    private final synchronized boolean r() {
        if (this.f70681c.getDownloadRanges().isEmpty()) {
            return false;
        }
        for (DownloadRange isRangeDownloadSuccess : this.f70681c.getDownloadRanges()) {
            if (!isRangeDownloadSuccess.isRangeDownloadSuccess()) {
                return false;
            }
        }
        lg.a.f27369a.c("download", "checkAllThreadStatus success", true);
        return true;
    }

    /* access modifiers changed from: private */
    public final Object s(Continuation continuation) {
        new DownloadFileInfoTask().b(this.f70681c, new b(this));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final lj.n0 t() {
        return (lj.n0) this.f70689k.getValue();
    }

    /* access modifiers changed from: private */
    public final void u() {
        int i11;
        DownloadTaskUtil.f70712a.e(this.f70681c);
        if (this.f70681c.getDownloadHeaderSize() <= 0) {
            DownloadBean downloadBean = this.f70681c;
            downloadBean.setDownloadHeaderSize(DownloadUtil.f2283a.o(downloadBean));
        }
        int i12 = 1;
        lg.a.f27369a.p("download", new String[]{"已有任务 开始下载--多线程, isPreDownload:" + this.f70681c.isPreDownload()}, true);
        int i13 = 2;
        this.f70681c.setStatus(2);
        ArrayList<DownloadRange> arrayList = new ArrayList<>();
        if (!this.f70681c.isDownloadingPlay()) {
            i13 = this.f70682d.f();
        }
        Iterator<DownloadRange> it = this.f70681c.getDownloadRanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                i11 = i12;
                break;
            }
            DownloadRange next = it.next();
            next.setDownloading(false);
            if (!next.isRangeDownloadSuccess()) {
                a.C0299a aVar = lg.a.f27369a;
                int rangeId = next.getRangeId();
                long start = next.getStart();
                long end = next.getEnd();
                long progress = next.getProgress();
                boolean isDownloadingPlay = this.f70681c.isDownloadingPlay();
                StringBuilder sb2 = new StringBuilder();
                Iterator<DownloadRange> it2 = it;
                sb2.append("添加下载分片,rangeId:");
                sb2.append(rangeId);
                sb2.append(", start:");
                sb2.append(start);
                sb2.append(", end:");
                sb2.append(end);
                sb2.append(", progress:");
                sb2.append(progress);
                sb2.append(", dp:");
                sb2.append(isDownloadingPlay);
                sb2.append(" ");
                i11 = 1;
                aVar.p("download", new String[]{sb2.toString()}, true);
                arrayList.add(next);
                if (arrayList.size() >= i13) {
                    break;
                }
                i12 = 1;
                it = it2;
            }
        }
        int i14 = this.f70685g.get() - i11;
        this.f70685g.addAndGet(arrayList.size());
        for (DownloadRange downloadRange : arrayList) {
            lg.a.f27369a.p("download", new String[]{"----多线程下载开始, rangeId:" + downloadRange.getRangeId() + ", curSize:" + i14 + "，status:" + this.f70681c.getStatus()}, true);
            i14++;
            y(downloadRange, i14);
        }
    }

    private final void v(int i11) {
        ArrayList arrayList;
        boolean z10;
        Object obj;
        Iterator it;
        long j11;
        int i12 = i11;
        lg.a.f27369a.c("download", "2---handleNextRangeDownload,name:" + this.f70681c.getName() + ", RangesSize:" + this.f70681c.getDownloadRanges().size(), true);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(this.f70681c.getDownloadRanges());
        long j12 = 0;
        if (this.f70681c.getCurrentOffset() > 0) {
            long currentOffset = this.f70681c.getCurrentOffset();
            Long size = this.f70681c.getSize();
            if (size != null) {
                j11 = size.longValue();
            } else {
                j11 = 0;
            }
            if (currentOffset < j11) {
                j12 = this.f70681c.getCurrentOffset();
            }
        }
        Iterator it2 = arrayList2.iterator();
        boolean z11 = false;
        while (true) {
            if (!it2.hasNext()) {
                arrayList = arrayList2;
                z10 = false;
                break;
            }
            DownloadRange downloadRange = (DownloadRange) it2.next();
            if (!downloadRange.isRangeDownloadSuccess()) {
                a.C0299a aVar = lg.a.f27369a;
                int rangeId = downloadRange.getRangeId();
                boolean isDownloading = downloadRange.isDownloading();
                StringBuilder sb2 = new StringBuilder();
                it = it2;
                sb2.append("2---rangeId:");
                sb2.append(rangeId);
                sb2.append(", isDownloading:");
                sb2.append(isDownloading);
                sb2.append(",currentOffset:");
                sb2.append(j12);
                a.C0299a.f(aVar, "download", sb2.toString(), false, 4, (Object) null);
            } else {
                it = it2;
            }
            if (!downloadRange.isRangeDownloadSuccess() && !downloadRange.isDownloading()) {
                if (downloadRange.getEnd() >= j12) {
                    y(downloadRange, i12);
                    a.C0299a aVar2 = lg.a.f27369a;
                    int rangeId2 = downloadRange.getRangeId();
                    long start = downloadRange.getStart();
                    long end = downloadRange.getEnd();
                    long progress = downloadRange.getProgress();
                    StringBuilder sb3 = new StringBuilder();
                    arrayList = arrayList2;
                    sb3.append("2---执行下一个task~ rangeId:");
                    sb3.append(rangeId2);
                    sb3.append(", start:");
                    sb3.append(start);
                    sb3.append(",range:");
                    sb3.append(end);
                    sb3.append(",progress:");
                    sb3.append(progress);
                    aVar2.c("download", sb3.toString(), true);
                    this.f70685g.getAndIncrement();
                    z10 = true;
                    break;
                }
                it2 = it;
                z11 = true;
            } else {
                i12 = i11;
                arrayList2 = arrayList2;
                it2 = it;
            }
        }
        if (z11 && !z10) {
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it3.next();
                DownloadRange downloadRange2 = (DownloadRange) obj;
                if (!downloadRange2.isRangeDownloadSuccess() && !downloadRange2.isDownloading()) {
                    break;
                }
            }
            DownloadRange downloadRange3 = (DownloadRange) obj;
            if (downloadRange3 != null) {
                lg.a.f27369a.c("download", "2-2---执行下一个task~ rangeId:" + downloadRange3.getRangeId() + ", start:" + downloadRange3.getStart() + ",range:" + downloadRange3.getEnd() + ",progress:" + downloadRange3.getProgress(), true);
                this.f70685g.getAndIncrement();
                y(downloadRange3, i11);
            }
        }
    }

    private final void w(int i11) {
        List<DownloadRange> k11 = DownloadTaskUtil.f70712a.k(i11, this.f70681c);
        a.C0299a aVar = lg.a.f27369a;
        String name = this.f70681c.getName();
        int size = this.f70681c.getDownloadRanges().size();
        int size2 = k11.size();
        aVar.c("download", "1---multithreadingDownload,name:" + name + ", RangesSize:" + size + " 需要启的线程数 =  " + size2, true);
        int i12 = this.f70685g.get() - 1;
        this.f70685g.addAndGet(k11.size());
        for (DownloadRange downloadRange : k11) {
            a.C0299a aVar2 = lg.a.f27369a;
            int rangeId = downloadRange.getRangeId();
            int status = this.f70681c.getStatus();
            a.C0299a.f(aVar2, "download", "----多线程下载开始, rangeId =  " + rangeId + "， index = " + i12 + "，status = " + status, false, 4, (Object) null);
            i12++;
            y(downloadRange, i12);
        }
    }

    /* access modifiers changed from: private */
    public static final lj.n0 x() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).q1();
    }

    /* access modifiers changed from: private */
    public final void y(DownloadRange downloadRange, int i11) {
        long j11;
        long end = downloadRange.getEnd();
        Long size = this.f70681c.getSize();
        if (size != null) {
            j11 = size.longValue();
        } else {
            j11 = 0;
        }
        if (end > j11) {
            a.C0299a aVar = lg.a.f27369a;
            Long size2 = this.f70681c.getSize();
            long start = downloadRange.getStart();
            long end2 = downloadRange.getEnd();
            aVar.i("download", "startDownloadInIO error range ,contentLength:" + size2 + ",range:" + start + "-" + end2, true);
            try {
                Result.Companion companion = Result.Companion;
                Result.m1constructorimpl(Boolean.valueOf(this.f70681c.getDownloadRanges().remove(downloadRange)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            downloadRange.setDownloading(true);
            if (DownloadTaskUtil.f70712a.i()) {
                e eVar = new e(downloadRange, this.f70680b, i11, this.f70679a, this.f70682d, this.f70681c, this);
                this.f70686h.add(eVar);
                t1 unused = k.d(this.f70688j, (CoroutineContext) null, (CoroutineStart) null, new DownloadTaskImpl2$startDownloadInIO$2(eVar, (Continuation<? super DownloadTaskImpl2$startDownloadInIO$2>) null), 3, (Object) null);
                return;
            }
            DownloadRunnable downloadRunnable = new DownloadRunnable(downloadRange, this.f70680b, i11, this.f70679a, this.f70682d, this.f70681c, this);
            this.f70686h.add(downloadRunnable);
            DownloadExecutor.f2176a.b().e(downloadRunnable);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object z(kotlin.coroutines.Continuation r25) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            boolean r2 = r1 instanceof com.transsnet.downloader.core.DownloadTaskImpl2$startFirstDownload$1
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.transsnet.downloader.core.DownloadTaskImpl2$startFirstDownload$1 r2 = (com.transsnet.downloader.core.DownloadTaskImpl2$startFirstDownload$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            com.transsnet.downloader.core.DownloadTaskImpl2$startFirstDownload$1 r2 = new com.transsnet.downloader.core.DownloadTaskImpl2$startFirstDownload$1
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r2.label
            r6 = 1
            if (r4 == 0) goto L_0x003c
            if (r4 != r6) goto L_0x0034
            int r3 = r2.I$0
            java.lang.Object r2 = r2.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.b(r1)
            goto L_0x015e
        L_0x0034:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x003c:
            kotlin.ResultKt.b(r1)
            oy.c r1 = r0.f70682d
            int r1 = r1.f()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            com.transsion.baselib.db.download.DownloadBean r7 = r0.f70681c
            long r7 = r7.getDownloadHeaderSize()
            long r9 = (long) r1
            long r7 = r7 / r9
            kotlin.jvm.internal.Ref$LongRef r9 = new kotlin.jvm.internal.Ref$LongRef
            r9.<init>()
            r10 = -1
            r9.element = r10
            kotlin.jvm.internal.Ref$LongRef r12 = new kotlin.jvm.internal.Ref$LongRef
            r12.<init>()
            r12.element = r10
            com.transsion.baselib.db.download.DownloadBean r10 = r0.f70681c
            java.lang.Long r10 = r10.getSize()
            if (r10 == 0) goto L_0x006f
            long r10 = r10.longValue()
            goto L_0x0071
        L_0x006f:
            r10 = 0
        L_0x0071:
            r15 = 0
        L_0x0072:
            long r5 = r12.element
            r16 = 1
            long r13 = r10 - r16
            int r20 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r20 >= 0) goto L_0x00ec
            int r20 = r15 + 1
            if (r15 >= r1) goto L_0x0086
            r23 = r2
            r15 = r3
            r21 = r7
            goto L_0x008d
        L_0x0086:
            r21 = r7
            long r7 = r0.f70684f
            r23 = r2
            r15 = r3
        L_0x008d:
            long r2 = r9.element
            r18 = 0
            int r2 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r2 >= 0) goto L_0x0098
            r2 = 0
            goto L_0x009a
        L_0x0098:
            long r2 = r5 + r16
        L_0x009a:
            r9.element = r2
            long r2 = r2 + r7
            long r2 = r2 - r16
            r12.element = r2
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 < 0) goto L_0x00a7
            r12.element = r13
        L_0x00a7:
            com.transsion.baselib.db.download.DownloadRange r2 = new com.transsion.baselib.db.download.DownloadRange
            r2.<init>()
            com.transsion.baselib.db.download.DownloadBean r3 = r0.f70681c
            java.lang.String r3 = r3.getResourceId()
            if (r3 == 0) goto L_0x00b9
            int r3 = r3.hashCode()
            goto L_0x00ba
        L_0x00b9:
            r3 = 0
        L_0x00ba:
            r2.setThreadId(r3)
            long r5 = r9.element
            long r7 = r12.element
            long r5 = r5 + r7
            int r3 = androidx.collection.s.a(r5)
            r2.setRangeId(r3)
            com.transsion.baselib.db.download.DownloadBean r3 = r0.f70681c
            java.lang.String r3 = r3.getResourceId()
            r2.setResourceId(r3)
            long r5 = r9.element
            r2.setStart(r5)
            long r5 = r12.element
            r2.setEnd(r5)
            r5 = 0
            r2.setProgress(r5)
            r4.add(r2)
            r3 = r15
            r15 = r20
            r7 = r21
            r2 = r23
            goto L_0x0072
        L_0x00ec:
            r23 = r2
            r15 = r3
            lg.a$a r2 = lg.a.f27369a
            com.transsion.baselib.db.download.DownloadBean r3 = r0.f70681c
            boolean r3 = r3.isPreDownload()
            int r5 = r4.size()
            com.transsion.baselib.db.download.DownloadBean r6 = r0.f70681c
            java.lang.String r6 = r6.getName()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "首次多线程下载, , isPreDownload:"
            r7.append(r8)
            r7.append(r3)
            java.lang.String r3 = ", rangeListSize:"
            r7.append(r3)
            r7.append(r5)
            java.lang.String r3 = "，ThreadSize:"
            r7.append(r3)
            r7.append(r1)
            java.lang.String r3 = ", name:"
            r7.append(r3)
            r7.append(r6)
            java.lang.String r3 = r7.toString()
            java.lang.String[] r3 = new java.lang.String[]{r3}
            java.lang.String r5 = "download"
            r6 = 1
            r2.p(r5, r3, r6)
            com.transsion.baselib.db.download.DownloadBean r2 = r0.f70681c
            r3 = 2
            r2.setStatus(r3)
            com.transsion.baselib.db.download.DownloadBean r2 = r0.f70681c
            java.util.List r2 = r2.getDownloadRanges()
            r2.addAll(r4)
            com.transsnet.downloader.core.task.DownloadTaskUtil r2 = com.transsnet.downloader.core.task.DownloadTaskUtil.f70712a
            com.transsion.baselib.db.download.DownloadBean r3 = r0.f70681c
            java.util.List r3 = r3.getDownloadRanges()
            r5 = r23
            r5.L$0 = r4
            r5.I$0 = r1
            r6 = 1
            r5.label = r6
            java.lang.Object r2 = r2.n(r3, r5)
            r3 = r15
            if (r2 != r3) goto L_0x015c
            return r3
        L_0x015c:
            r3 = r1
            r2 = r4
        L_0x015e:
            int r1 = r2.size()
            if (r1 >= r3) goto L_0x0168
            int r3 = r2.size()
        L_0x0168:
            r1 = 0
            java.util.List r2 = r2.subList(r1, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r5 = r1
        L_0x0174:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L_0x0191
            java.lang.Object r1 = r2.next()
            int r3 = r5 + 1
            if (r5 >= 0) goto L_0x0185
            kotlin.collections.CollectionsKt.u()
        L_0x0185:
            com.transsion.baselib.db.download.DownloadRange r1 = (com.transsion.baselib.db.download.DownloadRange) r1
            r0.y(r1, r5)
            java.util.concurrent.atomic.AtomicInteger r1 = r0.f70685g
            r1.getAndIncrement()
            r5 = r3
            goto L_0x0174
        L_0x0191:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.DownloadTaskImpl2.z(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void a(f fVar, int i11, DownloadRange downloadRange) {
        int i12;
        Intrinsics.h(fVar, "runnable");
        Intrinsics.h(downloadRange, "curRange");
        if (this.f70685g.get() > 0) {
            i12 = this.f70685g.decrementAndGet();
        } else {
            i12 = 0;
        }
        downloadRange.setDownloading(false);
        boolean remove = this.f70686h.remove(fVar);
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "download", "reDownload，result =" + remove, false, 4, (Object) null);
        if (i12 <= 0) {
            aVar.p("download", new String[]{"重新下载所有线程已经暂停，开始执行新下载"}, true);
            t1 unused = k.d(this.f70688j, (CoroutineContext) null, (CoroutineStart) null, new DownloadTaskImpl2$reDownload$1(this, (Continuation<? super DownloadTaskImpl2$reDownload$1>) null), 3, (Object) null);
        }
    }

    public DownloadBean b() {
        return this.f70681c;
    }

    public void c(f fVar, int i11, DownloadRange downloadRange) {
        d.a.a(this, fVar, i11, downloadRange);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0067, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void d() {
        /*
            r6 = this;
            monitor-enter(r6)
            com.transsion.baselib.db.download.DownloadBean r0 = r6.f70681c     // Catch:{ all -> 0x0017 }
            int r0 = r0.getStatus()     // Catch:{ all -> 0x0017 }
            r1 = 1
            if (r0 == r1) goto L_0x0019
            r1 = 2
            if (r0 == r1) goto L_0x0019
            java.util.concurrent.atomic.AtomicInteger r1 = r6.f70690l     // Catch:{ all -> 0x0017 }
            int r1 = r1.get()     // Catch:{ all -> 0x0017 }
            if (r1 != r0) goto L_0x0019
            monitor-exit(r6)
            return
        L_0x0017:
            r0 = move-exception
            goto L_0x0068
        L_0x0019:
            java.util.concurrent.atomic.AtomicInteger r1 = r6.f70690l     // Catch:{ all -> 0x0017 }
            r1.set(r0)     // Catch:{ all -> 0x0017 }
            long r0 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0017 }
            java.util.concurrent.atomic.AtomicLong r2 = r6.f70687i     // Catch:{ all -> 0x0017 }
            long r2 = r2.get()     // Catch:{ all -> 0x0017 }
            long r2 = r0 - r2
            r4 = 1000(0x3e8, double:4.94E-321)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0066
            com.transsnet.downloader.core.task.DownloadTaskUtil r2 = com.transsnet.downloader.core.task.DownloadTaskUtil.f70712a     // Catch:{ all -> 0x0017 }
            com.transsion.baselib.db.download.DownloadBean r3 = r6.f70681c     // Catch:{ all -> 0x0017 }
            com.transsnet.downloader.core.task.c r4 = r6.f70683e     // Catch:{ all -> 0x0017 }
            long r2 = r2.f(r3, r6, r4)     // Catch:{ all -> 0x0017 }
            com.transsion.baselib.db.download.DownloadBean r4 = r6.f70681c     // Catch:{ all -> 0x0017 }
            java.lang.Long r4 = r4.getSize()     // Catch:{ all -> 0x0017 }
            if (r4 == 0) goto L_0x0047
            long r4 = r4.longValue()     // Catch:{ all -> 0x0017 }
            goto L_0x0049
        L_0x0047:
            r4 = 1
        L_0x0049:
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0051
            r6.e()     // Catch:{ all -> 0x0017 }
            goto L_0x0066
        L_0x0051:
            com.transsion.baselib.db.download.DownloadBean r2 = r6.f70681c     // Catch:{ all -> 0x0017 }
            java.lang.Long r3 = java.lang.Long.valueOf(r0)     // Catch:{ all -> 0x0017 }
            r2.setUpdateTimeStamp(r3)     // Catch:{ all -> 0x0017 }
            com.transsnet.downloader.core.c r2 = r6.f70679a     // Catch:{ all -> 0x0017 }
            com.transsion.baselib.db.download.DownloadBean r3 = r6.f70681c     // Catch:{ all -> 0x0017 }
            r2.a(r3)     // Catch:{ all -> 0x0017 }
            java.util.concurrent.atomic.AtomicLong r2 = r6.f70687i     // Catch:{ all -> 0x0017 }
            r2.set(r0)     // Catch:{ all -> 0x0017 }
        L_0x0066:
            monitor-exit(r6)
            return
        L_0x0068:
            monitor-exit(r6)     // Catch:{ all -> 0x0017 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.DownloadTaskImpl2.d():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00ac, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0135, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void e() {
        /*
            r11 = this;
            monitor-enter(r11)
            com.transsnet.downloader.core.task.DownloadTaskUtil r0 = com.transsnet.downloader.core.task.DownloadTaskUtil.f70712a     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70681c     // Catch:{ all -> 0x0021 }
            com.transsnet.downloader.core.task.c r2 = r11.f70683e     // Catch:{ all -> 0x0021 }
            r0.f(r1, r11, r2)     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70681c     // Catch:{ all -> 0x0021 }
            int r0 = r0.getStatus()     // Catch:{ all -> 0x0021 }
            r1 = 5
            if (r0 != r1) goto L_0x0024
            lg.a$a r2 = lg.a.f27369a     // Catch:{ all -> 0x0021 }
            java.lang.String r3 = "download"
            java.lang.String r4 = "--------onDownloadSuccess---相同状态，无需重复回调-"
            r6 = 4
            r7 = 0
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0021 }
            monitor-exit(r11)
            return
        L_0x0021:
            r0 = move-exception
            goto L_0x0136
        L_0x0024:
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70681c     // Catch:{ all -> 0x0021 }
            long r2 = r0.getProgress()     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70681c     // Catch:{ all -> 0x0021 }
            java.lang.Long r0 = r0.getSize()     // Catch:{ all -> 0x0021 }
            if (r0 == 0) goto L_0x0037
            long r4 = r0.longValue()     // Catch:{ all -> 0x0021 }
            goto L_0x0039
        L_0x0037:
            r4 = 1
        L_0x0039:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x0043
            boolean r0 = r11.r()     // Catch:{ all -> 0x0021 }
            if (r0 == 0) goto L_0x0134
        L_0x0043:
            com.transsnet.downloader.util.DownloadUtil r0 = com.transsnet.downloader.util.DownloadUtil.f2283a     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r2 = r11.f70681c     // Catch:{ all -> 0x0021 }
            boolean r2 = r0.i(r2)     // Catch:{ all -> 0x0021 }
            r3 = 1
            if (r2 == 0) goto L_0x00ad
            ry.e$a r1 = ry.e.f77029c     // Catch:{ all -> 0x0021 }
            ry.e r1 = r1.a()     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r2 = r11.f70681c     // Catch:{ all -> 0x0021 }
            r4 = 0
            r1.k(r2, r4)     // Catch:{ all -> 0x0021 }
            lg.a$a r5 = lg.a.f27369a     // Catch:{ all -> 0x0021 }
            java.lang.String r1 = "download"
            com.transsion.baselib.db.download.DownloadBean r2 = r11.f70681c     // Catch:{ all -> 0x0021 }
            long r6 = r2.getProgress()     // Catch:{ all -> 0x0021 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0021 }
            r2.<init>()     // Catch:{ all -> 0x0021 }
            java.lang.String r4 = "onDownloadSuccess, 资源有问题，需要重新下载，  progress = "
            r2.append(r4)     // Catch:{ all -> 0x0021 }
            r2.append(r6)     // Catch:{ all -> 0x0021 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0021 }
            r5.c(r1, r2, r3)     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70681c     // Catch:{ all -> 0x0021 }
            r2 = 0
            r1.setStatus(r2)     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70681c     // Catch:{ all -> 0x0021 }
            r0.H(r1)     // Catch:{ all -> 0x0021 }
            java.lang.String r6 = "ReDownload"
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70681c     // Catch:{ all -> 0x0021 }
            long r0 = r0.getProgress()     // Catch:{ all -> 0x0021 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0021 }
            r2.<init>()     // Catch:{ all -> 0x0021 }
            java.lang.String r3 = "resetProgress， progress = "
            r2.append(r3)     // Catch:{ all -> 0x0021 }
            r2.append(r0)     // Catch:{ all -> 0x0021 }
            java.lang.String r7 = r2.toString()     // Catch:{ all -> 0x0021 }
            r9 = 4
            r10 = 0
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0021 }
            com.transsnet.downloader.core.task.c r0 = r11.f70683e     // Catch:{ all -> 0x0021 }
            if (r0 == 0) goto L_0x00ab
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70681c     // Catch:{ all -> 0x0021 }
            r0.g(r1)     // Catch:{ all -> 0x0021 }
        L_0x00ab:
            monitor-exit(r11)
            return
        L_0x00ad:
            lg.a$a r0 = lg.a.f27369a     // Catch:{ all -> 0x0021 }
            java.lang.String r2 = "download"
            com.transsion.baselib.db.download.DownloadBean r4 = r11.f70681c     // Catch:{ all -> 0x0021 }
            java.lang.String r4 = r4.getSubjectId()     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r5 = r11.f70681c     // Catch:{ all -> 0x0021 }
            java.lang.String r5 = r5.getResourceId()     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r6 = r11.f70681c     // Catch:{ all -> 0x0021 }
            java.lang.Long r6 = r6.getSize()     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r7 = r11.f70681c     // Catch:{ all -> 0x0021 }
            long r7 = r7.getProgress()     // Catch:{ all -> 0x0021 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0021 }
            r9.<init>()     // Catch:{ all -> 0x0021 }
            java.lang.String r10 = "------------------------------onDownloadSuccess subjectId="
            r9.append(r10)     // Catch:{ all -> 0x0021 }
            r9.append(r4)     // Catch:{ all -> 0x0021 }
            java.lang.String r4 = ",resourceId="
            r9.append(r4)     // Catch:{ all -> 0x0021 }
            r9.append(r5)     // Catch:{ all -> 0x0021 }
            java.lang.String r4 = ", size:"
            r9.append(r4)     // Catch:{ all -> 0x0021 }
            r9.append(r6)     // Catch:{ all -> 0x0021 }
            java.lang.String r4 = ", progress:"
            r9.append(r4)     // Catch:{ all -> 0x0021 }
            r9.append(r7)     // Catch:{ all -> 0x0021 }
            java.lang.String r4 = "------------------------------"
            r9.append(r4)     // Catch:{ all -> 0x0021 }
            java.lang.String r4 = r9.toString()     // Catch:{ all -> 0x0021 }
            r0.c(r2, r4, r3)     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70681c     // Catch:{ all -> 0x0021 }
            r0.setStatus(r1)     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70681c     // Catch:{ all -> 0x0021 }
            r0.setReportStatus(r1)     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70681c     // Catch:{ all -> 0x0021 }
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0021 }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x0021 }
            r0.setUpdateTimeStamp(r1)     // Catch:{ all -> 0x0021 }
            com.transsnet.downloader.core.c r0 = r11.f70679a     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70681c     // Catch:{ all -> 0x0021 }
            r0.a(r1)     // Catch:{ all -> 0x0021 }
            com.transsnet.downloader.core.task.c r0 = r11.f70683e     // Catch:{ all -> 0x0021 }
            if (r0 == 0) goto L_0x0121
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70681c     // Catch:{ all -> 0x0021 }
            r0.b(r1)     // Catch:{ all -> 0x0021 }
        L_0x0121:
            com.transsnet.downloader.proxy.b r0 = r11.f70680b     // Catch:{ all -> 0x0021 }
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70681c     // Catch:{ all -> 0x0021 }
            java.lang.String r1 = r1.getResourceId()     // Catch:{ all -> 0x0021 }
            if (r1 != 0) goto L_0x0131
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70681c     // Catch:{ all -> 0x0021 }
            java.lang.String r1 = r1.getUrl()     // Catch:{ all -> 0x0021 }
        L_0x0131:
            r0.i(r1)     // Catch:{ all -> 0x0021 }
        L_0x0134:
            monitor-exit(r11)
            return
        L_0x0136:
            monitor-exit(r11)     // Catch:{ all -> 0x0021 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.DownloadTaskImpl2.e():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0185, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void f(com.transsnet.downloader.core.thread.f r13, int r14, com.transsion.baselib.db.download.DownloadRange r15) {
        /*
            r12 = this;
            monitor-enter(r12)
            java.lang.String r0 = "runnable"
            kotlin.jvm.internal.Intrinsics.h(r13, r0)     // Catch:{ all -> 0x008e }
            java.lang.String r0 = "curRange"
            kotlin.jvm.internal.Intrinsics.h(r15, r0)     // Catch:{ all -> 0x008e }
            com.transsnet.downloader.core.task.DownloadTaskUtil r0 = com.transsnet.downloader.core.task.DownloadTaskUtil.f70712a     // Catch:{ all -> 0x008e }
            com.transsion.baselib.db.download.DownloadBean r1 = r12.f70681c     // Catch:{ all -> 0x008e }
            com.transsnet.downloader.core.task.c r2 = r12.f70683e     // Catch:{ all -> 0x008e }
            long r0 = r0.f(r1, r12, r2)     // Catch:{ all -> 0x008e }
            r2 = 0
            r15.setDownloading(r2)     // Catch:{ all -> 0x008e }
            lg.a$a r3 = lg.a.f27369a     // Catch:{ all -> 0x008e }
            java.lang.String r4 = "download"
            com.transsion.baselib.db.download.DownloadBean r5 = r12.f70681c     // Catch:{ all -> 0x008e }
            java.lang.String r5 = r5.getTitleName()     // Catch:{ all -> 0x008e }
            java.lang.Thread r6 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x008e }
            java.lang.String r6 = r6.getName()     // Catch:{ all -> 0x008e }
            int r15 = r15.getRangeId()     // Catch:{ all -> 0x008e }
            com.transsion.baselib.db.download.DownloadBean r7 = r12.f70681c     // Catch:{ all -> 0x008e }
            java.lang.String r7 = r7.getResourceId()     // Catch:{ all -> 0x008e }
            com.transsion.baselib.db.download.DownloadBean r8 = r12.f70681c     // Catch:{ all -> 0x008e }
            int r8 = r8.getStatus()     // Catch:{ all -> 0x008e }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x008e }
            r9.<init>()     // Catch:{ all -> 0x008e }
            java.lang.String r10 = "======onRangeSuccess, name:"
            r9.append(r10)     // Catch:{ all -> 0x008e }
            r9.append(r5)     // Catch:{ all -> 0x008e }
            java.lang.String r5 = ",thread = "
            r9.append(r5)     // Catch:{ all -> 0x008e }
            r9.append(r6)     // Catch:{ all -> 0x008e }
            java.lang.String r5 = ",rangeId = "
            r9.append(r5)     // Catch:{ all -> 0x008e }
            r9.append(r15)     // Catch:{ all -> 0x008e }
            java.lang.String r15 = ",progress = "
            r9.append(r15)     // Catch:{ all -> 0x008e }
            r9.append(r0)     // Catch:{ all -> 0x008e }
            java.lang.String r15 = ", resourceId="
            r9.append(r15)     // Catch:{ all -> 0x008e }
            r9.append(r7)     // Catch:{ all -> 0x008e }
            java.lang.String r15 = ",status:"
            r9.append(r15)     // Catch:{ all -> 0x008e }
            r9.append(r8)     // Catch:{ all -> 0x008e }
            java.lang.String r15 = "}"
            r9.append(r15)     // Catch:{ all -> 0x008e }
            java.lang.String r15 = r9.toString()     // Catch:{ all -> 0x008e }
            r5 = 1
            r3.u(r4, r15, r5)     // Catch:{ all -> 0x008e }
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x008e }
            com.transsion.baselib.db.download.DownloadBean r15 = r12.f70681c     // Catch:{ all -> 0x008e }
            java.lang.Long r15 = r15.getSize()     // Catch:{ all -> 0x008e }
            if (r15 == 0) goto L_0x0091
            long r8 = r15.longValue()     // Catch:{ all -> 0x008e }
            goto L_0x0093
        L_0x008e:
            r13 = move-exception
            goto L_0x0186
        L_0x0091:
            r8 = 1
        L_0x0093:
            int r15 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r15 <= 0) goto L_0x009c
            r12.e()     // Catch:{ all -> 0x008e }
            monitor-exit(r12)
            return
        L_0x009c:
            com.transsion.baselib.db.download.DownloadBean r15 = r12.f70681c     // Catch:{ all -> 0x008e }
            java.lang.Long r4 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x008e }
            r15.setUpdateTimeStamp(r4)     // Catch:{ all -> 0x008e }
            java.util.concurrent.atomic.AtomicLong r15 = r12.f70687i     // Catch:{ all -> 0x008e }
            long r8 = r15.get()     // Catch:{ all -> 0x008e }
            long r8 = r6 - r8
            r10 = 1000(0x3e8, double:4.94E-321)
            int r15 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r15 <= 0) goto L_0x00bf
            com.transsnet.downloader.core.c r15 = r12.f70679a     // Catch:{ all -> 0x008e }
            com.transsion.baselib.db.download.DownloadBean r4 = r12.f70681c     // Catch:{ all -> 0x008e }
            r15.a(r4)     // Catch:{ all -> 0x008e }
            java.util.concurrent.atomic.AtomicLong r15 = r12.f70687i     // Catch:{ all -> 0x008e }
            r15.set(r6)     // Catch:{ all -> 0x008e }
        L_0x00bf:
            java.util.concurrent.atomic.AtomicInteger r15 = r12.f70685g     // Catch:{ all -> 0x008e }
            int r15 = r15.get()     // Catch:{ all -> 0x008e }
            if (r15 <= 0) goto L_0x00ce
            java.util.concurrent.atomic.AtomicInteger r15 = r12.f70685g     // Catch:{ all -> 0x008e }
            int r15 = r15.decrementAndGet()     // Catch:{ all -> 0x008e }
            goto L_0x00cf
        L_0x00ce:
            r15 = r2
        L_0x00cf:
            java.util.List r4 = r12.f70686h     // Catch:{ all -> 0x008e }
            r4.remove(r13)     // Catch:{ all -> 0x008e }
            com.transsion.baselib.db.download.DownloadBean r13 = r12.f70681c     // Catch:{ all -> 0x008e }
            long r6 = r13.getDownloadHeaderSize()     // Catch:{ all -> 0x008e }
            int r13 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r13 >= 0) goto L_0x00fc
            if (r15 <= 0) goto L_0x00fc
            java.lang.String r13 = "download"
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x008e }
            r14.<init>()     // Catch:{ all -> 0x008e }
            java.lang.String r15 = "=======onRangeSuccess header not success, wait, downloadProgress = "
            r14.append(r15)     // Catch:{ all -> 0x008e }
            r14.append(r0)     // Catch:{ all -> 0x008e }
            java.lang.String r14 = r14.toString()     // Catch:{ all -> 0x008e }
            java.lang.String[] r14 = new java.lang.String[]{r14}     // Catch:{ all -> 0x008e }
            r3.p(r13, r14, r5)     // Catch:{ all -> 0x008e }
            monitor-exit(r12)
            return
        L_0x00fc:
            oy.c r13 = r12.f70682d     // Catch:{ all -> 0x008e }
            int r13 = r13.f()     // Catch:{ all -> 0x008e }
            if (r15 >= r13) goto L_0x010c
            oy.c r13 = r12.f70682d     // Catch:{ all -> 0x008e }
            int r13 = r13.f()     // Catch:{ all -> 0x008e }
            int r2 = r13 - r15
        L_0x010c:
            java.lang.String r13 = "download"
            oy.c r0 = r12.f70682d     // Catch:{ all -> 0x008e }
            int r0 = r0.f()     // Catch:{ all -> 0x008e }
            java.util.List r1 = r12.f70686h     // Catch:{ all -> 0x008e }
            int r1 = r1.size()     // Catch:{ all -> 0x008e }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x008e }
            r4.<init>()     // Catch:{ all -> 0x008e }
            java.lang.String r6 = "allSize:"
            r4.append(r6)     // Catch:{ all -> 0x008e }
            r4.append(r0)     // Catch:{ all -> 0x008e }
            java.lang.String r0 = ",curThreadSize: "
            r4.append(r0)     // Catch:{ all -> 0x008e }
            r4.append(r15)     // Catch:{ all -> 0x008e }
            java.lang.String r0 = ", threadCount："
            r4.append(r0)     // Catch:{ all -> 0x008e }
            r4.append(r1)     // Catch:{ all -> 0x008e }
            java.lang.String r0 = ",newThreadCount = "
            r4.append(r0)     // Catch:{ all -> 0x008e }
            r4.append(r2)     // Catch:{ all -> 0x008e }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x008e }
            r3.c(r13, r0, r5)     // Catch:{ all -> 0x008e }
            if (r2 <= r5) goto L_0x0154
            com.transsion.baselib.db.download.DownloadBean r13 = r12.f70681c     // Catch:{ all -> 0x008e }
            boolean r13 = r13.isDownloadingPlay()     // Catch:{ all -> 0x008e }
            if (r13 != 0) goto L_0x0154
            r12.w(r2)     // Catch:{ all -> 0x008e }
            goto L_0x0184
        L_0x0154:
            com.transsion.baselib.db.download.DownloadBean r13 = r12.f70681c     // Catch:{ all -> 0x008e }
            boolean r13 = r13.isDownloadingPlay()     // Catch:{ all -> 0x008e }
            if (r13 == 0) goto L_0x0181
            r13 = 2
            if (r15 < r13) goto L_0x0181
            java.lang.String r13 = "download"
            com.transsion.baselib.db.download.DownloadBean r14 = r12.f70681c     // Catch:{ all -> 0x008e }
            java.lang.String r14 = r14.getResourceId()     // Catch:{ all -> 0x008e }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x008e }
            r15.<init>()     // Catch:{ all -> 0x008e }
            java.lang.String r0 = "resourceId="
            r15.append(r0)     // Catch:{ all -> 0x008e }
            r15.append(r14)     // Catch:{ all -> 0x008e }
            java.lang.String r14 = " 当前边下边播 还是多线程，移除该线程，等待最后还有2个线程下载"
            r15.append(r14)     // Catch:{ all -> 0x008e }
            java.lang.String r14 = r15.toString()     // Catch:{ all -> 0x008e }
            r3.c(r13, r14, r5)     // Catch:{ all -> 0x008e }
            goto L_0x0184
        L_0x0181:
            r12.v(r14)     // Catch:{ all -> 0x008e }
        L_0x0184:
            monitor-exit(r12)
            return
        L_0x0186:
            monitor-exit(r12)     // Catch:{ all -> 0x008e }
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.DownloadTaskImpl2.f(com.transsnet.downloader.core.thread.f, int, com.transsion.baselib.db.download.DownloadRange):void");
    }

    public void start() {
        if (!m.f34545a.e()) {
            this.f70679a.b(this.f70681c, new DownloadException(9, DownloadException.EXCEPTION_MESSAGE_NO_NET));
            return;
        }
        DownloadUtil downloadUtil = DownloadUtil.f2283a;
        if (downloadUtil.i(this.f70681c)) {
            ry.e.f77029c.a().k(this.f70681c, (Function0) null);
            lg.a.f27369a.p("download", new String[]{"startDownload, 资源有问题，需要从头下载"}, true);
            downloadUtil.H(this.f70681c);
        }
        this.f70681c.setRestartDownloadCount(0);
        if (r()) {
            e();
            return;
        }
        this.f70681c.setStatus(2);
        if (this.f70681c.getDownloadRanges().isEmpty()) {
            t1 unused = k.d(this.f70688j, (CoroutineContext) null, (CoroutineStart) null, new DownloadTaskImpl2$start$1(this, (Continuation<? super DownloadTaskImpl2$start$1>) null), 3, (Object) null);
        } else {
            t1 unused2 = k.d(this.f70688j, (CoroutineContext) null, (CoroutineStart) null, new DownloadTaskImpl2$start$2(this, (Continuation<? super DownloadTaskImpl2$start$2>) null), 3, (Object) null);
        }
    }
}
