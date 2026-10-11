/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import android.app.Application;
import android.content.Context;
import androidx.collection.s;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.DownloadTaskImpl$a;
import com.transsnet.downloader.core.DownloadTaskImpl$b;
import com.transsnet.downloader.core.DownloadTaskImpl$checkLastRange$lambda$17$$inlined$sortBy$1;
import com.transsnet.downloader.core.DownloadTaskImpl$handleMultithreadingDownloadOnly$lambda$3$lambda$2$$inlined$sortBy$1;
import com.transsnet.downloader.core.DownloadTaskImpl$reDownload$1;
import com.transsnet.downloader.core.DownloadTaskImpl$start$1;
import com.transsnet.downloader.core.DownloadTaskImpl$start$2;
import com.transsnet.downloader.core.DownloadTaskImpl$updateDBRanges$1;
import com.transsnet.downloader.core.e;
import com.transsnet.downloader.core.task.DownloadFileInfoTask;
import com.transsnet.downloader.core.task.b;
import com.transsnet.downloader.core.task.c;
import com.transsnet.downloader.core.thread.DownloadExecutor;
import com.transsnet.downloader.core.thread.DownloadRunnable;
import com.transsnet.downloader.core.thread.d;
import com.transsnet.downloader.core.thread.f;
import com.transsnet.downloader.util.DownloadUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import lj.b$a;
import lj.n0;
import nh.m;
import ry.e$a;

