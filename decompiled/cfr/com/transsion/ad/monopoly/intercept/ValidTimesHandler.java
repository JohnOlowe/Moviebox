/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.NonAdShowedTimesManager;
import com.transsion.ad.monopoly.intercept.ValidTimesHandler$doHandle$1;
import com.transsion.ad.monopoly.intercept.a;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

public final class ValidTimesHandler
extends a {
    /*
     * Unable to fully structure code
     */
    public Object b(String var1_1, MbAdDbPlans var2_2, Map var3_3, Continuation var4_4) {
        block13: {
            block11: {
                block12: {
                    block10: {
                        block8: {
                            block9: {
                                var5_5 = var4_4 instanceof ValidTimesHandler$doHandle$1;
                                if (!var5_5) ** GOTO lbl-1000
                                var6_6 = var4_4;
                                var6_6 = (ValidTimesHandler$doHandle$1)var4_4;
                                var7_7 = var6_6.label;
                                var8_8 = -1 << -1;
                                var9_9 = var7_7 & var8_8;
                                if (var9_9 != 0) {
                                    var6_6.label = var7_7 -= var8_8;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var6_6 = new ValidTimesHandler$doHandle$1(this, (Continuation)var4_4);
                                }
                                var4_4 = var6_6.result;
                                var10_10 = IntrinsicsKt.f();
                                var8_8 = var6_6.label;
                                var9_9 = 1;
                                if (var8_8 == 0) break block8;
                                if (var8_8 != var9_9) break block9;
                                ResultKt.b(var4_4);
                                break block10;
                            }
                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var1_1;
                        }
                        ResultKt.b(var4_4);
                        var4_4 = null;
                        if (var2_2 != null && (var11_11 = var2_2.getDisplayTimes()) != null) {
                            var8_8 = var11_11;
                        } else {
                            var8_8 = 0;
                            var11_11 = null;
                        }
                        var12_12 = NonAdShowedTimesManager.a;
                        var13_13 = var12_12.b((MbAdDbPlans)var2_2);
                        if (var13_13 >= var8_8) break block11;
                        var4_4 = this.c();
                        if (var4_4 != null) {
                            var6_6.label = var9_9;
                            if ((var4_4 = var4_4.b((String)var1_1, (MbAdDbPlans)var2_2, var3_3, var6_6)) == var10_10) {
                                return var10_10;
                            } else {
                                ** GOTO lbl40
                            }
                        }
                        break block12;
                    }
                    var4_4 = (AdPlansHitResponse)var4_4;
                    if (var4_4 != null) break block13;
                }
                var4_4 = this.e();
                break block13;
            }
            var2_2 = "\u5c55\u793a\u6b21\u6570\u5df2\u7ecf\u8fbe\u5230\u4e0a\u9650";
            var4_4 = var1_1 = new AdPlansHitResponse(false, (String)var2_2);
        }
        return var4_4;
    }
}

