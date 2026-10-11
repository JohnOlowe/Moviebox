/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baselib.db.download.DownloadException$a;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsnet.downloader.core.DownloadResponseImpl$a;
import com.transsnet.downloader.core.DownloadResponseImpl$b;
import com.transsnet.downloader.core.DownloadResponseImpl$createOrUpdateDownloadInfo$1;
import com.transsnet.downloader.core.DownloadResponseImpl$report$1;
import com.transsnet.downloader.core.c;
import com.transsnet.downloader.core.d;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.notification.DownloadNotificationUtils;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import lj.m0;
import lj.n0;
import sm.f;

public final class DownloadResponseImpl
implements c {
    public static final DownloadResponseImpl$a j;
    private final Set a;
    private final oy.c b;
    private int c;
    private String d;
    private Handler e;
    private final int f;
    private g g;
    private final Lazy h;
    private kotlinx.coroutines.n0 i;

    static {
        DownloadResponseImpl$a downloadResponseImpl$a;
        j = downloadResponseImpl$a = new DownloadResponseImpl$a(null);
    }

    public DownloadResponseImpl(g g9, Set object, oy.c object2) {
        Intrinsics.h(g9, "downloadManager");
        Intrinsics.h(object, "downloadListeners");
        this.a = object;
        this.b = object2;
        this.c = -1;
        object = Looper.getMainLooper();
        this.e = object2 = new DownloadResponseImpl$b(this, (Looper)object);
        this.f = 40;
        object = new d();
        this.h = object = LazyKt.b((Function0)object);
        this.i = object = o0.a(y0.b());
        this.g = g9;
    }

    public static /* synthetic */ n0 c() {
        return DownloadResponseImpl.k();
    }

    public static final /* synthetic */ oy.c d(DownloadResponseImpl downloadResponseImpl) {
        return downloadResponseImpl.b;
    }

    public static final /* synthetic */ n0 e(DownloadResponseImpl downloadResponseImpl) {
        return downloadResponseImpl.i();
    }

    public static final /* synthetic */ void f(DownloadResponseImpl downloadResponseImpl, DownloadBean downloadBean, int n8, boolean bl) {
        downloadResponseImpl.j(downloadBean, n8, bl);
    }

    public static final /* synthetic */ Object g(DownloadResponseImpl downloadResponseImpl, DownloadBean downloadBean, Continuation continuation) {
        return downloadResponseImpl.m(downloadBean, continuation);
    }

    private final void h(DownloadBean downloadBean) {
        int n8;
        int n9 = downloadBean.getStatus();
        if (n9 == (n8 = 7)) {
            return;
        }
        kotlinx.coroutines.n0 n02 = this.i;
        DownloadResponseImpl$createOrUpdateDownloadInfo$1 downloadResponseImpl$createOrUpdateDownloadInfo$1 = new DownloadResponseImpl$createOrUpdateDownloadInfo$1(downloadBean, this, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadResponseImpl$createOrUpdateDownloadInfo$1, 3, null);
    }

    private final n0 i() {
        return (n0)this.h.getValue();
    }

    /*
     * Unable to fully structure code
     */
    private final void j(DownloadBean var1_1, int var2_2, boolean var3_3) {
        var4_4 = lg.a.a;
        var5_5 = var1_1.getStatus();
        var6_6 = var1_1.getTotalTitleName();
        var7_7 = System.identityHashCode(var1_1);
        var8_8 = new StringBuilder();
        var8_8.append("onStatusChanged, handleMessage what = ");
        var8_8.append(var2_2);
        var8_8.append(", status = ");
        var8_8.append(var5_5);
        var8_8.append(", name = ");
        var8_8.append((String)var6_6);
        var8_8.append(", code = ");
        var8_8.append(var7_7);
        var6_6 = var8_8.toString();
        var9_9 = 4;
        var10_10 = "DownloadImp-ResponseImpl";
        var7_7 = 0;
        a$a.f((a$a)var4_4, (String)var10_10, (String)var6_6, false, var9_9, null);
        var11_11 = 57;
        if (var2_2 == var11_11) ** GOTO lbl-1000
        switch (var2_2) {
            default: {
                break;
            }
            case 6: {
                var12_12 = var1_1.getDownloadListener();
                if (var12_12 != null) {
                    var4_4 = var1_1.getException();
                    var12_12.a(var1_1, (DownloadException)var4_4);
                }
                var12_12 = ((Iterable)this.a).iterator();
                while ((var11_11 = (int)var12_12.hasNext()) != 0) {
                    var4_4 = (m0)var12_12.next();
                    var10_10 = var1_1.getException();
                    var4_4.a(var1_1, (DownloadException)var10_10);
                }
                this.l(var1_1);
                break;
            }
            case 5: {
                var12_13 = var1_1.getDownloadListener();
                if (var12_13 != null) {
                    var4_4 = var1_1.getName();
                    var12_13.e(var1_1, (String)var4_4);
                }
                var12_13 = ((Iterable)this.a).iterator();
                while ((var11_11 = (int)var12_13.hasNext()) != 0) {
                    var4_4 = (m0)var12_13.next();
                    var10_10 = var1_1.getName();
                    var4_4.e(var1_1, (String)var10_10);
                }
                this.l(var1_1);
                break;
            }
            case 4: {
                var12_14 = var1_1.getDownloadListener();
                if (var12_14 != null) {
                    var12_14.f(var1_1);
                }
                var12_14 = ((Iterable)this.a).iterator();
                while ((var11_11 = (int)var12_14.hasNext()) != 0) {
                    var4_4 = (m0)var12_14.next();
                    var4_4.f(var1_1);
                }
                this.l(var1_1);
                break;
            }
            case 3: {
                var12_15 = var1_1.getDownloadListener();
                if (var12_15 != null) {
                    var12_15.d(var1_1);
                }
                var12_15 = ((Iterable)this.a).iterator();
                while ((var11_11 = (int)var12_15.hasNext()) != 0) {
                    var4_4 = (m0)var12_15.next();
                    var4_4.d(var1_1);
                }
                this.l(var1_1);
                break;
            }
            case 2: {
                var12_16 = var1_1.getSize();
                var13_19 = var12_16 != null ? var12_16.longValue() : 0L;
                var15_20 = var1_1.getProgress();
                var6_6 = var1_1.getDownloadListener();
                if (var6_6 != null) {
                    var6_6.c(var1_1, var15_20, var13_19);
                }
                var12_16 = ((Iterable)this.a).iterator();
                while (var17_21 = var12_16.hasNext()) {
                    var6_6 = (m0)var12_16.next();
                    var6_6.c(var1_1, var15_20, var13_19);
                }
                this.l(var1_1);
                break;
            }
            case 1: {
                var12_17 = var1_1.getDownloadListener();
                if (var12_17 != null) {
                    var12_17.g(var1_1);
                }
                var12_17 = ((Iterable)this.a).iterator();
                while ((var11_11 = (int)var12_17.hasNext()) != 0) {
                    var4_4 = (m0)var12_17.next();
                    var4_4.g(var1_1);
                }
                this.l(var1_1);
                break;
            }
            case 7: lbl-1000:
            // 2 sources

            {
                if ((var12_18 = var1_1.getDownloadListener()) != null) {
                    var12_18.b(var1_1);
                }
                var12_18 = ((Iterable)this.a).iterator();
                while ((var11_11 = (int)var12_18.hasNext()) != 0) {
                    var4_4 = (m0)var12_18.next();
                    var4_4.b(var1_1);
                }
                this.l(var1_1);
            }
        }
        if (!var3_3) {
            this.n(var1_1);
        }
    }

    private static final n0 k() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).q1();
    }

    private final void l(DownloadBean downloadBean) {
        Object object;
        int n8;
        int n9 = downloadBean.isPreDownload();
        if (n9 != 0) {
            return;
        }
        n9 = downloadBean.getStatus();
        if (n9 == (n8 = 6)) {
            int n10;
            DownloadException downloadException;
            Object object2 = sm.f.c.a();
            int n11 = 1;
            object2 = ((f)object2).c("download_error_opt_off", n11 != 0);
            n8 = 0;
            object = null;
            if (object2 == null || (object2 = ((ConfigBean)object2).getValue()) == null) {
                object2 = 0;
            }
            if ((downloadException = downloadBean.getException()) != null && (n11 = downloadException.getCode()) == (n10 = downloadBean.getPreErrorCode()) && (n9 = (int)(Intrinsics.c(object2, object = Integer.valueOf(0)) ? 1 : 0)) != 0) {
                return;
            }
            object2 = downloadBean.getException();
            if (object2 != null) {
                n9 = ((DownloadException)object2).getCode();
            } else {
                object2 = DownloadException.Companion;
                n9 = ((DownloadException$a)object2).a();
            }
            downloadBean.setPreErrorCode(n9);
        }
        object = this.i;
        DownloadResponseImpl$report$1 downloadResponseImpl$report$1 = new DownloadResponseImpl$report$1(downloadBean, this, null);
        kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object, null, null, downloadResponseImpl$report$1, 3, null);
    }

    /*
     * Exception decompiling
     */
    private final Object m(DownloadBean var1_1, Continuation var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 14[TRYBLOCK] [16 : 882->890)] java.lang.Throwable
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

    private final void n(DownloadBean downloadBean) {
        DownloadNotificationUtils.a.I(downloadBean);
    }

    public void a(DownloadBean object) {
        int n8;
        int n9;
        Long l8;
        Integer n10;
        CharSequence charSequence;
        Object object2;
        int n11;
        int n12 = object != null ? ((DownloadBean)object).getStatus() : -1;
        String string2 = "DownloadImp-ResponseImpl";
        int n13 = 1;
        if (object != null && (n11 = ((DownloadBean)object).isDownloading() ^ n13) == n13 && (n11 = this.c) == n12 && (n11 = (int)(Intrinsics.c(object2 = this.d, charSequence = ((DownloadBean)object).getResourceId()) ? 1 : 0))) {
            object2 = lg.a.a;
            object = ((DownloadBean)object).getResourceId();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("onStatusChanged, intercept status = ");
            ((StringBuilder)charSequence).append(n12);
            ((StringBuilder)charSequence).append(" resourceId= ");
            ((StringBuilder)charSequence).append((String)object);
            object = ((StringBuilder)charSequence).toString();
            ((a$a)object2).x(string2, (String)object, n13 != 0);
            return;
        }
        this.c = n12;
        n12 = 0;
        Object object3 = null;
        if (object != null) {
            object2 = ((DownloadBean)object).getResourceId();
        } else {
            n11 = 0;
            object2 = null;
        }
        this.d = object2;
        if (object != null) {
            this.h((DownloadBean)object);
            n11 = ThreadUtils.j() ? 1 : 0;
            if (n11) {
                n11 = ((DownloadBean)object).getStatus();
                boolean n102 = ((DownloadBean)object).isPreDownload();
                this.j((DownloadBean)object, n11, n102);
            } else {
                object2 = this.e;
                int n14 = ((DownloadBean)object).getStatus();
                object2 = ((Handler)object2).obtainMessage(n14);
                charSequence = "obtainMessage(...)";
                Intrinsics.g(object2, (String)charSequence);
                ((Message)object2).obj = object;
                boolean bl = ((DownloadBean)object).isPreDownload();
                ((Message)object2).arg1 = bl ? 1 : 0;
                ((Message)object2).sendToTarget();
            }
        }
        object2 = lg.a.a;
        if (object != null) {
            charSequence = ((DownloadBean)object).getTotalTitleName();
        } else {
            boolean bl = false;
            charSequence = null;
        }
        if (object != null) {
            int n15 = ((DownloadBean)object).getStatus();
            n10 = n15;
        } else {
            boolean bl = false;
            n10 = null;
        }
        if (object != null) {
            long l9 = ((DownloadBean)object).getProgress();
            l8 = l9;
        } else {
            l8 = null;
        }
        if (object != null) {
            object3 = ((DownloadBean)object).getSize();
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "onStatusChanged\uff0cname = ";
        stringBuilder.append(string3);
        stringBuilder.append((String)charSequence);
        stringBuilder.append(",status =");
        stringBuilder.append(n10);
        stringBuilder.append(",  progress:");
        stringBuilder.append(l8);
        stringBuilder.append(", size:");
        stringBuilder.append(object3);
        stringBuilder.append(", ");
        stringBuilder.append(object);
        object3 = stringBuilder.toString();
        boolean bl = false;
        charSequence = null;
        if (object != null && (n9 = ((DownloadBean)object).isDownloading()) == n13) {
            n8 = n13;
        }
        n9 = n8 ^ 1;
        ((a$a)object2).c(string2, (String)object3, n9 != 0);
    }

    public void b(DownloadBean downloadBean, DownloadException object) {
        Object object2;
        int n8;
        Object object3;
        Object object4;
        int bl = 6;
        if (downloadBean != null) {
            downloadBean.setStatus(bl);
        }
        int n9 = this.c;
        String string2 = null;
        if (n9 == bl) {
            object4 = this.d;
            if (downloadBean != null) {
                object3 = downloadBean.getResourceId();
            } else {
                n8 = 0;
                object3 = null;
            }
            boolean bl2 = Intrinsics.c(object4, object3);
            if (bl2) {
                a$a.f(lg.a.a, "DownloadImp-ResponseImpl", "handleException, intercept", false, 4, null);
                return;
            }
        }
        this.c = bl;
        if (downloadBean != null) {
            object4 = downloadBean.getResourceId();
        } else {
            boolean bl3 = false;
            object4 = null;
        }
        this.d = object4;
        if (downloadBean != null) {
            downloadBean.setException((DownloadException)object);
        }
        if (downloadBean != null) {
            this.h(downloadBean);
            boolean bl4 = ThreadUtils.j();
            if (bl4) {
                int n10 = downloadBean.getStatus();
                boolean bl5 = downloadBean.isPreDownload();
                this.j(downloadBean, n10, bl5);
            } else {
                object2 = this.e.obtainMessage(bl);
                object4 = "obtainMessage(...)";
                Intrinsics.g(object2, (String)object4);
                ((Message)object2).obj = downloadBean;
                boolean bl6 = downloadBean.isPreDownload();
                ((Message)object2).arg1 = bl6 ? 1 : 0;
                ((Message)object2).sendToTarget();
            }
        }
        object2 = lg.a.a;
        if (object != null) {
            int n11 = ((DownloadException)object).getCode();
            object4 = n11;
        } else {
            boolean bl7 = false;
            object4 = null;
        }
        if (object != null) {
            n8 = ((DownloadException)object).getResponseCode();
            object3 = n8;
        } else {
            n8 = 0;
            object3 = null;
        }
        if (object != null) {
            string2 = ((Throwable)object).getLocalizedMessage();
        }
        object = new StringBuilder();
        String string3 = "handleException: code = ";
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(object4);
        ((StringBuilder)object).append(",responseCode = ");
        ((StringBuilder)object).append(object3);
        object4 = ", msg = ";
        ((StringBuilder)object).append((String)object4);
        ((StringBuilder)object).append(string2);
        object = ((StringBuilder)object).toString();
        boolean bl8 = true;
        string2 = "download";
        ((a$a)object2).x(string2, (String)object, bl8);
        if (downloadBean != null && (object = this.g) != null) {
            object.v(downloadBean);
        }
    }
}

