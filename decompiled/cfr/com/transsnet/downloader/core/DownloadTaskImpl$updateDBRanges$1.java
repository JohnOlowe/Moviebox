/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.DownloadTaskImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadTaskImpl$updateDBRanges$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $downloadRanges;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ DownloadTaskImpl this$0;

    DownloadTaskImpl$updateDBRanges$1(DownloadTaskImpl downloadTaskImpl, List list2, Continuation continuation) {
        this.this$0 = downloadTaskImpl;
        this.$downloadRanges = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadTaskImpl downloadTaskImpl = this.this$0;
        List list2 = this.$downloadRanges;
        object = new DownloadTaskImpl$updateDBRanges$1(downloadTaskImpl, list2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTaskImpl$updateDBRanges$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTaskImpl$updateDBRanges$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block54: {
            block55: {
                var2_2 = this;
                var3_3 = IntrinsicsKt.f();
                var4_4 = this.label;
                var5_5 = "updateDBRanges, size= ";
                var6_6 = 1;
                if (var4_4 == 0) break block54;
                if (var4_4 != var6_6) break block55;
                var7_7 = (DownloadRange)this.L$3;
                var8_8 = (Iterator)this.L$2;
                var9_9 = (DownloadTaskImpl)this.L$1;
                var10_10 = (List)this.L$0;
                ResultKt.b(var1_1);
                ** GOTO lbl80
            }
            var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var3_3;
        }
        ResultKt.b(var1_1);
        var7_7 = new ArrayList();
        var8_8 = this.$downloadRanges;
        var7_7.addAll(var8_8);
        var9_9 = a.a;
        var8_8 = this.this$0;
        var10_10 = DownloadTaskImpl.o((DownloadTaskImpl)var8_8);
        var11_11 = var7_7.size();
        var12_12 = new StringBuilder();
        var12_12.append(var5_5);
        var12_12.append(var11_11);
        var8_8 = " ------------------start";
        var12_12.append((String)var8_8);
        var12_12 = var12_12.toString();
        var13_13 = 4;
        var14_14 = null;
        a$a.v((a$a)var9_9, (String)var10_10, (String)var12_12, false, var13_13, null);
        var8_8 = this.this$0;
        var9_9 = var7_7.iterator();
        var10_10 = var7_7;
        var15_15 = var9_9;
        var9_9 = var8_8;
        var8_8 = var15_15;
        while (true) {
            block53: {
                var4_4 = (int)var8_8.hasNext();
                if (var4_4 == 0) break;
                var7_7 = var8_8.next();
                var7_7 = (DownloadRange)var7_7;
                var12_12 = DownloadTaskImpl.n((DownloadTaskImpl)var9_9);
                var2_2.L$0 = var10_10;
                var2_2.L$1 = var9_9;
                var2_2.L$2 = var8_8;
                var2_2.L$3 = var7_7;
                var2_2.label = var6_6;
                var12_12 = var12_12.d((DownloadRange)var7_7, var2_2);
                if (var12_12 != var3_3) break block53;
                return var3_3;
            }
            var12_12 = a.a;
            var14_14 = DownloadTaskImpl.o((DownloadTaskImpl)var9_9);
            var13_13 = var7_7.getRangeId();
            var16_16 = var7_7.getStart();
            var18_17 = var7_7.getEnd();
            var1_1 = var8_8;
            var20_18 = var7_7.getProgress();
            var7_7 = new StringBuilder();
            var22_19 = "updateDBRanges,rangeId = ";
            var7_7.append(var22_19);
            var7_7.append(var13_13);
            var23_20 = ", start = ";
            var7_7.append((String)var23_20);
            var7_7.append(var16_16);
            var23_20 = ", end = ";
            var7_7.append((String)var23_20);
            var7_7.append(var18_17);
            var23_20 = ", progress = ";
            var7_7.append((String)var23_20);
            var7_7.append(var20_18);
            var7_7 = var7_7.toString();
            var23_20 = new String[]{var7_7};
            var24_21 = 4;
            a$a.r((a$a)var12_12, var14_14, var23_20, false, var24_21, null);
            var6_6 = 1;
            continue;
            break;
        }
        try {
            var25_22 = a.a;
        }
        catch (Throwable v0) {
            ** continue;
        }
        var3_3 = var2_2.this$0;
        var26_23 = DownloadTaskImpl.o((DownloadTaskImpl)var3_3);
        var27_24 = var10_10.size();
        var7_7 = new StringBuilder();
        var7_7.append(var5_5);
        var7_7.append(var27_24);
        var3_3 = " ------------------end";
        var7_7.append((String)var3_3);
        var28_25 = var7_7.toString();
        var29_26 = 4;
        a$a.v(var25_22, var26_23, var28_25, false, var29_26, null);
lbl158:
        // 2 sources

        return Unit.a;
    }
}