public final class DownloadTaskImpl
implements b,
d {
    private final com.transsnet.downloader.core.c a;
    private final com.transsnet.downloader.proxy.b b;
    private final DownloadBean c;
    private final oy.c d;
    private final List e;
    private final c f;
    private long g;
    private n0 h;
    private final com.transsnet.downloader.proxy.c i;
    private AtomicInteger j;
    private kotlinx.coroutines.n0 k;
    private final String l;
    private final Lazy m;
    private final AtomicInteger n;

    public DownloadTaskImpl(com.transsnet.downloader.core.c object, com.transsnet.downloader.proxy.b b9, DownloadBean downloadBean, oy.c object2, c object3) {
        long l8;
        Intrinsics.h(object, "downloadResponse");
        Intrinsics.h(b9, "proxyHelper");
        Intrinsics.h(downloadBean, "downloadInfo");
        Intrinsics.h(object2, "config");
        this.a = object;
        this.b = b9;
        this.g = l8 = System.currentTimeMillis();
        this.j = object = new AtomicInteger(0);
        this.k = object = o0.a(y0.b());
        this.l = "DownloadThread_TaskImpl";
        object = new e();
        this.m = object = LazyKt.b((Function0)object);
        this.n = object = new AtomicInteger(0);
        this.c = downloadBean;
        this.d = object2;
        this.f = object3;
        object = new ArrayList();
        this.e = object;
        object = AppDatabase.p;
        object3 = Utils.a();
        String string2 = "getApp(...)";
        Intrinsics.g(object3, string2);
        this.h = object = ((AppDatabase$g1)object).b((Context)object3).q1();
        this.i = object = new DownloadTaskImpl$a(downloadBean, this, (oy.c)object2);
        object2 = downloadBean.getResourceId();
        if (object2 == null) {
            object2 = downloadBean.getUrl();
        }
        b9.a((String)object2, (com.transsnet.downloader.proxy.c)object);
    }

    private final void A(int n8) {
        DownloadTaskImpl downloadTaskImpl = this;
        Object object = lg.a.a;
        Object object2 = this.l;
        int n9 = 4;
        oy.c c9 = null;
        Object object3 = object;
        a$a.f((a$a)object, (String)object2, "1---multithreadingDownload", false, n9, null);
        int n10 = 0;
        int n11 = n8;
        object3 = this.v(n8, null);
        n11 = object3.size();
        Object object4 = new StringBuilder();
        String string2 = "\u6267\u884c\u591a\u7ebf\u7a0b\u4e0b\u8f7d, \u9700\u8981\u542f\u7684\u7ebf\u7a0b\u6570 =  ";
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append(n11);
        object2 = ((StringBuilder)object4).toString();
        int n12 = 1;
        ((a$a)object).c("download", (String)object2, n12 != 0);
        object2 = this.j;
        n11 = ((AtomicInteger)object2).get() - n12;
        object4 = this.j;
        int n13 = object3.size();
        ((AtomicInteger)object4).addAndGet(n13);
        object3 = (Iterable)object3;
        Iterator iterator = object3.iterator();
        while ((n10 = iterator.hasNext()) != 0) {
            DownloadRunnable downloadRunnable;
            Object object5 = object3 = iterator.next();
            object5 = (DownloadRange)object3;
            object4 = downloadTaskImpl.b;
            int n14 = n11 + 1;
            com.transsnet.downloader.core.c c10 = downloadTaskImpl.a;
            c9 = downloadTaskImpl.d;
            object = downloadTaskImpl.c;
            object3 = downloadRunnable;
            object2 = object5;
            n13 = n14;
            downloadRunnable = new DownloadRunnable((DownloadRange)object5, (com.transsnet.downloader.proxy.b)object4, n14, c10, c9, (DownloadBean)object, this);
            a$a a$a = lg.a.a;
            String string3 = downloadTaskImpl.l;
            n10 = ((DownloadRange)object5).getRangeId();
            object2 = downloadTaskImpl.c;
            n11 = ((DownloadBean)object2).getStatus();
            object4 = new StringBuilder();
            string2 = "----\u591a\u7ebf\u7a0b\u4e0b\u8f7d\u5f00\u59cb, rangeId =  ";
            ((StringBuilder)object4).append(string2);
            ((StringBuilder)object4).append(n10);
            ((StringBuilder)object4).append("\uff0c index = ");
            ((StringBuilder)object4).append(n14);
            ((StringBuilder)object4).append("\uff0cstatus = ");
            ((StringBuilder)object4).append(n11);
            String string4 = ((StringBuilder)object4).toString();
            int n15 = 4;
            a$a.f(a$a, string3, string4, false, n15, null);
            ((DownloadRange)object5).setDownloading(n12 != 0);
            downloadTaskImpl.e.add(downloadRunnable);
            object3 = DownloadExecutor.a.b();
            ((DownloadExecutor)object3).e(downloadRunnable);
            n11 = n14;
        }
    }

    private static final n0 B() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).q1();
    }

    private final void C(int n8) {
        boolean bl;
        Object object = new ArrayList();
        Object object2 = this.c.getDownloadRanges();
        object.addAll(object2);
        object = object.iterator();
        while (bl = object.hasNext()) {
            DownloadRunnable downloadRunnable;
            object2 = (DownloadRange)object.next();
            boolean n9 = ((DownloadRange)object2).isDownloading();
            if (n9 || (n9 = ((DownloadRange)object2).isRangeDownloadSuccess())) continue;
            boolean bl2 = true;
            ((DownloadRange)object2).setDownloading(bl2);
            com.transsnet.downloader.proxy.b b9 = this.b;
            com.transsnet.downloader.core.c c9 = this.a;
            oy.c c10 = this.d;
            DownloadBean downloadBean = this.c;
            Object object3 = downloadRunnable;
            Object object4 = this;
            downloadRunnable = new DownloadRunnable((DownloadRange)object2, b9, n8, c9, c10, downloadBean, this);
            Object object5 = lg.a.a;
            int n10 = ((DownloadRange)object2).getRangeId();
            long l8 = ((DownloadRange)object2).getStart();
            long l9 = ((DownloadRange)object2).getEnd();
            long l10 = ((DownloadRange)object2).getProgress();
            object2 = new StringBuilder();
            object4 = "singleThread------onRangeSuccess , start new range~ rangeId = ";
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append(n10);
            ((StringBuilder)object2).append(", range.start = ");
            ((StringBuilder)object2).append(l8);
            ((StringBuilder)object2).append(",range.end = ");
            ((StringBuilder)object2).append(l9);
            ((StringBuilder)object2).append(",progress = ");
            ((StringBuilder)object2).append(l10);
            object2 = ((StringBuilder)object2).toString();
            object3 = "download";
            ((a$a)object5).c((String)object3, (String)object2, bl2);
            this.e.add(downloadRunnable);
            object5 = DownloadExecutor.a.b();
            ((DownloadExecutor)object5).e(downloadRunnable);
            break;
        }
    }

    private final void D() {
        DownloadTaskImpl downloadTaskImpl = this;
        Object object = this.d;
        long l8 = ((oy.c)object).g();
        Object object2 = this.c.getSize();
        long l9 = 0L;
        long l10 = object2 != null ? (Long)object2 : l9;
        long l11 = l8 == l10 ? 0 : (l8 < l10 ? -1 : 1);
        boolean bl = true;
        if (l11 < 0) {
            l11 = (long)bl;
        } else {
            l11 = 0;
            object = null;
        }
        String[] stringArray = downloadTaskImpl.c;
        int n8 = 2;
        stringArray.setStatus(n8);
        stringArray = downloadTaskImpl.a;
        object2 = downloadTaskImpl.c;
        stringArray.a((DownloadBean)object2);
        downloadTaskImpl.c.setSupportRanges((boolean)l11);
        int n9 = downloadTaskImpl.d.f();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("isSupportRanges ");
        ((StringBuilder)object2).append((boolean)l11);
        Object object3 = " config.eachDownloadThread ";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(n9);
        stringArray = downloadTaskImpl.f;
        if (stringArray != null) {
            object2 = downloadTaskImpl.c;
            stringArray.c((DownloadBean)object2, bl);
        }
        long l12 = 1L;
        if (l11 != false) {
            int n10;
            Object object4;
            int n11;
            Object object5;
            Object object6;
            long l13 = downloadTaskImpl.c.getDownloadHeaderSize();
            object = downloadTaskImpl.d;
            int n12 = ((oy.c)object).f();
            l8 = n12;
            long l14 = l13 / l8;
            DownloadBean downloadBean = null;
            for (int i8 = 0; i8 < n12; ++i8) {
                int n13;
                l8 = (long)i8 * l14;
                int n14 = n12 + -1;
                long l15 = i8 == n14 ? l13 - l12 : l8 + l14 - l12;
                object6 = new DownloadRange();
                object3 = downloadTaskImpl.c.getResourceId();
                if (object3 != null) {
                    n13 = object3.hashCode();
                } else {
                    n13 = 0;
                    object3 = null;
                }
                ((DownloadRange)object6).setThreadId(n13);
                long l16 = l8 + l15;
                n13 = s.a(l16);
                ((DownloadRange)object6).setRangeId(n13);
                object3 = downloadTaskImpl.c.getResourceId();
                ((DownloadRange)object6).setResourceId((String)object3);
                ((DownloadRange)object6).setStart(l8);
                ((DownloadRange)object6).setEnd(l15);
                ((DownloadRange)object6).setDownloading(bl);
                downloadTaskImpl.c.getDownloadRanges().add(object6);
                object2 = downloadTaskImpl.b;
                object5 = downloadTaskImpl.a;
                stringArray = downloadTaskImpl.d;
                DownloadBean downloadBean2 = downloadTaskImpl.c;
                object = object3;
                String[] stringArray2 = stringArray;
                stringArray = object6;
                object6 = object5;
                n11 = i8;
                object4 = object3;
                object3 = stringArray2;
                downloadBean = downloadBean2;
                ((DownloadRunnable)object)((DownloadRange)stringArray, (com.transsnet.downloader.proxy.b)object2, i8, (com.transsnet.downloader.core.c)object5, (oy.c)stringArray2, downloadBean2, this);
                DownloadExecutor.a.b().e((Runnable)object4);
                downloadTaskImpl.e.add(object4);
                object = downloadTaskImpl.j;
                ((AtomicInteger)object).getAndIncrement();
            }
            object = downloadTaskImpl.c.getSize();
            l8 = object != null ? (Long)object : l12;
            l8 -= l12;
            object2 = new DownloadRange();
            object5 = downloadTaskImpl.c.getResourceId();
            if (object5 != null) {
                n10 = object5.hashCode();
            } else {
                n10 = 0;
                object4 = null;
            }
            ((DownloadRange)object2).setThreadId(n10);
            l9 = l13 + l8;
            n11 = s.a(l9);
            ((DownloadRange)object2).setRangeId(n11);
            object5 = downloadTaskImpl.c.getResourceId();
            ((DownloadRange)object2).setResourceId((String)object5);
            ((DownloadRange)object2).setStart(l13);
            ((DownloadRange)object2).setEnd(l8);
            downloadTaskImpl.c.getDownloadRanges().add(object2);
            object = lg.a.a;
            n9 = downloadTaskImpl.d.f();
            object2 = downloadTaskImpl.j;
            object5 = downloadTaskImpl.e;
            n11 = object5.size();
            object6 = new StringBuilder();
            object3 = "\u9996\u6b21\u591a\u7ebf\u7a0b\u4e0b\u8f7d,  allSize= ";
            ((StringBuilder)object6).append((String)object3);
            ((StringBuilder)object6).append(n9);
            ((StringBuilder)object6).append("\uff0ccurThreadSize = ");
            ((StringBuilder)object6).append(object2);
            ((StringBuilder)object6).append(", curThreadListSize = ");
            ((StringBuilder)object6).append(n11);
            stringArray = ((StringBuilder)object6).toString();
            stringArray = new String[]{stringArray};
            object2 = "download";
            ((a$a)object).p((String)object2, stringArray, bl);
        } else {
            DownloadRunnable downloadRunnable;
            DownloadRange downloadRange = new DownloadRange();
            object = downloadTaskImpl.c.getResourceId();
            if (object != null) {
                l11 = object.hashCode();
            } else {
                l11 = 0;
                object = null;
            }
            downloadRange.setThreadId((int)l11);
            object = downloadTaskImpl.c.getSize();
            l8 = object != null ? (Long)object : l12;
            l11 = s.a(l8);
            downloadRange.setRangeId((int)l11);
            object = downloadTaskImpl.c.getResourceId();
            downloadRange.setResourceId((String)object);
            downloadRange.setStart(l9);
            object = downloadTaskImpl.c.getSize();
            l8 = object != null ? (Long)object : l12;
            downloadRange.setEnd(l8 -= l12);
            downloadTaskImpl.c.getDownloadRanges().add(downloadRange);
            object2 = downloadTaskImpl.b;
            com.transsnet.downloader.core.c c9 = downloadTaskImpl.a;
            object3 = downloadTaskImpl.d;
            DownloadBean downloadBean = downloadTaskImpl.c;
            boolean bl2 = false;
            Object var32_27 = null;
            object = downloadRunnable;
            stringArray = downloadRange;
            downloadRunnable = new DownloadRunnable(downloadRange, (com.transsnet.downloader.proxy.b)object2, 0, c9, (oy.c)object3, downloadBean, this);
            downloadRange.setDownloading(bl);
            DownloadExecutor.a.b().e(downloadRunnable);
            downloadTaskImpl.e.add(downloadRunnable);
            object = downloadTaskImpl.j;
            ((AtomicInteger)object).getAndIncrement();
        }
        downloadTaskImpl.c.setStatus(n8);
        object = downloadTaskImpl.a;
        stringArray = downloadTaskImpl.c;
        object.a((DownloadBean)stringArray);
    }

    private final void E() {
        CharSequence charSequence;
        Object object;
        Object object2 = DownloadUtil.a;
        Object object3 = this.c;
        boolean n8 = ((DownloadUtil)object2).i((DownloadBean)object3);
        boolean bl = true;
        String string2 = "download";
        if (n8) {
            object3 = ry.e.c.a();
            object = this.c;
            charSequence = null;
            ((ry.e)object3).k((DownloadBean)object, null);
            object3 = lg.a.a;
            object = new String[]{"startDownload, \u8d44\u6e90\u6709\u95ee\u9898\uff0c\u9700\u8981\u4ece\u5934\u4e0b\u8f7d"};
            ((a$a)object3).p(string2, (String[])object, bl);
            object3 = this.c;
            ((DownloadUtil)object2).H((DownloadBean)object3);
        }
        object3 = this.c;
        int n9 = 0;
        object = null;
        ((DownloadBean)object3).setRestartDownloadCount(0);
        boolean bl2 = this.r();
        if (bl2) {
            this.e();
        } else {
            object3 = this.c.getDownloadRanges();
            boolean bl3 = object3.isEmpty();
            if (!bl3) {
                boolean bl4;
                object2 = lg.a.a;
                object3 = this.c.getName();
                charSequence = new StringBuilder();
                String string3 = "DownloadTaskImpl has task, do not check, name = ";
                ((StringBuilder)charSequence).append(string3);
                ((StringBuilder)charSequence).append((String)object3);
                object3 = ((StringBuilder)charSequence).toString();
                object3 = new String[]{object3};
                ((a$a)object2).p(string2, (String[])object3, bl);
                object2 = this.f;
                if (object2 != null) {
                    object3 = this.c;
                    object2.c((DownloadBean)object3, false);
                }
                if (!(bl4 = ((DownloadBean)(object2 = this.c)).isDownloadingPlay())) {
                    this.x();
                } else {
                    this.z();
                }
                object2 = this.c;
                int n10 = 2;
                ((DownloadBean)object2).setStatus(n10);
                object2 = this.a;
                object3 = this.c;
                object2.a((DownloadBean)object3);
            } else {
                long l8;
                long l9;
                long l10;
                long l11;
                object3 = lg.a.a;
                object = this.c.getName();
                charSequence = new StringBuilder();
                String string4 = "stat new task, name = ";
                ((StringBuilder)charSequence).append(string4);
                ((StringBuilder)charSequence).append((String)object);
                object = ((StringBuilder)charSequence).toString();
                ((a$a)object3).c(string2, (String)object, bl);
                object = this.c.getPath();
                if (object == null || (n9 = object.length()) == 0) {
                    object = this.c;
                    charSequence = ((DownloadUtil)object2).s((DownloadBean)object);
                    ((DownloadBean)object).setPath((String)charSequence);
                    object = this.c.getPath();
                    charSequence = new StringBuilder();
                    string4 = "DownloadTaskImpl \u65b0\u4efb\u52a1, set download path, path = ";
                    ((StringBuilder)charSequence).append(string4);
                    ((StringBuilder)charSequence).append((String)object);
                    object = ((StringBuilder)charSequence).toString();
                    object = new String[]{object};
                    ((a$a)object3).p(string2, (String[])object, bl);
                }
                if ((l11 = (l10 = (l9 = ((DownloadBean)(object3 = this.c)).getDownloadHeaderSize()) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) <= 0) {
                    object3 = this.c;
                    long l12 = ((DownloadUtil)object2).o((DownloadBean)object3);
                    ((DownloadBean)object3).setDownloadHeaderSize(l12);
                }
                this.s();
            }
        }
    }

    private final void F(List list2) {
        this.t(list2);
        kotlinx.coroutines.n0 n02 = o0.a(y0.b());
        DownloadTaskImpl$updateDBRanges$1 downloadTaskImpl$updateDBRanges$1 = new DownloadTaskImpl$updateDBRanges$1(this, list2, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadTaskImpl$updateDBRanges$1, 3, null);
    }

    public static /* synthetic */ n0 g() {
        return DownloadTaskImpl.B();
    }

    public static final /* synthetic */ void h(DownloadTaskImpl downloadTaskImpl, List list2) {
        downloadTaskImpl.t(list2);
    }

    public static final /* synthetic */ DownloadBean i(DownloadTaskImpl downloadTaskImpl) {
        return downloadTaskImpl.c;
    }

    public static final /* synthetic */ n0 j(DownloadTaskImpl downloadTaskImpl) {
        return downloadTaskImpl.h;
    }

    public static final /* synthetic */ com.transsnet.downloader.core.c k(DownloadTaskImpl downloadTaskImpl) {
        return downloadTaskImpl.a;
    }

    public static final /* synthetic */ List l(DownloadTaskImpl downloadTaskImpl) {
        return downloadTaskImpl.e;
    }

    public static final /* synthetic */ com.transsnet.downloader.proxy.b m(DownloadTaskImpl downloadTaskImpl) {
        return downloadTaskImpl.b;
    }

    public static final /* synthetic */ n0 n(DownloadTaskImpl downloadTaskImpl) {
        return downloadTaskImpl.w();
    }

    public static final /* synthetic */ String o(DownloadTaskImpl downloadTaskImpl) {
        return downloadTaskImpl.l;
    }

    public static final /* synthetic */ void p(DownloadTaskImpl downloadTaskImpl) {
        downloadTaskImpl.D();
    }

    public static final /* synthetic */ void q(DownloadTaskImpl downloadTaskImpl) {
        downloadTaskImpl.E();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * WARNING - bad return control flow
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean r() {
        synchronized (this) {
            Iterator iterator;
            block6: {
                iterator = this.c;
                iterator = ((DownloadBean)((Object)iterator)).getDownloadRanges();
                boolean bl2 = iterator.isEmpty();
                if (!bl2) break block6;
                return false;
            }
            try {
                boolean bl;
                iterator = this.c;
                iterator = ((DownloadBean)((Object)iterator)).getDownloadRanges();
                iterator = (Iterable)((Object)iterator);
                iterator = iterator.iterator();
                while (bl = iterator.hasNext()) {
                    Object object = iterator.next();
                    bl = ((DownloadRange)(object = (DownloadRange)object)).isRangeDownloadSuccess();
                    if (bl) continue;
                }
            }
            catch (Throwable throwable) {}
            return false;
            return true;
            throw throwable;
        }
    }

    private final void s() {
        DownloadFileInfoTask downloadFileInfoTask = new DownloadFileInfoTask();
        DownloadBean downloadBean = this.c;
        DownloadTaskImpl$b downloadTaskImpl$b = new DownloadTaskImpl$b(this);
        downloadFileInfoTask.b(downloadBean, downloadTaskImpl$b);
    }

    private final void t(List list2) {
        Object object = new ArrayList();
        Object object2 = list2;
        object2 = list2;
        object.addAll(object2);
        int n8 = object.size();
        int n9 = 1;
        if (n8 > n9) {
            object2 = new DownloadTaskImpl$checkLastRange$lambda$17$$inlined$sortBy$1();
            CollectionsKt.A(object, (Comparator)object2);
        }
        list2.clear();
        list2.addAll(object);
        object = list2;
        object = list2;
        boolean bl = object.isEmpty();
        if (!bl) {
            object = (DownloadRange)CollectionsKt.u0(list2);
            a$a a$a = lg.a.a;
            String string2 = this.l;
            long l8 = ((DownloadRange)object).getEnd();
            object2 = this.c.getSize();
            Object object3 = new StringBuilder();
            ((StringBuilder)object3).append("----checkLastRange, lastEnd =  ");
            ((StringBuilder)object3).append(l8);
            ((StringBuilder)object3).append("\uff0c end = ");
            ((StringBuilder)object3).append(object2);
            Object object4 = ((StringBuilder)object3).toString();
            int n10 = 4;
            int n11 = 0;
            object2 = a$a;
            a$a.f(a$a, string2, (String)object4, false, n10, null);
            long l9 = ((DownloadRange)object).getEnd();
            object4 = this.c.getSize();
            long l10 = 1L;
            l8 = object4 != null ? (Long)object4 : l10;
            long l11 = l9 - (l8 -= l10);
            n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (n8 < 0) {
                string2 = this.l;
                n10 = 4;
                n11 = 0;
                object2 = a$a;
                a$a.f(a$a, string2, "----checkLastRange, lost, add new range", false, n10, null);
                l9 = ((DownloadRange)object).getEnd() + l10;
                object4 = this.c.getSize();
                l8 = object4 != null ? (Long)object4 : l10;
                object3 = new DownloadRange();
                n11 = ((DownloadRange)object).getThreadId();
                ((DownloadRange)object3).setThreadId(n11);
                long l12 = l9 + (l8 -= l10);
                n11 = s.a(l12);
                ((DownloadRange)object3).setRangeId(n11);
                object = ((DownloadRange)object).getResourceId();
                ((DownloadRange)object3).setResourceId((String)object);
                ((DownloadRange)object3).setStart(l9);
                ((DownloadRange)object3).setEnd(l8);
                long l13 = 0L;
                ((DownloadRange)object3).setProgress(l13);
                list2.add(object3);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final long u() {
        int n8;
        Object object;
        boolean bl;
        Object object2 = new ArrayList();
        Object object3 = this.c.getDownloadRanges();
        boolean bl2 = object3.isEmpty();
        if (!bl2) {
            object3 = this.c.getDownloadRanges();
            object2.addAll(object3);
        }
        long l8 = 0L;
        object3 = new AtomicLong(l8);
        object2 = object2.iterator();
        while (bl = object2.hasNext()) {
            long l9;
            long l10;
            object = (DownloadRange)object2.next();
            n8 = ((DownloadRange)object).getReDownload();
            if (n8 || (n8 = (l10 = (l9 = ((DownloadRange)object).getProgress()) - l8) == 0L ? 0 : (l10 < 0L ? -1 : 1)) <= 0) continue;
            long l11 = ((DownloadRange)object).getProgress();
            ((AtomicLong)object3).getAndAdd(l11);
        }
        long l12 = ((AtomicLong)object3).get();
        synchronized (this) {
            Throwable throwable2;
            block6: {
                Object object4;
                Object object5;
                block5: {
                    try {
                        long l13;
                        object5 = this.c;
                        ((DownloadBean)object5).setProgress(l12);
                        object5 = this.c;
                        int n9 = ((DownloadBean)object5).isPreDownload();
                        if (n9 == 0 || (n9 = (l13 = l12 - (l8 = 0x500000L)) == 0L ? 0 : (l13 < 0L ? -1 : 1)) < 0 || (object5 = this.f) == null) break block5;
                        object4 = this.c;
                        object5.I((DownloadBean)object4);
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                object5 = lg.a.a;
                object4 = "DownloadThread";
                object = this.c;
                object = ((DownloadBean)object).getSize();
                DownloadBean downloadBean = this.c;
                n8 = downloadBean.isPreDownload() ? 1 : 0;
                StringBuilder stringBuilder = new StringBuilder();
                String string2 = "------------total size =";
                stringBuilder.append(string2);
                stringBuilder.append(object);
                object = " progress ";
                stringBuilder.append((String)object);
                stringBuilder.append(l12);
                object = ", isPreDownload = ";
                stringBuilder.append((String)object);
                stringBuilder.append(n8 != 0);
                object = stringBuilder.toString();
                int n10 = 4;
                string2 = null;
                n8 = 0;
                downloadBean = null;
                a$a.f((a$a)object5, (String)object4, (String)object, false, n10, null);
                object5 = Unit.a;
                return l12;
            }
            throw throwable2;
        }
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final List v(int n8, List list2) {
        ArrayList<Object> arrayList;
        void var3_4;
        int n9;
        DownloadTaskImpl downloadTaskImpl = this;
        int n10 = n8;
        Object object = list2;
        Object object2 = new ArrayList();
        Object object3 = new ArrayList();
        Object object4 = this.c.getDownloadRanges();
        object3.addAll(object4);
        object3 = object3.iterator();
        while ((n9 = object3.hasNext()) != 0) {
            object4 = (DownloadRange)object3.next();
            int n11 = ((DownloadRange)object4).isRangeDownloadSuccess();
            if (n11 == 0 && (n11 = ((DownloadRange)object4).isDownloading()) == 0) {
                String string2;
                long l8;
                Object object5;
                Object object6;
                int n12;
                long l9;
                long l10;
                int n13;
                n11 = 1;
                if (object != null && (n13 = object.contains(object4)) == n11) continue;
                long l11 = ((DownloadRange)object4).getEnd();
                long l12 = var3_4.c.getDownloadHeaderSize();
                n13 = l11 == l12 ? 0 : (l11 < l12 ? -1 : 1);
                String string3 = "download";
                if (n13 > 0) {
                    l10 = ((DownloadRange)object4).getRangeSize();
                    l9 = ((DownloadRange)object4).getProgress();
                    Object object7 = var3_4.d;
                    long l13 = (l10 -= l9) - (l9 = ((oy.c)object7).g());
                    n13 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
                    if (n13 > 0) {
                        long l14;
                        String string4;
                        float f9;
                        long l15;
                        float f10;
                        Object object8;
                        int n14;
                        ArrayList<Object> arrayList2;
                        long l16;
                        long l17;
                        object = lg.a.a;
                        int n15 = ((DownloadRange)object4).getRangeId();
                        l10 = ((DownloadRange)object4).getStart();
                        l9 = ((DownloadRange)object4).getEnd();
                        long l18 = ((DownloadRange)object4).getProgress();
                        object7 = new StringBuilder();
                        ((StringBuilder)object7).append("\u5206\u7247\u4e0d\u591f,\u5207\u591a\u4e2a,count = ");
                        ((StringBuilder)object7).append(n12);
                        ((StringBuilder)object7).append("\uff0c rangeId = ");
                        ((StringBuilder)object7).append(n15);
                        ((StringBuilder)object7).append(",start =  ");
                        ((StringBuilder)object7).append(l10);
                        object3 = ",end = ";
                        ((StringBuilder)object7).append((String)object3);
                        ((StringBuilder)object7).append(l9);
                        object6 = "\uff0cprogress = ";
                        ((StringBuilder)object7).append((String)object6);
                        ((StringBuilder)object7).append(l18);
                        object7 = ((StringBuilder)object7).toString();
                        ((a$a)object).c(string3, (String)object7, n11 != 0);
                        l11 = ((DownloadRange)object4).getProgress();
                        l10 = ((DownloadRange)object4).getStart() + l11;
                        ArrayList<Object> arrayList3 = new ArrayList<Object>();
                        long l19 = 0L;
                        long l20 = l11 == l19 ? 0 : (l11 < l19 ? -1 : 1);
                        String string5 = ", start = ";
                        long l21 = 1L;
                        if (l20 > 0) {
                            l18 = ((DownloadRange)object4).getStart();
                            l17 = l11;
                            l16 = l10 - l21;
                            object6 = new DownloadRange();
                            arrayList2 = object2;
                            n14 = ((DownloadRange)object4).getThreadId();
                            ((DownloadRange)object6).setThreadId(n14);
                            long l22 = l18 + l16;
                            n14 = s.a(l22);
                            ((DownloadRange)object6).setRangeId(n14);
                            object2 = ((DownloadRange)object4).getResourceId();
                            ((DownloadRange)object6).setResourceId((String)object2);
                            ((DownloadRange)object6).setStart(l18);
                            ((DownloadRange)object6).setEnd(l16);
                            l16 = l11;
                            ((DownloadRange)object6).setProgress(l11);
                            n14 = ((DownloadRange)object6).getRangeId();
                            l18 = ((DownloadRange)object6).getStart();
                            l17 = l10;
                            l10 = ((DownloadRange)object6).getEnd();
                            boolean bl = ((DownloadRange)object6).isRangeDownloadSuccess();
                            object5 = new StringBuilder();
                            object8 = object4;
                            ((StringBuilder)object5).append("\u5f53\u524d\u5206\u7247\u5df2\u6709\u4e0b\u8f7d\u5185\u5bb9 downloadedSize = ");
                            ((StringBuilder)object5).append(l11);
                            object4 = " \u76f4\u63a5\u5c06\u5df2\u4e0b\u8f7d\u7684\u751f\u6210\u4e00\u4e2a\u72ec\u7acb\u5206\u7247\uff0crangeId = ";
                            ((StringBuilder)object5).append((String)object4);
                            ((StringBuilder)object5).append(n14);
                            ((StringBuilder)object5).append(string5);
                            ((StringBuilder)object5).append(l18);
                            ((StringBuilder)object5).append((String)object3);
                            ((StringBuilder)object5).append(l10);
                            object2 = ",success = ";
                            ((StringBuilder)object5).append((String)object2);
                            ((StringBuilder)object5).append(bl);
                            String string6 = ((StringBuilder)object5).toString();
                            String[] stringArray = new String[]{string6};
                            boolean bl2 = true;
                            ((a$a)object).p(string3, stringArray, bl2);
                            arrayList3.add(object6);
                        } else {
                            arrayList2 = object2;
                            object8 = object4;
                            l16 = l11;
                            l17 = l10;
                        }
                        long l23 = ((DownloadRange)object8).getRangeSize() - l16;
                        n14 = n8;
                        long l24 = n8;
                        object4 = this;
                        object = this.d;
                        l16 = ((oy.c)object).g();
                        long l25 = (l23 /= l24) - l16;
                        long l26 = l25 == 0L ? 0 : (l25 < 0L ? -1 : 1);
                        if (l26 > 0) {
                            oy.c c9 = this.d;
                            l23 = c9.g();
                            l26 = 0;
                            f10 = 0.0f;
                            object = null;
                        } else {
                            l26 = 1;
                            f10 = Float.MIN_VALUE;
                        }
                        l16 = ((DownloadRange)object8).getEnd();
                        l8 = 0;
                        object6 = null;
                        l10 = 0L;
                        while (l8 < n14) {
                            long l27;
                            Long l28;
                            long l29;
                            int n16;
                            long l30;
                            l10 = (long)l8 * l23;
                            l10 = l17 + l10;
                            l18 = l10 + l23 - l21;
                            if (l26 != false) {
                                l30 = l23;
                                n16 = n14 + -1;
                                if (l8 == n16 && (n16 = (int)(l18 == l16 ? 0 : (l18 < l16 ? -1 : 1))) < 0) {
                                    l18 = l16;
                                }
                            } else {
                                l30 = l23;
                            }
                            if ((n16 = (int)((l29 = l18 - (l23 = (l28 = ((DownloadTaskImpl)object4).c.getSize()) != null ? l28 : l21)) == 0L ? 0 : (l29 < 0L ? -1 : 1))) >= 0) {
                                Long l31 = ((DownloadTaskImpl)object4).c.getSize();
                                l23 = l31 != null ? l31 : l21;
                                l18 = l23 -= l21;
                            }
                            String string7 = ",start = ";
                            if (l26 != false) {
                                if (l8 == false) {
                                    a$a a$a = lg.a.a;
                                    object5 = new StringBuilder();
                                    string2 = "\u5206\u7247\u4e0d\u591f, \u74dc\u5206\u5b8c\u4e86 \u7b2c\u4e00\u4e2a\u4f7f\u7528\u539f\u59cb\u5206\u7247\uff0c\u66f4\u6539 start = ";
                                    ((StringBuilder)object5).append(string2);
                                    l10 = l17;
                                    ((StringBuilder)object5).append(l17);
                                    l17 = l16;
                                    ((StringBuilder)object5).append(" end1 = ");
                                    ((StringBuilder)object5).append(l18);
                                    object5 = ((StringBuilder)object5).toString();
                                    n11 = 1;
                                    a$a.c(string3, (String)object5, n11 != 0);
                                    object5 = object8;
                                    ((DownloadRange)object8).setStart(l10);
                                    ((DownloadRange)object8).setEnd(l18);
                                    l16 = 0L;
                                    ((DownloadRange)object8).setProgress(l16);
                                    n16 = 0;
                                    Object var3_16 = null;
                                    ((DownloadRange)object8).setDownloading(false);
                                    arrayList = arrayList2;
                                    arrayList2.add(object8);
                                    l15 = l26;
                                    f9 = f10;
                                    n14 = (int)l8;
                                    l27 = l10;
                                    string4 = string5;
                                } else {
                                    object5 = object8;
                                    arrayList = arrayList2;
                                    l27 = l17;
                                    l17 = l16;
                                    object7 = new DownloadRange();
                                    n14 = ((DownloadRange)object8).getThreadId();
                                    ((DownloadRange)object7).setThreadId(n14);
                                    long l32 = l10 + l18;
                                    n14 = s.a(l32);
                                    ((DownloadRange)object7).setRangeId(n14);
                                    object2 = ((DownloadRange)object8).getResourceId();
                                    ((DownloadRange)object7).setResourceId((String)object2);
                                    ((DownloadRange)object7).setStart(l10);
                                    ((DownloadRange)object7).setEnd(l18);
                                    l15 = l26;
                                    f9 = f10;
                                    l14 = 0L;
                                    ((DownloadRange)object7).setProgress(l14);
                                    object = lg.a.a;
                                    n14 = ((DownloadRange)object7).getRangeId();
                                    object4 = new StringBuilder();
                                    string4 = string5;
                                    string5 = "\u5206\u7247\u4e0d\u591f, \u74dc\u5206\u5b8c\u4e86 \u65b0\u5206\u7247------rangeId = ";
                                    ((StringBuilder)object4).append(string5);
                                    ((StringBuilder)object4).append(n14);
                                    ((StringBuilder)object4).append(string7);
                                    ((StringBuilder)object4).append(l10);
                                    ((StringBuilder)object4).append((String)object3);
                                    ((StringBuilder)object4).append(l18);
                                    String string8 = ((StringBuilder)object4).toString();
                                    ((a$a)object).c(string3, string8, true);
                                    arrayList2.add(object7);
                                    arrayList3.add(object7);
                                    n14 = l8;
                                }
                            } else {
                                l15 = l26;
                                f9 = f10;
                                string4 = string5;
                                object5 = object8;
                                arrayList = arrayList2;
                                l27 = l17;
                                l17 = l16;
                                object = new DownloadRange();
                                n14 = ((DownloadRange)object8).getThreadId();
                                ((DownloadRange)object).setThreadId(n14);
                                long l33 = l10 + l18;
                                n14 = s.a(l33);
                                ((DownloadRange)object).setRangeId(n14);
                                object2 = ((DownloadRange)object8).getResourceId();
                                ((DownloadRange)object).setResourceId((String)object2);
                                ((DownloadRange)object).setStart(l10);
                                ((DownloadRange)object).setEnd(l18);
                                n14 = (int)l8;
                                l11 = 0L;
                                ((DownloadRange)object).setProgress(l11);
                                object4 = lg.a.a;
                                n13 = ((DownloadRange)object).getRangeId();
                                object6 = new StringBuilder();
                                string5 = "\u5206\u7247\u4e0d\u591f, \u6ca1\u74dc\u5206\u5b8c \u65b0\u5206\u7247------rangeId = ";
                                ((StringBuilder)object6).append(string5);
                                ((StringBuilder)object6).append(n13);
                                ((StringBuilder)object6).append(string7);
                                ((StringBuilder)object6).append(l10);
                                ((StringBuilder)object6).append((String)object3);
                                ((StringBuilder)object6).append(l18);
                                String string9 = ((StringBuilder)object6).toString();
                                n13 = 1;
                                ((a$a)object4).c(string3, string9, n13 != 0);
                                arrayList2.add(object);
                                arrayList3.add(object);
                            }
                            l8 = n14 + 1;
                            object4 = this;
                            n14 = n8;
                            l26 = l15;
                            f10 = f9;
                            l10 = l18;
                            string5 = string4;
                            object8 = object5;
                            arrayList2 = arrayList;
                            l16 = l17;
                            l17 = l27;
                            l23 = l30;
                        }
                        l15 = l26;
                        f9 = f10;
                        string4 = string5;
                        arrayList = arrayList2;
                        object5 = object8;
                        if (l26 == false) {
                            ((DownloadRange)object8).setStart(l10 += l21);
                            boolean bl = false;
                            ((DownloadRange)object8).setDownloading(false);
                            l14 = 0L;
                            ((DownloadRange)object8).setProgress(l14);
                            a$a a$a = lg.a.a;
                            l26 = ((DownloadRange)object8).getRangeId();
                            long l34 = ((DownloadRange)object8).getStart();
                            object5 = new StringBuilder();
                            object4 = "\u539f\u59cb\u5206\u7247 =  id = ";
                            ((StringBuilder)object5).append((String)object4);
                            ((StringBuilder)object5).append((int)l26);
                            object = string5;
                            ((StringBuilder)object5).append(string5);
                            ((StringBuilder)object5).append(l34);
                            object5 = ((StringBuilder)object5).toString();
                            l26 = 1;
                            f10 = Float.MIN_VALUE;
                            a$a.c(string3, (String)object5, (boolean)l26);
                        }
                        boolean bl = arrayList3.isEmpty();
                        object2 = this;
                        if (!bl) {
                            List list3 = this.c.getDownloadRanges();
                            list3.addAll(arrayList3);
                        }
                        List list4 = ((DownloadTaskImpl)object2).c.getDownloadRanges();
                        super.F(list4);
                        return arrayList;
                    }
                }
                arrayList = object2;
                object5 = object4;
                object2 = var3_4;
                boolean bl = false;
                Object var3_25 = null;
                n9 = arrayList.size();
                n13 = n8;
                if (n9 >= n8) return arrayList;
                object4 = lg.a.a;
                l10 = ((DownloadRange)object5).getEnd();
                long l35 = l10 - (l9 = ((DownloadBean)(object6 = ((DownloadTaskImpl)object2).c)).getDownloadHeaderSize());
                l8 = l35 == 0L ? 0 : (l35 < 0L ? -1 : 1);
                if (l8 <= 0) {
                    l8 = 1;
                } else {
                    l8 = 0;
                    object6 = null;
                }
                StringBuilder stringBuilder = new StringBuilder();
                string2 = "---\u591a\u7ebf\u7a0b, \u5206\u7247\u5c0f\u4e8erange\u5927\u5c0f\uff0c \u5934\u6587\u4ef6 = ";
                stringBuilder.append(string2);
                stringBuilder.append((boolean)l8);
                String string10 = stringBuilder.toString();
                l8 = 1;
                ((a$a)object4).c(string3, string10, (boolean)l8);
                arrayList.add(object5);
                ArrayList<Object> arrayList4 = object2;
                object2 = arrayList;
                n12 = n13;
                continue;
            }
            arrayList = object2;
        }
        arrayList = object2;
        object2 = var3_4;
        return arrayList;
    }

    private final n0 w() {
        return (n0)this.m.getValue();
    }

    private final void x() {
        int n8;
        Object object;
        String[] stringArray;
        int n9;
        int n10;
        Object object2 = lg.a.a;
        Object object3 = new String[]{"\u5f00\u59cb\u4e0b\u8f7d--\u591a\u7ebf\u7a0b"};
        Object object4 = "download";
        int n11 = 1;
        ((a$a)object2).p((String)object4, (String[])object3, n11 != 0);
        object2 = new ArrayList();
        object3 = this.c.getDownloadRanges();
        Object object5 = new ArrayList();
        Object object6 = object3;
        object6 = (Collection)object3;
        object5.addAll(object6);
        int n12 = object5.size();
        if (n12 > n11) {
            object6 = new DownloadTaskImpl$handleMultithreadingDownloadOnly$lambda$3$lambda$2$$inlined$sortBy$1();
            CollectionsKt.A(object5, (Comparator)object6);
        }
        object3.clear();
        object3.addAll(object5);
        object3 = this.c.getDownloadRanges().iterator();
        while ((n10 = object3.hasNext()) != 0) {
            long l8;
            long l9;
            long l10;
            object5 = (DownloadRange)object3.next();
            object6 = null;
            ((DownloadRange)object5).setDownloading(false);
            n12 = object2.size();
            if (n12 >= (n9 = (stringArray = this.d).f()) || (n12 = (int)(((DownloadRange)object5).isRangeDownloadSuccess() ? 1 : 0)) != 0 || (n12 = (int)((l10 = (l9 = ((DownloadRange)object5).getRangeSize()) - (l8 = ((oy.c)(object = this.d)).g())) == 0L ? 0 : (l10 < 0L ? -1 : 1))) > 0) continue;
            object6 = lg.a.a;
            n9 = ((DownloadRange)object5).getRangeId();
            l8 = ((DownloadRange)object5).getStart();
            long l11 = ((DownloadRange)object5).getEnd();
            long l12 = ((DownloadRange)object5).getProgress();
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "\u6dfb\u52a0\u4e0b\u8f7d\u5206\u7247,rangeId = ";
            stringBuilder.append(string2);
            stringBuilder.append(n9);
            stringBuilder.append(",start =  ");
            stringBuilder.append(l8);
            stringBuilder.append(",end = ");
            stringBuilder.append(l11);
            stringBuilder.append("\uff0c progress = ");
            stringBuilder.append(l12);
            stringBuilder.append(" ");
            stringArray = stringBuilder.toString();
            stringArray = new String[]{stringArray};
            ((a$a)object6).p((String)object4, stringArray, n11 != 0);
            object2.add(object5);
        }
        int n13 = object2.size();
        if (n13 < (n8 = ((oy.c)(object4 = this.d)).f())) {
            n13 = this.d.f();
            n8 = object2.size();
            object3 = this.v(n13 -= n8, (List)object2);
            object2.addAll(object3);
        }
        object3 = this.j;
        n13 = ((AtomicInteger)object3).get() - n11;
        object4 = this.j;
        n10 = object2.size();
        ((AtomicInteger)object4).addAndGet(n10);
        object2 = object2.iterator();
        while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
            DownloadRunnable downloadRunnable;
            object4 = (DownloadRange)object2.next();
            stringArray = this.b;
            n13 += n11;
            Object object7 = this.a;
            Object object8 = this.d;
            DownloadBean downloadBean = this.c;
            object5 = downloadRunnable;
            object6 = object4;
            int n14 = n13;
            downloadRunnable = new DownloadRunnable((DownloadRange)object4, (com.transsnet.downloader.proxy.b)stringArray, n13, (com.transsnet.downloader.core.c)object7, (oy.c)object8, downloadBean, this);
            object5 = lg.a.a;
            object6 = this.l;
            n9 = ((DownloadRange)object4).getRangeId();
            object = this.c;
            n14 = ((DownloadBean)object).getStatus();
            object7 = new StringBuilder();
            object8 = "----\u591a\u7ebf\u7a0b\u4e0b\u8f7d\u5f00\u59cb, rangeId =  ";
            ((StringBuilder)object7).append((String)object8);
            ((StringBuilder)object7).append(n9);
            ((StringBuilder)object7).append(", curSize= ");
            ((StringBuilder)object7).append(n13);
            ((StringBuilder)object7).append("\uff0cstatus = ");
            ((StringBuilder)object7).append(n14);
            stringArray = ((StringBuilder)object7).toString();
            stringArray = new String[]{stringArray};
            ((a$a)object5).p((String)object6, stringArray, n11 != 0);
            ((DownloadRange)object4).setDownloading(n11 != 0);
            DownloadExecutor.a.b().e(downloadRunnable);
            object4 = this.e;
            object4.add(downloadRunnable);
        }
    }

    private final void y(int n8) {
        int n9;
        DownloadTaskImpl downloadTaskImpl = this;
        Object object = lg.a.a;
        Object object2 = this.l;
        int bl = 4;
        Object object3 = null;
        Object object4 = "2---handleNextRangeDownload";
        String string2 = null;
        a$a.f((a$a)object, (String)object2, (String)object4, false, bl, null);
        object = new ArrayList();
        object2 = this.c.getDownloadRanges();
        object.addAll(object2);
        object = object.iterator();
        while ((n9 = object.hasNext()) != 0) {
            DownloadRunnable downloadRunnable;
            Object object5;
            int n10;
            Object object6;
            Object object7;
            Object object8 = object2 = object.next();
            object8 = (DownloadRange)object2;
            n9 = ((DownloadRange)object8).isRangeDownloadSuccess();
            if (n9 == 0) {
                object4 = lg.a.a;
                string2 = downloadTaskImpl.l;
                n9 = ((DownloadRange)object8).getRangeId();
                boolean bl2 = ((DownloadRange)object8).isDownloading();
                object3 = new StringBuilder();
                object7 = "2---rangeId = ";
                ((StringBuilder)object3).append((String)object7);
                ((StringBuilder)object3).append(n9);
                object2 = ", isDownloading = ";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(bl2);
                object6 = ((StringBuilder)object3).toString();
                int n11 = 4;
                n10 = 0;
                object5 = null;
                object3 = null;
                a$a.f((a$a)object4, string2, (String)object6, false, n11, null);
            }
            if ((n9 = ((DownloadRange)object8).isDownloading()) != 0 || (n9 = (int)(((DownloadRange)object8).isRangeDownloadSuccess() ? 1 : 0)) != 0) continue;
            object = downloadTaskImpl.c;
            boolean bl3 = ((DownloadBean)object).isDownloadingPlay();
            boolean bl4 = true;
            if (!bl3) {
                long l8 = ((DownloadRange)object8).getRangeSize();
                long l9 = ((DownloadRange)object8).getProgress();
                object4 = downloadTaskImpl.d;
                long l10 = (l8 -= l9) - (l9 = ((oy.c)object4).g());
                long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                if (l11 > 0) {
                    object = lg.a.a;
                    object2 = downloadTaskImpl.l;
                    ((a$a)object).c((String)object2, "onRangeSuccess \u8fd9\u4e2a\u5206\u7247\u592a\u5927\uff0c\u9700\u8981\u5207\u6210\u5c0f\u5206\u7247", bl4);
                    l8 = ((DownloadRange)object8).getProgress();
                    l9 = ((DownloadRange)object8).getStart();
                    l8 += l9;
                    object4 = downloadTaskImpl.d;
                    l9 = ((oy.c)object4).g();
                    l8 += l9;
                    l9 = 1L;
                    long l12 = ((DownloadRange)object8).getEnd();
                    object7 = new DownloadRange();
                    n10 = ((DownloadRange)object8).getThreadId();
                    ((DownloadRange)object7).setThreadId(n10);
                    long l13 = (l8 += l9) + l12;
                    n10 = s.a(l13);
                    ((DownloadRange)object7).setRangeId(n10);
                    object5 = ((DownloadRange)object8).getResourceId();
                    ((DownloadRange)object7).setResourceId((String)object5);
                    ((DownloadRange)object7).setStart(l8);
                    ((DownloadRange)object7).setEnd(l12);
                    ((DownloadRange)object7).setProgress(0L);
                    l8 = ((DownloadRange)object7).getStart() - l9;
                    ((DownloadRange)object8).setEnd(l8);
                    downloadTaskImpl.c.getDownloadRanges().add(object7);
                    object = downloadTaskImpl.c.getDownloadRanges();
                    downloadTaskImpl.F((List)object);
                }
            }
            object4 = downloadTaskImpl.b;
            object6 = downloadTaskImpl.a;
            object3 = downloadTaskImpl.d;
            object7 = downloadTaskImpl.c;
            object = downloadRunnable;
            object2 = object8;
            object5 = this;
            downloadRunnable = new DownloadRunnable((DownloadRange)object8, (com.transsnet.downloader.proxy.b)object4, n8, (com.transsnet.downloader.core.c)object6, (oy.c)object3, (DownloadBean)object7, this);
            ((DownloadRange)object8).setDownloading(bl4);
            a$a a$a = lg.a.a;
            String string3 = downloadTaskImpl.l;
            int n12 = ((DownloadRange)object8).getRangeId();
            long l14 = ((DownloadRange)object8).getStart();
            long l15 = ((DownloadRange)object8).getEnd();
            object3 = new StringBuilder();
            object7 = "2---start single new range tread~ rangeId = ";
            ((StringBuilder)object3).append((String)object7);
            ((StringBuilder)object3).append(n12);
            ((StringBuilder)object3).append(", range.start = ");
            ((StringBuilder)object3).append(l14);
            ((StringBuilder)object3).append(",range.end = ");
            ((StringBuilder)object3).append(l15);
            String string4 = ((StringBuilder)object3).toString();
            int n13 = 4;
            a$a.f(a$a, string3, string4, false, n13, null);
            downloadTaskImpl.e.add(downloadRunnable);
            downloadTaskImpl.j.getAndIncrement();
            object = DownloadExecutor.a.b();
            ((DownloadExecutor)object).e(downloadRunnable);
            break;
        }
    }

    private final void z() {
        boolean bl;
        boolean bl2;
        String string2;
        Object object;
        int n8;
        int n9;
        String string3;
        Object object2;
        String string4;
        Object object3;
        Object object4;
        DownloadBean downloadBean;
        Object object5;
        Object object6;
        Object object7;
        long l8;
        Object object8;
        DownloadTaskImpl downloadTaskImpl;
        block8: {
            boolean bl3;
            long l9;
            long l10;
            downloadTaskImpl = this;
            object8 = this.c;
            long l11 = ((DownloadBean)object8).getCurrentOffset();
            long l12 = l11 - (l10 = 0L);
            l8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            if (l8 > 0) {
                object8 = this.c;
                l11 = ((DownloadBean)object8).getCurrentOffset();
                object7 = this.c.getSize();
                long l13 = object7 != null ? (Long)object7 : l10;
                l9 = 1L;
                long l14 = l11 - (l13 -= l9);
                l8 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                if (l8 < 0) {
                    object8 = downloadTaskImpl.c;
                    l10 = ((DownloadBean)object8).getCurrentOffset();
                }
            }
            object8 = lg.a.a;
            object6 = downloadTaskImpl.c.getSubjectId();
            object7 = downloadTaskImpl.c.getResourceId();
            object5 = downloadTaskImpl.c.getName();
            downloadBean = downloadTaskImpl.c;
            l9 = downloadBean.getReadProgress();
            object4 = downloadTaskImpl.c.getDownloadRanges();
            int bl4 = object4.size();
            object3 = new StringBuilder();
            string4 = "\u5f00\u59cb\u4e0b\u8f7d--\u8fb9\u4e0b\u8fb9\u64ad\uff0c\u5355\u7ebf\u7a0b subjectId=";
            ((StringBuilder)object3).append(string4);
            ((StringBuilder)object3).append((String)object6);
            ((StringBuilder)object3).append(",resourceId=");
            ((StringBuilder)object3).append((String)object7);
            ((StringBuilder)object3).append(",name=");
            ((StringBuilder)object3).append((String)object5);
            ((StringBuilder)object3).append(",---readProgress = ");
            ((StringBuilder)object3).append(l9);
            ((StringBuilder)object3).append(", currentOffset = ");
            ((StringBuilder)object3).append(l10);
            ((StringBuilder)object3).append(", ranges size = ");
            ((StringBuilder)object3).append(bl4);
            object6 = ((StringBuilder)object3).toString();
            object6 = new String[]{object6};
            object7 = "download";
            boolean bl5 = true;
            ((a$a)object8).p((String)object7, (String[])object6, bl5);
            object8 = downloadTaskImpl.c.getDownloadRanges().iterator();
            while (bl3 = object8.hasNext()) {
                object6 = (DownloadRange)object8.next();
                object5 = lg.a.a;
                string4 = downloadTaskImpl.l;
                int n10 = ((DownloadRange)object6).getRangeId();
                long l15 = ((DownloadRange)object6).getStart();
                long l16 = ((DownloadRange)object6).getEnd();
                long l17 = ((DownloadRange)object6).getProgress();
                object2 = new StringBuilder();
                Iterator iterator = object8;
                ((StringBuilder)object2).append("---rangeId = ");
                ((StringBuilder)object2).append(n10);
                ((StringBuilder)object2).append(", range.start = ");
                ((StringBuilder)object2).append(l15);
                ((StringBuilder)object2).append(",range.end = ");
                ((StringBuilder)object2).append(l16);
                ((StringBuilder)object2).append(", range.progress = ");
                ((StringBuilder)object2).append(l17);
                string3 = ((StringBuilder)object2).toString();
                n9 = 4;
                n8 = 0;
                object3 = object5;
                a$a.f((a$a)object5, string4, string3, false, n9, null);
                object8 = null;
                ((DownloadRange)object6).setDownloading(false);
                l9 = ((DownloadRange)object6).getStart();
                l17 = ((DownloadRange)object6).getEnd();
                l8 = l10 == l17 ? 0 : (l10 < l17 ? -1 : 1);
                if (l8 <= 0 && (l8 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1)) <= 0) {
                    string4 = downloadTaskImpl.l;
                    l8 = ((DownloadRange)object6).getRangeId();
                    object = new StringBuilder();
                    string2 = "0-- get range , rangeId =  ";
                    ((StringBuilder)object).append(string2);
                    ((StringBuilder)object).append((int)l8);
                    string3 = ((StringBuilder)object).toString();
                    n9 = 4;
                    n8 = 0;
                    a$a.f((a$a)object5, string4, string3, false, n9, null);
                    break block8;
                }
                object8 = iterator;
                boolean bl6 = true;
            }
            bl3 = false;
            object6 = null;
        }
        if (object6 == null || (l8 = (long)((DownloadRange)object6).isRangeDownloadSuccess()) != false) {
            object4 = lg.a.a;
            object3 = downloadTaskImpl.l;
            n8 = 4;
            n9 = 0;
            string4 = "1--  \u64ad\u653e\u8fdb\u5ea6\u7684\u5206\u7247\u5df2\u4e0b\u8f7d\u5b8c\u6210\uff0c\u5219\u53d6\u4e00\u4e2a\u95ee\u4e0b\u8f7d\u7684\u5206\u7247\u6267\u884c\u4e0b\u8f7d";
            string3 = null;
            a$a.f((a$a)object4, (String)object3, string4, false, n8, null);
            object8 = downloadTaskImpl.c.getDownloadRanges().iterator();
            while (bl2 = object8.hasNext()) {
                object = (DownloadRange)object8.next();
                bl = ((DownloadRange)object).isRangeDownloadSuccess();
                if (bl) continue;
                object4 = lg.a.a;
                object3 = downloadTaskImpl.l;
                n8 = 4;
                n9 = 0;
                string4 = "2--  \u53d6\u4e00\u4e2a\u95ee\u4e0b\u8f7d\u7684\u5206\u7247\u6267\u884c\u4e0b\u8f7d, get range";
                string3 = null;
                a$a.f((a$a)object4, (String)object3, string4, false, n8, null);
                object4 = object;
                break;
            }
        } else {
            object4 = object6;
        }
        if (object4 != null && (l8 = (long)((DownloadRange)object4).isRangeDownloadSuccess()) == false) {
            object8 = lg.a.a;
            object6 = new String[]{"----------\u6267\u884c\u672a\u4e0b\u8f7d\u7684\u7ebf\u7a0b"};
            bl2 = true;
            ((a$a)object8).p((String)object7, (String[])object6, bl2);
            object = downloadTaskImpl.b;
            object7 = downloadTaskImpl.a;
            object5 = downloadTaskImpl.d;
            downloadBean = downloadTaskImpl.c;
            bl = false;
            string2 = null;
            object8 = object3;
            object6 = object4;
            object2 = this;
            object3 = new DownloadRunnable((DownloadRange)object4, (com.transsnet.downloader.proxy.b)object, 0, (com.transsnet.downloader.core.c)object7, (oy.c)object5, downloadBean, this);
            l8 = 1;
            ((DownloadRange)object4).setDownloading((boolean)l8);
            DownloadExecutor.a.b().e((Runnable)object3);
            downloadTaskImpl.e.add(object3);
            object8 = downloadTaskImpl.j;
            ((AtomicInteger)object8).getAndIncrement();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(f object, int n8, DownloadRange object2) {
        synchronized (this) {
            Throwable throwable2;
            block6: {
                Object object3;
                boolean bl;
                String[] stringArray;
                block5: {
                    block4: {
                        stringArray = "runnable";
                        try {
                            Intrinsics.h(object, (String)stringArray);
                            stringArray = "curRange";
                            Intrinsics.h(object2, (String)stringArray);
                            stringArray = this.j;
                            n8 = stringArray.get();
                            bl = false;
                            object3 = null;
                            if (n8 <= 0) break block4;
                            stringArray = this.j;
                            n8 = stringArray.decrementAndGet();
                            break block5;
                        }
                        catch (Throwable throwable2) {
                            break block6;
                        }
                    }
                    n8 = 0;
                    stringArray = null;
                }
                ((DownloadRange)object2).setDownloading(false);
                object2 = this.e;
                boolean bl2 = object2.remove(object);
                object2 = lg.a.a;
                Object object4 = this.l;
                object3 = new StringBuilder();
                String string2 = "reDownload\uff0cresult =";
                ((StringBuilder)object3).append(string2);
                ((StringBuilder)object3).append(bl2);
                string2 = ((StringBuilder)object3).toString();
                int n9 = 4;
                int n10 = 0;
                object3 = object2;
                a$a.f((a$a)object2, (String)object4, string2, false, n9, null);
                if (n8 <= 0) {
                    object = "download";
                    stringArray = "\u91cd\u65b0\u4e0b\u8f7d\u6240\u6709\u7ebf\u7a0b\u5df2\u7ecf\u6682\u505c\uff0c\u5f00\u59cb\u6267\u884c\u65b0\u4e0b\u8f7d";
                    stringArray = new String[]{stringArray};
                    bl = true;
                    ((a$a)object2).p((String)object, stringArray, bl);
                    object4 = this.k;
                    bl2 = false;
                    object = null;
                    DownloadTaskImpl$reDownload$1 downloadTaskImpl$reDownload$1 = new DownloadTaskImpl$reDownload$1(this, null);
                    n10 = 3;
                    string2 = null;
                    kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object4, null, null, downloadTaskImpl$reDownload$1, n10, null);
                }
                return;
            }
            throw throwable2;
        }
    }

    public DownloadBean b() {
        return this.c;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(f object, int n8, DownloadRange object2) {
        synchronized (this) {
            Throwable throwable2;
            block7: {
                CharSequence charSequence;
                Object object3;
                block6: {
                    block5: {
                        object3 = "runnable";
                        try {
                            Intrinsics.h(object, (String)object3);
                            object3 = "curRange";
                            Intrinsics.h(object2, (String)object3);
                            object3 = this.j;
                            n8 = ((AtomicInteger)object3).get();
                            charSequence = null;
                            if (n8 <= 0) break block5;
                            object3 = this.j;
                            n8 = ((AtomicInteger)object3).decrementAndGet();
                            break block6;
                        }
                        catch (Throwable throwable2) {
                            break block7;
                        }
                    }
                    n8 = 0;
                    object3 = null;
                }
                ((DownloadRange)object2).setDownloading(false);
                object2 = this.e;
                object2.remove(object);
                object = this.d;
                int n9 = ((oy.c)object).f() - n8;
                object3 = lg.a.a;
                object2 = "download";
                charSequence = new StringBuilder();
                String string2 = "\u8fb9\u4e0b\u8fb9\u64ad \u9000\u51fa-------\u6267\u884c\u591a\u7ebf\u7a0b\uff0c threadSize = ";
                charSequence.append(string2);
                charSequence.append(n9);
                charSequence = charSequence.toString();
                boolean bl = true;
                ((a$a)object3).c((String)object2, (String)charSequence, bl);
                if (n9 > 0) {
                    this.A(n9);
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d() {
        synchronized (this) {
            Throwable throwable2;
            block9: {
                block8: {
                    AtomicInteger atomicInteger;
                    int n8;
                    block7: {
                        try {
                            DownloadBean downloadBean = this.c;
                            n8 = downloadBean.getStatus();
                            int n9 = 1;
                            if (n8 == n9 || n8 == (n9 = 2) || (n9 = (atomicInteger = this.n).get()) != n8) break block7;
                        }
                        catch (Throwable throwable2) {}
                        return;
                    }
                    atomicInteger = this.n;
                    atomicInteger.set(n8);
                    long l8 = System.currentTimeMillis();
                    long l9 = this.g;
                    l9 = l8 - l9;
                    long l10 = 1000L;
                    long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
                    if (l11 <= 0) break block8;
                    l9 = this.u();
                    Object object = this.c;
                    object = ((DownloadBean)object).getSize();
                    l10 = object != null ? (Long)object : 1L;
                    break block9;
                    l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
                    if (l11 > 0) {
                        this.e();
                    } else {
                        Object object2 = this.c;
                        Object object3 = l8;
                        ((DownloadBean)object2).setUpdateTimeStamp((Long)object3);
                        object2 = this.a;
                        object3 = this.c;
                        object2.a((DownloadBean)object3);
                        this.g = l8;
                    }
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e() {
        synchronized (this) {
            Throwable throwable2;
            block9: {
                int n8;
                int n9;
                Object object;
                try {
                    this.u();
                    object = this.c;
                    n9 = ((DownloadBean)object).getStatus();
                    n8 = 5;
                    if (n9 == n8) {
                        a$a a$a = lg.a.a;
                        String string2 = this.l;
                        String string3 = "--------onDownloadSuccess---\u76f8\u540c\u72b6\u6001\uff0c\u65e0\u9700\u91cd\u590d\u56de\u8c03-";
                        int n10 = 4;
                        Object var8_13 = null;
                        Object var9_16 = null;
                        a$a.f(a$a, string2, string3, false, n10, null);
                        return;
                    }
                }
                catch (Throwable throwable2) {
                    break block9;
                }
                object = this.c;
                long l8 = ((DownloadBean)object).getProgress();
                object = this.c;
                long l9 = (object = ((DownloadBean)object).getSize()) != null ? (Long)object : 1L;
                n9 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
                if (n9 >= 0 || (n9 = (int)(this.r() ? 1 : 0)) != 0) {
                    object = DownloadUtil.a;
                    Object object2 = this.c;
                    boolean bl = ((DownloadUtil)object).i((DownloadBean)object2);
                    boolean bl2 = true;
                    if (bl) {
                        Object object3 = ry.e.c;
                        object3 = ((e$a)object3).a();
                        object2 = this.c;
                        String string4 = null;
                        ((ry.e)object3).k((DownloadBean)object2, null);
                        a$a a$a = lg.a.a;
                        object3 = "download";
                        object2 = this.c;
                        long l10 = ((DownloadBean)object2).getProgress();
                        object2 = new StringBuilder();
                        string4 = "onDownloadSuccess, \u8d44\u6e90\u6709\u95ee\u9898\uff0c\u9700\u8981\u91cd\u65b0\u4e0b\u8f7d\uff0c  progress = ";
                        ((StringBuilder)object2).append(string4);
                        ((StringBuilder)object2).append(l10);
                        object2 = ((StringBuilder)object2).toString();
                        a$a.c((String)object3, (String)object2, bl2);
                        object3 = this.c;
                        bl = false;
                        object2 = null;
                        ((DownloadBean)object3).setStatus(0);
                        object3 = this.c;
                        ((DownloadUtil)object).H((DownloadBean)object3);
                        String string5 = "ReDownload";
                        object = this.c;
                        long l11 = ((DownloadBean)object).getProgress();
                        object2 = new StringBuilder();
                        String string6 = "resetProgress\uff0c progress = ";
                        ((StringBuilder)object2).append(string6);
                        ((StringBuilder)object2).append(l11);
                        String string7 = ((StringBuilder)object2).toString();
                        int n11 = 4;
                        a$a.f(a$a, string5, string7, false, n11, null);
                        object = this.f;
                        if (object != null) {
                            object3 = this.c;
                            object.g((DownloadBean)object3);
                        }
                        return;
                    }
                    object = lg.a.a;
                    object2 = "download";
                    Object object4 = this.c;
                    object4 = ((DownloadBean)object4).getResourceId();
                    Object object5 = this.c;
                    object5 = ((DownloadBean)object5).getResourceId();
                    StringBuilder stringBuilder = new StringBuilder();
                    String string8 = "------------------------------onDownloadSuccess subjectId=";
                    stringBuilder.append(string8);
                    stringBuilder.append((String)object4);
                    object4 = ",resourceId=";
                    stringBuilder.append((String)object4);
                    stringBuilder.append((String)object5);
                    object4 = "------------------------------";
                    stringBuilder.append((String)object4);
                    object4 = stringBuilder.toString();
                    ((a$a)object).c((String)object2, (String)object4, bl2);
                    object = this.c;
                    ((DownloadBean)object).setStatus(n8);
                    object = this.c;
                    ((DownloadBean)object).setReportStatus(n8);
                    object = this.c;
                    long l12 = System.currentTimeMillis();
                    Object object6 = l12;
                    ((DownloadBean)object).setUpdateTimeStamp((Long)object6);
                    object = this.a;
                    object6 = this.c;
                    object.a((DownloadBean)object6);
                    object = this.f;
                    if (object != null) {
                        object6 = this.c;
                        object.b((DownloadBean)object6);
                    }
                    object = this.b;
                    object6 = this.c;
                    if ((object6 = ((DownloadBean)object6).getResourceId()) == null) {
                        object6 = this.c;
                        object6 = ((DownloadBean)object6).getUrl();
                    }
                    ((com.transsnet.downloader.proxy.b)object).i((String)object6);
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void f(f object, int n8, DownloadRange object2) {
        synchronized (this) {
            Throwable throwable2;
            block17: {
                long l8;
                long l9;
                boolean bl;
                Object object3;
                Object object4;
                int n9;
                Object object5;
                a$a a$a;
                boolean bl2;
                long l10;
                Object object6 = "runnable";
                try {
                    Intrinsics.h(object, (String)object6);
                    object6 = "curRange";
                    Intrinsics.h(object2, (String)object6);
                    l10 = this.u();
                    bl2 = false;
                    ((DownloadRange)object2).setDownloading(false);
                    a$a = lg.a.a;
                    object5 = "download";
                    Object object7 = Thread.currentThread();
                    object7 = ((Thread)object7).getName();
                    n9 = ((DownloadRange)object2).getRangeId();
                    object4 = this.c;
                    object4 = ((DownloadBean)object4).getResourceId();
                    object3 = this.c;
                    long l11 = ((DownloadBean)object3).getDownloadHeaderSize();
                    StringBuilder stringBuilder = new StringBuilder();
                    String string2 = "======onRangeSuccess, thread = ";
                    stringBuilder.append(string2);
                    stringBuilder.append((String)object7);
                    object7 = ",rangeId = ";
                    stringBuilder.append((String)object7);
                    stringBuilder.append(n9);
                    object2 = ",progress = ";
                    stringBuilder.append((String)object2);
                    stringBuilder.append(l10);
                    object2 = ", resourceId=";
                    stringBuilder.append((String)object2);
                    stringBuilder.append((String)object4);
                    object2 = ",HeaderSize= ";
                    stringBuilder.append((String)object2);
                    stringBuilder.append(l11);
                    object2 = stringBuilder.toString();
                    bl = true;
                    a$a.u((String)object5, (String)object2, bl);
                    l9 = System.currentTimeMillis();
                    object2 = this.c;
                    object2 = ((DownloadBean)object2).getSize();
                    l8 = object2 != null ? (Long)object2 : 1L;
                }
                catch (Throwable throwable2) {
                    break block17;
                }
                n9 = l10 == l8 ? 0 : (l10 < l8 ? -1 : 1);
                if (n9 > 0) {
                    this.e();
                    return;
                }
                object2 = this.c;
                l8 = System.currentTimeMillis();
                object5 = l8;
                ((DownloadBean)object2).setUpdateTimeStamp((Long)object5);
                object2 = this.a;
                object5 = this.c;
                object2.a((DownloadBean)object5);
                this.g = l9;
                object2 = this.j;
                n9 = ((AtomicInteger)object2).get();
                if (n9 > 0) {
                    object2 = this.j;
                    n9 = ((AtomicInteger)object2).decrementAndGet();
                } else {
                    n9 = 0;
                    object2 = null;
                }
                object5 = this.e;
                object5.remove(object);
                object = this.c;
                l9 = ((DownloadBean)object).getDownloadHeaderSize();
                long l12 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
                if (l12 < 0 && n9 > 0) {
                    object = "download";
                    String[] stringArray = new StringBuilder();
                    object2 = "=======onRangeSuccess header not success, wait, downloadProgress = ";
                    stringArray.append((String)object2);
                    stringArray.append(l10);
                    stringArray = stringArray.toString();
                    stringArray = new String[]{stringArray};
                    a$a.p((String)object, stringArray, bl);
                    return;
                }
                object = this.c;
                l9 = ((DownloadBean)object).getDownloadHeaderSize();
                l10 -= l9;
                long l13 = (l10 = Math.abs(l10)) - (l9 = (long)((b$a)(object = lj.b.a)).d());
                l12 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
                if (l12 < 0) {
                    object = "download";
                    object6 = "onRangeSuccess,  \u6587\u4ef6\u5934\u4e0b\u8f7d\u5b8c\u6210\uff0c\u6267\u884c\u591a\u7ebf\u7a0b";
                    a$a.c((String)object, (String)object6, bl);
                }
                if (n9 < (l12 = (long)((oy.c)(object = this.d)).f())) {
                    object = this.d;
                    l12 = ((oy.c)object).f();
                    bl2 = l12 - n9;
                }
                object = "download";
                {
                    object6 = this.d;
                    int n10 = ((oy.c)object6).f();
                    Object object8 = this.c;
                    object8 = ((DownloadBean)object8).getResourceId();
                    object5 = this.e;
                    int n11 = object5.size();
                    object4 = new StringBuilder();
                    object3 = "allSize= ";
                    ((StringBuilder)object4).append((String)object3);
                    ((StringBuilder)object4).append(n10);
                    object6 = ",curThreadSize = ";
                    ((StringBuilder)object4).append((String)object6);
                    ((StringBuilder)object4).append(n9);
                    object6 = ",resourceId=";
                    ((StringBuilder)object4).append((String)object6);
                    ((StringBuilder)object4).append((String)object8);
                    object6 = ",";
                    ((StringBuilder)object4).append((String)object6);
                    ((StringBuilder)object4).append(n11);
                    object6 = ",threadSize = ";
                    ((StringBuilder)object4).append((String)object6);
                    ((StringBuilder)object4).append(bl2 ? 1 : 0);
                    object6 = ((StringBuilder)object4).toString();
                    a$a.c((String)object, (String)object6, bl);
                    if (bl2 > bl && (l12 = (long)((DownloadBean)(object = this.c)).isDownloadingPlay()) == false) {
                        this.A(bl2 ? 1 : 0);
                    } else {
                        object = this.c;
                        l12 = (long)((DownloadBean)object).isDownloadingPlay();
                        if (l12 != false && n9 > (l12 = (long)2)) {
                            object = "download";
                            Object object9 = this.c;
                            object9 = ((DownloadBean)object9).getResourceId();
                            object2 = new StringBuilder();
                            object6 = "resourceId=";
                            ((StringBuilder)object2).append((String)object6);
                            ((StringBuilder)object2).append((String)object9);
                            object9 = " \u5f53\u524d\u8fb9\u4e0b\u8fb9\u64ad \u8fd8\u662f\u591a\u7ebf\u7a0b\uff0c\u79fb\u9664\u8be5\u7ebf\u7a0b\uff0c\u7b49\u5f85\u6700\u540e\u4e00\u4e2a\u5355\u7ebf\u7a0b\u4e0b\u8f7d";
                            ((StringBuilder)object2).append((String)object9);
                            object9 = ((StringBuilder)object2).toString();
                            a$a.c((String)object, (String)object9, bl);
                        } else {
                            object = this.c;
                            l12 = (long)((DownloadBean)object).isDownloadingPlay();
                            if (l12 != false) {
                                object = "download";
                                object2 = this.c;
                                object2 = ((DownloadBean)object2).getResourceId();
                                object6 = new StringBuilder();
                                object8 = "resourceId=";
                                ((StringBuilder)object6).append((String)object8);
                                ((StringBuilder)object6).append((String)object2);
                                object2 = " \u5f53\u524d\u8fb9\u4e0b\u8fb9\u64ad ,\u5355\u7ebf\u7a0b\u4e0b\u8f7d\uff0c\u4e0d\u53bb\u5207\u5206\u7247---";
                                ((StringBuilder)object6).append((String)object2);
                                object2 = ((StringBuilder)object6).toString();
                                a$a.c((String)object, (String)object2, bl);
                                this.C(n8);
                            } else {
                                this.y(n8);
                            }
                        }
                    }
                    return;
                }
            }
            throw throwable2;
        }
    }

    public void start() {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (!bl) {
            object = this.a;
            DownloadBean downloadBean = this.c;
            DownloadException downloadException = new DownloadException(9, "noNetWork");
            object.b(downloadBean, downloadException);
            return;
        }
        object = this.c.getDownloadRanges();
        bl = object.isEmpty();
        Object var3_4 = null;
        if (bl) {
            kotlinx.coroutines.n0 n02 = this.k;
            DownloadTaskImpl$start$1 downloadTaskImpl$start$1 = new DownloadTaskImpl$start$1(this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(n02, null, null, downloadTaskImpl$start$1, n8, null);
        } else {
            kotlinx.coroutines.n0 n03 = this.k;
            DownloadTaskImpl$start$2 downloadTaskImpl$start$2 = new DownloadTaskImpl$start$2(this, null);
            int n9 = 3;
            kotlinx.coroutines.i.d(n03, null, null, downloadTaskImpl$start$2, n9, null);
        }
    }
}

