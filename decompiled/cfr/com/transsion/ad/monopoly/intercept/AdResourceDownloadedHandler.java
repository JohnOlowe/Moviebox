/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler$a;
import com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler$doHandle$1;
import com.transsion.ad.monopoly.intercept.a;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlansTransform;
import com.transsion.ad.strategy.f;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

public final class AdResourceDownloadedHandler
extends a {
    public static final AdResourceDownloadedHandler$a b;
    private static final ConcurrentHashMap c;
    private static volatile long d;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(null);
        b = concurrentHashMap;
        c = concurrentHashMap = new ConcurrentHashMap();
    }

    public static final /* synthetic */ long g() {
        return d;
    }

    public static final /* synthetic */ ConcurrentHashMap h() {
        return c;
    }

    public static final /* synthetic */ void i(long l8) {
        d = l8;
    }

    /*
     * Unable to fully structure code
     */
    public Object b(String var1_1, MbAdDbPlans var2_2, Map var3_3, Continuation var4_4) {
        block66: {
            block64: {
                block65: {
                    block47: {
                        block61: {
                            block63: {
                                block62: {
                                    block48: {
                                        block58: {
                                            block60: {
                                                block59: {
                                                    block49: {
                                                        block55: {
                                                            block57: {
                                                                block56: {
                                                                    block50: {
                                                                        block52: {
                                                                            block54: {
                                                                                block53: {
                                                                                    block51: {
                                                                                        block41: {
                                                                                            block42: {
                                                                                                block43: {
                                                                                                    block44: {
                                                                                                        block45: {
                                                                                                            block46: {
                                                                                                                var5_5 = var1_1;
                                                                                                                var6_6 = var2_2;
                                                                                                                var7_7 = var3_3;
                                                                                                                var8_8 = var4_4;
                                                                                                                var9_9 = var4_4 instanceof AdResourceDownloadedHandler$doHandle$1;
                                                                                                                if (!var9_9) ** GOTO lbl-1000
                                                                                                                var10_10 = var4_4;
                                                                                                                var10_10 = (AdResourceDownloadedHandler$doHandle$1)var4_4;
                                                                                                                var11_11 = var10_10.label;
                                                                                                                var12_12 = -1 << -1;
                                                                                                                var13_13 = var11_11 & var12_12;
                                                                                                                if (var13_13 != 0) {
                                                                                                                    var10_10.label = var11_11 -= var12_12;
                                                                                                                } else lbl-1000:
                                                                                                                // 2 sources

                                                                                                                {
                                                                                                                    var10_10 = new AdResourceDownloadedHandler$doHandle$1(this, (Continuation)var8_8);
                                                                                                                }
                                                                                                                var8_8 = var10_10.result;
                                                                                                                var14_14 = IntrinsicsKt.f();
                                                                                                                var13_13 = var10_10.label;
                                                                                                                var15_15 = 5;
                                                                                                                var16_16 = 4;
                                                                                                                var17_17 = 3;
                                                                                                                var18_18 = 2;
                                                                                                                var19_19 = 1;
                                                                                                                if (var13_13 == 0) break block41;
                                                                                                                if (var13_13 == var19_19) break block42;
                                                                                                                if (var13_13 == var18_18) break block43;
                                                                                                                if (var13_13 == var17_17) break block44;
                                                                                                                if (var13_13 == var16_16) break block45;
                                                                                                                if (var13_13 != var15_15) break block46;
                                                                                                                ResultKt.b(var8_8);
                                                                                                                break block47;
                                                                                                            }
                                                                                                            var5_5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                                                            throw var5_5;
                                                                                                        }
                                                                                                        ResultKt.b(var8_8);
                                                                                                        break block48;
                                                                                                    }
                                                                                                    ResultKt.b(var8_8);
                                                                                                    break block49;
                                                                                                }
                                                                                                ResultKt.b(var8_8);
                                                                                                break block50;
                                                                                            }
                                                                                            ResultKt.b(var8_8);
                                                                                            break block51;
                                                                                        }
                                                                                        ResultKt.b(var8_8);
                                                                                        var8_8 = new Ref$BooleanRef();
                                                                                        var20_20 = AdPlanSourceManager.a;
                                                                                        var21_21 = var20_20.d((MbAdDbPlans)var6_6);
                                                                                        if (!var21_21) break block52;
                                                                                        var8_8 = this.c();
                                                                                        if (var8_8 != null) {
                                                                                            var10_10.label = var19_19;
                                                                                            if ((var8_8 = var8_8.b((String)var5_5, (MbAdDbPlans)var6_6, var7_7, var10_10)) == var14_14) {
                                                                                                return var14_14;
                                                                                            } else {
                                                                                                ** GOTO lbl59
                                                                                            }
                                                                                        }
                                                                                        break block53;
                                                                                    }
                                                                                    var8_8 = (AdPlansHitResponse)var8_8;
                                                                                    if (var8_8 != null) break block54;
                                                                                }
                                                                                var8_8 = this.e();
                                                                            }
                                                                            return var8_8;
                                                                        }
                                                                        var19_19 = (int)var20_20.i((MbAdDbPlans)var6_6);
                                                                        if (var19_19 == 0) break block55;
                                                                        var8_8 = this.c();
                                                                        if (var8_8 != null) {
                                                                            var10_10.label = var18_18;
                                                                            if ((var8_8 = var8_8.b((String)var5_5, (MbAdDbPlans)var6_6, var7_7, var10_10)) == var14_14) {
                                                                                return var14_14;
                                                                            } else {
                                                                                ** GOTO lbl75
                                                                            }
                                                                        }
                                                                        break block56;
                                                                    }
                                                                    var8_8 = (AdPlansHitResponse)var8_8;
                                                                    if (var8_8 != null) break block57;
                                                                }
                                                                var8_8 = this.e();
                                                            }
                                                            return var8_8;
                                                        }
                                                        var18_18 = (int)var20_20.k((MbAdDbPlans)var6_6);
                                                        if (var18_18 == 0) break block58;
                                                        var8_8 = this.c();
                                                        if (var8_8 != null) {
                                                            var10_10.label = var17_17;
                                                            if ((var8_8 = var8_8.b((String)var5_5, (MbAdDbPlans)var6_6, var7_7, var10_10)) == var14_14) {
                                                                return var14_14;
                                                            } else {
                                                                ** GOTO lbl91
                                                            }
                                                        }
                                                        break block59;
                                                    }
                                                    var8_8 = (AdPlansHitResponse)var8_8;
                                                    if (var8_8 != null) break block60;
                                                }
                                                var8_8 = this.e();
                                            }
                                            return var8_8;
                                        }
                                        var13_13 = (int)var20_20.f((MbAdDbPlans)var6_6);
                                        if (var13_13 == 0) break block61;
                                        var8_8 = this.c();
                                        if (var8_8 != null) {
                                            var10_10.label = var16_16;
                                            if ((var8_8 = var8_8.b((String)var5_5, (MbAdDbPlans)var6_6, var7_7, var10_10)) == var14_14) {
                                                return var14_14;
                                            } else {
                                                ** GOTO lbl107
                                            }
                                        }
                                        break block62;
                                    }
                                    var8_8 = (AdPlansHitResponse)var8_8;
                                    if (var8_8 != null) break block63;
                                }
                                var8_8 = this.e();
                            }
                            return var8_8;
                        }
                        var20_20 = AdPlansTransform.a.b((MbAdDbPlans)var6_6);
                        var22_22 = "";
                        if (var20_20 != null && (var20_20 = var20_20.getAdMaterialList()) != null) {
                            var20_20 = ((Iterable)var20_20).iterator();
                            while ((var17_17 = (int)var20_20.hasNext()) != 0) {
                                var23_23 = (AdMaterialList)var20_20.next();
                                var24_24 = var23_23.getType();
                                var18_18 = (int)Intrinsics.c(var24_24, var25_25 = "TextAdMaterial");
                                if (var18_18 != 0) {
                                    var24_24 = AdResourceDownloadedHandler.b;
                                    if ((var23_23 = var23_23.getImage()) == null || (var23_23 = var23_23.getPath()) == null) {
                                        var23_23 = var22_22;
                                    }
                                    var17_17 = (int)AdResourceDownloadedHandler$a.c((AdResourceDownloadedHandler$a)var24_24, (String)var23_23);
                                } else {
                                    var24_24 = AdResourceDownloadedHandler.b;
                                    if ((var23_23 = var23_23.getVideo()) == null || (var23_23 = var23_23.getPath()) == null) {
                                        var23_23 = var22_22;
                                    }
                                    var17_17 = (int)AdResourceDownloadedHandler$a.c((AdResourceDownloadedHandler$a)var24_24, (String)var23_23);
                                }
                                var8_8.element = var17_17;
                            }
                        }
                        if ((var13_13 = (int)var8_8.element) == 0 && (var13_13 = (int)(var20_20 = AdPlanSourceManager.a).a((MbAdDbPlans)var6_6)) != 0) {
                            var20_20 = f.a.c();
                            var23_23 = "non_ad_plan_version";
                            var20_20.putString((String)var23_23, (String)var22_22);
                            var24_24 = oi.a.a;
                            var20_20 = this.d();
                            var22_22 = new StringBuilder();
                            var22_22.append((String)var20_20);
                            var20_20 = " --> hasResource() --> \u7528\u6237\u53ef\u80fd\u624b\u52a8\u5c06\u6587\u4ef6\u5220\u9664\u4e86\uff0c\u8fd9\u4e2a\u65f6\u5019\u9700\u8981\u91cd\u65b0\u8bf7\u6c42\u3002 --> \u5305\u65ad\u5e7f\u544a\u7248\u672c\u53f7 \u91cd\u7f6e";
                            var22_22.append((String)var20_20);
                            var26_26 = var22_22.toString();
                            var27_27 = 13;
                            var19_19 = 0;
                            var25_25 = null;
                            oi.a.g((oi.a)var24_24, null, var26_26, 0, false, var27_27, null);
                        }
                        if (!(var28_28 = var8_8.element)) break block64;
                        var8_8 = this.c();
                        if (var8_8 != null) {
                            var10_10.label = var15_15;
                            if ((var8_8 = var8_8.b((String)var5_5, (MbAdDbPlans)var6_6, var7_7, var10_10)) == var14_14) {
                                return var14_14;
                            } else {
                                ** GOTO lbl160
                            }
                        }
                        break block65;
                    }
                    var8_8 = (AdPlansHitResponse)var8_8;
                    if (var8_8 != null) break block66;
                }
                var8_8 = this.e();
                break block66;
            }
            var5_5 = null;
            var6_6 = "\u5e7f\u544a\u8d44\u6e90\u672a\u4e0b\u8f7d\u5b8c\u6210";
            var8_8 = new AdPlansHitResponse(false, (String)var6_6);
        }
        return var8_8;
    }
}

