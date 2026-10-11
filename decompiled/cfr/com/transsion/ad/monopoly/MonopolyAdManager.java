/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly;

import com.transsion.ad.monopoly.MonopolyAdManager$init$1;
import com.transsion.ad.monopoly.a;
import com.transsion.ad.monopoly.manager.AdPlansAssetsManager;
import com.transsion.ad.monopoly.manager.AdPlansRequestManager;
import com.transsion.ad.monopoly.manager.AdSceneAssetsManager;
import com.transsion.ad.ps.activate.PSActivateManager;
import com.transsion.ad.ps.attribution.AttributionConsumeManager;
import com.transsion.ad.strategy.c;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;

public final class MonopolyAdManager {
    public static final MonopolyAdManager a;
    private static final AtomicBoolean b;

    static {
        Object object = new MonopolyAdManager();
        a = object;
        b = object = new AtomicBoolean(false);
    }

    private MonopolyAdManager() {
    }

    public static /* synthetic */ Unit a(Function1 function1, boolean bl) {
        return MonopolyAdManager.d(function1, bl);
    }

    public static /* synthetic */ Object c(MonopolyAdManager monopolyAdManager, String string2, Function1 function1, Continuation continuation, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            function1 = null;
        }
        return monopolyAdManager.b(string2, function1, continuation);
    }

    private static final Unit d(Function1 object, boolean bl) {
        if (bl) {
            c c9 = c.a;
            c9.b();
        }
        if (object != null) {
            Boolean bl2 = bl;
            object.invoke(bl2);
            object = Unit.a;
        } else {
            object = null;
        }
        return object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object b(String var1_1, Function1 var2_2, Continuation var3_3) {
        block13: {
            block14: {
                block15: {
                    block16: {
                        var4_4 = var2_2;
                        var5_6 = var3_3;
                        var6_7 = var3_3 instanceof MonopolyAdManager$init$1;
                        if (!var6_7) ** GOTO lbl-1000
                        var7_8 = var3_3;
                        var7_8 = (MonopolyAdManager$init$1)var3_3;
                        var8_9 = var7_8.label;
                        var9_10 = -1 << -1;
                        var10_11 = var8_9 & var9_10;
                        if (var10_11 != 0) {
                            var7_8.label = var8_9 -= var9_10;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var7_8 = new MonopolyAdManager$init$1(this, (Continuation)var5_6);
                        }
                        var5_6 = var7_8.result;
                        var11_12 = IntrinsicsKt.f();
                        var10_11 = var7_8.label;
                        var12_13 = 3;
                        var13_14 = 2;
                        var14_15 = 1;
                        if (var10_11 == 0) break block14;
                        if (var10_11 == var14_15) break block15;
                        if (var10_11 == var13_14) break block16;
                        if (var10_11 != var12_13) {
                            var4_4 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var4_4;
                        }
                        try {
                            ResultKt.b(var5_6);
                            ** GOTO lbl-1000
                        }
                        catch (Throwable var4_5) {
                            break block13;
                        }
                    }
                    var4_4 = (Function1)var7_8.L$1;
                    var15_16 = (String)var7_8.L$0;
                    {
                        ResultKt.b(var5_6);
                        ** GOTO lbl-1000
                    }
                }
                var4_4 = (Function1)var7_8.L$1;
                var15_16 = (String)var7_8.L$0;
                {
                    ResultKt.b(var5_6);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var5_6);
            var5_6 = MonopolyAdManager.b;
            var16_17 = var5_6.compareAndSet(false, (boolean)var14_15);
            if (var16_17) ** GOTO lbl-1000
            var17_18 = oi.a.a;
            var18_20 = 6;
            var19_22 = "MonopolyAdManager --> init{} --> \u6b63\u5728\u521d\u59cb\u5316\u4e2d\uff0c\u8df3\u8fc7";
            oi.a.c(var17_18, var19_22, 0, false, var18_20, null);
            if (var4_4 != null) {
                var5_6 = Boxing.a(false);
                var4_4.invoke(var5_6);
            }
            return Unit.a;
lbl-1000:
            // 1 sources

            {
                var5_6 = AdPlansAssetsManager.b;
                var15_16 = var1_1;
                var7_8.L$0 = var1_1;
                var7_8.L$1 = var4_4;
                var7_8.label = var14_15;
                if ((var5_6 = var5_6.a(var7_8)) != var11_12) ** GOTO lbl-1000
                return var11_12;
            }
lbl-1000:
            // 2 sources

            {
                var5_6 = AdSceneAssetsManager.b;
                var7_8.L$0 = var15_16;
                var7_8.L$1 = var4_4;
                var7_8.label = var13_14;
                var5_6 = var5_6.a(var7_8);
                if (var5_6 != var11_12) ** GOTO lbl-1000
                return var11_12;
            }
lbl-1000:
            // 2 sources

            {
                var5_6 = AttributionConsumeManager.c;
                var5_6.n();
                var5_6 = c.a;
                var16_17 = var5_6.a();
                if (!var16_17) ** GOTO lbl86
                var5_6 = AdPlansRequestManager.a;
                var20_24 = new a((Function1)var4_4);
                var4_4 = null;
                var7_8.L$0 = null;
                var7_8.L$1 = null;
                var7_8.label = var12_13;
                var4_4 = var5_6.t(var15_16, var20_24, var7_8);
                if (var4_4 != var11_12) ** GOTO lbl-1000
                return var11_12;
            }
lbl-1000:
            // 2 sources

            {
                block17: {
                    var4_4 = PSActivateManager.a;
                    var4_4.e();
                    break block17;
lbl86:
                    // 1 sources

                    var17_19 = oi.a.a;
                    var19_23 = "MonopolyAdManager --> init{} --> \u672a\u6ee1\u8db3\u95f4\u9694\uff0c\u4e0d\u8bf7\u6c42ad/config\u63a5\u53e3";
                    var18_21 = 6;
                    oi.a.c(var17_19, var19_23, 0, false, var18_21, null);
                    if (var4_4 != null) {
                        var5_6 = Boxing.a(false);
                        var4_4.invoke(var5_6);
                    }
                }
                MonopolyAdManager.b.set(false);
                return Unit.a;
            }
        }
        MonopolyAdManager.b.set(false);
        throw var4_5;
    }
}

