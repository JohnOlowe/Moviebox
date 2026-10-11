/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.InDenyModelHandler$doHandle$1;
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

public final class InDenyModelHandler
extends a {
    /*
     * Unable to fully structure code
     */
    public Object b(String var1_1, MbAdDbPlans var2_2, Map var3_3, Continuation var4_4) {
        block13: {
            block19: {
                block16: {
                    block17: {
                        block18: {
                            block14: {
                                block15: {
                                    var5_5 = var2_2;
                                    var6_6 = var4_4;
                                    var7_7 = var4_4 instanceof InDenyModelHandler$doHandle$1;
                                    if (!var7_7) ** GOTO lbl-1000
                                    var8_8 = var4_4;
                                    var8_8 = (InDenyModelHandler$doHandle$1)var4_4;
                                    var9_9 = var8_8.label;
                                    var10_10 = -1 << -1;
                                    var11_11 = var9_9 & var10_10;
                                    if (var11_11 != 0) {
                                        var8_8.label = var9_9 -= var10_10;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var8_8 = new InDenyModelHandler$doHandle$1(this, (Continuation)var6_6);
                                    }
                                    var6_6 = var8_8.result;
                                    var12_12 = IntrinsicsKt.f();
                                    var11_11 = var8_8.label;
                                    var13_13 = 1;
                                    if (var11_11 == 0) break block14;
                                    if (var11_11 != var13_13) break block15;
                                    ResultKt.b(var6_6);
                                    break block16;
                                }
                                var5_5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var5_5;
                            }
                            ResultKt.b(var6_6);
                            var6_6 = null;
                            if (var5_5 != null) {
                                var14_14 = var2_2.getDenyModel();
                            } else {
                                var11_11 = 0;
                                var14_14 = null;
                            }
                            var15_15 = var14_14;
                            var15_15 = (Collection)var14_14;
                            if (var15_15 == null || (var16_16 = var15_15.isEmpty())) break block17;
                            var15_15 = b.a.l();
                            var17_17 = (var14_14 = (Iterable)var14_14) instanceof Collection;
                            if (!var17_17) break block18;
                            var18_18 = var14_14;
                            var18_18 = (Collection)var14_14;
                            var17_17 = var18_18.isEmpty();
                            if (var17_17) break block17;
                        }
                        var14_14 = ((Iterable)var14_14).iterator();
                        while (var17_17 = var14_14.hasNext()) {
                            var18_18 = (String)var14_14.next();
                            var19_19 = Locale.ROOT;
                            var20_20 = var18_18.toLowerCase(var19_19);
                            var21_21 = "toLowerCase(...)";
                            Intrinsics.g(var20_20, var21_21);
                            var22_22 = var15_15.toLowerCase(var19_19);
                            Intrinsics.g(var22_22, var21_21);
                            var23_23 = 2;
                            var24_24 = StringsKt.c0(var20_20, var22_22, false, var23_23, null);
                            if (!var24_24) {
                                var20_20 = var15_15.toLowerCase(var19_19);
                                Intrinsics.g(var20_20, var21_21);
                                var18_18 = var18_18.toLowerCase(var19_19);
                                Intrinsics.g(var18_18, var21_21);
                                var17_17 = StringsKt.c0(var20_20, (CharSequence)var18_18, false, var23_23, null);
                                if (!var17_17) continue;
                            }
                            var6_6 = "\u5f53\u524d\u624b\u673a\u673a\u578b\u5728\u9ed1\u540d\u5355\u4e2d";
                            var5_5 = new AdPlansHitResponse(false, (String)var6_6);
                            break block13;
                        }
                    }
                    if ((var6_6 = this.c()) != null) {
                        var8_8.label = var13_13;
                        var14_14 = var1_1;
                        if ((var6_6 = var6_6.b(var1_1, (MbAdDbPlans)var5_5, var3_3, var8_8)) == var12_12) {
                            return var12_12;
                        } else {
                            ** GOTO lbl72
                        }
                    }
                    break block19;
                }
                var5_5 = var6_6;
                var5_5 = (AdPlansHitResponse)var6_6;
                if (var5_5 != null) break block13;
            }
            var5_5 = this.e();
        }
        return var5_5;
    }
}

