/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.work;

import com.transsion.ad.monopoly.manager.AdPlansRequestManager;
import com.transsion.startup.work.NetworkDataSourceWorker$Companion$realWork$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.random.Random;
import kotlinx.coroutines.u0;
import lg.a;
import lg.a$a;
import rm.e;

public final class NetworkDataSourceWorker$Companion {
    private NetworkDataSourceWorker$Companion() {
    }

    public /* synthetic */ NetworkDataSourceWorker$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(Continuation var1_1) {
        block8: {
            block9: {
                block5: {
                    block6: {
                        block7: {
                            var2_2 = var1_1 instanceof NetworkDataSourceWorker$Companion$realWork$1;
                            if (var2_2) {
                                var3_3 = var1_1;
                                var3_3 = (NetworkDataSourceWorker$Companion$realWork$1)var1_1;
                                var4_4 = var3_3.label;
                                var5_5 = -1 << -1;
                                var6_6 = var4_4 & var5_5;
                                if (var6_6 != 0) {
                                    var3_3.label = var4_4 -= var5_5;
lbl10:
                                    // 2 sources

                                    while (true) {
                                        continue;
                                        break;
                                    }
                                }
                            }
                            var3_3 = new NetworkDataSourceWorker$Companion$realWork$1(this, (Continuation)var1_1);
                            ** while (true)
                            var7_7 = var3_3;
                            var1_1 = var3_3.result;
                            var3_3 = IntrinsicsKt.f();
                            var4_4 = var7_7.label;
                            var5_5 = 2;
                            var6_6 = 1;
                            if (var4_4 == 0) break block5;
                            if (var4_4 == var6_6) break block6;
                            if (var4_4 != var5_5) break block7;
                            ResultKt.b(var1_1);
                            break block8;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var1_1);
                    break block9;
                }
                ResultKt.b(var1_1);
                var1_1 = Random.Default;
                var4_4 = 0;
                var8_8 = 60;
                var9_9 = var1_1.nextInt(0, var8_8);
                var10_10 = a.a;
                var11_11 = new StringBuilder();
                var11_11.append("doWork random * ");
                var11_11.append(var9_9);
                var12_12 = var11_11.toString();
                var13_13 = 4;
                var14_14 = "NetworkDataSourceWorker";
                a$a.f(var10_10, var14_14, var12_12, false, var13_13, null);
                var15_15 = var9_9;
                var17_16 = 1000L;
                var7_7.label = var6_6;
                var1_1 = u0.a(var15_15 *= var17_16, var7_7);
                if (var1_1 == var3_3) {
                    return var3_3;
                }
            }
            var11_11 = AdPlansRequestManager.a;
            var7_7.label = var5_5;
            var19_17 = "/wefeed-mobile-bff/ad/config";
            var6_6 = 0;
            var8_8 = 2;
            var14_14 = null;
            var1_1 = AdPlansRequestManager.u((AdPlansRequestManager)var11_11, var19_17, null, var7_7, var8_8, null);
            if (var1_1 == var3_3) {
                return var3_3;
            }
        }
        e.p(e.a, null, null, 3, null);
        return Unit.a;
    }
}

