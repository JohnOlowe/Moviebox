/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import android.app.Application;
import androidx.collection.s;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.DownloadTaskImpl2$a;
import com.transsnet.downloader.core.DownloadTaskImpl2$b;
import com.transsnet.downloader.core.DownloadTaskImpl2$c;
import com.transsnet.downloader.core.DownloadTaskImpl2$reDownload$1;
import com.transsnet.downloader.core.DownloadTaskImpl2$start$1;
import com.transsnet.downloader.core.DownloadTaskImpl2$start$2;
import com.transsnet.downloader.core.DownloadTaskImpl2$startDownloadInIO$2;
import com.transsnet.downloader.core.DownloadTaskImpl2$startFirstDownload$1;
import com.transsnet.downloader.core.g;
import com.transsnet.downloader.core.task.DownloadFileInfoTask;
import com.transsnet.downloader.core.task.DownloadTaskUtil;
import com.transsnet.downloader.core.task.b;
import com.transsnet.downloader.core.task.c;
import com.transsnet.downloader.core.thread.DownloadExecutor;
import com.transsnet.downloader.core.thread.DownloadRunnable;
import com.transsnet.downloader.core.thread.d;
import com.transsnet.downloader.core.thread.d$a;
import com.transsnet.downloader.core.thread.e;
import com.transsnet.downloader.core.thread.f;
import com.transsnet.downloader.util.DownloadUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import lj.n0;
import nh.m;
import ry.e$a;

