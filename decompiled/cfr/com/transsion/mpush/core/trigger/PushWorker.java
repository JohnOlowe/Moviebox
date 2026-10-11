/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.trigger;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.s$a;
import com.transsion.mpush.core.trigger.PushWorker$a;
import com.transsion.mpush.core.trigger.PushWorker$doWork$1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.u0;
import lg.a$a;
import ln.a;

public final class PushWorker
extends CoroutineWorker {
    public static final PushWorker$a g;

    static {
        PushWorker$a pushWorker$a;
        g = pushWorker$a = new PushWorker$a(null);
    }

    public PushWorker(Context context, WorkerParameters workerParameters) {
        Intrinsics.h(context, "context");
        Intrinsics.h(workerParameters, "params");
        super(context, workerParameters);
    }

    /*
     * Unable to fully structure code
     */
    public Object n(Continuation var1_1) {
        var2_3 = var1_1 instanceof PushWorker$doWork$1;
        if (!var2_3) ** GOTO lbl-1000
        var3_4 = var1_1;
        var3_4 = (PushWorker$doWork$1)var1_1;
        var4_5 = var3_4.label;
        var5_6 = -1 << -1;
        var6_7 = var4_5 & var5_6;
        if (var6_7 != 0) {
            var3_4.label = var4_5 -= var5_6;
        } else lbl-1000:
        // 2 sources

        {
            var3_4 = new PushWorker$doWork$1(this, (Continuation)var1_1);
        }
        var1_1 = var3_4.result;
        var7_8 = IntrinsicsKt.f();
        var5_6 = var3_4.label;
        var6_7 = 1;
        if (var5_6 == 0) ** GOTO lbl22
        if (var5_6 == var6_7) {
            ResultKt.b(var1_1);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl22:
            // 1 sources

            ResultKt.b(var1_1);
            var1_1 = lg.a.a;
            var8_9 = 4;
            var9_10 = var1_1;
            a$a.f((a$a)var1_1, "M_PUSH_SDK", "\u3010PushWorker\u3011 doWork -> Started", false, var8_9, null);
            var10_11 = Random.Default;
            var11_12 = 60;
            var13_13 = var10_11.nextLong(0L, var11_12);
            var10_11 = new StringBuilder();
            var10_11.append("\u3010PushWorker\u3011doWork -> Delaying for ");
            var10_11.append(var13_13);
            var10_11.append("s");
            var15_14 = var10_11.toString();
            var16_15 = "M_PUSH_SDK";
            a$a.f((a$a)var1_1, var16_15, var15_14, false, var8_9, null);
            var17_16 = 1000L;
            var3_4.label = var6_7;
            var1_1 = u0.a(var13_13 *= var17_16, (Continuation)var3_4);
            if (var1_1 == var7_8) {
                return var7_8;
            }
        }
        var1_1 = lg.a.a;
        var19_17 = "M_PUSH_SDK";
        var9_10 = "\u3010PushWorker\u3011doWork -> Triggering TIMER event";
        var20_18 = 4;
        var16_15 = null;
        var10_11 = var1_1;
        a$a.f((a$a)var1_1, var19_17, (String)var9_10, false, var20_18, null);
        var3_4 = a.a;
        var4_5 = 4;
        var3_4.m(var4_5);
        var19_17 = "M_PUSH_SDK";
        var9_10 = "\u3010PushWorker\u3011doWork -> Success";
        var20_18 = 4;
        var16_15 = null;
        try {
            a$a.f((a$a)var1_1, var19_17, (String)var9_10, false, var20_18, null);
        }
        catch (Exception var1_2) {
            var3_4 = lg.a.a;
            var7_8 = var1_2.getMessage();
            var10_11 = new StringBuilder();
            var10_11.append("\u3010PushWorker\u3011doWork -> Failed with error ");
            var10_11.append((String)var7_8);
            var10_11 = var10_11.toString();
            var21_19 = 4;
            var16_15 = null;
            var7_8 = "M_PUSH_SDK";
            var6_7 = 0;
            var19_17 = null;
            a$a.l((a$a)var3_4, (String)var7_8, (String)var10_11, false, var21_19, null);
            var1_2.printStackTrace();
        }
        var1_1 = s$a.c();
        Intrinsics.g(var1_1, "success(...)");
        return var1_1;
    }
}

