package com.transsnet.downloader.proxy;

import android.app.Application;
import androidx.collection.s;
import com.blankj.utilcode.util.Utils;
import com.danikula.videocache.m;
import com.danikula.videocache.q;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.task.DownloadTaskUtil;
import com.transsnet.downloader.util.DownloadUtil;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lj.n0;
import ny.d;

/* compiled from: source */
public final class DownloadFileCache implements com.danikula.videocache.a {

    /* renamed from: a  reason: collision with root package name */
    private final long f2263a = 3145728;

    /* renamed from: b  reason: collision with root package name */
    private long f2264b = 3145728;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f2265c = LazyKt.b(new a());

    /* renamed from: d  reason: collision with root package name */
    private RandomAccessFile f2266d;

    /* renamed from: e  reason: collision with root package name */
    private DownloadBean f2267e;

    /* renamed from: f  reason: collision with root package name */
    private String f2268f;

    /* renamed from: g  reason: collision with root package name */
    private c f2269g;

    /* renamed from: h  reason: collision with root package name */
    private ConcurrentHashMap f2270h = new ConcurrentHashMap();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public DownloadRange f2271i;

    /* renamed from: j  reason: collision with root package name */
    private int f2272j;

    /* renamed from: k  reason: collision with root package name */
    private String f2273k = "";
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public long f2274l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public m f2275m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f2276n = true;

    /* renamed from: o  reason: collision with root package name */
    private final d f2277o = new a(this);

    /* compiled from: source */
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadFileCache f71565a;

        a(DownloadFileCache downloadFileCache) {
            this.f71565a = downloadFileCache;
        }

