/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import android.text.TextUtils;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.SceneInWhitelistHandler$doHandle$1;
import com.transsion.ad.monopoly.intercept.a;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

public final class SceneInWhitelistHandler
extends a {
    /*
     * Unable to fully structure code
     */
    public Object b(String var1_1, MbAdDbPlans var2_2, Map var3_3, Continuation var4_4) {
        block16: {
            block17: {
                block13: {
                    block10: {
                        block15: {
                            block14: {
                                block11: {
                                    block12: {
                                        var5_5 = var4_4 instanceof SceneInWhitelistHandler$doHandle$1;
                                        if (!var5_5) ** GOTO lbl-1000
                                        var6_6 = var4_4;
                                        var6_6 = (SceneInWhitelistHandler$doHandle$1)var4_4;
                                        var7_7 = var6_6.label;
                                        var8_8 = -1 << -1;
                                        var9_9 = var7_7 & var8_8;
                                        if (var9_9 != 0) {
                                            var6_6.label = var7_7 -= var8_8;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var6_6 = new SceneInWhitelistHandler$doHandle$1(this, (Continuation)var4_4);
                                        }
                                        var4_4 = var6_6.result;
                                        var10_10 = IntrinsicsKt.f();
                                        var8_8 = var6_6.label;
                                        var9_9 = 1;
                                        if (var8_8 == 0) break block11;
                                        if (var8_8 != var9_9) break block12;
                                        ResultKt.b(var4_4);
                                        break block13;
                                    }
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                ResultKt.b(var4_4);
                                var4_4 = var2_2 != null ? var2_2.getScenes() : null;
                                var11_11 = var4_4;
                                var11_11 = (Collection)var4_4;
                                if (var11_11 == null || (var8_8 = (int)var11_11.isEmpty()) != 0) break block10;
                                var8_8 = (var4_4 = (Iterable)var4_4) instanceof Collection;
                                if (var8_8 == 0) break block14;
                                var11_11 = var4_4;
                                var11_11 = (Collection)var4_4;
                                var8_8 = (int)var11_11.isEmpty();
                                if (var8_8 != 0) break block15;
                            }
                            var4_4 = ((Iterable)var4_4).iterator();
                            while ((var8_8 = (int)var4_4.hasNext()) != 0) {
                                var11_11 = (String)var4_4.next();
                                var12_12 = Locale.ROOT;
                                var11_11 = var11_11.toLowerCase((Locale)var12_12);
                                var13_13 = "toLowerCase(...)";
                                Intrinsics.g(var11_11, var13_13);
                                var12_12 = var1_1.toLowerCase((Locale)var12_12);
                                Intrinsics.g(var12_12, var13_13);
                                var8_8 = (int)TextUtils.equals((CharSequence)var11_11, (CharSequence)var12_12);
                                if (var8_8 == 0) continue;
                                break block10;
                            }
                        }
                        var2_2 = null;
                        var3_3 = "\u5f53\u524d\u573a\u666f\u4e0d\u5728\u767d\u540d\u5355\u4e2d";
                        var1_1 = new AdPlansHitResponse(false, (String)var3_3);
                        break block16;
                    }
                    if ((var4_4 = this.c()) != null) {
                        var6_6.label = var9_9;
                        if ((var4_4 = var4_4.b((String)var1_1, var2_2, (Map)var3_3, var6_6)) == var10_10) {
                            return var10_10;
                        } else {
                            ** GOTO lbl59
                        }
                    }
                    break block17;
                }
                var1_1 = var4_4;
                var1_1 = (AdPlansHitResponse)var4_4;
                if (var1_1 != null) break block16;
            }
            var1_1 = this.e();
        }
        return var1_1;
    }
}