public final class DownloadTaskImpl2
implements b,
d {
    public static final DownloadTaskImpl2$a n;
    private final com.transsnet.downloader.core.c a;
    private final com.transsnet.downloader.proxy.b b;
    private final DownloadBean c;
    private final oy.c d;
    private final c e;
    private final long f;
    private AtomicInteger g;
    private final List h;
    private AtomicLong i;
    private kotlinx.coroutines.n0 j;
    private final Lazy k;
    private final AtomicInteger l;
    private final DownloadTaskImpl2$c m;

    static {
        DownloadTaskImpl2$a downloadTaskImpl2$a;
        n = downloadTaskImpl2$a = new DownloadTaskImpl2$a(null);
    }

    public DownloadTaskImpl2(com.transsnet.downloader.core.c object, com.transsnet.downloader.proxy.b b9, DownloadBean downloadBean, oy.c object2, c c9) {
        long l8;
        Intrinsics.h(object, "downloadResponse");
        Intrinsics.h(b9, "proxyHelper");
        Intrinsics.h(downloadBean, "downloadBean");
        String string2 = "config";
        Intrinsics.h(object2, string2);
        this.a = object;
        this.b = b9;
        this.c = downloadBean;
        this.d = object2;
        this.e = c9;
        this.f = l8 = ((oy.c)object2).g();
        this.g = object = new AtomicInteger(0);
        object = new ArrayList();
        this.h = object;
        long l9 = System.currentTimeMillis();
        super(l9);
        this.i = object;
        this.j = object = o0.a(y0.b());
        object = new g();
        this.k = object = LazyKt.b((Function0)object);
        this.l = object = new AtomicInteger(0);
        this.m = object = new DownloadTaskImpl2$c(this);
        object2 = downloadBean.getResourceId();
        if (object2 == null) {
            object2 = downloadBean.getUrl();
        }
        b9.a((String)object2, (com.transsnet.downloader.proxy.c)object);
    }

    public static /* synthetic */ n0 g() {
        return DownloadTaskImpl2.x();
    }

    public static final /* synthetic */ Object h(DownloadTaskImpl2 downloadTaskImpl2, Continuation continuation) {
        return downloadTaskImpl2.s(continuation);
    }

    public static final /* synthetic */ DownloadBean i(DownloadTaskImpl2 downloadTaskImpl2) {
        return downloadTaskImpl2.c;
    }

    public static final /* synthetic */ com.transsnet.downloader.core.c j(DownloadTaskImpl2 downloadTaskImpl2) {
        return downloadTaskImpl2.a;
    }

    public static final /* synthetic */ c k(DownloadTaskImpl2 downloadTaskImpl2) {
        return downloadTaskImpl2.e;
    }

    public static final /* synthetic */ List l(DownloadTaskImpl2 downloadTaskImpl2) {
        return downloadTaskImpl2.h;
    }

    public static final /* synthetic */ n0 m(DownloadTaskImpl2 downloadTaskImpl2) {
        return downloadTaskImpl2.t();
    }

    public static final /* synthetic */ long n(DownloadTaskImpl2 downloadTaskImpl2) {
        return downloadTaskImpl2.f;
    }

    public static final /* synthetic */ void o(DownloadTaskImpl2 downloadTaskImpl2) {
        downloadTaskImpl2.u();
    }

    public static final /* synthetic */ void p(DownloadTaskImpl2 downloadTaskImpl2, DownloadRange downloadRange, int n8) {
        downloadTaskImpl2.y(downloadRange, n8);
    }

    public static final /* synthetic */ Object q(DownloadTaskImpl2 downloadTaskImpl2, Continuation continuation) {
        return downloadTaskImpl2.z(continuation);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean r() {
        synchronized (this) {
            Object object;
            String string2;
            Object object2;
            block6: {
                object2 = this.c;
                object2 = ((DownloadBean)object2).getDownloadRanges();
                boolean bl = object2.isEmpty();
                string2 = null;
                if (!bl) break block6;
                return false;
            }
            try {
                boolean bl;
                object2 = this.c;
                object2 = ((DownloadBean)object2).getDownloadRanges();
                object2 = (Iterable)object2;
                object2 = object2.iterator();
                while (bl = object2.hasNext()) {
                    object = object2.next();
                    bl = ((DownloadRange)(object = (DownloadRange)object)).isRangeDownloadSuccess();
                    if (bl) continue;
                }
            }
            catch (Throwable throwable) {}
            return false;
            object2 = lg.a.a;
            string2 = "download";
            object = "checkAllThreadStatus success";
            boolean bl = true;
            ((a$a)object2).c(string2, (String)object, bl);
            return bl;
            throw throwable;
        }
    }

    private final Object s(Continuation object) {
        object = new DownloadFileInfoTask();
        DownloadBean downloadBean = this.c;
        DownloadTaskImpl2$b downloadTaskImpl2$b = new DownloadTaskImpl2$b(this);
        ((DownloadFileInfoTask)object).b(downloadBean, downloadTaskImpl2$b);
        return Unit.a;
    }

    private final n0 t() {
        return (n0)this.k.getValue();
    }

    private final void u() {
        int n8;
        int n9;
        Object object;
        String[] stringArray;
        int n10;
        Object object2;
        int n11;
        String[] stringArray2;
        CharSequence charSequence;
        int n12;
        Object object3;
        Object object4;
        DownloadTaskImpl2 downloadTaskImpl2;
        block5: {
            float f9;
            downloadTaskImpl2 = this;
            object4 = DownloadTaskUtil.a;
            object3 = this.c;
            ((DownloadTaskUtil)object4).e((DownloadBean)object3);
            object4 = this.c;
            long l8 = ((DownloadBean)object4).getDownloadHeaderSize();
            long l9 = 0L;
            long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            if (l10 <= 0) {
                object4 = this.c;
                object3 = DownloadUtil.a;
                long l11 = ((DownloadUtil)object3).o((DownloadBean)object4);
                ((DownloadBean)object4).setDownloadHeaderSize(l11);
            }
            object4 = lg.a.a;
            n12 = downloadTaskImpl2.c.isPreDownload();
            charSequence = new StringBuilder();
            stringArray2 = "\u5df2\u6709\u4efb\u52a1 \u5f00\u59cb\u4e0b\u8f7d--\u591a\u7ebf\u7a0b, isPreDownload:";
            charSequence.append((String)stringArray2);
            charSequence.append(n12 != 0);
            object3 = charSequence.toString();
            object3 = new String[]{object3};
            charSequence = "download";
            n11 = 1;
            float f10 = Float.MIN_VALUE;
            ((a$a)object4).p((String)charSequence, (String[])object3, n11 != 0);
            object4 = downloadTaskImpl2.c;
            n12 = 2;
            ((DownloadBean)object4).setStatus(n12);
            object4 = new ArrayList();
            object2 = downloadTaskImpl2.c;
            boolean n102 = ((DownloadBean)object2).isDownloadingPlay();
            if (!n102) {
                object3 = downloadTaskImpl2.d;
                n12 = ((oy.c)object3).f();
            }
            object2 = downloadTaskImpl2.c.getDownloadRanges().iterator();
            while ((n10 = object2.hasNext()) != 0) {
                stringArray = (DownloadRange)object2.next();
                object = null;
                stringArray.setDownloading(false);
                n9 = stringArray.isRangeDownloadSuccess();
                if (n9 != 0) continue;
                object = lg.a.a;
                int n13 = stringArray.getRangeId();
                long l11 = stringArray.getStart();
                long l12 = stringArray.getEnd();
                long l13 = stringArray.getProgress();
                DownloadBean downloadBean = downloadTaskImpl2.c;
                boolean bl = downloadBean.isDownloadingPlay();
                stringArray2 = new StringBuilder();
                Object object5 = object2;
                stringArray2.append("\u6dfb\u52a0\u4e0b\u8f7d\u5206\u7247,rangeId:");
                stringArray2.append(n13);
                stringArray2.append(", start:");
                stringArray2.append(l11);
                stringArray2.append(", end:");
                stringArray2.append(l12);
                stringArray2.append(", progress:");
                stringArray2.append(l13);
                stringArray2.append(", dp:");
                stringArray2.append(bl);
                object2 = " ";
                stringArray2.append((String)object2);
                stringArray2 = stringArray2.toString();
                stringArray2 = new String[]{stringArray2};
                int n14 = 1;
                f9 = Float.MIN_VALUE;
                ((a$a)object).p((String)charSequence, stringArray2, n14 != 0);
                object4.add(stringArray);
                n11 = object4.size();
                if (n11 < n12) {
                    n11 = n14;
                    f10 = f9;
                    object2 = object5;
                    continue;
                }
                break block5;
            }
            n8 = n11;
            f9 = f10;
        }
        object3 = downloadTaskImpl2.g;
        n12 = ((AtomicInteger)object3).get() - n8;
        stringArray2 = downloadTaskImpl2.g;
        int n15 = object4.size();
        stringArray2.addAndGet(n15);
        object4 = object4.iterator();
        while ((n11 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
            stringArray2 = (DownloadRange)object4.next();
            object2 = lg.a.a;
            n10 = stringArray2.getRangeId();
            object = downloadTaskImpl2.c;
            n9 = ((DownloadBean)object).getStatus();
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "----\u591a\u7ebf\u7a0b\u4e0b\u8f7d\u5f00\u59cb, rangeId:";
            stringBuilder.append(string2);
            stringBuilder.append(n10);
            stringBuilder.append(", curSize:");
            stringBuilder.append(n12);
            stringBuilder.append("\uff0cstatus:");
            stringBuilder.append(n9);
            stringArray = stringBuilder.toString();
            stringArray = new String[]{stringArray};
            n9 = 1;
            ((a$a)object2).p((String)charSequence, stringArray, n9 != 0);
            downloadTaskImpl2.y((DownloadRange)stringArray2, n12 += n9);
        }
    }

    private final void v(int n8) {
        boolean bl;
        Object object;
        long l8;
        Object object2;
        boolean bl2;
        Object object3;
        String string2;
        String string3;
        String string4;
        boolean bl3;
        long l9;
        String string5;
        Object object4;
        Object object5;
        int n9;
        DownloadTaskImpl2 downloadTaskImpl2;
        block9: {
            long l10;
            long l11;
            downloadTaskImpl2 = this;
            n9 = n8;
            object5 = lg.a.a;
            object4 = this.c.getName();
            int n10 = this.c.getDownloadRanges().size();
            StringBuilder stringBuilder = new StringBuilder();
            Object object6 = "2---handleNextRangeDownload,name:";
            stringBuilder.append((String)object6);
            stringBuilder.append((String)object4);
            stringBuilder.append(", RangesSize:");
            stringBuilder.append(n10);
            object4 = stringBuilder.toString();
            string5 = "download";
            boolean bl4 = true;
            ((a$a)object5).c(string5, (String)object4, bl4);
            object5 = new ArrayList();
            object4 = this.c.getDownloadRanges();
            object5.addAll(object4);
            object4 = this.c;
            long l12 = ((DownloadBean)object4).getCurrentOffset();
            long l13 = 0L;
            l9 = l12 == l13 ? 0 : (l12 < l13 ? -1 : 1);
            if (l9 > 0 && (l9 = (l11 = (l12 = this.c.getCurrentOffset()) - (l10 = (object4 = this.c.getSize()) != null ? (Long)object4 : l13)) == 0L ? 0 : (l11 < 0L ? -1 : 1)) < 0) {
                object4 = downloadTaskImpl2.c;
                l13 = ((DownloadBean)object4).getCurrentOffset();
            }
            object4 = object5.iterator();
            bl3 = false;
            while (true) {
                boolean bl5;
                ArrayList<Object> arrayList;
                boolean bl6 = object4.hasNext();
                string4 = ",progress:";
                string3 = ",range:";
                string2 = ", start:";
                if (!bl6) break;
                Object object7 = (DownloadRange)object4.next();
                int n11 = ((DownloadRange)object7).isRangeDownloadSuccess();
                if (n11 == 0) {
                    object3 = lg.a.a;
                    n11 = ((DownloadRange)object7).getRangeId();
                    bl2 = ((DownloadRange)object7).isDownloading();
                    stringBuilder = new StringBuilder();
                    arrayList = object4;
                    stringBuilder.append("2---rangeId:");
                    stringBuilder.append(n11);
                    stringBuilder.append(", isDownloading:");
                    stringBuilder.append(bl2);
                    object4 = ",currentOffset:";
                    stringBuilder.append((String)object4);
                    stringBuilder.append(l13);
                    String string6 = stringBuilder.toString();
                    int n12 = 4;
                    object2 = "download";
                    a$a.f((a$a)object3, (String)object2, string6, false, n12, null);
                } else {
                    arrayList = object4;
                }
                l9 = (long)((DownloadRange)object7).isRangeDownloadSuccess();
                if (l9 == false && (l9 = (long)((DownloadRange)object7).isDownloading()) == false) {
                    l8 = ((DownloadRange)object7).getEnd();
                    long l14 = l8 - l13;
                    l9 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                    if (l9 < 0) {
                        object4 = arrayList;
                        bl5 = true;
                        bl3 = true;
                        continue;
                    }
                    downloadTaskImpl2.y((DownloadRange)object7, n9);
                    object4 = lg.a.a;
                    int n13 = ((DownloadRange)object7).getRangeId();
                    l13 = ((DownloadRange)object7).getStart();
                    long l15 = ((DownloadRange)object7).getEnd();
                    object6 = object5;
                    long l16 = ((DownloadRange)object7).getProgress();
                    object7 = new StringBuilder();
                    object2 = object5;
                    object6 = "2---\u6267\u884c\u4e0b\u4e00\u4e2atask~ rangeId:";
                    ((StringBuilder)object7).append((String)object6);
                    ((StringBuilder)object7).append(n13);
                    ((StringBuilder)object7).append(string2);
                    ((StringBuilder)object7).append(l13);
                    ((StringBuilder)object7).append(string3);
                    ((StringBuilder)object7).append(l15);
                    ((StringBuilder)object7).append(string4);
                    ((StringBuilder)object7).append(l16);
                    object = ((StringBuilder)object7).toString();
                    bl = true;
                    ((a$a)object4).c(string5, (String)object, bl);
                    object = downloadTaskImpl2.g;
                    ((AtomicInteger)object).getAndIncrement();
                    bl2 = true;
                    break block9;
                }
                object2 = object5;
                n9 = n8;
                object4 = arrayList;
                bl5 = true;
            }
            object2 = object5;
            bl2 = false;
            object6 = null;
        }
        if (bl3 && !bl2) {
            block10: {
                object = object2.iterator();
                while (bl = object.hasNext()) {
                    object4 = object5 = object.next();
                    object4 = (DownloadRange)object5;
                    boolean bl7 = ((DownloadRange)object4).isRangeDownloadSuccess();
                    if (bl7 || (l9 = (long)((DownloadRange)object4).isDownloading()) != false) continue;
                    break block10;
                }
                bl = false;
                object5 = null;
            }
            object5 = (DownloadRange)object5;
            if (object5 != null) {
                object = lg.a.a;
                l9 = ((DownloadRange)object5).getRangeId();
                l8 = ((DownloadRange)object5).getStart();
                long l17 = ((DownloadRange)object5).getEnd();
                long l18 = ((DownloadRange)object5).getProgress();
                StringBuilder stringBuilder = new StringBuilder();
                object3 = "2-2---\u6267\u884c\u4e0b\u4e00\u4e2atask~ rangeId:";
                stringBuilder.append((String)object3);
                stringBuilder.append((int)l9);
                stringBuilder.append(string2);
                stringBuilder.append(l8);
                stringBuilder.append(string3);
                stringBuilder.append(l17);
                stringBuilder.append(string4);
                stringBuilder.append(l18);
                object4 = stringBuilder.toString();
                boolean bl8 = true;
                ((a$a)object).c(string5, (String)object4, bl8);
                object = downloadTaskImpl2.g;
                ((AtomicInteger)object).getAndIncrement();
                n9 = n8;
                downloadTaskImpl2.y((DownloadRange)object5, n8);
            }
        }
    }

    private final void w(int n8) {
        boolean bl;
        Object object = DownloadTaskUtil.a;
        Object object2 = this.c;
        Object object3 = ((DownloadTaskUtil)object).k(n8, (DownloadBean)object2);
        object = lg.a.a;
        object2 = this.c.getName();
        int n9 = this.c.getDownloadRanges().size();
        int n10 = object3.size();
        Object object4 = new StringBuilder();
        String string2 = "1---multithreadingDownload,name:";
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append((String)object2);
        ((StringBuilder)object4).append(", RangesSize:");
        ((StringBuilder)object4).append(n9);
        ((StringBuilder)object4).append(" \u9700\u8981\u542f\u7684\u7ebf\u7a0b\u6570 =  ");
        ((StringBuilder)object4).append(n10);
        object2 = ((StringBuilder)object4).toString();
        String string3 = "download";
        n10 = 1;
        ((a$a)object).c(string3, (String)object2, n10 != 0);
        object = this.g;
        int n11 = ((AtomicInteger)object).get() - n10;
        object2 = this.g;
        n9 = object3.size();
        ((AtomicInteger)object2).addAndGet(n9);
        object3 = ((Iterable)object3).iterator();
        while (bl = object3.hasNext()) {
            object2 = (DownloadRange)object3.next();
            object4 = lg.a.a;
            n9 = ((DownloadRange)object2).getRangeId();
            int n12 = this.c.getStatus();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("----\u591a\u7ebf\u7a0b\u4e0b\u8f7d\u5f00\u59cb, rangeId =  ");
            charSequence.append(n9);
            charSequence.append("\uff0c index = ");
            charSequence.append(n11);
            string3 = "\uff0cstatus = ";
            charSequence.append(string3);
            charSequence.append(n12);
            charSequence = charSequence.toString();
            int n13 = 4;
            string2 = "download";
            a$a.f((a$a)object4, string2, (String)charSequence, false, n13, null);
            this.y((DownloadRange)object2, n11 += n10);
        }
    }

    private static final n0 x() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).q1();
    }

    private final void y(DownloadRange downloadRange, int n8) {
        long l8 = downloadRange.getEnd();
        Object object = this.c.getSize();
        long l9 = object != null ? (Long)object : 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        boolean bl = true;
        if (l10 > 0) {
            Object object2 = lg.a.a;
            object = this.c.getSize();
            long l11 = downloadRange.getStart();
            long l12 = downloadRange.getEnd();
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "startDownloadInIO error range ,contentLength:";
            stringBuilder.append(string2);
            stringBuilder.append(object);
            stringBuilder.append(",range:");
            stringBuilder.append(l11);
            stringBuilder.append("-");
            stringBuilder.append(l12);
            object = stringBuilder.toString();
            String string3 = "download";
            ((a$a)object2).i(string3, (String)object, bl);
            object2 = Result.Companion;
            object2 = this.c;
            object2 = ((DownloadBean)object2).getDownloadRanges();
            boolean bl2 = object2.remove(downloadRange);
            Boolean bl3 = bl2;
            try {
                Result.constructor-impl(bl3);
            }
            catch (Throwable throwable) {
                object2 = Result.Companion;
                Object object3 = ResultKt.a(throwable);
                Result.constructor-impl(object3);
            }
            return;
        }
        downloadRange.setDownloading(bl);
        Object object4 = DownloadTaskUtil.a;
        l10 = (long)((DownloadTaskUtil)object4).i();
        if (l10 != false) {
            e e9;
            object = this.b;
            com.transsnet.downloader.core.c c9 = this.a;
            oy.c c10 = this.d;
            DownloadBean downloadBean = this.c;
            object4 = e9;
            DownloadTaskImpl2 downloadTaskImpl2 = this;
            e9 = new e(downloadRange, (com.transsnet.downloader.proxy.b)object, n8, c9, c10, downloadBean, this);
            this.h.add(e9);
            object4 = this.j;
            boolean bl4 = false;
            Object var19_25 = null;
            DownloadTaskImpl2$startDownloadInIO$2 downloadTaskImpl2$startDownloadInIO$2 = new DownloadTaskImpl2$startDownloadInIO$2(e9, null);
            int n9 = 3;
            c10 = null;
            bl = false;
            object = null;
            kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object4, null, null, downloadTaskImpl2$startDownloadInIO$2, n9, null);
        } else {
            DownloadRunnable downloadRunnable;
            object = this.b;
            com.transsnet.downloader.core.c c11 = this.a;
            oy.c c12 = this.d;
            DownloadBean downloadBean = this.c;
            object4 = downloadRunnable;
            DownloadTaskImpl2 downloadTaskImpl2 = this;
            downloadRunnable = new DownloadRunnable(downloadRange, (com.transsnet.downloader.proxy.b)object, n8, c11, c12, downloadBean, this);
            this.h.add(downloadRunnable);
            DownloadExecutor downloadExecutor = DownloadExecutor.a.b();
            downloadExecutor.e(downloadRunnable);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object z(Continuation var1_1) {
        var2_2 = this;
        var3_3 = var1_1;
        var4_4 = var1_1 instanceof DownloadTaskImpl2$startFirstDownload$1;
        if (var4_4 == 0) ** GOTO lbl-1000
        var5_5 = var1_1;
        var5_5 = (DownloadTaskImpl2$startFirstDownload$1)var1_1;
        var6_6 = var5_5.label;
        var7_7 = -1 << -1;
        var8_8 = var6_6 & var7_7;
        if (var8_8 != 0) {
            var5_5.label = var6_6 -= var7_7;
        } else lbl-1000:
        // 2 sources

        {
            var5_5 = new ArrayList<ArrayList<E>>(var2_2, (Continuation)var3_3);
        }
        var3_3 = var5_5.result;
        var9_9 /* !! */  = IntrinsicsKt.f();
        var7_7 = var5_5.label;
        var10_10 = 1;
        if (var7_7 == 0) ** GOTO lbl26
        if (var7_7 == var10_10) {
            var6_6 = var5_5.I$0;
            var5_5 = (List)var5_5.L$0;
            ResultKt.b(var3_3);
        } else {
            var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var3_3;
lbl26:
            // 1 sources

            ResultKt.b(var3_3);
            var3_3 = var2_2.d;
            var11_11 = var3_3.f();
            var12_12 = new ArrayList<ArrayList<E>>();
            var13_13 = var2_2.c;
            var14_14 = var13_13.getDownloadHeaderSize();
            var16_15 = var11_11;
            var14_14 /= var16_15;
            var18_16 = new Ref$LongRef();
            var18_16.element = var19_17 = (long)-1;
            var21_18 = new Ref$LongRef();
            var21_18.element = var19_17;
            var22_19 = var2_2.c.getSize();
            var19_17 = var22_19 != null ? var22_19 : 0L;
            var23_20 = 0;
            var24_21 = null;
            while ((var31_25 = (cfr_temp_0 = (var25_22 = var21_18.element) - (var29_24 = var19_17 - (var27_23 = 1L))) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1)) < 0) {
                var31_25 = var23_20 + 1;
                if (var23_20 < var11_11) {
                    var32_26 = var5_5;
                    var24_21 = var9_9 /* !! */ ;
                    var33_27 = var14_14;
                } else {
                    var33_27 = var14_14;
                    var14_14 = var2_2.f;
                    var32_26 = var5_5;
                    var24_21 = var9_9 /* !! */ ;
                }
                var35_28 = var18_16.element;
                var37_29 = 0L;
                var4_4 = var35_28 == var37_29 ? 0 : (var35_28 < var37_29 ? -1 : 1);
                var35_28 = var4_4 < 0 ? 0L : var25_22 + var27_23;
                var18_16.element = var35_28;
                var21_18.element = var35_28 = var35_28 + var14_14 - var27_23;
                var4_4 = var35_28 == var19_17 ? 0 : (var35_28 < var19_17 ? -1 : 1);
                if (var4_4 >= 0) {
                    var21_18.element = var29_24;
                }
                var5_5 = new ArrayList<ArrayList<E>>();
                var9_9 /* !! */  = var2_2.c.getResourceId();
                if (var9_9 /* !! */  != null) {
                    var6_6 = var9_9 /* !! */ .hashCode();
                } else {
                    var6_6 = 0;
                    var9_9 /* !! */  = null;
                }
                var5_5.setThreadId(var6_6);
                var25_22 = var18_16.element;
                var14_14 = var21_18.element;
                var6_6 = s.a(var25_22 + var14_14);
                var5_5.setRangeId(var6_6);
                var9_9 /* !! */  = var2_2.c.getResourceId();
                var5_5.setResourceId((String)var9_9 /* !! */ );
                var25_22 = var18_16.element;
                var5_5.setStart(var25_22);
                var25_22 = var21_18.element;
                var5_5.setEnd(var25_22);
                var25_22 = 0L;
                var5_5.setProgress(var25_22);
                var12_12.add(var5_5);
                var9_9 /* !! */  = var24_21;
                var23_20 = (int)var31_25;
                var14_14 = var33_27;
                var5_5 = var32_26;
            }
            var32_26 = var5_5;
            var24_21 = var9_9 /* !! */ ;
            var5_5 = lg.a.a;
            var6_6 = (int)var2_2.c.isPreDownload();
            var8_8 = var12_12.size();
            var39_30 = var2_2.c.getName();
            var13_13 = new StringBuilder();
            var40_31 = "\u9996\u6b21\u591a\u7ebf\u7a0b\u4e0b\u8f7d, , isPreDownload:";
            var13_13.append(var40_31);
            var13_13.append((boolean)var6_6);
            var13_13.append(", rangeListSize:");
            var13_13.append(var8_8);
            var13_13.append("\uff0cThreadSize:");
            var13_13.append(var11_11);
            var13_13.append(", name:");
            var13_13.append(var39_30);
            var9_9 /* !! */  = var13_13.toString();
            var9_9 /* !! */  = new String[]{var9_9 /* !! */ };
            var5_5.p("download", var9_9 /* !! */ , true);
            var5_5 = var2_2.c;
            var6_6 = 2;
            var5_5.setStatus(var6_6);
            var2_2.c.getDownloadRanges().addAll(var12_12);
            var5_5 = DownloadTaskUtil.a;
            var9_9 /* !! */  = var2_2.c.getDownloadRanges();
            var32_26.L$0 = var12_12;
            var32_26.I$0 = var11_11;
            var32_26.label = var10_10 = 1;
            var5_5 = var5_5.n((List)var9_9 /* !! */ , (Continuation)var32_26);
            var9_9 /* !! */  = var24_21;
            if (var5_5 == var24_21) {
                return var24_21;
            }
            var6_6 = var11_11;
            var5_5 = var12_12;
        }
        var11_11 = var5_5.size();
        if (var11_11 < var6_6) {
            var6_6 = var5_5.size();
        }
        var11_11 = 0;
        var3_3 = null;
        var5_5 = ((Iterable)var5_5.subList(0, var6_6)).iterator();
        var8_8 = 0;
        while ((var11_11 = (int)var5_5.hasNext()) != 0) {
            var3_3 = var5_5.next();
            var6_6 = var8_8 + 1;
            if (var8_8 < 0) {
                CollectionsKt.u();
            }
            var3_3 = (DownloadRange)var3_3;
            var2_2.y((DownloadRange)var3_3, var8_8);
            var3_3 = var2_2.g;
            var3_3.getAndIncrement();
            var8_8 = var6_6;
        }
        return Unit.a;
    }

    public void a(f stringArray, int n8, DownloadRange object) {
        Intrinsics.h(stringArray, "runnable");
        Intrinsics.h(object, "curRange");
        AtomicInteger atomicInteger = this.g;
        n8 = atomicInteger.get();
        Object object2 = null;
        if (n8 > 0) {
            atomicInteger = this.g;
            n8 = atomicInteger.decrementAndGet();
        } else {
            n8 = 0;
            atomicInteger = null;
        }
        ((DownloadRange)object).setDownloading(false);
        boolean bl = this.h.remove(stringArray);
        object = lg.a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("reDownload\uff0cresult =");
        ((StringBuilder)object2).append(bl);
        String string2 = ((StringBuilder)object2).toString();
        int n9 = 4;
        int n10 = 0;
        Object object3 = "download";
        object2 = object;
        a$a.f((a$a)object, (String)object3, string2, false, n9, null);
        if (n8 <= 0) {
            stringArray = new String[]{"\u91cd\u65b0\u4e0b\u8f7d\u6240\u6709\u7ebf\u7a0b\u5df2\u7ecf\u6682\u505c\uff0c\u5f00\u59cb\u6267\u884c\u65b0\u4e0b\u8f7d"};
            n8 = 1;
            object2 = "download";
            ((a$a)object).p((String)object2, stringArray, n8 != 0);
            object3 = this.j;
            bl = false;
            stringArray = null;
            DownloadTaskImpl2$reDownload$1 downloadTaskImpl2$reDownload$1 = new DownloadTaskImpl2$reDownload$1(this, null);
            n10 = 3;
            string2 = null;
            kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object3, null, null, downloadTaskImpl2$reDownload$1, n10, null);
        }
    }

    public DownloadBean b() {
        return this.c;
    }

    public void c(f f9, int n8, DownloadRange downloadRange) {
        d$a.a(this, f9, n8, downloadRange);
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
                            if (n8 == n9 || n8 == (n9 = 2) || (n9 = (atomicInteger = this.l).get()) != n8) break block7;
                        }
                        catch (Throwable throwable2) {}
                        return;
                    }
                    atomicInteger = this.l;
                    atomicInteger.set(n8);
                    long l8 = System.currentTimeMillis();
                    Object object = this.i;
                    long l9 = ((AtomicLong)object).get();
                    l9 = l8 - l9;
                    long l10 = 1000L;
                    long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
                    if (l11 <= 0) break block8;
                    object = DownloadTaskUtil.a;
                    Object object2 = this.c;
                    Object object3 = this.e;
                    l9 = ((DownloadTaskUtil)object).f((DownloadBean)object2, this, (c)object3);
                    object3 = this.c;
                    object3 = ((DownloadBean)object3).getSize();
                    l10 = object3 != null ? (Long)object3 : 1L;
                    break block9;
                    l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
                    if (l11 > 0) {
                        this.e();
                    } else {
                        object = this.c;
                        object2 = l8;
                        ((DownloadBean)object).setUpdateTimeStamp((Long)object2);
                        object = this.a;
                        object2 = this.c;
                        object.a((DownloadBean)object2);
                        object = this.i;
                        ((AtomicLong)object).set(l8);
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
                Object object2;
                Object object3;
                try {
                    object3 = DownloadTaskUtil.a;
                    object2 = this.c;
                    object = this.e;
                    ((DownloadTaskUtil)object3).f((DownloadBean)object2, this, (c)object);
                    object3 = this.c;
                    n9 = ((DownloadBean)object3).getStatus();
                    n8 = 5;
                    if (n9 == n8) {
                        object = lg.a.a;
                        String string2 = "download";
                        String string3 = "--------onDownloadSuccess---\u76f8\u540c\u72b6\u6001\uff0c\u65e0\u9700\u91cd\u590d\u56de\u8c03-";
                        int n10 = 4;
                        Object var9_13 = null;
                        Object var10_16 = null;
                        a$a.f((a$a)object, string2, string3, false, n10, null);
                        return;
                    }
                }
                catch (Throwable throwable2) {
                    break block9;
                }
                object3 = this.c;
                long l8 = ((DownloadBean)object3).getProgress();
                object3 = this.c;
                long l9 = (object3 = ((DownloadBean)object3).getSize()) != null ? (Long)object3 : 1L;
                n9 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
                if (n9 >= 0 || (n9 = (int)(this.r() ? 1 : 0)) != 0) {
                    object3 = DownloadUtil.a;
                    object = this.c;
                    boolean bl = ((DownloadUtil)object3).i((DownloadBean)object);
                    boolean bl2 = true;
                    if (bl) {
                        object2 = ry.e.c;
                        object2 = ((e$a)object2).a();
                        object = this.c;
                        String string4 = null;
                        ((ry.e)object2).k((DownloadBean)object, null);
                        a$a a$a = lg.a.a;
                        object2 = "download";
                        object = this.c;
                        long l10 = ((DownloadBean)object).getProgress();
                        object = new StringBuilder();
                        string4 = "onDownloadSuccess, \u8d44\u6e90\u6709\u95ee\u9898\uff0c\u9700\u8981\u91cd\u65b0\u4e0b\u8f7d\uff0c  progress = ";
                        ((StringBuilder)object).append(string4);
                        ((StringBuilder)object).append(l10);
                        object = ((StringBuilder)object).toString();
                        a$a.c((String)object2, (String)object, bl2);
                        object2 = this.c;
                        bl = false;
                        object = null;
                        ((DownloadBean)object2).setStatus(0);
                        object2 = this.c;
                        ((DownloadUtil)object3).H((DownloadBean)object2);
                        String string5 = "ReDownload";
                        object3 = this.c;
                        long l11 = ((DownloadBean)object3).getProgress();
                        object = new StringBuilder();
                        String string6 = "resetProgress\uff0c progress = ";
                        ((StringBuilder)object).append(string6);
                        ((StringBuilder)object).append(l11);
                        String string7 = ((StringBuilder)object).toString();
                        int n11 = 4;
                        Object var23_28 = null;
                        a$a.f(a$a, string5, string7, false, n11, null);
                        object3 = this.e;
                        if (object3 != null) {
                            object2 = this.c;
                            object3.g((DownloadBean)object2);
                        }
                        return;
                    }
                    object3 = lg.a.a;
                    object = "download";
                    Object object4 = this.c;
                    object4 = ((DownloadBean)object4).getSubjectId();
                    Object object5 = this.c;
                    object5 = ((DownloadBean)object5).getResourceId();
                    Object object6 = this.c;
                    object6 = ((DownloadBean)object6).getSize();
                    DownloadBean downloadBean = this.c;
                    long l12 = downloadBean.getProgress();
                    StringBuilder stringBuilder = new StringBuilder();
                    String string8 = "------------------------------onDownloadSuccess subjectId=";
                    stringBuilder.append(string8);
                    stringBuilder.append((String)object4);
                    object4 = ",resourceId=";
                    stringBuilder.append((String)object4);
                    stringBuilder.append((String)object5);
                    object4 = ", size:";
                    stringBuilder.append((String)object4);
                    stringBuilder.append(object6);
                    object4 = ", progress:";
                    stringBuilder.append((String)object4);
                    stringBuilder.append(l12);
                    object4 = "------------------------------";
                    stringBuilder.append((String)object4);
                    object4 = stringBuilder.toString();
                    ((a$a)object3).c((String)object, (String)object4, bl2);
                    object3 = this.c;
                    ((DownloadBean)object3).setStatus(n8);
                    object3 = this.c;
                    ((DownloadBean)object3).setReportStatus(n8);
                    object3 = this.c;
                    long l13 = System.currentTimeMillis();
                    object2 = l13;
                    ((DownloadBean)object3).setUpdateTimeStamp((Long)object2);
                    object3 = this.a;
                    object2 = this.c;
                    object3.a((DownloadBean)object2);
                    object3 = this.e;
                    if (object3 != null) {
                        object2 = this.c;
                        object3.b((DownloadBean)object2);
                    }
                    object3 = this.b;
                    object2 = this.c;
                    if ((object2 = ((DownloadBean)object2).getResourceId()) == null) {
                        object2 = this.c;
                        object2 = ((DownloadBean)object2).getUrl();
                    }
                    ((com.transsnet.downloader.proxy.b)object3).i((String)object2);
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void f(f var1_1, int var2_3, DownloadRange var3_4) {
        synchronized (this) {
            block14: {
                var4_5 = "runnable";
                try {
                    Intrinsics.h(var1_1, (String)var4_5);
                    var4_5 = "curRange";
                    Intrinsics.h(var3_4, (String)var4_5);
                    var4_5 = DownloadTaskUtil.a;
                    var5_6 = this.c;
                    var6_7 = this.e;
                    var7_8 = var4_5.f((DownloadBean)var5_6, this, var6_7);
                    var9_9 = false;
                    var6_7 = null;
                    var3_4.setDownloading(false);
                    var10_10 = lg.a.a;
                    var11_11 = "download";
                    var12_12 = this.c;
                    var12_12 = var12_12.getTitleName();
                    var13_13 = Thread.currentThread();
                    var13_13 = var13_13.getName();
                    var14_14 = var3_4.getRangeId();
                    var15_15 = this.c;
                    var15_15 = var15_15.getResourceId();
                    var16_16 = this.c;
                    var17_17 = var16_16.getStatus();
                    var18_18 = new StringBuilder();
                    var19_19 = "======onRangeSuccess, name:";
                    var18_18.append(var19_19);
                    var18_18.append((String)var12_12);
                    var12_12 = ",thread = ";
                    var18_18.append((String)var12_12);
                    var18_18.append((String)var13_13);
                    var12_12 = ",rangeId = ";
                    var18_18.append((String)var12_12);
                    var18_18.append(var14_14);
                    var3_4 = ",progress = ";
                    var18_18.append((String)var3_4);
                    var18_18.append(var7_8);
                    var3_4 = ", resourceId=";
                    var18_18.append((String)var3_4);
                    var18_18.append((String)var15_15);
                    var3_4 = ",status:";
                    var18_18.append((String)var3_4);
                    var18_18.append(var17_17);
                    var3_4 = "}";
                    var18_18.append((String)var3_4);
                    var3_4 = var18_18.toString();
                    var20_20 = true;
                    var10_10.u((String)var11_11, (String)var3_4, var20_20);
                    var21_21 = System.currentTimeMillis();
                    var3_4 = this.c;
                    var3_4 = var3_4.getSize();
                    var23_22 = var3_4 != null ? var3_4.longValue() : 1L;
                }
                catch (Throwable var1_2) {
                    break block14;
                }
                var14_14 = var7_8 == var23_22 ? 0 : (var7_8 < var23_22 ? -1 : 1);
                if (var14_14 > 0) {
                    this.e();
                    return;
                }
                var3_4 = this.c;
                var11_11 = var21_21;
                var3_4.setUpdateTimeStamp((Long)var11_11);
                var3_4 = this.i;
                var23_22 = var3_4.get();
                var23_22 = var21_21 - var23_22;
                var25_23 = 1000L;
                var14_14 = var23_22 == var25_23 ? 0 : (var23_22 < var25_23 ? -1 : 1);
                if (var14_14 <= 0) ** GOTO lbl86
                {
                    var3_4 = this.a;
                    var11_11 = this.c;
                    var3_4.a((DownloadBean)var11_11);
                    var3_4 = this.i;
                    var3_4.set(var21_21);
lbl86:
                    // 2 sources

                    if ((var14_14 = (var3_4 = this.g).get()) > 0) {
                        var3_4 = this.g;
                        var14_14 = var3_4.decrementAndGet();
                    } else {
                        var14_14 = 0;
                        var3_4 = null;
                    }
                    var11_11 = this.h;
                    var11_11.remove(var1_1);
                    var1_1 = this.c;
                    var21_21 = var1_1.getDownloadHeaderSize();
                    var27_24 = var7_8 == var21_21 ? 0 : (var7_8 < var21_21 ? -1 : 1);
                    if (var27_24 < 0 && var14_14 > 0) {
                        var1_1 = "download";
                        var28_25 = new StringBuilder();
                        var3_4 = "=======onRangeSuccess header not success, wait, downloadProgress = ";
                        var28_25.append((String)var3_4);
                        var28_25.append(var7_8);
                        var28_25 = var28_25.toString();
                        var28_25 = new String[]{var28_25};
                        var10_10.p((String)var1_1, var28_25, var20_20);
                        return;
                    }
                    var1_1 = this.d;
                    var27_24 = var1_1.f();
                    if (var14_14 < var27_24) {
                        var1_1 = this.d;
                        var27_24 = var1_1.f();
                        var9_9 = var27_24 - var14_14;
                    }
                    var1_1 = "download";
                }
                {
                    var4_5 = this.d;
                    var29_27 = var4_5.f();
                    var5_6 = this.h;
                    var30_28 = var5_6.size();
                    var11_11 = new StringBuilder();
                    var13_13 = "allSize:";
                    var11_11.append((String)var13_13);
                    var11_11.append(var29_27);
                    var4_5 = ",curThreadSize: ";
                    var11_11.append((String)var4_5);
                    var11_11.append(var14_14);
                    var4_5 = ", threadCount\uff1a";
                    var11_11.append((String)var4_5);
                    var11_11.append(var30_28);
                    var4_5 = ",newThreadCount = ";
                    var11_11.append((String)var4_5);
                    var11_11.append((int)var9_9);
                    var4_5 = var11_11.toString();
                    var10_10.c((String)var1_1, (String)var4_5, var20_20);
                    if (var9_9 > var20_20 && (var27_24 = (long)(var1_1 = this.c).isDownloadingPlay()) == false) {
                        this.w((int)var9_9);
                    } else {
                        var1_1 = this.c;
                        var27_24 = (long)var1_1.isDownloadingPlay();
                        if (var27_24 != false && var14_14 >= (var27_24 = (long)2)) {
                            var1_1 = "download";
                            var28_26 = this.c;
                            var28_26 = var28_26.getResourceId();
                            var3_4 = new StringBuilder();
                            var4_5 = "resourceId=";
                            var3_4.append((String)var4_5);
                            var3_4.append((String)var28_26);
                            var28_26 = " \u5f53\u524d\u8fb9\u4e0b\u8fb9\u64ad \u8fd8\u662f\u591a\u7ebf\u7a0b\uff0c\u79fb\u9664\u8be5\u7ebf\u7a0b\uff0c\u7b49\u5f85\u6700\u540e\u8fd8\u67092\u4e2a\u7ebf\u7a0b\u4e0b\u8f7d";
                            var3_4.append((String)var28_26);
                            var28_26 = var3_4.toString();
                            var10_10.c((String)var1_1, (String)var28_26, var20_20);
                        } else {
                            this.v(var2_3);
                        }
                    }
                    return;
                }
            }
            throw var1_2;
        }
    }

    public void start() {
        String string2;
        boolean bl;
        Object object;
        Object object2 = nh.m.a;
        boolean bl2 = ((m)object2).e();
        if (!bl2) {
            object2 = this.a;
            DownloadBean downloadBean = this.c;
            DownloadException downloadException = new DownloadException(9, "noNetWork");
            object2.b(downloadBean, downloadException);
            return;
        }
        object2 = DownloadUtil.a;
        Object object3 = this.c;
        boolean n8 = ((DownloadUtil)object2).i((DownloadBean)object3);
        Object var4_6 = null;
        if (n8) {
            object3 = ry.e.c.a();
            object = this.c;
            ((ry.e)object3).k((DownloadBean)object, null);
            object3 = lg.a.a;
            object = new String[]{"startDownload, \u8d44\u6e90\u6709\u95ee\u9898\uff0c\u9700\u8981\u4ece\u5934\u4e0b\u8f7d"};
            bl = true;
            string2 = "download";
            ((a$a)object3).p(string2, (String[])object, bl);
            object3 = this.c;
            ((DownloadUtil)object2).H((DownloadBean)object3);
        }
        object2 = this.c;
        boolean bl3 = false;
        object3 = null;
        ((DownloadBean)object2).setRestartDownloadCount(0);
        bl2 = this.r();
        if (bl2) {
            this.e();
            return;
        }
        object2 = this.c;
        int n9 = 2;
        ((DownloadBean)object2).setStatus(n9);
        object2 = this.c.getDownloadRanges();
        bl2 = object2.isEmpty();
        if (bl2) {
            object = this.j;
            DownloadTaskImpl2$start$1 downloadTaskImpl2$start$1 = new DownloadTaskImpl2$start$1(this, null);
            int n10 = 3;
            bl = false;
            string2 = null;
            kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object, null, null, downloadTaskImpl2$start$1, n10, null);
        } else {
            kotlinx.coroutines.n0 n02 = this.j;
            DownloadTaskImpl2$start$2 downloadTaskImpl2$start$2 = new DownloadTaskImpl2$start$2(this, null);
            int n11 = 3;
            kotlinx.coroutines.i.d(n02, null, null, downloadTaskImpl2$start$2, n11, null);
        }
    }
}

