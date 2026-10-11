/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.thread;

import android.util.Log;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.c;
import com.transsnet.downloader.core.thread.DownloadPathException;
import com.transsnet.downloader.core.thread.QuitDPRestartException;
import com.transsnet.downloader.core.thread.ReDownloadException;
import com.transsnet.downloader.core.thread.RestartException;
import com.transsnet.downloader.core.thread.a;
import com.transsnet.downloader.core.thread.b$a;
import com.transsnet.downloader.core.thread.d;
import com.transsnet.downloader.core.thread.f;
import com.transsnet.downloader.exception.DownloadPauseException;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.util.h;
import java.util.Locale;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a$a;
import nh.m;
import ry.e;

public abstract class b
implements f {
    public static final b$a Companion;
    private static final long MAX_SPEED_LIMIT_SLEEP_MS = 200L;
    private static final double MIN_TARGET_SPEED_RATIO = 0.01;
    private static final long NANOS_PER_MILLISECOND = 1000000L;
    public static final int SPEED_THRESHOLD = 51200;
    public static final String TAG = "download";
    private Function0 breakCallback;
    private int bufferSize;
    private final oy.c config;
    private final DownloadBean downloadInfo;
    private final d downloadProgressListener;
    private final DownloadRange downloadRange;
    private final c downloadResponse;
    private boolean isBreak;
    private final com.transsnet.downloader.proxy.b proxyHelper;
    private int retryDownloadCount;
    private final int threadIndex;

    static {
        b$a b$a;
        Companion = b$a = new b$a(null);
    }

    public b(DownloadRange downloadRange, com.transsnet.downloader.proxy.b b9, int n8, c c9, oy.c c10, DownloadBean downloadBean, d d9) {
        int n9;
        Intrinsics.h(downloadRange, "downloadRange");
        Intrinsics.h(b9, "proxyHelper");
        Intrinsics.h(c9, "downloadResponse");
        Intrinsics.h(c10, "config");
        Intrinsics.h(downloadBean, "downloadInfo");
        Intrinsics.h(d9, "downloadProgressListener");
        this.downloadRange = downloadRange;
        this.proxyHelper = b9;
        this.threadIndex = n8;
        this.downloadResponse = c9;
        this.config = c10;
        this.downloadInfo = downloadBean;
        this.downloadProgressListener = d9;
        this.bufferSize = n9 = lj.b.a.d();
    }

    public static /* synthetic */ Unit a(b b9) {
        return b.c(b9);
    }

    private final void b() {
        Object object = DownloadUtil.a;
        DownloadBean downloadBean = this.downloadInfo;
        boolean n8 = ((DownloadUtil)object).i(downloadBean);
        if (n8) {
            object = this.config;
            int n9 = ((oy.c)object).h();
            downloadBean = null;
            if (n9 > 0) {
                int n10;
                Object object2 = new Random();
                int n12 = ((Random)object2).nextInt(n9);
                n12 = n12 + (n10 = 1);
                if (n12 == n10) {
                    object = e.c.a();
                    downloadBean = this.downloadInfo;
                    object2 = new a(this);
                    ((e)object).k(downloadBean, (Function0)object2);
                } else {
                    object = e.c.a();
                    object2 = this.downloadInfo;
                    ((e)object).k((DownloadBean)object2, null);
                    this.j();
                }
            } else {
                object = e.c.a();
                DownloadBean downloadBean2 = this.downloadInfo;
                ((e)object).k(downloadBean2, null);
                this.j();
            }
        }
    }

    private static final Unit c(b b9) {
        b9.j();
        return Unit.a;
    }

    private final void d() {
        Object object = this.downloadInfo;
        boolean bl = ((DownloadBean)object).isPause();
        if (!bl) {
            return;
        }
        object = new DownloadPauseException(7);
        throw object;
    }

    private final void e() {
        Long l8 = this.downloadInfo.getSize();
        long l9 = l8 != null ? l8 : 0L;
        DownloadRange downloadRange = this.downloadRange;
        long l10 = downloadRange.getEnd();
        long l11 = l10 - l9;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 >= 0) {
            downloadRange = this.downloadRange;
            long l13 = 1L;
            downloadRange.setEnd(l9 -= l13);
        }
    }

    /*
     * Exception decompiling
     */
    private final void f() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 60[TRYBLOCK] [584, 583, 582, 581, 580, 579, 578, 577, 576 : 1102->1107)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private final long g() {
        Double d9 = this.h();
        if (d9 != null) {
            double d10 = d9;
            return RangesKt.g((long)((double)51200 * d10), 1L);
        }
        return 51200L;
    }

    private final Double h() {
        Object object = h.a;
        boolean n8 = ((h)object).a();
        if (n8) {
            return null;
        }
        object = this.config;
        double d9 = ((oy.c)object).d();
        double d10 = 0.0;
        double d11 = 1.0;
        double d12 = (d9 = RangesKt.k(d9, d10, d11)) - d10;
        double d13 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
        if (d13 <= 0) {
            return null;
        }
        return RangesKt.d(1.0 - d9, 0.01);
    }

    /*
     * Unable to fully structure code
     */
    private final DownloadException i(Exception var1_1, int var2_2, int var3_3, Integer var4_4, String var5_5, String var6_6) {
        var7_7 = DownloadException.Companion;
        var8_8 = var7_7.b(var1_1, var2_2);
        var9_9 = var1_1.getMessage();
        if (var9_9 != null) {
            var5_5 = var9_9;
        }
        var10_10 = 5;
        if (var2_2 == var10_10 && !(var12_12 = (var11_11 = m.a).e())) {
            var8_8 = 9;
            var5_5 = "noNetWork";
        }
        var12_12 = false;
        var11_11 = null;
        if (var2_2 != var10_10) ** GOTO lbl-1000
        var13_13 = Locale.ROOT;
        var9_9 = var5_5.toLowerCase((Locale)var13_13);
        var14_14 = "toLowerCase(...)";
        Intrinsics.g(var9_9, var14_14);
        var15_15 = "ssl";
        var16_16 = 2;
        var10_10 = (int)StringsKt.c0((CharSequence)var9_9, var15_15, false, var16_16, null);
        if (var10_10 != 0) {
            var13_13 = "ssl_error";
        } else {
            var13_13 = var5_5.toLowerCase((Locale)var13_13);
            Intrinsics.g(var13_13, var14_14);
            var9_9 = "failed to connect to";
            var2_2 = (int)StringsKt.c0((CharSequence)var13_13, (CharSequence)var9_9, false, var16_16, null);
            if (var2_2 != 0) {
                var13_13 = "failed to connect to host";
            } else lbl-1000:
            // 2 sources

            {
                var13_13 = var5_5;
            }
        }
        var9_9 = new DownloadException(var8_8, var5_5, var1_1);
        if (var4_4 != null) {
            var3_3 = var17_17 = var4_4.intValue();
        } else {
            var3_3 = 0;
        }
lbl37:
        // 3 sources

        while (true) {
            var9_9.setResponseCode(var3_3);
            var9_9.setFormatMessage((String)var13_13);
            var9_9.setRange(var6_6);
            return var9_9;
        }
        catch (Throwable v0) {
            ** continue;
        }
    }

    private final void j() {
        boolean bl;
        Object object = this.downloadInfo;
        long l8 = 0L;
        ((DownloadBean)object).setProgress(l8);
        object = ((Iterable)this.downloadInfo.getDownloadRanges()).iterator();
        while (bl = object.hasNext()) {
            DownloadRange downloadRange;
            int n8;
            DownloadRange downloadRange2 = (DownloadRange)object.next();
            downloadRange2.setProgress(l8);
            int n9 = downloadRange2.getRangeId();
            if (n9 == (n8 = (downloadRange = this.downloadRange).getRangeId()) || !(n9 = (int)(downloadRange2.isDownloading() ? 1 : 0))) continue;
            n9 = 1;
            downloadRange2.setReDownload(n9 != 0);
        }
        object = new ReDownloadException();
        throw object;
    }

    private final void k(long l8) {
        Double d9 = this.h();
        if (d9 != null) {
            long l9;
            long l10;
            double d10 = d9;
            long l11 = System.nanoTime() - l8;
            long l12 = l11 - (l8 = 0L);
            long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            if (l13 <= 0) {
                return;
            }
            double d11 = (double)l11 / d10;
            long l14 = (long)d11;
            while ((l10 = (l9 = (l14 -= l11) - l8) == 0L ? 0 : (l9 < 0L ? -1 : 1)) > 0 && (l10 = (long)this.isBreak) == false) {
                this.d();
                l11 = RangesKt.j(l14, 200000000L);
                long l15 = 1000000L;
                d11 = 4.940656E-318;
                long l16 = l11 / l15;
                l15 = l11 % l15;
                l13 = (int)l15;
                long l17 = l16 == l8 ? 0 : (l16 < l8 ? -1 : 1);
                if (l17 <= 0 && l13 <= 0) {
                    return;
                }
                try {
                    Thread.sleep(l16, (int)l13);
                }
                catch (InterruptedException interruptedException) {
                    boolean bl;
                    Thread thread = Thread.currentThread();
                    thread.interrupt();
                    this.isBreak = bl = true;
                    break;
                }
            }
        }
    }

    public void pause(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.isBreak = true;
        this.breakCallback = function0;
    }

    public void removeBreakCallback() {
        this.breakCallback = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void startDownload() {
        int n8;
        Object object = this;
        Object object2 = lg.a.a;
        int n9 = this.downloadRange.getThreadId();
        int n10 = this.downloadRange.getRangeId();
        DownloadBean downloadBean = this.downloadInfo;
        boolean n11 = downloadBean.isPause();
        Object object3 = this.downloadInfo.getName();
        long l8 = this.downloadInfo.getProgress();
        Object object4 = this.downloadRange;
        long l9 = ((DownloadRange)object4).getStart();
        DownloadRange downloadRange = this.downloadRange;
        long l10 = downloadRange.getProgress();
        DownloadRange downloadRange2 = this.downloadRange;
        long l11 = downloadRange2.getEnd();
        boolean bl = this.isBreak;
        DownloadBean downloadBean2 = this.downloadInfo;
        int n12 = downloadBean2.getStatus();
        object = new StringBuilder();
        a$a a$a = object2;
        ((StringBuilder)object).append("start thread: threadId = ");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", rangeId = ");
        ((StringBuilder)object).append(n10);
        Object object5 = ", isPause =  ";
        ((StringBuilder)object).append((String)object5);
        ((StringBuilder)object).append(n11);
        ((StringBuilder)object).append("   name =  ");
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append(" , progress = ");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(", range.start = ");
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append(", range.progress = ");
        ((StringBuilder)object).append(l10);
        ((StringBuilder)object).append(",range.end = ");
        ((StringBuilder)object).append(l11);
        String string2 = ", isBreak = ";
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(", status = ");
        ((StringBuilder)object).append(n12);
        object2 = ((StringBuilder)object).toString();
        object = TAG;
        int n13 = 1;
        object3 = a$a;
        a$a.c((String)object, (String)object2, n13 != 0);
        object3 = this;
        object2 = this.downloadRange;
        int n14 = this.threadIndex;
        ((DownloadRange)object2).setThreadIndex(n14);
        n14 = 0;
        Object object6 = null;
        this.isBreak = false;
        while ((n8 = ((DownloadBean)(object2 = ((b)object3).downloadInfo)).isPause()) == 0 && (n8 = ((DownloadRange)(object2 = ((b)object3).downloadRange)).isRangeDownloadSuccess()) == 0 && (n8 = ((b)object3).isBreak) == 0) {
            Object object7;
            DownloadPathException downloadPathException2222;
            block9: {
                try {
                    this.d();
                    this.f();
                    continue;
                }
                catch (DownloadException downloadException) {
                }
                catch (DownloadPathException downloadPathException2222) {
                    break block9;
                }
                catch (QuitDPRestartException quitDPRestartException) {
                    ((b)object3).downloadRange.setDownloading(false);
                    object2 = ((b)object3).downloadProgressListener;
                    int n15 = ((b)object3).threadIndex;
                    object5 = ((b)object3).downloadRange;
                    object2.c((f)object3, n15, (DownloadRange)object5);
                    return;
                }
                catch (ReDownloadException reDownloadException) {
                    object2 = ((b)object3).downloadProgressListener;
                    int n16 = ((b)object3).threadIndex;
                    object5 = ((b)object3).downloadRange;
                    object2.a((f)object3, n16, (DownloadRange)object5);
                    return;
                }
                catch (RestartException restartException) {
                    n8 = ((b)object3).downloadRange.getRangeId();
                    object7 = new StringBuilder();
                    object4 = "restart download thread, rangeId = ";
                    ((StringBuilder)object7).append((String)object4);
                    ((StringBuilder)object7).append(n8);
                    object2 = ((StringBuilder)object7).toString();
                    Log.e((String)object, (String)object2);
                    continue;
                }
                catch (DownloadPauseException downloadPauseException) {
                    object2 = ((b)object3).downloadRange;
                    ((DownloadRange)object2).setDownloading(false);
                    continue;
                }
                int n17 = ((b)object3).retryDownloadCount;
                object4 = ((b)object3).config;
                int n18 = ((oy.c)object4).j();
                if (n17 >= n18) {
                    ((b)object3).downloadRange.setDownloading(false);
                    object6 = ((b)object3).downloadResponse;
                    object7 = ((b)object3).downloadInfo;
                    object6.b((DownloadBean)object7, downloadException);
                    a$a a$a2 = lg.a.a;
                    object6 = ((b)object3).downloadInfo.getName();
                    boolean bl2 = ((b)object3).downloadInfo.isPause();
                    boolean bl3 = ((b)object3).downloadRange.isRangeDownloadSuccess();
                    boolean bl4 = ((b)object3).isBreak;
                    l10 = ((b)object3).downloadInfo.getProgress();
                    int n19 = ((b)object3).downloadRange.getRangeId();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("\u5931\u8d25\u91cd\u8bd5\u5df2\u6ee1 retry thread: name = ");
                    stringBuilder.append((String)object6);
                    stringBuilder.append((String)object5);
                    stringBuilder.append(bl2);
                    stringBuilder.append(", isRangeDownloadSuccess=  ");
                    stringBuilder.append(bl3);
                    stringBuilder.append(string2);
                    stringBuilder.append(bl4);
                    stringBuilder.append(", progress:  ");
                    stringBuilder.append(l10);
                    stringBuilder.append(" ,rangeId = ");
                    stringBuilder.append(n19);
                    stringBuilder.append("  ");
                    object5 = stringBuilder.toString();
                    a$a2.i((String)object, (String)object5, n13 != 0);
                    return;
                }
                ((b)object3).retryDownloadCount = n8 = ((b)object3).retryDownloadCount + n13;
                continue;
            }
            ((b)object3).downloadRange.setDownloading(false);
            object7 = ((b)object3).downloadResponse;
            object4 = ((b)object3).downloadInfo;
            object7.b((DownloadBean)object4, downloadPathException2222);
        }
    }
}

