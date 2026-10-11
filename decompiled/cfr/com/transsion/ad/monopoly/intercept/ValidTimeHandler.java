/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.ValidTimeHandler$doHandle$1;
import com.transsion.ad.monopoly.intercept.a;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import ti.p;

public final class ValidTimeHandler
extends a {
    /*
     * Unable to fully structure code
     */
    public Object b(String var1_1, MbAdDbPlans var2_2, Map var3_3, Continuation var4_4) {
        block12: {
            block10: {
                block11: {
                    block9: {
                        block7: {
                            block8: {
                                var5_5 = var4_4 instanceof ValidTimeHandler$doHandle$1;
                                if (!var5_5) ** GOTO lbl-1000
                                var6_6 = var4_4;
                                var6_6 = (ValidTimeHandler$doHandle$1)var4_4;
                                var7_7 = var6_6.label;
                                var8_8 = -1 << -1;
                                var9_9 = var7_7 & var8_8;
                                if (var9_9 != 0) {
                                    var6_6.label = var7_7 -= var8_8;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var6_6 = new ValidTimeHandler$doHandle$1(this, (Continuation)var4_4);
                                }
                                var4_4 = var6_6.result;
                                var10_10 = IntrinsicsKt.f();
                                var8_8 = var6_6.label;
                                var9_9 = 1;
                                if (var8_8 == 0) break block7;
                                if (var8_8 != var9_9) break block8;
                                ResultKt.b(var4_4);
                                break block9;
                            }
                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var1_1;
                        }
                        ResultKt.b(var4_4);
                        var4_4 = p.a;
                        var11_11 = var4_4.d();
                        var13_12 = 0L;
                        var15_13 = var2_2 != null && (var4_4 = var2_2.getStartTime()) != null ? Long.parseLong((String)var4_4) : var13_12;
                        if (var2_2 != null && (var4_4 = var2_2.getEndTime()) != null) {
                            var13_12 = Long.parseLong((String)var4_4);
                        }
                        if ((var17_14 = var15_13 == var11_11 ? 0 : (var15_13 < var11_11 ? -1 : 1)) > 0 || (var17_14 = var11_11 == var13_12 ? 0 : (var11_11 < var13_12 ? -1 : 1)) > 0) break block10;
                        var4_4 = this.c();
                        if (var4_4 != null) {
                            var6_6.label = var9_9;
                            if ((var4_4 = var4_4.b((String)var1_1, (MbAdDbPlans)var2_2, var3_3, var6_6)) == var10_10) {
                                return var10_10;
                            } else {
                                ** GOTO lbl38
                            }
                        }
                        break block11;
                    }
                    var4_4 = (AdPlansHitResponse)var4_4;
                    if (var4_4 != null) break block12;
                }
                var4_4 = this.e();
                break block12;
            }
            var1_1 = null;
            var2_2 = "\u5f53\u524d\u4e0d\u5728\u5c55\u793a\u65f6\u95f4\u5185--\u6709\u6548\u671f";
            var4_4 = new AdPlansHitResponse(false, (String)var2_2);
        }
        return var4_4;
    }
}

