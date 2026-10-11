/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.task;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.core.b;
import com.transsnet.downloader.core.task.DownloadFileInfoTask$checkFileInfo$1;
import com.transsnet.downloader.core.task.DownloadFileInfoTask$checkWithOkhttp$1;
import com.transsnet.downloader.core.task.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import okhttp3.Request;
import okhttp3.Request$Builder;

public final class DownloadFileInfoTask {
    public static final /* synthetic */ Object a(DownloadFileInfoTask downloadFileInfoTask, DownloadBean downloadBean, a a9, Continuation continuation) {
        return downloadFileInfoTask.d(downloadBean, a9, continuation);
    }

    private final void c(DownloadBean downloadBean, long l8) {
        long l9;
        long l10;
        long l11;
        long l12 = 0L;
        long l13 = l8 - l12;
        long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (l14 <= 0) {
            return;
        }
        a$a a$a = lg.a.a;
        Object object = downloadBean.getSize();
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("-------try_update_download_size, net size = ");
        ((StringBuilder)object2).append(object);
        object = ", real size = ";
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(l8);
        object2 = ((StringBuilder)object2).toString();
        String string2 = "download";
        boolean bl = true;
        a$a.c(string2, (String)object2, bl);
        object2 = downloadBean.getSize();
        if (object2 == null || (l11 = (l10 = (l9 = ((Long)object2).longValue()) - l8) == 0L ? 0 : (l10 < 0L ? -1 : 1)) != false) {
            object2 = downloadBean.getSize();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "-------update_download_size, net size = ";
            stringBuilder.append(string3);
            stringBuilder.append(object2);
            stringBuilder.append((String)object);
            stringBuilder.append(l8);
            object = stringBuilder.toString();
            a$a.c(string2, (String)object, bl);
            Long l15 = l8;
            downloadBean.setSize(l15);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object d(DownloadBean var1_1, a var2_5, Continuation var3_6) {
        block14: {
            block13: {
                var4_7 = var3_6 instanceof DownloadFileInfoTask$checkWithOkhttp$1;
                if (!var4_7) ** GOTO lbl-1000
                var5_8 = var3_6;
                var5_8 = (DownloadFileInfoTask$checkWithOkhttp$1)var3_6;
                var6_9 = var5_8.label;
                var7_10 = -1 << -1;
                var8_11 = var6_9 & var7_10;
                if (var8_11 != 0) {
                    var5_8.label = var6_9 -= var7_10;
                } else lbl-1000:
                // 2 sources

                {
                    var5_8 = new DownloadFileInfoTask$checkWithOkhttp$1(this, (Continuation)var3_6);
                }
                var3_6 = var5_8.result;
                var9_12 = IntrinsicsKt.f();
                var7_10 = var5_8.label;
                var8_11 = 3;
                var10_13 = 2;
                var11_14 = 1;
                if (var7_10 != 0) {
                    if (var7_10 != var11_14 && var7_10 != var10_13) {
                        if (var7_10 != var8_11) {
                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var1_1;
                        }
                        var1_1 = (Throwable)var5_8.L$0;
                        ResultKt.b(var3_6);
                        throw var1_1;
                    }
                    ResultKt.b(var3_6);
                    return Unit.a;
                }
                ResultKt.b(var3_6);
                var12_15 = 0L;
                var14_16 = 0;
                var3_6 = null;
                var7_10 = 0;
                var15_17 = null;
                try {
                    var16_18 = b.c;
                    var16_18 = var16_18.a();
                    var16_18 = var16_18.c();
                    var17_20 = new Request$Builder();
                    var18_22 = var1_1.getUrl();
                    var17_20.url(var18_22);
                    var18_22 = "Range";
                    var19_24 = "bytes=0-";
                    var17_20.addHeader(var18_22, var19_24);
                    var17_20 = var17_20.build();
                    var15_17 = var16_18.newCall((Request)var17_20);
                    var16_18 = FirebasePerfOkHttpClient.execute(var15_17);
                    var20_26 = var16_18.code();
                    var21_27 = 200;
                    if (var20_26 == var21_27 || var20_26 == (var21_27 = 206)) {
                        var22_28 = (var16_18 = var16_18.body()) != null ? var16_18.contentLength() : var12_15;
                    }
                    break block13;
                }
                catch (Throwable var1_2) {
                    break block14;
                }
                this.c((DownloadBean)var1_1, var22_28);
                var14_16 = var11_14;
                var12_15 = var22_28;
            }
            if (var15_17 != null) {
                var15_17.cancel();
            }
            var5_8.label = var11_14;
            var1_1 = var2_5.a((boolean)var14_16, var12_15, var5_8);
            if (var1_1 != var9_12) return Unit.a;
            return var9_12;
        }
        try {
            var16_19 = lg.a.a;
            var17_21 = "download";
            var18_23 = new StringBuilder();
            var19_25 = "DownloadFileInfoTask --> checkWithOkhttp --> e = ";
            var18_23.append(var19_25);
            var18_23.append(var1_2);
            var1_3 = var18_23.toString();
            var16_19.i(var17_21, (String)var1_3, (boolean)var11_14);
            if (var15_17 != null) {
                var15_17.cancel();
            }
            var5_8.label = var10_13;
            var1_3 = var2_5.a(false, var12_15, var5_8);
            if (var1_3 != var9_12) return Unit.a;
            return var9_12;
        }
        catch (Throwable var1_4) {
            if (var15_17 != null) {
                var15_17.cancel();
            }
            var5_8.L$0 = var1_4;
            var5_8.label = var8_11;
            if ((var2_5 = var2_5.a(false, var12_15, var5_8)) != var9_12) throw var1_1;
            return var9_12;
        }
    }

    public final void b(DownloadBean downloadBean, a a9) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(a9, "callback");
        n0 n02 = o0.a(y0.b());
        DownloadFileInfoTask$checkFileInfo$1 downloadFileInfoTask$checkFileInfo$1 = new DownloadFileInfoTask$checkFileInfo$1(this, downloadBean, a9, null);
        i.d(n02, null, null, downloadFileInfoTask$checkFileInfo$1, 3, null);
    }
}

