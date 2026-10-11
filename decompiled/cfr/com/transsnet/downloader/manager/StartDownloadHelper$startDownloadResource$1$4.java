/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.bean.StartResponseBean;
import com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1$4$emit$1;
import com.transsnet.downloader.manager.f;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.u0;

final class StartDownloadHelper$startDownloadResource$1$4
implements c {
    final /* synthetic */ List a;

    StartDownloadHelper$startDownloadResource$1$4(List list2) {
        this.a = list2;
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(StartResponseBean var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof StartDownloadHelper$startDownloadResource$1$4$emit$1;
        if (!var3_3) ** GOTO lbl-1000
        var1_1 = var2_2;
        var1_1 = (StartDownloadHelper$startDownloadResource$1$4$emit$1)var2_2;
        var4_4 = var1_1.label;
        var5_5 = -1 << -1;
        var6_6 = var4_4 & var5_5;
        if (var6_6 != 0) {
            var1_1.label = var4_4 -= var5_5;
        } else lbl-1000:
        // 2 sources

        {
            var1_1 = new StartDownloadHelper$startDownloadResource$1$4$emit$1(this, (Continuation)var2_2);
        }
        var2_2 = var1_1.result;
        var7_7 = IntrinsicsKt.f();
        var5_5 = var1_1.label;
        var6_6 = 1;
        if (var5_5 == 0) ** GOTO lbl22
        if (var5_5 == var6_6) {
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl22:
            // 1 sources

            ResultKt.b(var2_2);
            f.a.a().g();
            var2_2 = this.a;
            if (var2_2 != null) {
                var2_2 = ((Iterable)var2_2).iterator();
                while ((var5_5 = (int)var2_2.hasNext()) != 0) {
                    var8_8 = (DownloadBean)var2_2.next();
                    var9_9 = var8_8.isStartRequested();
                    if (!var9_9) continue;
                    var8_8.setSubtitleStarted(var6_6);
                }
            }
            var1_1.label = var6_6;
            var10_10 = 3000L;
            if ((var1_1 = u0.a(var10_10, (Continuation)var1_1)) == var7_7) {
                return var7_7;
            }
        }
        f.a.a().h();
        return Unit.a;
    }
}