        public void h(DownloadBean downloadBean, int i11) {
            m d11;
            m d12;
            Intrinsics.h(downloadBean, "bean");
            if (this.f71565a.f2271i != null && (d11 = this.f71565a.f2275m) != null && d11.b()) {
                long b11 = this.f71565a.f2274l + ((long) 8192);
                DownloadRange c11 = this.f71565a.f2271i;
                Intrinsics.e(c11);
                if (b11 <= c11.totalProgress() && (d12 = this.f71565a.f2275m) != null) {
                    d12.c();
                }
            }
        }
    }

    private final void g(long j11) {
        boolean z10;
        Boolean bool;
        Boolean bool2;
        Object obj;
        Long l11;
        Long l12;
        DownloadRange downloadRange;
        long j12 = j11;
        DownloadRange downloadRange2 = this.f2271i;
        if (downloadRange2 != null) {
            Intrinsics.e(downloadRange2);
            if (downloadRange2.contains(j12)) {
                return;
            }
        }
        if (this.f2267e == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        q.a("checkDownloadNewV2Ranges = " + z10);
        DownloadBean downloadBean = this.f2267e;
        if (downloadBean != null) {
            DownloadRange downloadRange3 = this.f2271i;
            Iterator<DownloadRange> it = downloadBean.getDownloadRanges().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DownloadRange next = it.next();
                if (next.contains(j12)) {
                    this.f2272j = next.getThreadIndex();
                    this.f2271i = next;
                    break;
                }
            }
            a.C0299a aVar = lg.a.f27369a;
            int i11 = this.f2272j;
            DownloadRange downloadRange4 = this.f2271i;
            Long l13 = null;
            if (downloadRange4 != null) {
                bool = Boolean.valueOf(downloadRange4.isDownloading());
            } else {
                bool = null;
            }
            DownloadRange downloadRange5 = this.f2271i;
            if (downloadRange5 != null) {
                bool2 = Boolean.valueOf(downloadRange5.isRangeDownloadSuccess());
            } else {
                bool2 = null;
            }
            DownloadRange downloadRange6 = this.f2271i;
            if (downloadRange6 != null) {
                obj = Integer.valueOf(downloadRange6.getRangeId());
            } else {
                obj = "range is null";
            }
            DownloadRange downloadRange7 = this.f2271i;
            if (downloadRange7 != null) {
                l11 = Long.valueOf(downloadRange7.getStart());
            } else {
                l11 = null;
            }
            DownloadRange downloadRange8 = this.f2271i;
            if (downloadRange8 != null) {
                l12 = Long.valueOf(downloadRange8.getEnd());
            } else {
                l12 = null;
            }
            DownloadRange downloadRange9 = this.f2271i;
            if (downloadRange9 != null) {
                l13 = Long.valueOf(downloadRange9.getProgress());
            }
            String resourceId = downloadBean.getResourceId();
            String name = downloadBean.getName();
            StringBuilder sb2 = new StringBuilder();
            DownloadRange downloadRange10 = downloadRange3;
            sb2.append("download&play checkDownloadNewV2Ranges, offset=");
            sb2.append(j12);
            sb2.append(",index = ");
            sb2.append(i11);
            sb2.append(" \n                  currentRange, isDownloading: ");
            sb2.append(bool);
            sb2.append(", downloadSuccess: ");
            sb2.append(bool2);
            sb2.append("\n                  rangeId: ");
            sb2.append(obj);
            sb2.append(", start: ");
            sb2.append(l11);
            sb2.append(", end: ");
            sb2.append(l12);
            sb2.append(",progress: ");
            sb2.append(l13);
            sb2.append("\n                  resourceId:");
            sb2.append(resourceId);
            sb2.append(",name:");
            sb2.append(name);
            sb2.append("\n                ");
            aVar.c("download", StringsKt.n(sb2.toString()), true);
            DownloadRange downloadRange11 = this.f2271i;
            if (downloadRange11 != null) {
                Intrinsics.e(downloadRange11);
                if (!downloadRange11.isDownloading()) {
                    DownloadRange downloadRange12 = this.f2271i;
                    Intrinsics.e(downloadRange12);
                    if (!downloadRange12.isRangeDownloadSuccess() && nh.m.f34545a.e()) {
                        c cVar = this.f2269g;
                        if (cVar != null) {
                            String resourceId2 = downloadBean.getResourceId();
                            int i12 = this.f2272j;
                            DownloadRange downloadRange13 = this.f2271i;
                            Intrinsics.e(downloadRange13);
                            downloadRange = downloadRange10;
                            cVar.a(resourceId2, i12, downloadRange, downloadRange13);
                        } else {
                            downloadRange = downloadRange10;
                        }
                        for (Map.Entry entry : this.f2270h.entrySet()) {
                            Object key = entry.getKey();
                            String resourceId3 = downloadBean.getResourceId();
                            if (resourceId3 == null) {
                                resourceId3 = downloadBean.getUrl();
                            }
                            if (Intrinsics.c(key, resourceId3)) {
                                String resourceId4 = downloadBean.getResourceId();
                                int i13 = this.f2272j;
                                DownloadRange downloadRange14 = this.f2271i;
                                Intrinsics.e(downloadRange14);
                                ((c) entry.getValue()).a(resourceId4, i13, downloadRange, downloadRange14);
                            }
                        }
                    }
                }
            }
        }
    }

    private final void h(String str, long j11) {
        List<DownloadRange> list;
        String str2;
        String str3;
        String str4;
        Object obj;
        List<DownloadRange> list2;
        List<DownloadRange> downloadRanges;
        DownloadBean downloadBean = this.f2267e;
        if (downloadBean != null) {
            list = downloadBean.getDownloadRanges();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            DownloadBean downloadBean2 = this.f2267e;
            Intrinsics.e(downloadBean2);
            for (DownloadRange next : downloadBean2.getDownloadRanges()) {
                if (next.contains(j11)) {
                    DownloadRange downloadRange = this.f2271i;
                    long start = next.getStart();
                    if (j11 <= next.totalProgress() && start <= j11) {
                        this.f2271i = next;
                        r(str + "_range1", str + " 暂停当前线程，启动新线程下载, 已经下载，直接返回, offset = " + j11 + ", rangeId = " + next.getRangeId());
                    } else if (j11 < next.getStart() + next.getProgress() + this.f2264b) {
                        this.f2271i = next;
                        r(str + "_range2", str + " 暂停当前线程，启动新线程下载, 小于阈值，等待下载,只的启动线程，不处理range, offset = " + j11);
                    } else {
                        if (next.getEnd() - j11 < this.f2264b) {
                            r(str + "_range3", str + " 暂停当前线程，启动新线程下载, 新增分片小于阈值，使用阈值大小, offset = " + j11);
                            j11 = next.getEnd() - this.f2264b;
                        } else {
                            r(str + "_range4", str + " 暂停当前线程，启动新线程下载, 新增分片大于阈值, offset = " + j11);
                        }
                        if (nh.m.f34545a.e()) {
                            DownloadRange downloadRange2 = new DownloadRange();
                            DownloadBean downloadBean3 = this.f2267e;
                            if (downloadBean3 == null || (obj = downloadBean3.getResourceId()) == null) {
                                obj = 0;
                            }
                            downloadRange2.setThreadId(obj.hashCode());
                            downloadRange2.setRangeId(s.a(next.getEnd() + j11));
                            downloadRange2.setResourceId(next.getResourceId());
                            downloadRange2.setStart(j11);
                            downloadRange2.setEnd(next.getEnd());
                            downloadRange2.setProgress(0);
                            next.setEnd(downloadRange2.getStart() - 1);
                            DownloadBean downloadBean4 = this.f2267e;
                            if (!(downloadBean4 == null || (downloadRanges = downloadBean4.getDownloadRanges()) == null)) {
                                downloadRanges.add(downloadRange2);
                            }
                            this.f2271i = downloadRange2;
                            DownloadBean downloadBean5 = this.f2267e;
                            if (downloadBean5 != null) {
                                list2 = downloadBean5.getDownloadRanges();
                            } else {
                                list2 = null;
                            }
                            s(list2);
                        }
                    }
                    DownloadRange downloadRange3 = this.f2271i;
                    if (downloadRange3 != null) {
                        Intrinsics.e(downloadRange3);
                        if (!downloadRange3.isRangeDownloadSuccess()) {
                            DownloadRange downloadRange4 = this.f2271i;
                            Intrinsics.e(downloadRange4);
                            if (!downloadRange4.isDownloading() && nh.m.f34545a.e()) {
                                c cVar = this.f2269g;
                                if (cVar != null) {
                                    DownloadBean downloadBean6 = this.f2267e;
                                    if (downloadBean6 != null) {
                                        str4 = downloadBean6.getResourceId();
                                    } else {
                                        str4 = null;
                                    }
                                    int i11 = this.f2272j;
                                    DownloadRange downloadRange5 = this.f2271i;
                                    Intrinsics.e(downloadRange5);
                                    cVar.a(str4, i11, downloadRange, downloadRange5);
                                }
                                for (Map.Entry entry : this.f2270h.entrySet()) {
                                    Object key = entry.getKey();
                                    DownloadBean downloadBean7 = this.f2267e;
                                    if (downloadBean7 == null || (str2 = downloadBean7.getResourceId()) == null) {
                                        DownloadBean downloadBean8 = this.f2267e;
                                        if (downloadBean8 != null) {
                                            str2 = downloadBean8.getUrl();
                                        } else {
                                            str2 = null;
                                        }
                                    }
                                    if (Intrinsics.c(key, str2)) {
                                        c cVar2 = (c) entry.getValue();
                                        DownloadBean downloadBean9 = this.f2267e;
                                        if (downloadBean9 != null) {
                                            str3 = downloadBean9.getResourceId();
                                        } else {
                                            str3 = null;
                                        }
                                        int i12 = this.f2272j;
                                        DownloadRange downloadRange6 = this.f2271i;
                                        Intrinsics.e(downloadRange6);
                                        cVar2.a(str3, i12, downloadRange, downloadRange6);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final n0 k() {
        return (n0) this.f2265c.getValue();
    }

    /* access modifiers changed from: private */
    public static final n0 m() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).q1();
    }

    private final void r(String str, String str2) {
        if (!Intrinsics.c(this.f2273k, str)) {
            this.f2273k = str;
            q.a("================range,  " + str2);
        }
    }

    private final void s(List list) {
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(collection);
            if (arrayList.size() > 1) {
                CollectionsKt.A(arrayList, new DownloadFileCache$updateDBRanges$lambda$6$$inlined$sortBy$1());
            }
            list.clear();
            list.addAll(arrayList);
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadFileCache$updateDBRanges$1(list, this, (Continuation<? super DownloadFileCache$updateDBRanges$1>) null), 3, (Object) null);
        }
    }

    public long A() {
        Long size;
        DownloadBean downloadBean = this.f2267e;
        if (downloadBean == null || (size = downloadBean.getSize()) == null) {
            return 0;
        }
        return size.longValue();
    }

    public void B() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5 = null;
        try {
            DownloadBean downloadBean = this.f2267e;
            if (downloadBean != null) {
                str3 = downloadBean.getPath();
            } else {
                str3 = null;
            }
            if (str3 != null) {
                if (str3.length() != 0) {
                    q.b("1-path create");
                    DownloadBean downloadBean2 = this.f2267e;
                    if (downloadBean2 != null) {
                        str4 = downloadBean2.getPath();
                    } else {
                        str4 = null;
                    }
                    this.f2266d = new RandomAccessFile(str4, CampaignEx.JSON_KEY_AD_R);
                    return;
                }
            }
            q.b("path is null, is not downloading");
        } catch (Throwable th2) {
            DownloadBean downloadBean3 = this.f2267e;
            if (downloadBean3 != null) {
                str5 = downloadBean3.getPath();
            }
            q.b("2--path = " + str5 + ",error = " + th2);
        }
    }

    public void C(long j11) {
        Object obj;
        List<DownloadRange> list;
        String str;
        String str2;
        String str3;
        List<DownloadRange> downloadRanges;
        String str4;
        if (DownloadTaskUtil.f70712a.j()) {
            g(j11);
            return;
        }
        DownloadRange downloadRange = this.f2271i;
        String str5 = null;
        if (downloadRange == null) {
            a.C0299a aVar = lg.a.f27369a;
            DownloadBean downloadBean = this.f2267e;
            if (downloadBean != null) {
                str4 = downloadBean.getResourceId();
            } else {
                str4 = null;
            }
            DownloadBean downloadBean2 = this.f2267e;
            if (downloadBean2 != null) {
                str5 = downloadBean2.getName();
            }
            aVar.i("download", "download&play currentRangeNull currentRange is null, offset = " + j11 + ",resourceId=" + str4 + ",,name=" + str5, true);
            return;
        }
        Intrinsics.e(downloadRange);
        long start = downloadRange.getStart();
        DownloadRange downloadRange2 = this.f2271i;
        Intrinsics.e(downloadRange2);
        if (j11 > downloadRange2.totalProgress() || start > j11) {
            DownloadRange downloadRange3 = this.f2271i;
            Intrinsics.e(downloadRange3);
            if (j11 < downloadRange3.getStart()) {
                h("beforeRange", j11);
                return;
            }
            DownloadRange downloadRange4 = this.f2271i;
            Intrinsics.e(downloadRange4);
            if (j11 < downloadRange4.getEnd()) {
                DownloadRange downloadRange5 = this.f2271i;
                Intrinsics.e(downloadRange5);
                long start2 = downloadRange5.getStart();
                DownloadRange downloadRange6 = this.f2271i;
                Intrinsics.e(downloadRange6);
                if (j11 < start2 + downloadRange6.getProgress() + this.f2264b) {
                    r("currentRange21", "当前分片内，快进小于阈值，等待下载, offset = " + j11);
                    return;
                }
                DownloadRange downloadRange7 = this.f2271i;
                Intrinsics.e(downloadRange7);
                if (downloadRange7.getEnd() - j11 < this.f2264b) {
                    r("currentRange22", "当前分片内，（暂停当前线程，启动新线程下载）快进 新增分片小于阈值，使用阈值大小, offset = " + j11);
                    DownloadRange downloadRange8 = this.f2271i;
                    Intrinsics.e(downloadRange8);
                    j11 = downloadRange8.getEnd() - this.f2264b;
                } else {
                    r("currentRange23", "当前分片内，（暂停当前线程，启动新线程下载）快进 新增分片大于阈值, offset = " + j11);
                }
                if (nh.m.f34545a.e()) {
                    DownloadRange downloadRange9 = new DownloadRange();
                    DownloadBean downloadBean3 = this.f2267e;
                    if (downloadBean3 == null || (obj = downloadBean3.getResourceId()) == null) {
                        obj = 0;
                    }
                    downloadRange9.setThreadId(obj.hashCode());
                    DownloadRange downloadRange10 = this.f2271i;
                    Intrinsics.e(downloadRange10);
                    downloadRange9.setRangeId(s.a(downloadRange10.getEnd() + j11));
                    DownloadRange downloadRange11 = this.f2271i;
                    Intrinsics.e(downloadRange11);
                    downloadRange9.setResourceId(downloadRange11.getResourceId());
                    downloadRange9.setStart(j11);
                    DownloadRange downloadRange12 = this.f2271i;
                    Intrinsics.e(downloadRange12);
                    downloadRange9.setEnd(downloadRange12.getEnd());
                    downloadRange9.setProgress(0);
                    DownloadRange downloadRange13 = this.f2271i;
                    Intrinsics.e(downloadRange13);
                    downloadRange13.setEnd(downloadRange9.getStart() - 1);
                    DownloadBean downloadBean4 = this.f2267e;
                    if (!(downloadBean4 == null || (downloadRanges = downloadBean4.getDownloadRanges()) == null)) {
                        downloadRanges.add(downloadRange9);
                    }
                    DownloadRange downloadRange14 = this.f2271i;
                    this.f2271i = downloadRange9;
                    DownloadBean downloadBean5 = this.f2267e;
                    if (downloadBean5 != null) {
                        list = downloadBean5.getDownloadRanges();
                    } else {
                        list = null;
                    }
                    s(list);
                    c cVar = this.f2269g;
                    if (cVar != null) {
                        DownloadBean downloadBean6 = this.f2267e;
                        if (downloadBean6 != null) {
                            str3 = downloadBean6.getResourceId();
                        } else {
                            str3 = null;
                        }
                        cVar.a(str3, this.f2272j, downloadRange14, downloadRange9);
                    }
                    for (Map.Entry entry : this.f2270h.entrySet()) {
                        Object key = entry.getKey();
                        DownloadBean downloadBean7 = this.f2267e;
                        if (downloadBean7 == null || (str = downloadBean7.getResourceId()) == null) {
                            DownloadBean downloadBean8 = this.f2267e;
                            if (downloadBean8 != null) {
                                str = downloadBean8.getUrl();
                            } else {
                                str = null;
                            }
                        }
                        if (Intrinsics.c(key, str)) {
                            c cVar2 = (c) entry.getValue();
                            DownloadBean downloadBean9 = this.f2267e;
                            if (downloadBean9 != null) {
                                str2 = downloadBean9.getResourceId();
                            } else {
                                str2 = null;
                            }
                            cVar2.a(str2, this.f2272j, downloadRange14, downloadRange9);
                        }
                    }
                    return;
                }
                return;
            }
            h("afterRange", j11);
            return;
        }
        r("currentRange1", "当前分片已下载进度内，不做任何处理，直接返回, offset = " + j11);
    }

    public int D(byte[] bArr, long j11, int i11, String str) {
        long j12;
        int i12;
        Long l11;
        Integer num;
        Long l12;
        Long l13;
        RandomAccessFile randomAccessFile;
        long j13;
        Intrinsics.h(bArr, "buffer");
        Intrinsics.h(str, "url");
        if (this.f2266d == null) {
            B();
        }
        RandomAccessFile randomAccessFile2 = this.f2266d;
        if (randomAccessFile2 != null) {
            j12 = randomAccessFile2.length();
        } else {
            j12 = 0;
        }
        if (j12 == 0) {
            DownloadRange downloadRange = this.f2271i;
            if (downloadRange != null) {
                j13 = downloadRange.getProgress();
            } else {
                j13 = 0;
            }
            if (j13 > 0) {
                q.f("read error, create new data file");
                B();
            }
        }
        RandomAccessFile randomAccessFile3 = this.f2266d;
        if (randomAccessFile3 != null) {
            randomAccessFile3.seek(j11);
        }
        DownloadRange downloadRange2 = this.f2271i;
        Intrinsics.e(downloadRange2);
        if (j11 <= downloadRange2.totalProgress() && (randomAccessFile = this.f2266d) != null) {
            i12 = randomAccessFile.read(bArr, 0, i11);
        } else {
            i12 = -1;
        }
        if (i12 == -1) {
            RandomAccessFile randomAccessFile4 = this.f2266d;
            Long l14 = null;
            if (randomAccessFile4 != null) {
                l11 = Long.valueOf(randomAccessFile4.length());
            } else {
                l11 = null;
            }
            DownloadRange downloadRange3 = this.f2271i;
            if (downloadRange3 != null) {
                num = Integer.valueOf(downloadRange3.getRangeId());
            } else {
                num = null;
            }
            DownloadRange downloadRange4 = this.f2271i;
            if (downloadRange4 != null) {
                l12 = Long.valueOf(downloadRange4.getStart());
            } else {
                l12 = null;
            }
            DownloadRange downloadRange5 = this.f2271i;
            if (downloadRange5 != null) {
                l13 = Long.valueOf(downloadRange5.getEnd());
            } else {
                l13 = null;
            }
            DownloadRange downloadRange6 = this.f2271i;
            if (downloadRange6 != null) {
                l14 = Long.valueOf(downloadRange6.totalProgress());
            }
            q.b("read -1, dataFile created & length= " + l11 + ", rangeId = " + num + ", offset = " + j11 + " , start =  " + l12 + ",end =  " + l13 + ", totalProgress = " + l14);
        }
        return i12;
    }

    public void E(long j11) {
        boolean z10;
        Object obj;
        Long l11;
        Long l12;
        Long l13;
        String str;
        if (!DownloadTaskUtil.f70712a.j()) {
            DownloadRange downloadRange = this.f2271i;
            if (downloadRange != null) {
                Intrinsics.e(downloadRange);
                long start = downloadRange.getStart();
                DownloadRange downloadRange2 = this.f2271i;
                Intrinsics.e(downloadRange2);
                if (j11 <= downloadRange2.getEnd() && start <= j11) {
                    return;
                }
            }
            if (this.f2267e == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            q.a("check  downloadBean = " + z10);
            DownloadBean downloadBean = this.f2267e;
            if (downloadBean != null) {
                Iterator<DownloadRange> it = downloadBean.getDownloadRanges().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DownloadRange next = it.next();
                    if (next.contains(j11)) {
                        this.f2272j = next.getThreadIndex();
                        this.f2271i = next;
                        break;
                    }
                }
                a.C0299a aVar = lg.a.f27369a;
                int i11 = this.f2272j;
                DownloadRange downloadRange3 = this.f2271i;
                if (downloadRange3 != null) {
                    obj = Integer.valueOf(downloadRange3.getRangeId());
                } else {
                    obj = "range is null";
                }
                DownloadRange downloadRange4 = this.f2271i;
                String str2 = null;
                if (downloadRange4 != null) {
                    l11 = Long.valueOf(downloadRange4.getStart());
                } else {
                    l11 = null;
                }
                DownloadRange downloadRange5 = this.f2271i;
                if (downloadRange5 != null) {
                    l12 = Long.valueOf(downloadRange5.getEnd());
                } else {
                    l12 = null;
                }
                DownloadRange downloadRange6 = this.f2271i;
                if (downloadRange6 != null) {
                    l13 = Long.valueOf(downloadRange6.getProgress());
                } else {
                    l13 = null;
                }
                DownloadBean downloadBean2 = this.f2267e;
                if (downloadBean2 != null) {
                    str = downloadBean2.getResourceId();
                } else {
                    str = null;
                }
                DownloadBean downloadBean3 = this.f2267e;
                if (downloadBean3 != null) {
                    str2 = downloadBean3.getName();
                }
                aVar.c("download", StringsKt.n("download&play set new download thread, offset=" + j11 + ",index = " + i11 + " \n                           currentRange.rangeId = " + obj + ", start = " + l11 + ", end = " + l12 + ",\n                           progress = " + l13 + ",resourceId=" + str + ",name=" + str2 + "\n                    "), true);
            }
        }
    }

    public void F(m mVar) {
        Intrinsics.h(mVar, "proxyCache");
        this.f2275m = mVar;
    }

    public long G() {
        DownloadRange downloadRange = this.f2271i;
        if (downloadRange != null) {
            return downloadRange.getEnd();
        }
        return A();
    }

    public boolean H(long j11, int i11, String str) {
        long j12;
        Intrinsics.h(str, "url");
        this.f2274l = j11;
        DownloadBean downloadBean = this.f2267e;
        if (downloadBean != null) {
            downloadBean.setCurrentOffset(j11);
        }
        if (this.f2271i == null) {
            return false;
        }
        RandomAccessFile randomAccessFile = this.f2266d;
        if (randomAccessFile != null) {
            j12 = randomAccessFile.length();
        } else {
            j12 = 0;
        }
        if (j12 < j11) {
            return false;
        }
        DownloadRange downloadRange = this.f2271i;
        Intrinsics.e(downloadRange);
        if (downloadRange.isRangeDownloadSuccess()) {
            return true;
        }
        long j13 = j11 + ((long) i11);
        DownloadRange downloadRange2 = this.f2271i;
        Intrinsics.e(downloadRange2);
        if (j13 > downloadRange2.totalProgress()) {
            return false;
        }
        return true;
    }

    public void close() {
        try {
            RandomAccessFile randomAccessFile = this.f2266d;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.f2273k = "";
        } catch (Throwable unused) {
        }
    }

    public final void f(String str, c cVar) {
        Intrinsics.h(str, "resourceId");
        Intrinsics.h(cVar, "callback");
        this.f2270h.put(str, cVar);
    }

    public final DownloadBean i() {
        return this.f2267e;
    }

    public boolean isCompleted() {
        DownloadBean downloadBean = this.f2267e;
        if (downloadBean == null || downloadBean.getStatus() != 5) {
            return false;
        }
        return true;
    }

    public final d j() {
        return this.f2277o;
    }

    public final boolean l() {
        return this.f2276n;
    }

    public final void n(String str) {
        Intrinsics.h(str, "resourceId");
        this.f2270h.remove(str);
    }

    public final void o() {
        this.f2271i = null;
        this.f2272j = 0;
        this.f2273k = "";
        close();
        this.f2266d = null;
        this.f2275m = null;
        this.f2276n = true;
    }

    public final void p(String str) {
        this.f2268f = str;
    }

    public final void q(DownloadBean downloadBean) {
        long j11;
        Intrinsics.h(downloadBean, "downloadBean");
        this.f2276n = false;
        String name = downloadBean.getName();
        q.e("set new video =  " + name);
        this.f2267e = downloadBean;
        Long size = downloadBean.getSize();
        if (size != null) {
            j11 = size.longValue() / ((long) 120);
        } else {
            j11 = this.f2263a;
        }
        long j12 = this.f2263a;
        if (j11 > j12) {
            j11 = j12;
        }
        this.f2264b = j11;
        DownloadUtil.f2283a.B(downloadBean);
    }

    public String z() {
        String str = this.f2268f;
        if (str != null) {
            return str;
        }
        DownloadBean downloadBean = this.f2267e;
        if (downloadBean == null || downloadBean.getType() != 1) {
            return MimeTypes.VIDEO_MP4;
        }
        return MimeTypes.AUDIO_MPEG;
    }
}
