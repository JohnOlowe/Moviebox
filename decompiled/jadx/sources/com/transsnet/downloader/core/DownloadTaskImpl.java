package com.transsnet.downloader.core;

import android.app.Application;
import androidx.collection.s;
import com.blankj.utilcode.util.Utils;
import com.cloud.config.utils.XLogUtil;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.task.DownloadFileInfoTask;
import com.transsnet.downloader.core.thread.DownloadExecutor;
import com.transsnet.downloader.core.thread.DownloadRunnable;
import com.transsnet.downloader.core.thread.d;
import com.transsnet.downloader.core.thread.f;
import com.transsnet.downloader.util.DownloadUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lj.n0;
import nh.m;
import oy.c;
import ry.e;

/* compiled from: source */
public final class DownloadTaskImpl implements com.transsnet.downloader.core.task.b, d {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final c f70660a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final com.transsnet.downloader.proxy.b f70661b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final DownloadBean f70662c;

    /* renamed from: d  reason: collision with root package name */
    private final c f70663d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final List f70664e;

    /* renamed from: f  reason: collision with root package name */
    private final com.transsnet.downloader.core.task.c f70665f;

    /* renamed from: g  reason: collision with root package name */
    private long f70666g = System.currentTimeMillis();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public n0 f70667h;

    /* renamed from: i  reason: collision with root package name */
    private final com.transsnet.downloader.proxy.c f70668i;

    /* renamed from: j  reason: collision with root package name */
    private AtomicInteger f70669j = new AtomicInteger(0);

    /* renamed from: k  reason: collision with root package name */
    private kotlinx.coroutines.n0 f70670k = o0.a(y0.b());
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final String f70671l = "DownloadThread_TaskImpl";

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f70672m = LazyKt.b(new e());

    /* renamed from: n  reason: collision with root package name */
    private final AtomicInteger f70673n = new AtomicInteger(0);

    /* compiled from: source */
    public static final class a implements com.transsnet.downloader.proxy.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadBean f70674a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ DownloadTaskImpl f70675b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f70676c;

        a(DownloadBean downloadBean, DownloadTaskImpl downloadTaskImpl, c cVar) {
            this.f70674a = downloadBean;
            this.f70675b = downloadTaskImpl;
            this.f70676c = cVar;
        }

        /* access modifiers changed from: private */
        public static final Unit c(f fVar, DownloadTaskImpl downloadTaskImpl, DownloadRange downloadRange, int i11, c cVar, DownloadBean downloadBean, DownloadRange downloadRange2) {
            Integer num;
            Long l11;
            fVar.removeBreakCallback();
            f fVar2 = fVar;
            ((ArrayList) downloadTaskImpl.f70664e).remove(fVar);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.v(aVar, "DownloadThread", "beak success, start new thread", false, 4, (Object) null);
            DownloadRange downloadRange3 = downloadRange;
            downloadRange.setDownloading(true);
            DownloadRunnable downloadRunnable = new DownloadRunnable(downloadRange, downloadTaskImpl.f70661b, i11, downloadTaskImpl.f70660a, cVar, downloadBean, downloadTaskImpl);
            ((ArrayList) downloadTaskImpl.f70664e).add(downloadRunnable);
            Long l12 = null;
            if (downloadRange2 != null) {
                num = Integer.valueOf(downloadRange2.getRangeId());
            } else {
                num = null;
            }
            if (downloadRange2 != null) {
                l11 = Long.valueOf(downloadRange2.getStart());
            } else {
                l11 = null;
            }
            if (downloadRange2 != null) {
                l12 = Long.valueOf(downloadRange2.getEnd());
            }
            aVar.u("download", "download&play start new thread,oldRangeId:" + num + ",start:" + l11 + ",end:" + l12 + ", rangeId: " + downloadRange.getRangeId() + ", start:" + downloadRange.getStart() + ",end:" + downloadRange.getEnd(), true);
            DownloadExecutor.f2176a.b().e(downloadRunnable);
            return Unit.f74408a;
        }

