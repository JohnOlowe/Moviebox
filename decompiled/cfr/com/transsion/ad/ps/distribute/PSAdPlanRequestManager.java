/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import android.os.SystemClock;
import android.text.TextUtils;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.plan.AdPlanMaterialManager;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.ps.distribute.PSAdPlanRequestManager$updatePsLink$1;
import com.transsion.ad.ps.distribute.PsDistributeRequestManager;
import com.transsion.ad.ps.distribute.PsStorageManager;
import com.transsion.ad.scene.b;
import com.transsion.ad.strategy.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import oi.a;

public final class PSAdPlanRequestManager {
    public static final PSAdPlanRequestManager a;

    static {
        PSAdPlanRequestManager pSAdPlanRequestManager;
        a = pSAdPlanRequestManager = new PSAdPlanRequestManager();
    }

    private PSAdPlanRequestManager() {
    }

    private final String a() {
        String string2 = PSAdPlanRequestManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object b(Continuation var1_1) {
        block24: {
            block26: {
                block25: {
                    block18: {
                        block19: {
                            block20: {
                                block21: {
                                    block22: {
                                        block23: {
                                            var2_2 = var1_1;
                                            var3_3 = var1_1 instanceof PSAdPlanRequestManager$updatePsLink$1;
                                            if (!var3_3) ** GOTO lbl-1000
                                            var4_4 = var1_1;
                                            var4_4 = (PSAdPlanRequestManager$updatePsLink$1)var1_1;
                                            var5_5 = var4_4.label;
                                            var6_6 = -1 << -1;
                                            var7_7 = var5_5 & var6_6;
                                            if (var7_7 != 0) {
                                                var4_4.label = var5_5 -= var6_6;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                var4_4 = new PSAdPlanRequestManager$updatePsLink$1(this, (Continuation)var2_2);
                                            }
                                            var2_2 = var4_4.result;
                                            var8_8 = IntrinsicsKt.f();
                                            var7_7 = var4_4.label;
                                            var9_9 = 5;
                                            var10_10 = 4;
                                            var11_11 = 5.6E-45f;
                                            var12_12 = 3;
                                            var13_13 = 2;
                                            var14_14 = 1;
                                            var15_15 = "key_ps_link_request_gap";
                                            if (var7_7 == 0) break block18;
                                            if (var7_7 == var14_14) break block19;
                                            if (var7_7 == var13_13) break block20;
                                            if (var7_7 == var12_12) break block21;
                                            if (var7_7 == var10_10) break block22;
                                            if (var7_7 != var9_9) break block23;
                                            ResultKt.b(var2_2);
                                            break block24;
                                        }
                                        var2_2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var2_2;
                                    }
                                    var16_16 = (MbAdDbPlans)var4_4.L$1;
                                    var17_17 = (Iterator)var4_4.L$0;
                                    ResultKt.b(var2_2);
                                    var18_18 = var17_17;
                                    var17_17 = var16_16;
                                    var7_7 = var10_10;
                                    var19_19 = var11_11;
                                    ** GOTO lbl222
                                }
                                var20_20 = var4_4.J$0;
                                var16_16 = (MbAdDbPlans)var4_4.L$1;
                                var17_17 = (Iterator)var4_4.L$0;
                                ResultKt.b(var2_2);
                                ** GOTO lbl164
                            }
                            var7_7 = var4_4.I$0;
                            var17_17 = (MbAdDbPlans)var4_4.L$1;
                            var22_21 = (Iterator)var4_4.L$0;
                            ResultKt.b(var2_2);
                            var23_22 = var22_21;
                            ** GOTO lbl127
                        }
                        ResultKt.b(var2_2);
                        break block25;
                    }
                    ResultKt.b(var2_2);
                    var2_2 = AdPlansStorageManager.a;
                    var16_16 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_PS.getValue();
                    var4_4.label = var14_14;
                    var2_2 = var2_2.o((String)var16_16, (Continuation)var4_4);
                    if (var2_2 == var8_8) {
                        return var8_8;
                    }
                }
                var2_2 = (List)var2_2;
                var16_16 = hi.f.a;
                var7_7 = (int)var16_16.b();
                if (var7_7 != 0) {
                    var16_16 = new ArrayList();
                    if (var2_2 != null) {
                        var17_17 = var2_2;
                        var17_17 = ((Iterable)var2_2).iterator();
                        while ((var24_23 = var17_17.hasNext()) != 0) {
                            var22_21 = ((MbAdDbPlans)var17_17.next()).getExtAdSlot();
                            var16_16.add(var22_21);
                        }
                    }
                    var25_24 = oi.a.a;
                    var17_17 = this.a();
                    if (var2_2 != null) {
                        var24_23 = var2_2.size();
                        var22_21 = Boxing.d(var24_23);
                    } else {
                        var24_23 = 0;
                        var22_21 = null;
                    }
                    var26_25 /* !! */  = new StringBuilder();
                    var26_25 /* !! */ .append((String)var17_17);
                    var26_25 /* !! */ .append(" --> updatePsLink(\u5305\u65ad\u5e7f\u544a\u8ba1\u5212\u66f4\u65b0\u5b8c\u6210) --> \u5f00\u59cb\u66f4\u65b0PS\u5546\u5355\u6570\u636e --> plansBySource = ");
                    var26_25 /* !! */ .append(var22_21);
                    var17_17 = " --> sceneIdList = ";
                    var26_25 /* !! */ .append((String)var17_17);
                    var26_25 /* !! */ .append(var16_16);
                    var26_25 /* !! */  = var26_25 /* !! */ .toString();
                    var27_26 = 6;
                    var23_22 = null;
                    var28_27 = null;
                    oi.a.k((a)var25_24, (String)var26_25 /* !! */ , 0, false, var27_26, null);
                }
                if (var2_2 == null) break block26;
                var2_2 = ((Iterable)var2_2).iterator();
                while ((var7_7 = (int)var2_2.hasNext()) != 0) {
                    block28: {
                        block27: {
                            var16_16 = (MbAdDbPlans)var2_2.next();
                            var17_17 = var16_16.getExtAdSlot();
                            var14_14 = (int)TextUtils.isEmpty((CharSequence)var17_17);
                            var24_23 = -1;
                            if (var14_14 == 0 && (var17_17 = var16_16.getExtAdSlot()) != null) {
                                var24_23 = Integer.parseInt((String)var17_17);
                            }
                            if (var24_23 <= 0) break block27;
                            var17_17 = AdPlanMaterialManager.a;
                            var4_4.L$0 = var2_2;
                            var4_4.L$1 = var16_16;
                            var4_4.I$0 = var24_23;
                            var4_4.label = var13_13;
                            if ((var17_17 = var17_17.d((MbAdDbPlans)var16_16, (Continuation)var4_4)) == var8_8) {
                                return var8_8;
                            }
                            var23_22 = var2_2;
                            var2_2 = var17_17;
                            var17_17 = var16_16;
                            var7_7 = var24_23;
lbl127:
                            // 2 sources

                            var2_2 = (Boolean)var2_2;
                            var29_28 = var2_2.booleanValue();
                            if (var29_28 == 0) ** GOTO lbl208
                            var2_2 = f.a.b();
                            var22_21 = var17_17.getId();
                            var25_24 = new StringBuilder();
                            var25_24.append(var15_15);
                            var25_24.append((String)var22_21);
                            var22_21 = var25_24.toString();
                            var30_29 = 0L;
                            var20_20 = var2_2.getLong((String)var22_21, var30_29);
                            var32_30 = SystemClock.elapsedRealtime();
                            var2_2 = b.a;
                            var34_31 = var2_2.f();
                            var36_32 = 1000L;
                            var20_20 = var32_30 - var20_20;
                            cfr_temp_0 = var20_20 - (var34_31 *= var36_32);
                            var29_28 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                            if (var29_28 > 0) {
                                var22_21 = PsDistributeRequestManager.a;
                                var2_2 = Boxing.d(var7_7);
                                var28_27 = var17_17.getId();
                                var4_4.L$0 = var23_22;
                                var4_4.L$1 = var17_17;
                                var4_4.J$0 = var32_30;
                                var4_4.label = var12_12 = 3;
                                var25_24 = null;
                                var38_33 = 10;
                                var18_18 = var23_22;
                                var23_22 = var2_2;
                                if ((var2_2 = var22_21.n(0, var38_33, (Integer)var2_2, var28_27, (Continuation)var4_4)) == var8_8) {
                                    return var8_8;
                                }
                                var20_20 = var32_30;
                                var16_16 = var17_17;
                                var17_17 = var18_18;
lbl164:
                                // 2 sources

                                var2_2 = f.a.b();
                                var16_16 = var16_16.getId();
                                var39_34 = new StringBuilder();
                                var39_34.append(var15_15);
                                var39_34.append((String)var16_16);
                                var16_16 = var39_34.toString();
                                var2_2.putLong((String)var16_16, var20_20);
                                var23_22 = var17_17;
lbl175:
                                // 2 sources

                                while (true) {
                                    var7_7 = 4;
                                    var19_19 = 5.6E-45f;
                                    break;
                                }
                            } else {
                                var18_18 = var23_22;
                                var12_12 = 3;
                                var40_35 = oi.a.a;
                                var2_2 = PSAdPlanRequestManager.a.a();
                                var39_34 = var17_17.getId();
                                var41_36 /* !! */  = var17_17.getName();
                                var17_17 = new StringBuilder();
                                var17_17.append((String)var2_2);
                                var17_17.append(" --> updatePsLink() --> ID = ");
                                var17_17.append((String)var39_34);
                                var17_17.append(" --> name = ");
                                var17_17.append((String)var41_36 /* !! */ );
                                var17_17.append(" --> psScene = ");
                                var17_17.append(var7_7);
                                var17_17.append(" --> \u5f53\u524d\u6709\u8d44\u6e90\uff0c\u4e14\u5728\u8bf7\u6c42\u95f4\u9694\u5185 --> \u4e0d\u505a\u5904\u7406");
                                var42_37 = var17_17.toString();
                                var43_38 = 4;
                                var44_39 = 5;
                                oi.a.k(var40_35, var42_37, var44_39, false, var43_38, null);
                                var2_2 = Unit.a;
                                ** continue;
lbl208:
                                // 1 sources

                                var18_18 = var23_22;
                                var22_21 = PsDistributeRequestManager.a;
                                var23_22 = Boxing.d(var7_7);
                                var28_27 = var17_17.getId();
                                var4_4.L$0 = var18_18;
                                var4_4.L$1 = var17_17;
                                var7_7 = 4;
                                var19_19 = 5.6E-45f;
                                var4_4.label = var7_7;
                                var25_24 = null;
                                var38_33 = 10;
                                var2_2 = var22_21.n(0, var38_33, (Integer)var23_22, var28_27, (Continuation)var4_4);
                                if (var2_2 == var8_8) {
                                    return var8_8;
                                }
lbl222:
                                // 3 sources

                                var2_2 = f.a.b();
                                var39_34 = var17_17.getId();
                                var41_36 /* !! */  = new StringBuilder();
                                var41_36 /* !! */ .append(var15_15);
                                var41_36 /* !! */ .append((String)var39_34);
                                var39_34 = var41_36 /* !! */ .toString();
                                var20_20 = SystemClock.elapsedRealtime();
                                var2_2.putLong((String)var39_34, var20_20);
                                var23_22 = var18_18;
                            }
                            var2_2 = var23_22;
                            break block28;
                        }
                        var7_7 = var10_10;
                        var19_19 = var11_11;
                    }
                    var10_10 = var7_7;
                    var11_11 = var19_19;
                    var9_9 = 5;
                    var13_13 = 2;
                }
            }
            var2_2 = PsStorageManager.a;
            var4_4.L$0 = null;
            var4_4.L$1 = null;
            var7_7 = 5;
            var19_19 = 7.0E-45f;
            var4_4.label = var7_7;
            if ((var2_2 = var2_2.a((Continuation)var4_4)) == var8_8) {
                return var8_8;
            }
        }
        var2_2 = hi.f.a;
        var29_28 = var2_2.b();
        if (var29_28 != 0) {
            var8_8 = oi.a.a;
            var2_2 = this.a();
            var4_4 = new StringBuilder();
            var4_4.append((String)var2_2);
            var2_2 = " --> analyzeData() --> \u5220\u9664\u65e0\u6548\u7d20\u6750\u6587\u4ef6";
            var4_4.append((String)var2_2);
            var16_16 = var4_4.toString();
            var12_12 = 6;
            var13_13 = 0;
            var18_18 = null;
            var9_9 = 0;
            var39_34 = null;
            var10_10 = 0;
            var11_11 = 0.0f;
            var41_36 /* !! */  = null;
            oi.a.k((a)var8_8, (String)var16_16, 0, false, var12_12, null);
        }
        return Unit.a;
    }
}

