package com.transsnet.downloader.core.task;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsnet.downloader.core.DownloadTaskImpl2;
import com.transsnet.downloader.util.DownloadUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lj.n0;
import sm.f;

/* compiled from: source */
public final class DownloadTaskUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final DownloadTaskUtil f70712a = new DownloadTaskUtil();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f70713b = LazyKt.b(new d());

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f70714c = LazyKt.b(new e());

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f70715d = LazyKt.b(new f());

    private DownloadTaskUtil() {
    }

    /* access modifiers changed from: private */
    public static final boolean g() {
        String str;
        Boolean m12;
        ConfigBean c11 = f.f2508c.a().c("downloadInCoroutine", false);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0 || (m12 = StringsKt.m1(str)) == null) {
            return true;
        }
        return m12.booleanValue();
    }

    /* access modifiers changed from: private */
    public static final boolean h() {
        String str;
        Boolean m12;
        ConfigBean c11 = f.f2508c.a().c("downloadNewRange", false);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0 || (m12 = StringsKt.m1(str)) == null) {
            return true;
        }
        return m12.booleanValue();
    }

    private final n0 l() {
        return (n0) f70713b.getValue();
    }

    /* access modifiers changed from: private */
    public static final n0 m() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).q1();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(long r26, com.transsion.baselib.db.download.DownloadBean r28, java.util.List r29, kotlin.coroutines.Continuation r30) {
        /*
            r25 = this;
            r0 = r25
            r1 = r29
            r2 = r30
            boolean r3 = r2 instanceof com.transsnet.downloader.core.task.DownloadTaskUtil$checkOldRanges$1
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.transsnet.downloader.core.task.DownloadTaskUtil$checkOldRanges$1 r3 = (com.transsnet.downloader.core.task.DownloadTaskUtil$checkOldRanges$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001e
        L_0x0019:
            com.transsnet.downloader.core.task.DownloadTaskUtil$checkOldRanges$1 r3 = new com.transsnet.downloader.core.task.DownloadTaskUtil$checkOldRanges$1
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r5 = r3.label
            java.lang.String r6 = "download"
            r7 = 1
            if (r5 == 0) goto L_0x0045
            if (r5 != r7) goto L_0x003d
            java.lang.Object r1 = r3.L$1
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r3 = r3.L$0
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            kotlin.ResultKt.b(r2)
            r4 = r0
            r0 = r3
            r2 = r6
            goto L_0x024c
        L_0x003d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0045:
            kotlin.ResultKt.b(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r5 = r29.iterator()
        L_0x0051:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x0225
            java.lang.Object r8 = r5.next()
            com.transsion.baselib.db.download.DownloadRange r8 = (com.transsion.baselib.db.download.DownloadRange) r8
            boolean r9 = r8.isRangeDownloadSuccess()
            if (r9 != 0) goto L_0x0070
            long r9 = r8.getRangeSize()
            r11 = 3145728(0x300000, double:1.554196E-317)
            long r11 = r26 + r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L_0x007a
        L_0x0070:
            r0 = r2
            r22 = r3
            r30 = r4
            r16 = r5
            r2 = r6
            goto L_0x0216
        L_0x007a:
            lg.a$a r9 = lg.a.f27369a
            int r10 = r8.getRangeId()
            long r11 = r8.getStart()
            long r13 = r8.getEnd()
            r30 = r4
            r15 = r5
            long r4 = r8.getProgress()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r16 = r15
            java.lang.String r15 = "checkOldRanges, rangeId:"
            r7.append(r15)
            r7.append(r10)
            java.lang.String r10 = ",start:"
            r7.append(r10)
            r7.append(r11)
            java.lang.String r10 = ",end:"
            r7.append(r10)
            r7.append(r13)
            java.lang.String r10 = ",progress:"
            r7.append(r10)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            r5 = 1
            r9.c(r6, r4, r5)
            kotlin.jvm.internal.Ref$LongRef r4 = new kotlin.jvm.internal.Ref$LongRef
            r4.<init>()
            r9 = -1
            r4.element = r9
            kotlin.jvm.internal.Ref$LongRef r5 = new kotlin.jvm.internal.Ref$LongRef
            r5.<init>()
            r5.element = r9
            long r9 = r8.totalProgress()
            long r11 = r8.getEnd()
        L_0x00d6:
            long r13 = r4.element
            int r7 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r7 >= 0) goto L_0x020b
            long r0 = r5.element
            r17 = 0
            int r0 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            r19 = 1
            if (r0 >= 0) goto L_0x00eb
            long r0 = r8.getStart()
            goto L_0x00ed
        L_0x00eb:
            long r0 = r13 + r19
        L_0x00ed:
            r5.element = r0
            long r0 = r0 + r26
            long r0 = r0 - r19
            r4.element = r0
            int r0 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r0 < 0) goto L_0x00fb
            r4.element = r11
        L_0x00fb:
            long r0 = r4.element
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0104
            r0 = r26
            goto L_0x010e
        L_0x0104:
            long r0 = r5.element
            int r7 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r7 <= 0) goto L_0x010c
            long r17 = r9 - r0
        L_0x010c:
            r0 = r17
        L_0x010e:
            long r13 = r5.element
            long r17 = r8.getStart()
            int r7 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            java.lang.String r13 = ", progress:"
            java.lang.String r14 = ", end:"
            java.lang.String r15 = ", start:"
            if (r7 != 0) goto L_0x017f
            r17 = r11
            long r11 = r4.element
            r8.setEnd(r11)
            r8.setProgress(r0)
            lg.a$a r7 = lg.a.f27369a
            int r11 = r8.getRangeId()
            r19 = r2
            r12 = r3
            long r2 = r5.element
            r21 = r5
            r20 = r6
            long r5 = r4.element
            r22 = r12
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r23 = r4
            java.lang.String r4 = "checkOldRanges,oldRange rangeId:"
            r12.append(r4)
            r12.append(r11)
            r12.append(r15)
            r12.append(r2)
            r12.append(r14)
            r12.append(r5)
            r12.append(r13)
            r12.append(r0)
            java.lang.String r0 = ", totalProgress:"
            r12.append(r0)
            r12.append(r9)
            java.lang.String r0 = r12.toString()
            r2 = r20
            r1 = 1
            r7.c(r2, r0, r1)
            r0 = r25
            r1 = r29
            r6 = r2
            r11 = r17
            r2 = r19
            r5 = r21
            r3 = r22
            r4 = r23
            goto L_0x00d6
        L_0x017f:
            r19 = r2
            r22 = r3
            r23 = r4
            r21 = r5
            r2 = r6
            r17 = r11
            com.transsion.baselib.db.download.DownloadRange r3 = new com.transsion.baselib.db.download.DownloadRange
            r3.<init>()
            int r4 = r8.getThreadId()
            r3.setThreadId(r4)
            r4 = r21
            long r5 = r4.element
            r7 = r23
            long r11 = r7.element
            long r5 = r5 + r11
            int r5 = androidx.collection.s.a(r5)
            r3.setRangeId(r5)
            java.lang.String r5 = r8.getResourceId()
            r3.setResourceId(r5)
            long r5 = r4.element
            r3.setStart(r5)
            long r5 = r7.element
            r3.setEnd(r5)
            r3.setProgress(r0)
            lg.a$a r5 = lg.a.f27369a
            int r6 = r3.getRangeId()
            long r11 = r4.element
            r20 = r8
            r23 = r9
            long r8 = r7.element
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r4 = "checkOldRanges,newRange rangeId:"
            r10.append(r4)
            r10.append(r6)
            r10.append(r15)
            r10.append(r11)
            r10.append(r14)
            r10.append(r8)
            r10.append(r13)
            r10.append(r0)
            java.lang.String r0 = r10.toString()
            r1 = 1
            r5.c(r2, r0, r1)
            r0 = r19
            boolean r1 = r0.add(r3)
            kotlin.coroutines.jvm.internal.Boxing.a(r1)
            r1 = r29
            r6 = r2
            r4 = r7
            r11 = r17
            r8 = r20
            r5 = r21
            r3 = r22
            r9 = r23
            r2 = r0
            r0 = r25
            goto L_0x00d6
        L_0x020b:
            r0 = r25
            r1 = r29
            r4 = r30
            r5 = r16
            r7 = 1
            goto L_0x0051
        L_0x0216:
            r1 = r29
            r4 = r30
            r6 = r2
            r5 = r16
            r3 = r22
            r7 = 1
            r2 = r0
            r0 = r25
            goto L_0x0051
        L_0x0225:
            r0 = r2
            r22 = r3
            r30 = r4
            r2 = r6
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x026c
            r1 = r29
            r1.addAll(r0)
            r0 = r28
            r3 = r22
            r3.L$0 = r0
            r3.L$1 = r1
            r4 = 1
            r3.label = r4
            r4 = r25
            java.lang.Object r3 = r4.n(r1, r3)
            r5 = r30
            if (r3 != r5) goto L_0x024c
            return r5
        L_0x024c:
            lg.a$a r3 = lg.a.f27369a
            java.util.List r0 = r0.getDownloadRanges()
            int r0 = r0.size()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "checkOldRanges, set new range, size:"
            r5.append(r6)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r5 = 1
            r3.c(r2, r0, r5)
            goto L_0x0270
        L_0x026c:
            r4 = r25
            r1 = r29
        L_0x0270:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.task.DownloadTaskUtil.d(long, com.transsion.baselib.db.download.DownloadBean, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadBean");
        String path = downloadBean.getPath();
        if (path == null || path.length() == 0) {
            downloadBean.setPath(DownloadUtil.f2283a.s(downloadBean));
            a.C0299a aVar = a.f27369a;
            String path2 = downloadBean.getPath();
            aVar.p("download", new String[]{"DownloadTaskImpl 新任务, set download path, path = " + path2}, true);
        }
    }

    public final long f(DownloadBean downloadBean, DownloadTaskImpl2 downloadTaskImpl2, c cVar) {
        Intrinsics.h(downloadBean, "downloadBean");
        Intrinsics.h(downloadTaskImpl2, "downloadTask");
        ArrayList<DownloadRange> arrayList = new ArrayList<>();
        arrayList.addAll(downloadBean.getDownloadRanges());
        AtomicLong atomicLong = new AtomicLong(0);
        for (DownloadRange downloadRange : arrayList) {
            if (!downloadRange.getReDownload() && downloadRange.getProgress() > 0) {
                atomicLong.getAndAdd(downloadRange.getProgress());
            }
        }
        long j11 = atomicLong.get();
        synchronized (downloadTaskImpl2) {
            try {
                downloadBean.setProgress(j11);
                if (downloadBean.isPreDownload() && j11 >= 5242880 && cVar != null) {
                    cVar.I(downloadBean);
                }
                a.C0299a aVar = a.f27369a;
                Long size = downloadBean.getSize();
                boolean isPreDownload = downloadBean.isPreDownload();
                a.C0299a.f(aVar, "DownloadThread", "------------total size:" + size + " progress:" + j11 + ", isPreDownload: " + isPreDownload, false, 4, (Object) null);
                Unit unit = Unit.f74408a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return j11;
    }

    public final boolean i() {
        return ((Boolean) f70715d.getValue()).booleanValue();
    }

    public final boolean j() {
        return ((Boolean) f70714c.getValue()).booleanValue();
    }

    public final List k(int i11, DownloadBean downloadBean) {
        long j11;
        Intrinsics.h(downloadBean, "downloadBean");
        long j12 = 0;
        if (downloadBean.getCurrentOffset() > 0) {
            long currentOffset = downloadBean.getCurrentOffset();
            Long size = downloadBean.getSize();
            if (size != null) {
                j11 = size.longValue();
            } else {
                j11 = 0;
            }
            if (currentOffset < j11) {
                j12 = downloadBean.getCurrentOffset();
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<DownloadRange> arrayList2 = new ArrayList<>();
        arrayList2.addAll(downloadBean.getDownloadRanges());
        for (DownloadRange downloadRange : arrayList2) {
            if (!downloadRange.isRangeDownloadSuccess() && !downloadRange.isDownloading()) {
                if (!downloadBean.isDownloadingPlay() || downloadRange.getEnd() >= j12) {
                    arrayList.add(downloadRange);
                    if (arrayList.size() >= i11) {
                        break;
                    }
                }
            }
        }
        if (arrayList.size() < i11) {
            for (DownloadRange downloadRange2 : arrayList2) {
                if (!downloadRange2.isRangeDownloadSuccess() && !downloadRange2.isDownloading() && !arrayList.contains(downloadRange2)) {
                    arrayList.add(downloadRange2);
                    if (arrayList.size() >= i11) {
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.transsion.baselib.db.download.DownloadRange} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0082 A[Catch:{ all -> 0x0110 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object n(java.util.List r22, kotlin.coroutines.Continuation r23) {
        /*
            r21 = this;
            r0 = r23
            boolean r1 = r0 instanceof com.transsnet.downloader.core.task.DownloadTaskUtil$updateDBRanges$1
            if (r1 == 0) goto L_0x0017
            r1 = r0
            com.transsnet.downloader.core.task.DownloadTaskUtil$updateDBRanges$1 r1 = (com.transsnet.downloader.core.task.DownloadTaskUtil$updateDBRanges$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.label = r2
            r2 = r21
            goto L_0x001e
        L_0x0017:
            com.transsnet.downloader.core.task.DownloadTaskUtil$updateDBRanges$1 r1 = new com.transsnet.downloader.core.task.DownloadTaskUtil$updateDBRanges$1
            r2 = r21
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r1.label
            java.lang.String r5 = "updateDBRanges, size= "
            r6 = 1
            if (r4 == 0) goto L_0x0045
            if (r4 != r6) goto L_0x003d
            java.lang.Object r4 = r1.L$2
            com.transsion.baselib.db.download.DownloadRange r4 = (com.transsion.baselib.db.download.DownloadRange) r4
            java.lang.Object r7 = r1.L$1
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r1.L$0
            java.util.List r8 = (java.util.List) r8
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x0110 }
            goto L_0x009e
        L_0x003d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0045:
            kotlin.ResultKt.b(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4 = r22
            java.util.Collection r4 = (java.util.Collection) r4
            r0.addAll(r4)
            lg.a$a r7 = lg.a.f27369a     // Catch:{ all -> 0x0110 }
            java.lang.String r8 = "Download_TaskImpl"
            int r4 = r0.size()     // Catch:{ all -> 0x0110 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0110 }
            r9.<init>()     // Catch:{ all -> 0x0110 }
            r9.append(r5)     // Catch:{ all -> 0x0110 }
            r9.append(r4)     // Catch:{ all -> 0x0110 }
            java.lang.String r4 = " ------------------start"
            r9.append(r4)     // Catch:{ all -> 0x0110 }
            java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x0110 }
            r11 = 4
            r12 = 0
            r10 = 0
            lg.a.C0299a.v(r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0110 }
            java.util.Iterator r4 = r0.iterator()     // Catch:{ all -> 0x0110 }
            r8 = r0
            r7 = r4
        L_0x007c:
            boolean r0 = r7.hasNext()     // Catch:{ all -> 0x0110 }
            if (r0 == 0) goto L_0x00eb
            java.lang.Object r0 = r7.next()     // Catch:{ all -> 0x0110 }
            r4 = r0
            com.transsion.baselib.db.download.DownloadRange r4 = (com.transsion.baselib.db.download.DownloadRange) r4     // Catch:{ all -> 0x0110 }
            com.transsnet.downloader.core.task.DownloadTaskUtil r0 = f70712a     // Catch:{ all -> 0x0110 }
            lj.n0 r0 = r0.l()     // Catch:{ all -> 0x0110 }
            r1.L$0 = r8     // Catch:{ all -> 0x0110 }
            r1.L$1 = r7     // Catch:{ all -> 0x0110 }
            r1.L$2 = r4     // Catch:{ all -> 0x0110 }
            r1.label = r6     // Catch:{ all -> 0x0110 }
            java.lang.Object r0 = r0.d(r4, r1)     // Catch:{ all -> 0x0110 }
            if (r0 != r3) goto L_0x009e
            return r3
        L_0x009e:
            lg.a$a r9 = lg.a.f27369a     // Catch:{ all -> 0x0110 }
            java.lang.String r10 = "Download_TaskImpl"
            int r0 = r4.getRangeId()     // Catch:{ all -> 0x0110 }
            long r11 = r4.getStart()     // Catch:{ all -> 0x0110 }
            long r13 = r4.getEnd()     // Catch:{ all -> 0x0110 }
            r22 = r7
            long r6 = r4.getProgress()     // Catch:{ all -> 0x0110 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0110 }
            r4.<init>()     // Catch:{ all -> 0x0110 }
            java.lang.String r15 = "updateDBRanges,rangeId = "
            r4.append(r15)     // Catch:{ all -> 0x0110 }
            r4.append(r0)     // Catch:{ all -> 0x0110 }
            java.lang.String r0 = ", start = "
            r4.append(r0)     // Catch:{ all -> 0x0110 }
            r4.append(r11)     // Catch:{ all -> 0x0110 }
            java.lang.String r0 = ", end = "
            r4.append(r0)     // Catch:{ all -> 0x0110 }
            r4.append(r13)     // Catch:{ all -> 0x0110 }
            java.lang.String r0 = ", progress = "
            r4.append(r0)     // Catch:{ all -> 0x0110 }
            r4.append(r6)     // Catch:{ all -> 0x0110 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x0110 }
            java.lang.String[] r11 = new java.lang.String[]{r0}     // Catch:{ all -> 0x0110 }
            r13 = 4
            r14 = 0
            r12 = 0
            lg.a.C0299a.r(r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0110 }
            r7 = r22
            r6 = 1
            goto L_0x007c
        L_0x00eb:
            lg.a$a r15 = lg.a.f27369a     // Catch:{ all -> 0x0110 }
            java.lang.String r16 = "Download_TaskImpl"
            int r0 = r8.size()     // Catch:{ all -> 0x0110 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0110 }
            r1.<init>()     // Catch:{ all -> 0x0110 }
            r1.append(r5)     // Catch:{ all -> 0x0110 }
            r1.append(r0)     // Catch:{ all -> 0x0110 }
            java.lang.String r0 = " ------------------end"
            r1.append(r0)     // Catch:{ all -> 0x0110 }
            java.lang.String r17 = r1.toString()     // Catch:{ all -> 0x0110 }
            r19 = 4
            r20 = 0
            r18 = 0
            lg.a.C0299a.v(r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x0110 }
        L_0x0110:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.task.DownloadTaskUtil.n(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