        public void a(String str, int i11, DownloadRange downloadRange, DownloadRange downloadRange2) {
            Intrinsics.h(downloadRange2, "range");
            if (Intrinsics.c(str, this.f70674a.getResourceId()) && !downloadRange2.isRangeDownloadSuccess() && !((ArrayList) this.f70675b.f70664e).isEmpty()) {
                Object obj = ((ArrayList) this.f70675b.f70664e).get(((ArrayList) this.f70675b.f70664e).size() - 1);
                Intrinsics.g(obj, "get(...)");
                f fVar = (f) obj;
                fVar.pause(new f(fVar, this.f70675b, downloadRange2, i11, this.f70676c, this.f70674a, downloadRange));
            }
        }
    }

    /* compiled from: source */
    public static final class b implements com.transsnet.downloader.core.task.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadTaskImpl f70677a;

        b(DownloadTaskImpl downloadTaskImpl) {
            this.f70677a = downloadTaskImpl;
        }

        public Object a(boolean z10, long j11, Continuation continuation) {
            this.f70677a.D();
            return Unit.f74408a;
        }
    }

    public DownloadTaskImpl(c cVar, com.transsnet.downloader.proxy.b bVar, DownloadBean downloadBean, c cVar2, com.transsnet.downloader.core.task.c cVar3) {
        Intrinsics.h(cVar, "downloadResponse");
        Intrinsics.h(bVar, "proxyHelper");
        Intrinsics.h(downloadBean, "downloadInfo");
        Intrinsics.h(cVar2, XLogUtil.TAG);
        this.f70660a = cVar;
        this.f70661b = bVar;
        this.f70662c = downloadBean;
        this.f70663d = cVar2;
        this.f70665f = cVar3;
        this.f70664e = new ArrayList();
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        this.f70667h = g1Var.b(a11).q1();
        a aVar = new a(downloadBean, this, cVar2);
        this.f70668i = aVar;
        String resourceId = downloadBean.getResourceId();
        bVar.a(resourceId == null ? downloadBean.getUrl() : resourceId, aVar);
    }

    private final void A(int i11) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, this.f70671l, "1---multithreadingDownload", false, 4, (Object) null);
        List<DownloadRange> v11 = v(i11, (List) null);
        int size = v11.size();
        aVar.c("download", "执行多线程下载, 需要启的线程数 =  " + size, true);
        int i12 = this.f70669j.get() - 1;
        this.f70669j.addAndGet(v11.size());
        for (DownloadRange downloadRange : v11) {
            int i13 = i12 + 1;
            DownloadRunnable downloadRunnable = new DownloadRunnable(downloadRange, this.f70661b, i13, this.f70660a, this.f70663d, this.f70662c, this);
            a.C0299a aVar2 = lg.a.f27369a;
            String str = this.f70671l;
            int rangeId = downloadRange.getRangeId();
            int status = this.f70662c.getStatus();
            a.C0299a.f(aVar2, str, "----多线程下载开始, rangeId =  " + rangeId + "， index = " + i13 + "，status = " + status, false, 4, (Object) null);
            downloadRange.setDownloading(true);
            this.f70664e.add(downloadRunnable);
            DownloadExecutor.f2176a.b().e(downloadRunnable);
            i12 = i13;
        }
    }

    /* access modifiers changed from: private */
    public static final n0 B() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).q1();
    }

    private final void C(int i11) {
        ArrayList<DownloadRange> arrayList = new ArrayList<>();
        arrayList.addAll(this.f70662c.getDownloadRanges());
        for (DownloadRange downloadRange : arrayList) {
            if (!downloadRange.isDownloading() && !downloadRange.isRangeDownloadSuccess()) {
                downloadRange.setDownloading(true);
                DownloadRunnable downloadRunnable = new DownloadRunnable(downloadRange, this.f70661b, i11, this.f70660a, this.f70663d, this.f70662c, this);
                a.C0299a aVar = lg.a.f27369a;
                int rangeId = downloadRange.getRangeId();
                long start = downloadRange.getStart();
                long end = downloadRange.getEnd();
                long progress = downloadRange.getProgress();
                aVar.c("download", "singleThread------onRangeSuccess , start new range~ rangeId = " + rangeId + ", range.start = " + start + ",range.end = " + end + ",progress = " + progress, true);
                this.f70664e.add(downloadRunnable);
                DownloadExecutor.f2176a.b().e(downloadRunnable);
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public final void D() {
        long j11;
        boolean z10;
        int i11;
        long j12;
        long j13;
        long j14;
        int i12;
        long j15;
        int i13;
        long g11 = this.f70663d.g();
        Long size = this.f70662c.getSize();
        if (size != null) {
            j11 = size.longValue();
        } else {
            j11 = 0;
        }
        if (g11 < j11) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f70662c.setStatus(2);
        this.f70660a.a(this.f70662c);
        this.f70662c.setSupportRanges(z10);
        int f11 = this.f70663d.f();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("isSupportRanges ");
        sb2.append(z10);
        sb2.append(" config.eachDownloadThread ");
        sb2.append(f11);
        com.transsnet.downloader.core.task.c cVar = this.f70665f;
        if (cVar != null) {
            cVar.c(this.f70662c, true);
        }
        if (z10) {
            long downloadHeaderSize = this.f70662c.getDownloadHeaderSize();
            int f12 = this.f70663d.f();
            long j16 = downloadHeaderSize / ((long) f12);
            int i14 = 0;
            while (i14 < f12) {
                long j17 = ((long) i14) * j16;
                if (i14 == f12 - 1) {
                    j15 = downloadHeaderSize - 1;
                } else {
                    j15 = (j17 + j16) - 1;
                }
                DownloadRange downloadRange = new DownloadRange();
                String resourceId = this.f70662c.getResourceId();
                if (resourceId != null) {
                    i13 = resourceId.hashCode();
                } else {
                    i13 = 0;
                }
                downloadRange.setThreadId(i13);
                downloadRange.setRangeId(s.a(j17 + j15));
                downloadRange.setResourceId(this.f70662c.getResourceId());
                downloadRange.setStart(j17);
                downloadRange.setEnd(j15);
                downloadRange.setDownloading(true);
                this.f70662c.getDownloadRanges().add(downloadRange);
                com.transsnet.downloader.proxy.b bVar = this.f70661b;
                c cVar2 = this.f70660a;
                DownloadRunnable downloadRunnable = r0;
                c cVar3 = this.f70663d;
                DownloadRunnable downloadRunnable2 = new DownloadRunnable(downloadRange, bVar, i14, cVar2, cVar3, this.f70662c, this);
                DownloadExecutor.f2176a.b().e(downloadRunnable);
                this.f70664e.add(downloadRunnable);
                this.f70669j.getAndIncrement();
                i14++;
                f12 = f12;
            }
            Long size2 = this.f70662c.getSize();
            if (size2 != null) {
                j14 = size2.longValue();
            } else {
                j14 = 1;
            }
            long j18 = j14 - 1;
            DownloadRange downloadRange2 = new DownloadRange();
            String resourceId2 = this.f70662c.getResourceId();
            if (resourceId2 != null) {
                i12 = resourceId2.hashCode();
            } else {
                i12 = 0;
            }
            downloadRange2.setThreadId(i12);
            downloadRange2.setRangeId(s.a(downloadHeaderSize + j18));
            downloadRange2.setResourceId(this.f70662c.getResourceId());
            downloadRange2.setStart(downloadHeaderSize);
            downloadRange2.setEnd(j18);
            this.f70662c.getDownloadRanges().add(downloadRange2);
            lg.a.f27369a.p("download", new String[]{"首次多线程下载,  allSize= " + this.f70663d.f() + "，curThreadSize = " + this.f70669j + ", curThreadListSize = " + this.f70664e.size()}, true);
        } else {
            DownloadRange downloadRange3 = new DownloadRange();
            String resourceId3 = this.f70662c.getResourceId();
            if (resourceId3 != null) {
                i11 = resourceId3.hashCode();
            } else {
                i11 = 0;
            }
            downloadRange3.setThreadId(i11);
            Long size3 = this.f70662c.getSize();
            if (size3 != null) {
                j12 = size3.longValue();
            } else {
                j12 = 1;
            }
            downloadRange3.setRangeId(s.a(j12));
            downloadRange3.setResourceId(this.f70662c.getResourceId());
            downloadRange3.setStart(0);
            Long size4 = this.f70662c.getSize();
            if (size4 != null) {
                j13 = size4.longValue();
            } else {
                j13 = 1;
            }
            downloadRange3.setEnd(j13 - 1);
            this.f70662c.getDownloadRanges().add(downloadRange3);
            DownloadRunnable downloadRunnable3 = new DownloadRunnable(downloadRange3, this.f70661b, 0, this.f70660a, this.f70663d, this.f70662c, this);
            downloadRange3.setDownloading(true);
            DownloadExecutor.f2176a.b().e(downloadRunnable3);
            this.f70664e.add(downloadRunnable3);
            this.f70669j.getAndIncrement();
        }
        this.f70662c.setStatus(2);
        this.f70660a.a(this.f70662c);
    }

    /* access modifiers changed from: private */
    public final void E() {
        DownloadUtil downloadUtil = DownloadUtil.f2283a;
        if (downloadUtil.i(this.f70662c)) {
            e.f77029c.a().k(this.f70662c, (Function0) null);
            lg.a.f27369a.p("download", new String[]{"startDownload, 资源有问题，需要从头下载"}, true);
            downloadUtil.H(this.f70662c);
        }
        this.f70662c.setRestartDownloadCount(0);
        if (r()) {
            e();
        } else if (!this.f70662c.getDownloadRanges().isEmpty()) {
            a.C0299a aVar = lg.a.f27369a;
            String name = this.f70662c.getName();
            aVar.p("download", new String[]{"DownloadTaskImpl has task, do not check, name = " + name}, true);
            com.transsnet.downloader.core.task.c cVar = this.f70665f;
            if (cVar != null) {
                cVar.c(this.f70662c, false);
            }
            if (!this.f70662c.isDownloadingPlay()) {
                x();
            } else {
                z();
            }
            this.f70662c.setStatus(2);
            this.f70660a.a(this.f70662c);
        } else {
            a.C0299a aVar2 = lg.a.f27369a;
            String name2 = this.f70662c.getName();
            aVar2.c("download", "stat new task, name = " + name2, true);
            String path = this.f70662c.getPath();
            if (path == null || path.length() == 0) {
                DownloadBean downloadBean = this.f70662c;
                downloadBean.setPath(downloadUtil.s(downloadBean));
                String path2 = this.f70662c.getPath();
                aVar2.p("download", new String[]{"DownloadTaskImpl 新任务, set download path, path = " + path2}, true);
            }
            if (this.f70662c.getDownloadHeaderSize() <= 0) {
                DownloadBean downloadBean2 = this.f70662c;
                downloadBean2.setDownloadHeaderSize(downloadUtil.o(downloadBean2));
            }
            s();
        }
    }

    private final void F(List list) {
        t(list);
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadTaskImpl$updateDBRanges$1(this, list, (Continuation<? super DownloadTaskImpl$updateDBRanges$1>) null), 3, (Object) null);
    }

    private final synchronized boolean r() {
        if (this.f70662c.getDownloadRanges().isEmpty()) {
            return false;
        }
        for (DownloadRange isRangeDownloadSuccess : this.f70662c.getDownloadRanges()) {
            if (!isRangeDownloadSuccess.isRangeDownloadSuccess()) {
                return false;
            }
        }
        return true;
    }

    private final void s() {
        new DownloadFileInfoTask().b(this.f70662c, new b(this));
    }

    /* access modifiers changed from: private */
    public final void t(List list) {
        long j11;
        long j12;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        if (arrayList.size() > 1) {
            CollectionsKt.A(arrayList, new DownloadTaskImpl$checkLastRange$lambda$17$$inlined$sortBy$1());
        }
        list.clear();
        list.addAll(arrayList);
        if (!list.isEmpty()) {
            DownloadRange downloadRange = (DownloadRange) CollectionsKt.u0(list);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, this.f70671l, "----checkLastRange, lastEnd =  " + downloadRange.getEnd() + "， end = " + this.f70662c.getSize(), false, 4, (Object) null);
            long end = downloadRange.getEnd();
            Long size = this.f70662c.getSize();
            if (size != null) {
                j11 = size.longValue();
            } else {
                j11 = 1;
            }
            if (end < j11 - 1) {
                a.C0299a.f(aVar, this.f70671l, "----checkLastRange, lost, add new range", false, 4, (Object) null);
                long end2 = downloadRange.getEnd() + 1;
                Long size2 = this.f70662c.getSize();
                if (size2 != null) {
                    j12 = size2.longValue();
                } else {
                    j12 = 1;
                }
                long j13 = j12 - 1;
                DownloadRange downloadRange2 = new DownloadRange();
                downloadRange2.setThreadId(downloadRange.getThreadId());
                downloadRange2.setRangeId(s.a(end2 + j13));
                downloadRange2.setResourceId(downloadRange.getResourceId());
                downloadRange2.setStart(end2);
                downloadRange2.setEnd(j13);
                downloadRange2.setProgress(0);
                list.add(downloadRange2);
            }
        }
    }

    private final long u() {
        com.transsnet.downloader.core.task.c cVar;
        ArrayList<DownloadRange> arrayList = new ArrayList<>();
        if (!this.f70662c.getDownloadRanges().isEmpty()) {
            arrayList.addAll(this.f70662c.getDownloadRanges());
        }
        AtomicLong atomicLong = new AtomicLong(0);
        for (DownloadRange downloadRange : arrayList) {
            if (!downloadRange.getReDownload() && downloadRange.getProgress() > 0) {
                atomicLong.getAndAdd(downloadRange.getProgress());
            }
        }
        long j11 = atomicLong.get();
        synchronized (this) {
            try {
                this.f70662c.setProgress(j11);
                if (this.f70662c.isPreDownload() && j11 >= 5242880 && (cVar = this.f70665f) != null) {
                    cVar.I(this.f70662c);
                }
                a.C0299a aVar = lg.a.f27369a;
                Long size = this.f70662c.getSize();
                boolean isPreDownload = this.f70662c.isPreDownload();
                a.C0299a.f(aVar, "DownloadThread", "------------total size =" + size + " progress " + j11 + ", isPreDownload = " + isPreDownload, false, 4, (Object) null);
                Unit unit = Unit.f74408a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return j11;
    }

    private final List v(int i11, List list) {
        boolean z10;
        DownloadRange downloadRange;
        ArrayList arrayList;
        long j11;
        long j12;
        boolean z11;
        long j13;
        long j14;
        boolean z12;
        String str;
        long j15;
        long j16;
        ArrayList arrayList2;
        int i12;
        DownloadRange downloadRange2;
        long j17;
        DownloadTaskImpl downloadTaskImpl = this;
        int i13 = i11;
        List list2 = list;
        ArrayList arrayList3 = new ArrayList();
        ArrayList<DownloadRange> arrayList4 = new ArrayList<>();
        arrayList4.addAll(downloadTaskImpl.f70662c.getDownloadRanges());
        for (DownloadRange downloadRange3 : arrayList4) {
            if (downloadRange3.isRangeDownloadSuccess() || downloadRange3.isDownloading()) {
                ArrayList arrayList5 = arrayList3;
            } else if (list2 == null || !list2.contains(downloadRange3)) {
                if (downloadRange3.getEnd() <= downloadTaskImpl.f70662c.getDownloadHeaderSize() || downloadRange3.getRangeSize() - downloadRange3.getProgress() <= downloadTaskImpl.f70663d.g()) {
                    ArrayList arrayList6 = arrayList3;
                    DownloadRange downloadRange4 = downloadRange3;
                    DownloadTaskImpl downloadTaskImpl2 = downloadTaskImpl;
                    int i14 = i11;
                    if (arrayList6.size() >= i14) {
                        return arrayList6;
                    }
                    a.C0299a aVar = lg.a.f27369a;
                    if (downloadRange4.getEnd() <= downloadTaskImpl2.f70662c.getDownloadHeaderSize()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    aVar.c("download", "---多线程, 分片小于range大小， 头文件 = " + z10, true);
                    arrayList6.add(downloadRange4);
                    downloadTaskImpl = downloadTaskImpl2;
                    arrayList3 = arrayList6;
                    i13 = i14;
                } else {
                    a.C0299a aVar2 = lg.a.f27369a;
                    aVar2.c("download", "分片不够,切多个,count = " + i13 + "， rangeId = " + downloadRange3.getRangeId() + ",start =  " + downloadRange3.getStart() + ",end = " + downloadRange3.getEnd() + "，progress = " + downloadRange3.getProgress(), true);
                    long progress = downloadRange3.getProgress();
                    long start = downloadRange3.getStart() + progress;
                    ArrayList arrayList7 = new ArrayList();
                    String str2 = ", start = ";
                    if (progress > 0) {
                        long start2 = downloadRange3.getStart();
                        long j18 = start - 1;
                        DownloadRange downloadRange5 = new DownloadRange();
                        arrayList = arrayList3;
                        downloadRange5.setThreadId(downloadRange3.getThreadId());
                        downloadRange5.setRangeId(s.a(start2 + j18));
                        downloadRange5.setResourceId(downloadRange3.getResourceId());
                        downloadRange5.setStart(start2);
                        downloadRange5.setEnd(j18);
                        j12 = progress;
                        downloadRange5.setProgress(j12);
                        int rangeId = downloadRange5.getRangeId();
                        long start3 = downloadRange5.getStart();
                        j11 = start;
                        long end = downloadRange5.getEnd();
                        boolean isRangeDownloadSuccess = downloadRange5.isRangeDownloadSuccess();
                        StringBuilder sb2 = new StringBuilder();
                        downloadRange = downloadRange3;
                        sb2.append("当前分片已有下载内容 downloadedSize = ");
                        sb2.append(j12);
                        sb2.append(" 直接将已下载的生成一个独立分片，rangeId = ");
                        sb2.append(rangeId);
                        sb2.append(str2);
                        sb2.append(start3);
                        sb2.append(",end = ");
                        sb2.append(end);
                        sb2.append(",success = ");
                        sb2.append(isRangeDownloadSuccess);
                        aVar2.p("download", new String[]{sb2.toString()}, true);
                        arrayList7.add(downloadRange5);
                    } else {
                        arrayList = arrayList3;
                        downloadRange = downloadRange3;
                        j12 = progress;
                        j11 = start;
                    }
                    int i15 = i11;
                    long rangeSize = (downloadRange.getRangeSize() - j12) / ((long) i15);
                    DownloadTaskImpl downloadTaskImpl3 = this;
                    if (rangeSize > downloadTaskImpl3.f70663d.g()) {
                        rangeSize = downloadTaskImpl3.f70663d.g();
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    long end2 = downloadRange.getEnd();
                    int i16 = 0;
                    long j19 = 0;
                    while (i16 < i15) {
                        long j20 = j11 + (((long) i16) * rangeSize);
                        long j21 = (j20 + rangeSize) - 1;
                        if (z11) {
                            j13 = rangeSize;
                            if (i16 == i15 - 1 && j21 < end2) {
                                j21 = end2;
                            }
                        } else {
                            j13 = rangeSize;
                        }
                        Long size = downloadTaskImpl3.f70662c.getSize();
                        if (size != null) {
                            j14 = size.longValue();
                        } else {
                            j14 = 1;
                        }
                        if (j21 >= j14) {
                            Long size2 = downloadTaskImpl3.f70662c.getSize();
                            if (size2 != null) {
                                j17 = size2.longValue();
                            } else {
                                j17 = 1;
                            }
                            j21 = j17 - 1;
                        }
                        if (!z11) {
                            z12 = z11;
                            str = str2;
                            downloadRange2 = downloadRange;
                            long j22 = end2;
                            arrayList2 = arrayList;
                            j15 = j11;
                            j16 = j22;
                            DownloadRange downloadRange6 = new DownloadRange();
                            downloadRange6.setThreadId(downloadRange2.getThreadId());
                            downloadRange6.setRangeId(s.a(j20 + j21));
                            downloadRange6.setResourceId(downloadRange2.getResourceId());
                            downloadRange6.setStart(j20);
                            downloadRange6.setEnd(j21);
                            i12 = i16;
                            downloadRange6.setProgress(0);
                            lg.a.f27369a.c("download", "分片不够, 没瓜分完 新分片------rangeId = " + downloadRange6.getRangeId() + ",start = " + j20 + ",end = " + j21, true);
                            arrayList2.add(downloadRange6);
                            arrayList7.add(downloadRange6);
                        } else if (i16 == 0) {
                            a.C0299a aVar3 = lg.a.f27369a;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("分片不够, 瓜分完了 第一个使用原始分片，更改 start = ");
                            long j23 = j11;
                            sb3.append(j23);
                            j16 = end2;
                            sb3.append(" end1 = ");
                            sb3.append(j21);
                            aVar3.c("download", sb3.toString(), true);
                            downloadRange2 = downloadRange;
                            downloadRange2.setStart(j23);
                            downloadRange2.setEnd(j21);
                            downloadRange2.setProgress(0);
                            downloadRange2.setDownloading(false);
                            arrayList2 = arrayList;
                            arrayList2.add(downloadRange2);
                            z12 = z11;
                            i12 = i16;
                            j15 = j23;
                            str = str2;
                        } else {
                            downloadRange2 = downloadRange;
                            long j24 = end2;
                            arrayList2 = arrayList;
                            j15 = j11;
                            j16 = j24;
                            DownloadRange downloadRange7 = new DownloadRange();
                            downloadRange7.setThreadId(downloadRange2.getThreadId());
                            downloadRange7.setRangeId(s.a(j20 + j21));
                            downloadRange7.setResourceId(downloadRange2.getResourceId());
                            downloadRange7.setStart(j20);
                            downloadRange7.setEnd(j21);
                            z12 = z11;
                            downloadRange7.setProgress(0);
                            a.C0299a aVar4 = lg.a.f27369a;
                            int rangeId2 = downloadRange7.getRangeId();
                            StringBuilder sb4 = new StringBuilder();
                            str = str2;
                            sb4.append("分片不够, 瓜分完了 新分片------rangeId = ");
                            sb4.append(rangeId2);
                            sb4.append(",start = ");
                            sb4.append(j20);
                            sb4.append(",end = ");
                            sb4.append(j21);
                            aVar4.c("download", sb4.toString(), true);
                            arrayList2.add(downloadRange7);
                            arrayList7.add(downloadRange7);
                            i12 = i16;
                        }
                        i16 = i12 + 1;
                        downloadTaskImpl3 = this;
                        i15 = i11;
                        z11 = z12;
                        j19 = j21;
                        str2 = str;
                        long j25 = j15;
                        downloadRange = downloadRange2;
                        arrayList = arrayList2;
                        end2 = j16;
                        j11 = j25;
                        rangeSize = j13;
                    }
                    String str3 = str2;
                    ArrayList arrayList8 = arrayList;
                    DownloadRange downloadRange8 = downloadRange;
                    if (!z11) {
                        downloadRange8.setStart(j19 + 1);
                        downloadRange8.setDownloading(false);
                        downloadRange8.setProgress(0);
                        lg.a.f27369a.c("download", "原始分片 =  id = " + downloadRange8.getRangeId() + str3 + downloadRange8.getStart(), true);
                    }
                    if (!arrayList7.isEmpty()) {
                        this.f70662c.getDownloadRanges().addAll(arrayList7);
                    }
                    F(this.f70662c.getDownloadRanges());
                    return arrayList8;
                }
            }
        }
        ArrayList arrayList9 = arrayList3;
        DownloadTaskImpl downloadTaskImpl4 = downloadTaskImpl;
        return arrayList9;
    }

    /* access modifiers changed from: private */
    public final n0 w() {
        return (n0) this.f70672m.getValue();
    }

    private final void x() {
        lg.a.f27369a.p("download", new String[]{"开始下载--多线程"}, true);
        ArrayList<DownloadRange> arrayList = new ArrayList<>();
        List<DownloadRange> downloadRanges = this.f70662c.getDownloadRanges();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(downloadRanges);
        if (arrayList2.size() > 1) {
            CollectionsKt.A(arrayList2, new DownloadTaskImpl$handleMultithreadingDownloadOnly$lambda$3$lambda$2$$inlined$sortBy$1());
        }
        downloadRanges.clear();
        downloadRanges.addAll(arrayList2);
        for (DownloadRange next : this.f70662c.getDownloadRanges()) {
            next.setDownloading(false);
            if (arrayList.size() < this.f70663d.f() && !next.isRangeDownloadSuccess() && next.getRangeSize() <= this.f70663d.g()) {
                a.C0299a aVar = lg.a.f27369a;
                int rangeId = next.getRangeId();
                long start = next.getStart();
                long end = next.getEnd();
                long progress = next.getProgress();
                aVar.p("download", new String[]{"添加下载分片,rangeId = " + rangeId + ",start =  " + start + ",end = " + end + "， progress = " + progress + " "}, true);
                arrayList.add(next);
            }
        }
        if (arrayList.size() < this.f70663d.f()) {
            arrayList.addAll(v(this.f70663d.f() - arrayList.size(), arrayList));
        }
        int i11 = this.f70669j.get() - 1;
        this.f70669j.addAndGet(arrayList.size());
        for (DownloadRange downloadRange : arrayList) {
            i11++;
            DownloadRunnable downloadRunnable = new DownloadRunnable(downloadRange, this.f70661b, i11, this.f70660a, this.f70663d, this.f70662c, this);
            a.C0299a aVar2 = lg.a.f27369a;
            String str = this.f70671l;
            int rangeId2 = downloadRange.getRangeId();
            int status = this.f70662c.getStatus();
            aVar2.p(str, new String[]{"----多线程下载开始, rangeId =  " + rangeId2 + ", curSize= " + i11 + "，status = " + status}, true);
            downloadRange.setDownloading(true);
            DownloadExecutor.f2176a.b().e(downloadRunnable);
            this.f70664e.add(downloadRunnable);
        }
    }

    private final void y(int i11) {
        a.C0299a.f(lg.a.f27369a, this.f70671l, "2---handleNextRangeDownload", false, 4, (Object) null);
        ArrayList<DownloadRange> arrayList = new ArrayList<>();
        arrayList.addAll(this.f70662c.getDownloadRanges());
        for (DownloadRange downloadRange : arrayList) {
            if (!downloadRange.isRangeDownloadSuccess()) {
                a.C0299a aVar = lg.a.f27369a;
                String str = this.f70671l;
                int rangeId = downloadRange.getRangeId();
                boolean isDownloading = downloadRange.isDownloading();
                a.C0299a.f(aVar, str, "2---rangeId = " + rangeId + ", isDownloading = " + isDownloading, false, 4, (Object) null);
            }
            if (!downloadRange.isDownloading() && !downloadRange.isRangeDownloadSuccess()) {
                if (!this.f70662c.isDownloadingPlay() && downloadRange.getRangeSize() - downloadRange.getProgress() > this.f70663d.g()) {
                    lg.a.f27369a.c(this.f70671l, "onRangeSuccess 这个分片太大，需要切成小分片", true);
                    long progress = downloadRange.getProgress() + downloadRange.getStart() + this.f70663d.g() + 1;
                    long end = downloadRange.getEnd();
                    DownloadRange downloadRange2 = new DownloadRange();
                    downloadRange2.setThreadId(downloadRange.getThreadId());
                    downloadRange2.setRangeId(s.a(progress + end));
                    downloadRange2.setResourceId(downloadRange.getResourceId());
                    downloadRange2.setStart(progress);
                    downloadRange2.setEnd(end);
                    downloadRange2.setProgress(0);
                    downloadRange.setEnd(downloadRange2.getStart() - 1);
                    this.f70662c.getDownloadRanges().add(downloadRange2);
                    F(this.f70662c.getDownloadRanges());
                }
                DownloadRunnable downloadRunnable = new DownloadRunnable(downloadRange, this.f70661b, i11, this.f70660a, this.f70663d, this.f70662c, this);
                downloadRange.setDownloading(true);
                a.C0299a aVar2 = lg.a.f27369a;
                String str2 = this.f70671l;
                int rangeId2 = downloadRange.getRangeId();
                long start = downloadRange.getStart();
                long end2 = downloadRange.getEnd();
                a.C0299a.f(aVar2, str2, "2---start single new range tread~ rangeId = " + rangeId2 + ", range.start = " + start + ",range.end = " + end2, false, 4, (Object) null);
                this.f70664e.add(downloadRunnable);
                this.f70669j.getAndIncrement();
                DownloadExecutor.f2176a.b().e(downloadRunnable);
                return;
            }
        }
    }

    private final void z() {
        DownloadRange downloadRange;
        DownloadRange downloadRange2;
        long j11;
        long j12 = 0;
        if (this.f70662c.getCurrentOffset() > 0) {
            long currentOffset = this.f70662c.getCurrentOffset();
            Long size = this.f70662c.getSize();
            if (size != null) {
                j11 = size.longValue();
            } else {
                j11 = 0;
            }
            if (currentOffset < j11 - 1) {
                j12 = this.f70662c.getCurrentOffset();
            }
        }
        lg.a.f27369a.p("download", new String[]{"开始下载--边下边播，单线程 subjectId=" + this.f70662c.getSubjectId() + ",resourceId=" + this.f70662c.getResourceId() + ",name=" + this.f70662c.getName() + ",---readProgress = " + this.f70662c.getReadProgress() + ", currentOffset = " + j12 + ", ranges size = " + this.f70662c.getDownloadRanges().size()}, true);
        Iterator<DownloadRange> it = this.f70662c.getDownloadRanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                downloadRange = null;
                break;
            }
            downloadRange = it.next();
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f70671l;
            int rangeId = downloadRange.getRangeId();
            long start = downloadRange.getStart();
            long end = downloadRange.getEnd();
            long progress = downloadRange.getProgress();
            StringBuilder sb2 = new StringBuilder();
            Iterator<DownloadRange> it2 = it;
            sb2.append("---rangeId = ");
            sb2.append(rangeId);
            sb2.append(", range.start = ");
            sb2.append(start);
            sb2.append(",range.end = ");
            sb2.append(end);
            sb2.append(", range.progress = ");
            sb2.append(progress);
            a.C0299a.f(aVar, str, sb2.toString(), false, 4, (Object) null);
            downloadRange.setDownloading(false);
            long start2 = downloadRange.getStart();
            if (j12 <= downloadRange.getEnd() && start2 <= j12) {
                a.C0299a.f(aVar, this.f70671l, "0-- get range , rangeId =  " + downloadRange.getRangeId(), false, 4, (Object) null);
                break;
            }
            it = it2;
        }
        if (downloadRange == null || downloadRange.isRangeDownloadSuccess()) {
            a.C0299a.f(lg.a.f27369a, this.f70671l, "1--  播放进度的分片已下载完成，则取一个问下载的分片执行下载", false, 4, (Object) null);
            Iterator<DownloadRange> it3 = this.f70662c.getDownloadRanges().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                DownloadRange next = it3.next();
                if (!next.isRangeDownloadSuccess()) {
                    a.C0299a.f(lg.a.f27369a, this.f70671l, "2--  取一个问下载的分片执行下载, get range", false, 4, (Object) null);
                    downloadRange2 = next;
                    break;
                }
            }
        }
        downloadRange2 = downloadRange;
        if (downloadRange2 != null && !downloadRange2.isRangeDownloadSuccess()) {
            lg.a.f27369a.p("download", new String[]{"----------执行未下载的线程"}, true);
            DownloadRunnable downloadRunnable = new DownloadRunnable(downloadRange2, this.f70661b, 0, this.f70660a, this.f70663d, this.f70662c, this);
            downloadRange2.setDownloading(true);
            DownloadExecutor.f2176a.b().e(downloadRunnable);
            this.f70664e.add(downloadRunnable);
            this.f70669j.getAndIncrement();
        }
    }

    public synchronized void a(f fVar, int i11, DownloadRange downloadRange) {
        int i12;
        try {
            Intrinsics.h(fVar, "runnable");
            Intrinsics.h(downloadRange, "curRange");
            if (this.f70669j.get() > 0) {
                i12 = this.f70669j.decrementAndGet();
            } else {
                i12 = 0;
            }
            downloadRange.setDownloading(false);
            boolean remove = this.f70664e.remove(fVar);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, this.f70671l, "reDownload，result =" + remove, false, 4, (Object) null);
            if (i12 <= 0) {
                aVar.p("download", new String[]{"重新下载所有线程已经暂停，开始执行新下载"}, true);
                t1 unused = k.d(this.f70670k, (CoroutineContext) null, (CoroutineStart) null, new DownloadTaskImpl$reDownload$1(this, (Continuation<? super DownloadTaskImpl$reDownload$1>) null), 3, (Object) null);
            }
        } catch (Throwable th2) {
            while (true) {
                throw th2;
            }
        }
    }

    public DownloadBean b() {
        return this.f70662c;
    }

    public synchronized void c(f fVar, int i11, DownloadRange downloadRange) {
        int i12;
        try {
            Intrinsics.h(fVar, "runnable");
            Intrinsics.h(downloadRange, "curRange");
            if (this.f70669j.get() > 0) {
                i12 = this.f70669j.decrementAndGet();
            } else {
                i12 = 0;
            }
            downloadRange.setDownloading(false);
            this.f70664e.remove(fVar);
            int f11 = this.f70663d.f() - i12;
            lg.a.f27369a.c("download", "边下边播 退出-------执行多线程， threadSize = " + f11, true);
            if (f11 > 0) {
                A(f11);
            }
        } catch (Throwable th2) {
            while (true) {
                throw th2;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void d() {
        /*
            r6 = this;
            monitor-enter(r6)
            com.transsion.baselib.db.download.DownloadBean r0 = r6.f70662c     // Catch:{ all -> 0x0017 }
            int r0 = r0.getStatus()     // Catch:{ all -> 0x0017 }
            r1 = 1
            if (r0 == r1) goto L_0x0019
            r1 = 2
            if (r0 == r1) goto L_0x0019
            java.util.concurrent.atomic.AtomicInteger r1 = r6.f70673n     // Catch:{ all -> 0x0017 }
            int r1 = r1.get()     // Catch:{ all -> 0x0017 }
            if (r1 != r0) goto L_0x0019
            monitor-exit(r6)
            return
        L_0x0017:
            r0 = move-exception
            goto L_0x005b
        L_0x0019:
            java.util.concurrent.atomic.AtomicInteger r1 = r6.f70673n     // Catch:{ all -> 0x0017 }
            r1.set(r0)     // Catch:{ all -> 0x0017 }
            long r0 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0017 }
            long r2 = r6.f70666g     // Catch:{ all -> 0x0017 }
            long r2 = r0 - r2
            r4 = 1000(0x3e8, double:4.94E-321)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0059
            long r2 = r6.u()     // Catch:{ all -> 0x0017 }
            com.transsion.baselib.db.download.DownloadBean r4 = r6.f70662c     // Catch:{ all -> 0x0017 }
            java.lang.Long r4 = r4.getSize()     // Catch:{ all -> 0x0017 }
            if (r4 == 0) goto L_0x003d
            long r4 = r4.longValue()     // Catch:{ all -> 0x0017 }
            goto L_0x003f
        L_0x003d:
            r4 = 1
        L_0x003f:
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0047
            r6.e()     // Catch:{ all -> 0x0017 }
            goto L_0x0059
        L_0x0047:
            com.transsion.baselib.db.download.DownloadBean r2 = r6.f70662c     // Catch:{ all -> 0x0017 }
            java.lang.Long r3 = java.lang.Long.valueOf(r0)     // Catch:{ all -> 0x0017 }
            r2.setUpdateTimeStamp(r3)     // Catch:{ all -> 0x0017 }
            com.transsnet.downloader.core.c r2 = r6.f70660a     // Catch:{ all -> 0x0017 }
            com.transsion.baselib.db.download.DownloadBean r3 = r6.f70662c     // Catch:{ all -> 0x0017 }
            r2.a(r3)     // Catch:{ all -> 0x0017 }
            r6.f70666g = r0     // Catch:{ all -> 0x0017 }
        L_0x0059:
            monitor-exit(r6)
            return
        L_0x005b:
            monitor-exit(r6)     // Catch:{ all -> 0x0017 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.DownloadTaskImpl.d():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00a6, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0113, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void e() {
        /*
            r11 = this;
            monitor-enter(r11)
            r11.u()     // Catch:{ all -> 0x001b }
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70662c     // Catch:{ all -> 0x001b }
            int r0 = r0.getStatus()     // Catch:{ all -> 0x001b }
            r1 = 5
            if (r0 != r1) goto L_0x001e
            lg.a$a r2 = lg.a.f27369a     // Catch:{ all -> 0x001b }
            java.lang.String r3 = r11.f70671l     // Catch:{ all -> 0x001b }
            java.lang.String r4 = "--------onDownloadSuccess---相同状态，无需重复回调-"
            r6 = 4
            r7 = 0
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x001b }
            monitor-exit(r11)
            return
        L_0x001b:
            r0 = move-exception
            goto L_0x0114
        L_0x001e:
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70662c     // Catch:{ all -> 0x001b }
            long r2 = r0.getProgress()     // Catch:{ all -> 0x001b }
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70662c     // Catch:{ all -> 0x001b }
            java.lang.Long r0 = r0.getSize()     // Catch:{ all -> 0x001b }
            if (r0 == 0) goto L_0x0031
            long r4 = r0.longValue()     // Catch:{ all -> 0x001b }
            goto L_0x0033
        L_0x0031:
            r4 = 1
        L_0x0033:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x003d
            boolean r0 = r11.r()     // Catch:{ all -> 0x001b }
            if (r0 == 0) goto L_0x0112
        L_0x003d:
            com.transsnet.downloader.util.DownloadUtil r0 = com.transsnet.downloader.util.DownloadUtil.f2283a     // Catch:{ all -> 0x001b }
            com.transsion.baselib.db.download.DownloadBean r2 = r11.f70662c     // Catch:{ all -> 0x001b }
            boolean r2 = r0.i(r2)     // Catch:{ all -> 0x001b }
            r3 = 1
            if (r2 == 0) goto L_0x00a7
            ry.e$a r1 = ry.e.f77029c     // Catch:{ all -> 0x001b }
            ry.e r1 = r1.a()     // Catch:{ all -> 0x001b }
            com.transsion.baselib.db.download.DownloadBean r2 = r11.f70662c     // Catch:{ all -> 0x001b }
            r4 = 0
            r1.k(r2, r4)     // Catch:{ all -> 0x001b }
            lg.a$a r5 = lg.a.f27369a     // Catch:{ all -> 0x001b }
            java.lang.String r1 = "download"
            com.transsion.baselib.db.download.DownloadBean r2 = r11.f70662c     // Catch:{ all -> 0x001b }
            long r6 = r2.getProgress()     // Catch:{ all -> 0x001b }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x001b }
            r2.<init>()     // Catch:{ all -> 0x001b }
            java.lang.String r4 = "onDownloadSuccess, 资源有问题，需要重新下载，  progress = "
            r2.append(r4)     // Catch:{ all -> 0x001b }
            r2.append(r6)     // Catch:{ all -> 0x001b }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x001b }
            r5.c(r1, r2, r3)     // Catch:{ all -> 0x001b }
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70662c     // Catch:{ all -> 0x001b }
            r2 = 0
            r1.setStatus(r2)     // Catch:{ all -> 0x001b }
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70662c     // Catch:{ all -> 0x001b }
            r0.H(r1)     // Catch:{ all -> 0x001b }
            java.lang.String r6 = "ReDownload"
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70662c     // Catch:{ all -> 0x001b }
            long r0 = r0.getProgress()     // Catch:{ all -> 0x001b }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x001b }
            r2.<init>()     // Catch:{ all -> 0x001b }
            java.lang.String r3 = "resetProgress， progress = "
            r2.append(r3)     // Catch:{ all -> 0x001b }
            r2.append(r0)     // Catch:{ all -> 0x001b }
            java.lang.String r7 = r2.toString()     // Catch:{ all -> 0x001b }
            r9 = 4
            r10 = 0
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x001b }
            com.transsnet.downloader.core.task.c r0 = r11.f70665f     // Catch:{ all -> 0x001b }
            if (r0 == 0) goto L_0x00a5
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70662c     // Catch:{ all -> 0x001b }
            r0.g(r1)     // Catch:{ all -> 0x001b }
        L_0x00a5:
            monitor-exit(r11)
            return
        L_0x00a7:
            lg.a$a r0 = lg.a.f27369a     // Catch:{ all -> 0x001b }
            java.lang.String r2 = "download"
            com.transsion.baselib.db.download.DownloadBean r4 = r11.f70662c     // Catch:{ all -> 0x001b }
            java.lang.String r4 = r4.getResourceId()     // Catch:{ all -> 0x001b }
            com.transsion.baselib.db.download.DownloadBean r5 = r11.f70662c     // Catch:{ all -> 0x001b }
            java.lang.String r5 = r5.getResourceId()     // Catch:{ all -> 0x001b }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x001b }
            r6.<init>()     // Catch:{ all -> 0x001b }
            java.lang.String r7 = "------------------------------onDownloadSuccess subjectId="
            r6.append(r7)     // Catch:{ all -> 0x001b }
            r6.append(r4)     // Catch:{ all -> 0x001b }
            java.lang.String r4 = ",resourceId="
            r6.append(r4)     // Catch:{ all -> 0x001b }
            r6.append(r5)     // Catch:{ all -> 0x001b }
            java.lang.String r4 = "------------------------------"
            r6.append(r4)     // Catch:{ all -> 0x001b }
            java.lang.String r4 = r6.toString()     // Catch:{ all -> 0x001b }
            r0.c(r2, r4, r3)     // Catch:{ all -> 0x001b }
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70662c     // Catch:{ all -> 0x001b }
            r0.setStatus(r1)     // Catch:{ all -> 0x001b }
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70662c     // Catch:{ all -> 0x001b }
            r0.setReportStatus(r1)     // Catch:{ all -> 0x001b }
            com.transsion.baselib.db.download.DownloadBean r0 = r11.f70662c     // Catch:{ all -> 0x001b }
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x001b }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x001b }
            r0.setUpdateTimeStamp(r1)     // Catch:{ all -> 0x001b }
            com.transsnet.downloader.core.c r0 = r11.f70660a     // Catch:{ all -> 0x001b }
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70662c     // Catch:{ all -> 0x001b }
            r0.a(r1)     // Catch:{ all -> 0x001b }
            com.transsnet.downloader.core.task.c r0 = r11.f70665f     // Catch:{ all -> 0x001b }
            if (r0 == 0) goto L_0x00ff
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70662c     // Catch:{ all -> 0x001b }
            r0.b(r1)     // Catch:{ all -> 0x001b }
        L_0x00ff:
            com.transsnet.downloader.proxy.b r0 = r11.f70661b     // Catch:{ all -> 0x001b }
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70662c     // Catch:{ all -> 0x001b }
            java.lang.String r1 = r1.getResourceId()     // Catch:{ all -> 0x001b }
            if (r1 != 0) goto L_0x010f
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70662c     // Catch:{ all -> 0x001b }
            java.lang.String r1 = r1.getUrl()     // Catch:{ all -> 0x001b }
        L_0x010f:
            r0.i(r1)     // Catch:{ all -> 0x001b }
        L_0x0112:
            monitor-exit(r11)
            return
        L_0x0114:
            monitor-exit(r11)     // Catch:{ all -> 0x001b }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.DownloadTaskImpl.e():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x01b7, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void f(com.transsnet.downloader.core.thread.f r12, int r13, com.transsion.baselib.db.download.DownloadRange r14) {
        /*
            r11 = this;
            monitor-enter(r11)
            java.lang.String r0 = "runnable"
            kotlin.jvm.internal.Intrinsics.h(r12, r0)     // Catch:{ all -> 0x0075 }
            java.lang.String r0 = "curRange"
            kotlin.jvm.internal.Intrinsics.h(r14, r0)     // Catch:{ all -> 0x0075 }
            long r0 = r11.u()     // Catch:{ all -> 0x0075 }
            r2 = 0
            r14.setDownloading(r2)     // Catch:{ all -> 0x0075 }
            lg.a$a r3 = lg.a.f27369a     // Catch:{ all -> 0x0075 }
            java.lang.String r4 = "download"
            java.lang.Thread r5 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0075 }
            java.lang.String r5 = r5.getName()     // Catch:{ all -> 0x0075 }
            int r14 = r14.getRangeId()     // Catch:{ all -> 0x0075 }
            com.transsion.baselib.db.download.DownloadBean r6 = r11.f70662c     // Catch:{ all -> 0x0075 }
            java.lang.String r6 = r6.getResourceId()     // Catch:{ all -> 0x0075 }
            com.transsion.baselib.db.download.DownloadBean r7 = r11.f70662c     // Catch:{ all -> 0x0075 }
            long r7 = r7.getDownloadHeaderSize()     // Catch:{ all -> 0x0075 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0075 }
            r9.<init>()     // Catch:{ all -> 0x0075 }
            java.lang.String r10 = "======onRangeSuccess, thread = "
            r9.append(r10)     // Catch:{ all -> 0x0075 }
            r9.append(r5)     // Catch:{ all -> 0x0075 }
            java.lang.String r5 = ",rangeId = "
            r9.append(r5)     // Catch:{ all -> 0x0075 }
            r9.append(r14)     // Catch:{ all -> 0x0075 }
            java.lang.String r14 = ",progress = "
            r9.append(r14)     // Catch:{ all -> 0x0075 }
            r9.append(r0)     // Catch:{ all -> 0x0075 }
            java.lang.String r14 = ", resourceId="
            r9.append(r14)     // Catch:{ all -> 0x0075 }
            r9.append(r6)     // Catch:{ all -> 0x0075 }
            java.lang.String r14 = ",HeaderSize= "
            r9.append(r14)     // Catch:{ all -> 0x0075 }
            r9.append(r7)     // Catch:{ all -> 0x0075 }
            java.lang.String r14 = r9.toString()     // Catch:{ all -> 0x0075 }
            r5 = 1
            r3.u(r4, r14, r5)     // Catch:{ all -> 0x0075 }
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0075 }
            com.transsion.baselib.db.download.DownloadBean r14 = r11.f70662c     // Catch:{ all -> 0x0075 }
            java.lang.Long r14 = r14.getSize()     // Catch:{ all -> 0x0075 }
            if (r14 == 0) goto L_0x0078
            long r8 = r14.longValue()     // Catch:{ all -> 0x0075 }
            goto L_0x007a
        L_0x0075:
            r12 = move-exception
            goto L_0x01b8
        L_0x0078:
            r8 = 1
        L_0x007a:
            int r14 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r14 <= 0) goto L_0x0083
            r11.e()     // Catch:{ all -> 0x0075 }
            monitor-exit(r11)
            return
        L_0x0083:
            com.transsion.baselib.db.download.DownloadBean r14 = r11.f70662c     // Catch:{ all -> 0x0075 }
            long r8 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0075 }
            java.lang.Long r4 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x0075 }
            r14.setUpdateTimeStamp(r4)     // Catch:{ all -> 0x0075 }
            com.transsnet.downloader.core.c r14 = r11.f70660a     // Catch:{ all -> 0x0075 }
            com.transsion.baselib.db.download.DownloadBean r4 = r11.f70662c     // Catch:{ all -> 0x0075 }
            r14.a(r4)     // Catch:{ all -> 0x0075 }
            r11.f70666g = r6     // Catch:{ all -> 0x0075 }
            java.util.concurrent.atomic.AtomicInteger r14 = r11.f70669j     // Catch:{ all -> 0x0075 }
            int r14 = r14.get()     // Catch:{ all -> 0x0075 }
            if (r14 <= 0) goto L_0x00a8
            java.util.concurrent.atomic.AtomicInteger r14 = r11.f70669j     // Catch:{ all -> 0x0075 }
            int r14 = r14.decrementAndGet()     // Catch:{ all -> 0x0075 }
            goto L_0x00a9
        L_0x00a8:
            r14 = r2
        L_0x00a9:
            java.util.List r4 = r11.f70664e     // Catch:{ all -> 0x0075 }
            r4.remove(r12)     // Catch:{ all -> 0x0075 }
            com.transsion.baselib.db.download.DownloadBean r12 = r11.f70662c     // Catch:{ all -> 0x0075 }
            long r6 = r12.getDownloadHeaderSize()     // Catch:{ all -> 0x0075 }
            int r12 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r12 >= 0) goto L_0x00d6
            if (r14 <= 0) goto L_0x00d6
            java.lang.String r12 = "download"
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x0075 }
            r13.<init>()     // Catch:{ all -> 0x0075 }
            java.lang.String r14 = "=======onRangeSuccess header not success, wait, downloadProgress = "
            r13.append(r14)     // Catch:{ all -> 0x0075 }
            r13.append(r0)     // Catch:{ all -> 0x0075 }
            java.lang.String r13 = r13.toString()     // Catch:{ all -> 0x0075 }
            java.lang.String[] r13 = new java.lang.String[]{r13}     // Catch:{ all -> 0x0075 }
            r3.p(r12, r13, r5)     // Catch:{ all -> 0x0075 }
            monitor-exit(r11)
            return
        L_0x00d6:
            com.transsion.baselib.db.download.DownloadBean r12 = r11.f70662c     // Catch:{ all -> 0x0075 }
            long r6 = r12.getDownloadHeaderSize()     // Catch:{ all -> 0x0075 }
            long r0 = r0 - r6
            long r0 = java.lang.Math.abs(r0)     // Catch:{ all -> 0x0075 }
            lj.b$a r12 = lj.b.f62524a     // Catch:{ all -> 0x0075 }
            int r12 = r12.d()     // Catch:{ all -> 0x0075 }
            long r6 = (long) r12     // Catch:{ all -> 0x0075 }
            int r12 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r12 >= 0) goto L_0x00f3
            java.lang.String r12 = "download"
            java.lang.String r0 = "onRangeSuccess,  文件头下载完成，执行多线程"
            r3.c(r12, r0, r5)     // Catch:{ all -> 0x0075 }
        L_0x00f3:
            oy.c r12 = r11.f70663d     // Catch:{ all -> 0x0075 }
            int r12 = r12.f()     // Catch:{ all -> 0x0075 }
            if (r14 >= r12) goto L_0x0103
            oy.c r12 = r11.f70663d     // Catch:{ all -> 0x0075 }
            int r12 = r12.f()     // Catch:{ all -> 0x0075 }
            int r2 = r12 - r14
        L_0x0103:
            java.lang.String r12 = "download"
            oy.c r0 = r11.f70663d     // Catch:{ all -> 0x0075 }
            int r0 = r0.f()     // Catch:{ all -> 0x0075 }
            com.transsion.baselib.db.download.DownloadBean r1 = r11.f70662c     // Catch:{ all -> 0x0075 }
            java.lang.String r1 = r1.getResourceId()     // Catch:{ all -> 0x0075 }
            java.util.List r4 = r11.f70664e     // Catch:{ all -> 0x0075 }
            int r4 = r4.size()     // Catch:{ all -> 0x0075 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0075 }
            r6.<init>()     // Catch:{ all -> 0x0075 }
            java.lang.String r7 = "allSize= "
            r6.append(r7)     // Catch:{ all -> 0x0075 }
            r6.append(r0)     // Catch:{ all -> 0x0075 }
            java.lang.String r0 = ",curThreadSize = "
            r6.append(r0)     // Catch:{ all -> 0x0075 }
            r6.append(r14)     // Catch:{ all -> 0x0075 }
            java.lang.String r0 = ",resourceId="
            r6.append(r0)     // Catch:{ all -> 0x0075 }
            r6.append(r1)     // Catch:{ all -> 0x0075 }
            java.lang.String r0 = ","
            r6.append(r0)     // Catch:{ all -> 0x0075 }
            r6.append(r4)     // Catch:{ all -> 0x0075 }
            java.lang.String r0 = ",threadSize = "
            r6.append(r0)     // Catch:{ all -> 0x0075 }
            r6.append(r2)     // Catch:{ all -> 0x0075 }
            java.lang.String r0 = r6.toString()     // Catch:{ all -> 0x0075 }
            r3.c(r12, r0, r5)     // Catch:{ all -> 0x0075 }
            if (r2 <= r5) goto L_0x0159
            com.transsion.baselib.db.download.DownloadBean r12 = r11.f70662c     // Catch:{ all -> 0x0075 }
            boolean r12 = r12.isDownloadingPlay()     // Catch:{ all -> 0x0075 }
            if (r12 != 0) goto L_0x0159
            r11.A(r2)     // Catch:{ all -> 0x0075 }
            goto L_0x01b6
        L_0x0159:
            com.transsion.baselib.db.download.DownloadBean r12 = r11.f70662c     // Catch:{ all -> 0x0075 }
            boolean r12 = r12.isDownloadingPlay()     // Catch:{ all -> 0x0075 }
            if (r12 == 0) goto L_0x0186
            r12 = 2
            if (r14 <= r12) goto L_0x0186
            java.lang.String r12 = "download"
            com.transsion.baselib.db.download.DownloadBean r13 = r11.f70662c     // Catch:{ all -> 0x0075 }
            java.lang.String r13 = r13.getResourceId()     // Catch:{ all -> 0x0075 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x0075 }
            r14.<init>()     // Catch:{ all -> 0x0075 }
            java.lang.String r0 = "resourceId="
            r14.append(r0)     // Catch:{ all -> 0x0075 }
            r14.append(r13)     // Catch:{ all -> 0x0075 }
            java.lang.String r13 = " 当前边下边播 还是多线程，移除该线程，等待最后一个单线程下载"
            r14.append(r13)     // Catch:{ all -> 0x0075 }
            java.lang.String r13 = r14.toString()     // Catch:{ all -> 0x0075 }
            r3.c(r12, r13, r5)     // Catch:{ all -> 0x0075 }
            goto L_0x01b6
        L_0x0186:
            com.transsion.baselib.db.download.DownloadBean r12 = r11.f70662c     // Catch:{ all -> 0x0075 }
            boolean r12 = r12.isDownloadingPlay()     // Catch:{ all -> 0x0075 }
            if (r12 == 0) goto L_0x01b3
            java.lang.String r12 = "download"
            com.transsion.baselib.db.download.DownloadBean r14 = r11.f70662c     // Catch:{ all -> 0x0075 }
            java.lang.String r14 = r14.getResourceId()     // Catch:{ all -> 0x0075 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0075 }
            r0.<init>()     // Catch:{ all -> 0x0075 }
            java.lang.String r1 = "resourceId="
            r0.append(r1)     // Catch:{ all -> 0x0075 }
            r0.append(r14)     // Catch:{ all -> 0x0075 }
            java.lang.String r14 = " 当前边下边播 ,单线程下载，不去切分片---"
            r0.append(r14)     // Catch:{ all -> 0x0075 }
            java.lang.String r14 = r0.toString()     // Catch:{ all -> 0x0075 }
            r3.c(r12, r14, r5)     // Catch:{ all -> 0x0075 }
            r11.C(r13)     // Catch:{ all -> 0x0075 }
            goto L_0x01b6
        L_0x01b3:
            r11.y(r13)     // Catch:{ all -> 0x0075 }
        L_0x01b6:
            monitor-exit(r11)
            return
        L_0x01b8:
            monitor-exit(r11)     // Catch:{ all -> 0x0075 }
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.DownloadTaskImpl.f(com.transsnet.downloader.core.thread.f, int, com.transsion.baselib.db.download.DownloadRange):void");
    }

    public void start() {
        if (!m.f34545a.e()) {
            this.f70660a.b(this.f70662c, new DownloadException(9, DownloadException.EXCEPTION_MESSAGE_NO_NET));
        } else if (this.f70662c.getDownloadRanges().isEmpty()) {
            t1 unused = k.d(this.f70670k, (CoroutineContext) null, (CoroutineStart) null, new DownloadTaskImpl$start$1(this, (Continuation<? super DownloadTaskImpl$start$1>) null), 3, (Object) null);
        } else {
            t1 unused2 = k.d(this.f70670k, (CoroutineContext) null, (CoroutineStart) null, new DownloadTaskImpl$start$2(this, (Continuation<? super DownloadTaskImpl$start$2>) null), 3, (Object) null);
        }
    }
}
