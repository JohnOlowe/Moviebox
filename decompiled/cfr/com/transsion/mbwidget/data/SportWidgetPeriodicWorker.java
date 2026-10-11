/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.s$a;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion;
import com.transsion.mbwidget.data.SportWidgetDataManager;
import com.transsion.mbwidget.data.SportWidgetPeriodicWorker$a;
import com.transsion.mbwidget.data.SportWidgetPeriodicWorker$doWork$1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class SportWidgetPeriodicWorker
extends CoroutineWorker {
    public static final SportWidgetPeriodicWorker$a g;

    static {
        SportWidgetPeriodicWorker$a sportWidgetPeriodicWorker$a;
        g = sportWidgetPeriodicWorker$a = new SportWidgetPeriodicWorker$a(null);
    }

    public SportWidgetPeriodicWorker(Context context, WorkerParameters workerParameters) {
        Intrinsics.h(context, "context");
        Intrinsics.h(workerParameters, "params");
        super(context, workerParameters);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object n(Continuation var1_1) {
        block13: {
            block12: {
                block14: {
                    var2_3 = 1;
                    var3_4 = var1_1 instanceof SportWidgetPeriodicWorker$doWork$1;
                    if (var3_4 == 0) ** GOTO lbl-1000
                    var4_5 = var1_1;
                    var4_5 = (SportWidgetPeriodicWorker$doWork$1)var1_1;
                    var5_6 = var4_5.label;
                    var6_7 = -1 << -1;
                    var7_8 = var5_6 & var6_7;
                    if (var7_8 != 0) {
                        var4_5.label = var5_6 -= var6_7;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var4_5 = new SportWidgetPeriodicWorker$doWork$1(this, (Continuation)var1_1);
                    }
                    var1_1 = var4_5.result;
                    var8_9 = IntrinsicsKt.f();
                    var6_7 = var4_5.label;
                    var9_10 = "SportWidget";
                    if (var6_7 != 0) {
                        if (var6_7 != var2_3) {
                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var1_1;
                        }
                        var8_9 = (int[])var4_5.L$2;
                        var10_11 = (AppWidgetManager)var4_5.L$1;
                        var4_5 = (SportWidgetPeriodicWorker)var4_5.L$0;
                        try {
                            ResultKt.b(var1_1);
                            break block12;
                        }
                        finally {
                            break block13;
                        }
                    }
                    ResultKt.b(var1_1);
                    try {
                        var1_1 = Result.Companion;
                        var1_1 = this.a();
                        var10_11 = AppWidgetManager.getInstance((Context)var1_1);
                        var11_14 = this.a();
                        var12_12 = SportSchedulePreviewWidgetProvider.class;
                        var1_1 = new ComponentName((Context)var11_14, (Class<?>)var12_12);
                        var1_1 = var10_11.getAppWidgetIds((ComponentName)var1_1);
                        Intrinsics.e(var1_1);
                        var13_13 = ((Object)var1_1).length;
                        if (var13_13 != 0) break block14;
                    }
                    catch (Throwable var1_2) {}
                    var1_1 = a.a;
                    var4_5 = "SportWidgetPeriodicWorker: no sport widget instance, skip";
                    var1_1.c(var9_10, (String)var4_5, (boolean)var2_3);
                    var1_1 = s$a.c();
                    return Result.constructor-impl(var1_1);
                }
                var11_14 = SportWidgetDataManager.a;
                var4_5.L$0 = this;
                var4_5.L$1 = var10_11;
                var4_5.L$2 = var1_1;
                var4_5.label = var2_3;
                if ((var4_5 = var11_14.g((Continuation)var4_5)) == var8_9) {
                    return var8_9;
                }
                var4_5 = this;
                var8_9 = var1_1;
            }
            Intrinsics.e(var8_9);
            var14_15 = ((Object)var8_9).length;
            var13_13 = 0;
            var11_14 = null;
            for (var15_16 = 0; var15_16 < var14_15; var15_16 += var2_3) {
                var16_17 = var8_9[var15_16];
                var11_14 = SportSchedulePreviewWidgetProvider.a;
                var12_12 = var4_5.a();
                var17_18 = "getApplicationContext(...)";
                Intrinsics.g(var12_12, (String)var17_18);
                Intrinsics.e(var10_11);
                var18_19 = 8;
                var17_18 = var10_11;
                SportSchedulePreviewWidgetProvider$Companion.r((SportSchedulePreviewWidgetProvider$Companion)var11_14, (Context)var12_12, (AppWidgetManager)var10_11, (int)var16_17, false, var18_19, null);
            }
            var1_1 = a.a;
            var3_4 = ((Object)var8_9).length;
            var8_9 = new StringBuilder();
            var10_11 = "SportWidgetPeriodicWorker: refreshed ";
            var8_9.append((String)var10_11);
            var8_9.append(var3_4);
            var4_5 = " sport widget(s)";
            var8_9.append((String)var4_5);
            var4_5 = var8_9.toString();
            var1_1.c(var9_10, (String)var4_5, (boolean)var2_3);
            var1_1 = s$a.c();
            return Result.constructor-impl(var1_1);
        }
        var19_20 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var10_11 = Result.exceptionOrNull-impl(var1_1);
        if (var10_11 == null) {
            return var1_1;
        }
        var19_20 = a.a;
        var1_1 = var10_11.getMessage();
        var4_5 = new StringBuilder();
        var4_5.append("SportWidgetPeriodicWorker error: ");
        var4_5.append((String)var1_1);
        var8_9 = var4_5.toString();
        var13_13 = 8;
        var12_12 = null;
        var4_5 = "SportWidget";
        var7_8 = 0;
        var9_10 = null;
        a$a.k((a$a)var19_20, (String)var4_5, (String)var8_9, (Throwable)var10_11, false, var13_13, null);
        var1_1 = s$a.a();
        var19_20 = "failure(...)";
        Intrinsics.g(var1_1, (String)var19_20);
        return var1_1;
    }
}

