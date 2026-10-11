/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.BrandInWhitelistHandler$doHandle$1;
import com.transsion.ad.monopoly.intercept.a;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import ih.b;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class BrandInWhitelistHandler
extends a {
    /*
     * Unable to fully structure code
     */
    public Object b(String var1_1, MbAdDbPlans var2_2, Map var3_3, Continuation var4_4) {
        block25: {
            block24: {
                block19: {
                    block20: {
                        block15: {
                            block22: {
                                block21: {
                                    block16: {
                                        block17: {
                                            block18: {
                                                var5_5 = var4_4 instanceof BrandInWhitelistHandler$doHandle$1;
                                                if (!var5_5) ** GOTO lbl-1000
                                                var6_6 = var4_4;
                                                var6_6 = (BrandInWhitelistHandler$doHandle$1)var4_4;
                                                var7_7 = var6_6.label;
                                                var8_8 = -1 << -1;
                                                var9_9 = var7_7 & var8_8;
                                                if (var9_9 != 0) {
                                                    var6_6.label = var7_7 -= var8_8;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    var6_6 = new BrandInWhitelistHandler$doHandle$1(this, (Continuation)var4_4);
                                                }
                                                var4_4 = var6_6.result;
                                                var10_10 = IntrinsicsKt.f();
                                                var8_8 = var6_6.label;
                                                var9_9 = 1;
                                                var11_11 = 2;
                                                if (var8_8 == 0) break block16;
                                                if (var8_8 == var9_9) break block17;
                                                if (var8_8 != var11_11) break block18;
                                                ResultKt.b(var4_4);
                                                ** GOTO lbl69
                                            }
                                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            throw var1_1;
                                        }
                                        ResultKt.b(var4_4);
                                        break block19;
                                    }
                                    ResultKt.b(var4_4);
                                    var4_4 = null;
                                    if (var2_2 != null) {
                                        var12_12 = var2_2.getBrand();
                                    } else {
                                        var8_8 = 0;
                                        var12_12 = null;
                                    }
                                    var13_13 = var12_12;
                                    var13_13 = (Collection)var12_12;
                                    if (var13_13 == null || (var14_14 = var13_13.isEmpty())) break block20;
                                    var15_15 = b.a.d();
                                    var14_14 = (var12_12 = (Iterable)var12_12) instanceof Collection;
                                    if (!var14_14) break block21;
                                    var13_13 = var12_12;
                                    var13_13 = (Collection)var12_12;
                                    var14_14 = var13_13.isEmpty();
                                    if (var14_14) break block22;
                                }
                                var12_12 = var12_12.iterator();
                                while (var14_14 = var12_12.hasNext()) {
                                    block23: {
                                        var13_13 = (String)var12_12.next();
                                        var16_16 = Locale.ROOT;
                                        var17_17 = var13_13.toLowerCase(var16_16);
                                        var18_18 = "toLowerCase(...)";
                                        Intrinsics.g(var17_17, var18_18);
                                        var19_19 = var15_15.toLowerCase(var16_16);
                                        Intrinsics.g(var19_19, var18_18);
                                        var20_20 = StringsKt.c0(var17_17, var19_19, false, var11_11, null);
                                        if (!var20_20) {
                                            var17_17 = var15_15.toLowerCase(var16_16);
                                            Intrinsics.g(var17_17, var18_18);
                                            var13_13 = var13_13.toLowerCase(var16_16);
                                            Intrinsics.g(var13_13, var18_18);
                                            var14_14 = StringsKt.c0(var17_17, (CharSequence)var13_13, false, var11_11, null);
                                            if (!var14_14) continue;
                                        }
                                        if ((var4_4 = this.c()) != null) {
                                            var6_6.label = var11_11;
                                            if ((var4_4 = var4_4.b((String)var1_1, var2_2, var3_3, var6_6)) == var10_10) {
                                                return var10_10;
                                            } else {
                                                ** GOTO lbl69
                                            }
                                        }
                                        break block23;
lbl69:
                                        // 3 sources

                                        var4_4 = (AdPlansHitResponse)var4_4;
                                        if (var4_4 != null) break block15;
                                    }
                                    var4_4 = this.e();
                                    break block15;
                                }
                            }
                            var1_1 = "\u5f53\u524d\u624b\u673a\u54c1\u724c\u4e0d\u5728\u767d\u540d\u5355\u4e2d";
                            var4_4 = new AdPlansHitResponse(false, (String)var1_1);
                        }
                        return var4_4;
                    }
                    var4_4 = this.c();
                    if (var4_4 != null) {
                        var6_6.label = var9_9;
                        if ((var4_4 = var4_4.b((String)var1_1, var2_2, var3_3, var6_6)) == var10_10) {
                            return var10_10;
                        } else {
                            ** GOTO lbl86
                        }
                    }
                    break block24;
                }
                var4_4 = (AdPlansHitResponse)var4_4;
                if (var4_4 != null) break block25;
            }
            var4_4 = this.e();
        }
        return var4_4;
    }
}

