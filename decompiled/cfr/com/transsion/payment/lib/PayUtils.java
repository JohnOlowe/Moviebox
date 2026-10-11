/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import com.transsion.payment.lib.PayUtils$retryWithBackoff$1;
import com.transsion.payment.lib.PayUtils$retryWithBackoff$2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;

public final class PayUtils {
    public static final PayUtils a;

    static {
        PayUtils payUtils;
        a = payUtils = new PayUtils();
    }

    private PayUtils() {
    }

    public static /* synthetic */ Object b(PayUtils payUtils, long l8, int n8, Function1 function1, Continuation continuation, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            l8 = 3000L;
        }
        long l9 = l8;
        int n11 = 2;
        int n12 = n9 & 2;
        int n13 = n12 != 0 ? n11 : n8;
        return payUtils.a(l9, n13, function1, continuation);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object a(long var1_1, int var3_2, Function1 var4_3, Continuation var5_4) {
        block13: {
            block14: {
                var6_7 = var5_4 instanceof PayUtils$retryWithBackoff$1;
                if (!var6_7) ** GOTO lbl-1000
                var7_8 = var5_4;
                var7_8 = (PayUtils$retryWithBackoff$1)var5_4;
                var8_9 = var7_8.label;
                var9_10 = -1 << -1;
                var10_11 = var8_9 & var9_10;
                if (var10_11 != 0) {
                    var7_8.label = var8_9 -= var9_10;
                } else lbl-1000:
                // 2 sources

                {
                    var7_8 = new PayUtils$retryWithBackoff$1(this, (Continuation)var5_4);
                }
                var5_4 = var7_8.result;
                var11_12 = IntrinsicsKt.f();
                var9_10 = var7_8.label;
                var10_11 = 1;
                var12_13 = 2;
                if (var9_10 == 0) break block13;
                if (var9_10 == var10_11) break block14;
                if (var9_10 != var12_13) {
                    var16_16 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var16_16;
                }
                var13_14 = var7_8.I$0;
                var14_15 = var7_8.J$0;
                var4_3 = (Function1)var7_8.L$0;
                ResultKt.b(var5_4);
                ** GOTO lbl86
            }
            var13_14 = var7_8.I$0;
            var14_15 = var7_8.J$0;
            var4_3 = (Function1)var7_8.L$0;
            try {
                ResultKt.b(var5_4);
            }
            catch (Exception var5_5) {
                ** GOTO lbl61
            }
        }
        ResultKt.b(var5_4);
        while (true) {
            block12: {
                try {
                    var5_4 = y0.a();
                    var18_18 = null;
                    var17_17 = new PayUtils$retryWithBackoff$2(var4_3, null);
                    var7_8.L$0 = var4_3;
                    var7_8.J$0 = var1_1;
                    var7_8.I$0 = var3_2;
                    var7_8.label = var10_11;
                    var5_4 = i.g((CoroutineContext)var5_4, (Function2)var17_17, var7_8);
                    if (var5_4 == var11_12) {
                        return var11_12;
                    }
                    var13_14 = var3_2;
                    var14_15 = var1_1;
                }
                catch (Exception var5_6) {
                    var13_14 = var3_2;
                    var14_15 = var1_1;
                    break block12;
                }
                var17_17 = "Action succeeded";
                {
                    var18_18 = System.out;
                    var18_18.println(var17_17);
                    return var5_4;
                }
            }
            if (var13_14 <= 0) {
                System.out.println((Object)"All retry attempts exhausted");
                throw var5_4;
            }
            var5_4 = var5_4.getMessage();
            var17_17 = new StringBuilder();
            var18_18 = "Action failed: ";
            var17_17.append((String)var18_18);
            var17_17.append((String)var5_4);
            var17_17.append(". Retries left: ");
            var17_17.append(var13_14);
            var5_4 = var17_17.toString();
            var17_17 = System.out;
            var17_17.println(var5_4);
            var7_8.L$0 = var4_3;
            var7_8.J$0 = var14_15;
            var7_8.I$0 = var13_14;
            var7_8.label = var12_13;
            var5_4 = u0.a(var14_15, var7_8);
            if (var5_4 == var11_12) {
                return var11_12;
            }
lbl86:
            // 3 sources

            var19_19 = var12_13;
            var3_2 = var13_14 += -1;
            var1_1 = var14_15 *= var19_19;
        }
    }
}

