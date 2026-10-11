/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.proxy;

import com.danikula.videocache.q;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.proxy.DownloadFileCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadFileCache$updateDBRanges$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $downloadRanges;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DownloadFileCache this$0;

    DownloadFileCache$updateDBRanges$1(List list2, DownloadFileCache downloadFileCache, Continuation continuation) {
        this.$downloadRanges = list2;
        this.this$0 = downloadFileCache;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$downloadRanges;
        DownloadFileCache downloadFileCache = this.this$0;
        object = new DownloadFileCache$updateDBRanges$1(list2, downloadFileCache, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadFileCache$updateDBRanges$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadFileCache$updateDBRanges$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block35: {
            block37: {
                block38: {
                    var2_2 = IntrinsicsKt.f();
                    var3_3 = this.label;
                    var4_4 = 1;
                    if (var3_3 == 0) break block37;
                    if (var3_3 != var4_4) break block38;
                    var5_5 = (DownloadRange)this.L$2;
                    var6_6 = (Iterator)this.L$1;
                    var7_7 = (DownloadFileCache)this.L$0;
                    ResultKt.b(var1_1);
                    ** GOTO lbl52
                }
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            ResultKt.b(var1_1);
            var1_1 = new ArrayList();
            var5_5 = this.$downloadRanges;
            var5_5 = (Collection)var5_5;
            var1_1.addAll(var5_5);
            var5_5 = this.this$0;
            try {
                var6_6 = var1_1 = var1_1.iterator();
                var7_7 = var5_5;
            }
            catch (Throwable v0) {}
            while (true) {
                var8_8 = (int)var6_6.hasNext();
                if (var8_8 == 0) break block35;
                break;
            }
            {
                block36: {
                    var5_5 = var1_1 = var6_6.next();
                    var5_5 = (DownloadRange)var1_1;
                    var1_1 = DownloadFileCache.e((DownloadFileCache)var7_7);
                    this.L$0 = var7_7;
                    this.L$1 = var6_6;
                    this.L$2 = var5_5;
                    this.label = var4_4;
                    var1_1 = var1_1.d((DownloadRange)var5_5, this);
                    if (var1_1 != var2_2) break block36;
                    return var2_2;
                }
                var8_8 = var5_5.getThreadId();
                var9_9 = var5_5.getRangeId();
                var10_10 = var5_5.getStart();
                var12_11 = var5_5.getEnd();
                var14_12 = var5_5.getProgress();
                var5_5 = new StringBuilder();
                var16_13 = "================range,  updateDBRanges \uff0cthreadId = ";
                var5_5.append(var16_13);
                var5_5.append(var8_8);
                var1_1 = ", rangeId = ";
                var5_5.append((String)var1_1);
                var5_5.append(var9_9);
                var1_1 = ", start = ";
                var5_5.append((String)var1_1);
                var5_5.append(var10_10);
                var1_1 = ", end = ";
                var5_5.append((String)var1_1);
                var5_5.append(var12_11);
                var1_1 = ", progress = ";
                var5_5.append((String)var1_1);
                var5_5.append(var14_12);
                var1_1 = var5_5.toString();
                q.c((String)var1_1);
                continue;
            }
        }
        return Unit.a;
    }
}

