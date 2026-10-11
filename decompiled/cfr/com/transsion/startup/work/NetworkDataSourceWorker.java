/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.work;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.s$a;
import com.transsion.startup.work.NetworkDataSourceWorker$Companion;
import com.transsion.startup.work.NetworkDataSourceWorker$doWork$1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

public final class NetworkDataSourceWorker
extends CoroutineWorker {
    public static final NetworkDataSourceWorker$Companion g;

    static {
        NetworkDataSourceWorker$Companion networkDataSourceWorker$Companion;
        g = networkDataSourceWorker$Companion = new NetworkDataSourceWorker$Companion(null);
    }

    public NetworkDataSourceWorker(Context context, WorkerParameters workerParameters) {
        Intrinsics.h(context, "context");
        Intrinsics.h(workerParameters, "params");
        super(context, workerParameters);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object n(Continuation var1_1) {
        block8: {
            block7: {
                var2_4 = var1_1 instanceof NetworkDataSourceWorker$doWork$1;
                if (!var2_4) ** GOTO lbl-1000
                var3_5 = var1_1;
                var3_5 = (NetworkDataSourceWorker$doWork$1)var1_1;
                var4_6 = var3_5.label;
                var5_7 = -1 << -1;
                var6_8 = var4_6 & var5_7;
                if (var6_8 != 0) {
                    var3_5.label = var4_6 -= var5_7;
                } else lbl-1000:
                // 2 sources

                {
                    var3_5 = new NetworkDataSourceWorker$doWork$1(this, (Continuation)var1_1);
                }
                var1_1 = var3_5.result;
                var7_9 = IntrinsicsKt.f();
                var5_7 = var3_5.label;
                var6_8 = 1;
                if (var5_7 != 0) {
                    if (var5_7 != var6_8) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    try {
                        ResultKt.b(var1_1);
                        break block7;
                    }
                    catch (Exception var1_2) {
                        break block8;
                    }
                }
                ResultKt.b(var1_1);
                {
                    var1_1 = NetworkDataSourceWorker.g;
                    var3_5.label = var6_8;
                    var1_1 = var1_1.a(var3_5);
                    if (var1_1 != var7_9) break block7;
                    return var7_9;
                }
            }
            var1_1 = s$a.c();
            Intrinsics.g(var1_1, "success(...)");
            return var1_1;
        }
        var1_2.printStackTrace();
        var1_3 = s$a.a();
        Intrinsics.g(var1_3, "failure(...)");
        return var1_3;
    }
}

