/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.scene;

import com.transsion.ad.db.scene.AdSceneLimit;
import com.transsion.ad.db.scene.AdSceneLimitDao;
import com.transsion.ad.db.scene.AdSceneLimitDao$canDisplayAd$1;
import com.transsion.ad.db.scene.AdSceneLimitDao$getOrCreateSceneLimit$1;
import com.transsion.ad.db.scene.AdSceneLimitDao$recordAdDisplayed$1;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

public abstract class AdSceneLimitDao$DefaultImpls {
    /*
     * Unable to fully structure code
     */
    public static Object a(AdSceneLimitDao var0, String var1_1, String var2_2, long var3_3, long var5_4, int var7_5, Continuation var8_6) {
        block12: {
            block10: {
                block11: {
                    block7: {
                        block8: {
                            block9: {
                                var9_7 = var8_6 instanceof AdSceneLimitDao$canDisplayAd$1;
                                if (!var9_7) ** GOTO lbl-1000
                                var10_8 = var8_6;
                                var10_8 = (AdSceneLimitDao$canDisplayAd$1)var8_6;
                                var11_9 = var10_8.label;
                                var12_10 = -1 << -1;
                                var13_11 = var11_9 & var12_10;
                                if (var13_11 != 0) {
                                    var10_8.label = var11_9 -= var12_10;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var10_8 = new AdSceneLimitDao$canDisplayAd$1((Continuation)var8_6);
                                }
                                var8_6 = var10_8.result;
                                var14_12 = IntrinsicsKt.f();
                                var12_10 = var10_8.label;
                                var13_11 = 2;
                                var15_13 = 1;
                                if (var12_10 == 0) break block7;
                                if (var12_10 == var15_13) break block8;
                                if (var12_10 != var13_11) break block9;
                                ResultKt.b(var8_6);
                                break block10;
                            }
                            var0 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var0;
                        }
                        var7_5 = var10_8.I$0;
                        var5_4 = var10_8.J$1;
                        var3_3 = var10_8.J$0;
                        var2_2 = var0 = var10_8.L$1;
                        var2_2 = (String)var0;
                        var0 = (AdSceneLimitDao)var10_8.L$0;
                        ResultKt.b(var8_6);
                        break block11;
                    }
                    ResultKt.b(var8_6);
                    var10_8.L$0 = var0;
                    var10_8.L$1 = var2_2;
                    var10_8.J$0 = var3_3;
                    var10_8.J$1 = var5_4;
                    var10_8.I$0 = var7_5;
                    var10_8.label = var15_13;
                    var8_6 = var0.d((String)var1_1, (String)var2_2, var10_8);
                    if (var8_6 == var14_12) {
                        return var14_12;
                    }
                }
                var8_6 = (AdSceneLimit)var8_6;
                var1_1 = var8_6.getLastDisplayAdDate();
                var16_14 = Intrinsics.c(var1_1, var2_2);
                var17_15 = 0L;
                var12_10 = 0;
                if (!var16_14) {
                    var8_6.setLastDisplayAdDate((String)var2_2);
                    var8_6.setDisplayTimes(0);
                    var8_6.setLastDisplayAdTimestamp(var17_15);
                    var16_14 = false;
                    var1_1 = null;
                    var10_8.L$0 = null;
                    var10_8.L$1 = null;
                    var10_8.label = var13_11;
                    var0 = var0.f((AdSceneLimit)var8_6, var10_8);
                    if (var0 == var14_12) {
                        return var14_12;
                    } else {
                        ** GOTO lbl64
                    }
                }
                break block12;
            }
            var1_1 = Boxing.a((boolean)var15_13);
            var0 = new Pair(var1_1, "\u6ee1\u8db3\u6761\u4ef6\u5c55\u793a\u5e7f\u544a");
            return var0;
        }
        if (var7_5 > 0 && (var19_16 = var8_6.getDisplayTimes()) >= var7_5) {
            var1_1 = Boxing.a(false);
            var20_17 = var8_6.getDisplayTimes();
            var21_18 = new StringBuilder();
            var21_18.append("\u8d85\u8fc7\u6700\u5927\u5c55\u793a\u6b21\u6570\uff0c\u4eca\u65e5\u5df2\u5c55\u793a");
            var21_18.append(var20_17);
            var21_18.append(",\u9650\u5236\u4e3a");
            var21_18.append(var7_5);
            var2_2 = var21_18.toString();
            var0 = new Pair(var1_1, var2_2);
            return var0;
        }
        var19_16 = var5_4 == var17_15 ? 0 : (var5_4 < var17_15 ? -1 : 1);
        if (var19_16 > 0 && (var19_16 = (int)((cfr_temp_0 = var17_15 - (var3_3 -= (var22_19 = var8_6.getLastDisplayAdTimestamp()))) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1))) <= 0 && (var19_16 = (int)(var3_3 == var5_4 ? 0 : (var3_3 < var5_4 ? -1 : 1))) < 0) {
            var1_1 = Boxing.a(false);
            var24_20 = 1000;
            var5_4 /= var24_20;
            var2_2 = new StringBuilder();
            var2_2.append("\u5c55\u793a\u95f4\u9694\u9650\u5236\uff0c\u95f4\u9694\u4e3a");
            var2_2.append(var3_3 /= var24_20);
            var2_2.append("\u79d2,\u9650\u5236\u4e3a");
            var2_2.append(var5_4);
            var2_2.append("\u79d2");
            var2_2 = var2_2.toString();
            var0 = new Pair(var1_1, var2_2);
            return var0;
        }
        var1_1 = Boxing.a((boolean)var15_13);
        var0 = new Pair(var1_1, "\u6ee1\u8db3\u5c55\u793a\u6761\u4ef6");
        return var0;
    }

    /*
     * Unable to fully structure code
     */
    public static Object b(AdSceneLimitDao var0, String var1_1, String var2_2, Continuation var3_3) {
        block12: {
            block11: {
                block7: {
                    block8: {
                        block9: {
                            block10: {
                                var4_4 = var3_3 instanceof AdSceneLimitDao$getOrCreateSceneLimit$1;
                                if (!var4_4) ** GOTO lbl-1000
                                var5_5 = var3_3;
                                var5_5 = (AdSceneLimitDao$getOrCreateSceneLimit$1)var3_3;
                                var6_6 = var5_5.label;
                                var7_7 = -1 << -1;
                                var8_8 = var6_6 & var7_7;
                                if (var8_8 != 0) {
                                    var5_5.label = var6_6 -= var7_7;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var5_5 = new AdSceneLimitDao$getOrCreateSceneLimit$1((Continuation)var3_3);
                                }
                                var3_3 = var5_5.result;
                                var9_9 = IntrinsicsKt.f();
                                var7_7 = var5_5.label;
                                var8_8 = 2;
                                var10_10 = 1;
                                if (var7_7 == 0) break block8;
                                if (var7_7 == var10_10) break block9;
                                if (var7_7 != var8_8) break block10;
                                var0 = (AdSceneLimit)var5_5.L$0;
                                ResultKt.b(var3_3);
                                break block11;
                            }
                            var0 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var0;
                        }
                        var2_2 = var0 = var5_5.L$2;
                        var2_2 = (String)var0;
                        var1_1 = var0 = var5_5.L$1;
                        var1_1 = (String)var0;
                        var0 = (AdSceneLimitDao)var5_5.L$0;
                        ResultKt.b(var3_3);
lbl33:
                        // 2 sources

                        while (true) {
                            break block7;
                            break;
                        }
                    }
                    ResultKt.b(var3_3);
                    var5_5.L$0 = var0;
                    var5_5.L$1 = var1_1;
                    var5_5.L$2 = var2_2;
                    var5_5.label = var10_10;
                    ** while ((var3_3 = var0.a((String)var1_1, (Continuation)var5_5)) != var9_9)
lbl42:
                    // 1 sources

                    return var9_9;
                }
                var11_11 = var1_1;
                var3_3 = (AdSceneLimit)var3_3;
                if (var3_3 != null) break block12;
                var12_12 = 0L;
                var5_5.L$0 = var1_1 = new AdSceneLimit((String)var11_11, (String)var2_2, var12_12, 0);
                var2_2 = null;
                var5_5.L$1 = null;
                var5_5.L$2 = null;
                var5_5.label = var8_8;
                if ((var0 = var0.e((AdSceneLimit)var1_1, var5_5)) == var9_9) {
                    return var9_9;
                }
                var0 = var1_1;
            }
            var3_3 = var0;
        }
        return var3_3;
    }

    /*
     * Unable to fully structure code
     */
    public static Object c(AdSceneLimitDao var0, String var1_1, String var2_2, long var3_3, Continuation var5_4) {
        block9: {
            block10: {
                block6: {
                    block7: {
                        block8: {
                            var6_5 = var5_4 instanceof AdSceneLimitDao$recordAdDisplayed$1;
                            if (!var6_5) ** GOTO lbl-1000
                            var7_6 = var5_4;
                            var7_6 = (AdSceneLimitDao$recordAdDisplayed$1)var5_4;
                            var8_7 = var7_6.label;
                            var9_8 = -1 << -1;
                            var10_9 = var8_7 & var9_8;
                            if (var10_9 != 0) {
                                var7_6.label = var8_7 -= var9_8;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var7_6 = new AdSceneLimitDao$recordAdDisplayed$1((Continuation)var5_4);
                            }
                            var5_4 = var7_6.result;
                            var11_10 = IntrinsicsKt.f();
                            var9_8 = var7_6.label;
                            var10_9 = 2;
                            var12_11 = 1;
                            if (var9_8 == 0) break block6;
                            if (var9_8 == var12_11) break block7;
                            if (var9_8 != var10_9) break block8;
                            ResultKt.b(var5_4);
                            break block9;
                        }
                        var0 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var0;
                    }
                    var3_3 = var7_6.J$0;
                    var2_2 = var0 = var7_6.L$1;
                    var2_2 = (String)var0;
                    var0 = (AdSceneLimitDao)var7_6.L$0;
                    ResultKt.b(var5_4);
                    break block10;
                }
                ResultKt.b(var5_4);
                var7_6.L$0 = var0;
                var7_6.L$1 = var2_2;
                var7_6.J$0 = var3_3;
                var7_6.label = var12_11;
                var5_4 = var0.d(var1_1, (String)var2_2, var7_6);
                if (var5_4 == var11_10) {
                    return var11_10;
                }
            }
            var5_4 = (AdSceneLimit)var5_4;
            var1_1 = var5_4.getLastDisplayAdDate();
            var13_12 = Intrinsics.c(var1_1, var2_2);
            if (var13_12 == 0) {
                var5_4.setDisplayTimes(var12_11);
            } else {
                var13_12 = var5_4.getDisplayTimes() + var12_11;
                var5_4.setDisplayTimes(var13_12);
            }
            var5_4.setLastDisplayAdDate((String)var2_2);
            var5_4.setLastDisplayAdTimestamp(var3_3);
            var13_12 = 0;
            var1_1 = null;
            var7_6.L$0 = null;
            var7_6.L$1 = null;
            var7_6.label = var10_9;
            var0 = var0.f((AdSceneLimit)var5_4, var7_6);
            if (var0 == var11_10) {
                return var11_10;
            }
        }
        return Unit.a;
    }
}

