/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.interstitial;

import android.text.TextUtils;
import com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider$Companion$preloadWebview$1;
import com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider$Companion$preloadWebview$2$1;
import com.transsion.ad.monopoly.manager.AdPlansAssetsManager;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.scene.SceneInterceptManager;
import com.transsion.ad.scene.c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import oi.b$a;

public final class BiddingH5InterstitialProvider$Companion {
    private BiddingH5InterstitialProvider$Companion() {
    }

    public /* synthetic */ BiddingH5InterstitialProvider$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object a(String var1_1, Continuation var2_2) {
        block17: {
            block18: {
                block19: {
                    block13: {
                        block14: {
                            block15: {
                                block16: {
                                    var3_3 = var1_1;
                                    var4_4 = var2_2;
                                    var5_5 = var2_2 instanceof BiddingH5InterstitialProvider$Companion$preloadWebview$1;
                                    if (!var5_5) ** GOTO lbl-1000
                                    var6_6 = var2_2;
                                    var6_6 = (BiddingH5InterstitialProvider$Companion$preloadWebview$1)var2_2;
                                    var7_7 = var6_6.label;
                                    var8_8 = -1 << -1;
                                    var9_9 = var7_7 & var8_8;
                                    if (var9_9 != 0) {
                                        var6_6.label = var7_7 -= var8_8;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var6_6 = new BiddingH5InterstitialProvider$Companion$preloadWebview$1(this, (Continuation)var4_4);
                                    }
                                    var4_4 = var6_6.result;
                                    var10_10 = IntrinsicsKt.f();
                                    var8_8 = var6_6.label;
                                    var11_11 = 3;
                                    var9_9 = 1;
                                    var12_12 = 2;
                                    if (var8_8 == 0) break block13;
                                    if (var8_8 == var9_9) break block14;
                                    if (var8_8 == var12_12) break block15;
                                    if (var8_8 != var11_11) break block16;
                                    ResultKt.b(var4_4);
                                    break block17;
                                }
                                var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var3_3;
                            }
                            var3_3 = (String)var6_6.L$0;
                            ResultKt.b(var4_4);
                            break block18;
                        }
                        var3_3 = (String)var6_6.L$0;
                        ResultKt.b(var4_4);
                        break block19;
                    }
                    ResultKt.b(var4_4);
                    var4_4 = SceneInterceptManager.a;
                    var6_6.L$0 = var3_3;
                    var6_6.label = var9_9;
                    var4_4 = var4_4.a((String)var3_3, var6_6);
                    if (var4_4 == var10_10) {
                        return var10_10;
                    }
                }
                var4_4 = (Boolean)((Pair)var4_4).getFirst();
                var13_13 = var4_4.booleanValue();
                if (var13_13) {
                    return Unit.a;
                }
                var4_4 = c.a;
                var8_8 = 0;
                var14_14 = null;
                var13_13 = c.b(var4_4, (String)var3_3, false, var12_12, null);
                if (var13_13) {
                    return Unit.a;
                }
                var4_4 = AdPlansStorageManager.a;
                var15_15 = new LinkedHashMap();
                var16_16 = new AdPlanSourceManager$AdPlanEnum[]{};
                var6_6.L$0 = var3_3;
                var6_6.label = var12_12;
                var14_14 = var4_4;
                var17_17 /* !! */  = var3_3;
                var18_18 /* !! */  = var15_15;
                if ((var4_4 = var4_4.h((String)var3_3, (Map)var18_18 /* !! */ , (String)(var15_15 = "H5_PRELOAD"), var16_16, var6_6)) == var10_10) {
                    return var10_10;
                }
            }
            var4_4 = (List)var4_4;
            var14_14 = new ArrayList();
            var4_4 = var4_4.iterator();
            while ((var9_9 = (int)var4_4.hasNext()) != 0) {
                var18_18 /* !! */  = var17_17 /* !! */  = var4_4.next();
                var18_18 /* !! */  = ((AdPlans)var17_17 /* !! */ ).getAdSource();
                var12_12 = (int)Intrinsics.c(var18_18 /* !! */ , var15_15 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_H5.getValue());
                if (var12_12 == 0) continue;
                var14_14.add(var17_17 /* !! */ );
            }
            var4_4 = AdPlanUtil.a;
            if ((var14_14 = var4_4.b((List)var14_14)) != null) {
                if ((var4_4 = var4_4.a((AdPlans)var14_14)) != null) {
                    var4_4 = var4_4.getH5Link();
                } else {
                    var13_13 = false;
                    var4_4 = null;
                }
                if (var4_4 == null) {
                    var4_4 = "";
                }
                if ((var8_8 = (int)TextUtils.isEmpty((CharSequence)var4_4)) == 0) {
                    var19_19 = AdPlansAssetsManager.b;
                    var14_14 = new StringBuilder();
                    var17_17 /* !! */  = "BiddingH5InterstitialProvider() preloadWebview --> sceneId=";
                    var14_14.append((String)var17_17 /* !! */ );
                    var14_14.append((String)var3_3);
                    var14_14.append(" ## url = ");
                    var14_14.append((String)var4_4);
                    var20_20 = var14_14.toString();
                    var21_21 = 4;
                    var22_22 = 6;
                    b$a.c(var19_19, var22_22, var20_20, null, false, var21_21, null);
                    var3_3 = y0.c();
                    var14_14 = new BiddingH5InterstitialProvider$Companion$preloadWebview$2$1((String)var4_4, null);
                    var6_6.L$0 = null;
                    var6_6.label = var11_11;
                    var3_3 = i.g((CoroutineContext)var3_3, (Function2)var14_14, var6_6);
                    if (var3_3 == var10_10) {
                        return var10_10;
                    }
                }
            }
        }
        return Unit.a;
    }
}

