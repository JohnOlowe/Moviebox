/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.member;

import android.database.sqlite.SQLiteConstraintException;
import com.transsion.baselib.db.member.MemberResolutionBean;
import com.transsion.baselib.db.member.MemberResolutionDao;
import com.transsion.baselib.db.member.MemberResolutionDao$updateIsUnlockOrCreate$1;
import com.transsion.baselib.db.member.MemberResolutionDao$updateVipResolutionTipOrCreate$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

public abstract class MemberResolutionDao$DefaultImpls {
    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static Object a(MemberResolutionDao var0, String var1_1, int var2_2, int var3_3, boolean var4_4, Continuation var5_5) {
        block16: {
            block17: {
                block22: {
                    block18: {
                        block19: {
                            block20: {
                                block21: {
                                    var6_6 = var5_5;
                                    var7_7 = var5_5 instanceof MemberResolutionDao$updateIsUnlockOrCreate$1;
                                    if (!var7_7) ** GOTO lbl-1000
                                    var8_8 = var5_5;
                                    var8_8 = (MemberResolutionDao$updateIsUnlockOrCreate$1)var5_5;
                                    var9_9 = var8_8.label;
                                    var10_10 = -1 << -1;
                                    var11_11 = var9_9 & var10_10;
                                    if (var11_11 != 0) {
                                        var8_8.label = var9_9 -= var10_10;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var8_8 = new MemberResolutionDao$updateIsUnlockOrCreate$1((Continuation)var6_6);
                                    }
                                    var6_6 = var8_8.result;
                                    var12_12 = IntrinsicsKt.f();
                                    var9_9 = var8_8.label;
                                    var13_13 = 3;
                                    var14_14 = 2;
                                    var10_10 = 1;
                                    if (var9_9 == 0) break block18;
                                    if (var9_9 == var10_10) break block19;
                                    if (var9_9 == var14_14) break block20;
                                    if (var9_9 != var13_13) break block21;
                                    ResultKt.b(var6_6);
                                    break block16;
                                }
                                var6_6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var6_6;
                            }
                            var9_9 = (int)var8_8.Z$0;
                            var10_10 = var8_8.I$1;
                            var11_11 = var8_8.I$0;
                            var15_15 = (String)var8_8.L$1;
                            var16_17 = (MemberResolutionDao)var8_8.L$0;
                            try {
                                ResultKt.b(var6_6);
                                break block16;
                            }
                            catch (SQLiteConstraintException v0) {
                                var17_19 = var9_9;
                                var18_20 = var10_10;
                                var19_21 = var11_11;
                                var20_22 = var15_15;
                                var6_6 = var16_17;
                                break block17;
                            }
                        }
                        var9_9 = (int)var8_8.Z$0;
                        var10_10 = var8_8.I$1;
                        var11_11 = var8_8.I$0;
                        var15_16 = (String)var8_8.L$1;
                        var16_18 = (MemberResolutionDao)var8_8.L$0;
                        ResultKt.b(var6_6);
                        var17_19 = var9_9;
                        var18_20 = var10_10;
                        var19_21 = var11_11;
                        var20_22 = var15_16;
                        var21_23 = var6_6;
                        var6_6 = var16_18;
                        break block22;
                    }
                    ResultKt.b(var6_6);
                    var6_6 = var0;
                    var8_8.L$0 = var0;
                    var20_22 = var1_1;
                    var8_8.L$1 = var1_1;
                    var19_21 = var2_2;
                    var8_8.I$0 = var2_2;
                    var18_20 = var3_3;
                    var8_8.I$1 = var3_3;
                    var17_19 = (int)var4_4;
                    var8_8.Z$0 = var4_4;
                    var8_8.label = var10_10;
                    var21_23 = var0;
                    var22_24 = var1_1;
                    var11_11 = var2_2;
                    var21_23 = var0.e(var1_1, var2_2, var3_3, var4_4, var8_8);
                    if (var21_23 == var12_12) {
                        return var12_12;
                    }
                }
                var21_23 = (Number)var21_23;
                var9_9 = var21_23.intValue();
                if (var9_9 > 0) {
                    return Unit.a;
                }
                var10_10 = 0;
                var22_24 = Boxing.a(false);
                var23_25 = Boxing.a((boolean)var17_19);
                var0 = var21_23;
                var1_1 = var20_22;
                var2_2 = var18_20;
                var3_3 = var19_21;
                var5_5 = var23_25;
                var21_23 = new MemberResolutionBean(var20_22, var18_20, var19_21, (Boolean)var22_24, var23_25);
                try {
                    var8_8.L$0 = var6_6;
                }
                catch (SQLiteConstraintException v1) {}
                var8_8.L$1 = var20_22;
                var8_8.I$0 = var19_21;
                var8_8.I$1 = var18_20;
                var8_8.Z$0 = var17_19;
                var8_8.label = var14_14;
                var6_6 = var6_6.d((MemberResolutionBean)var21_23, var8_8);
                if (var6_6 == var12_12) {
                    return var12_12;
                }
                break block16;
            }
            var9_9 = 0;
            var21_23 = null;
            var8_8.L$0 = null;
            var8_8.L$1 = null;
            var8_8.label = var13_13;
            var0 = var6_6;
            var1_1 = var20_22;
            var2_2 = var19_21;
            var3_3 = var18_20;
            var4_4 = var17_19;
            var5_5 = var8_8;
            var6_6 = var6_6.e(var20_22, var19_21, var18_20, (boolean)var17_19, var8_8);
            if (var6_6 == var12_12) {
                return var12_12;
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static Object b(MemberResolutionDao var0, String var1_1, int var2_2, int var3_3, boolean var4_4, Continuation var5_5) {
        block16: {
            block17: {
                block22: {
                    block18: {
                        block19: {
                            block20: {
                                block21: {
                                    var6_6 = var5_5;
                                    var7_7 = var5_5 instanceof MemberResolutionDao$updateVipResolutionTipOrCreate$1;
                                    if (!var7_7) ** GOTO lbl-1000
                                    var8_8 = var5_5;
                                    var8_8 = (MemberResolutionDao$updateVipResolutionTipOrCreate$1)var5_5;
                                    var9_9 = var8_8.label;
                                    var10_10 = -1 << -1;
                                    var11_11 = var9_9 & var10_10;
                                    if (var11_11 != 0) {
                                        var8_8.label = var9_9 -= var10_10;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var8_8 = new MemberResolutionDao$updateVipResolutionTipOrCreate$1((Continuation)var6_6);
                                    }
                                    var6_6 = var8_8.result;
                                    var12_12 = IntrinsicsKt.f();
                                    var9_9 = var8_8.label;
                                    var13_13 = 3;
                                    var14_14 = 2;
                                    var10_10 = 1;
                                    if (var9_9 == 0) break block18;
                                    if (var9_9 == var10_10) break block19;
                                    if (var9_9 == var14_14) break block20;
                                    if (var9_9 != var13_13) break block21;
                                    ResultKt.b(var6_6);
                                    break block16;
                                }
                                var6_6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var6_6;
                            }
                            var9_9 = (int)var8_8.Z$0;
                            var10_10 = var8_8.I$1;
                            var11_11 = var8_8.I$0;
                            var15_15 = (String)var8_8.L$1;
                            var16_17 = (MemberResolutionDao)var8_8.L$0;
                            try {
                                ResultKt.b(var6_6);
                                break block16;
                            }
                            catch (SQLiteConstraintException v0) {
                                var17_19 = var9_9;
                                var18_20 = var10_10;
                                var19_21 = var11_11;
                                var20_22 = var15_15;
                                var6_6 = var16_17;
                                break block17;
                            }
                        }
                        var9_9 = (int)var8_8.Z$0;
                        var10_10 = var8_8.I$1;
                        var11_11 = var8_8.I$0;
                        var15_16 = (String)var8_8.L$1;
                        var16_18 = (MemberResolutionDao)var8_8.L$0;
                        ResultKt.b(var6_6);
                        var17_19 = var9_9;
                        var18_20 = var10_10;
                        var19_21 = var11_11;
                        var20_22 = var15_16;
                        var21_23 = var6_6;
                        var6_6 = var16_18;
                        break block22;
                    }
                    ResultKt.b(var6_6);
                    var6_6 = var0;
                    var8_8.L$0 = var0;
                    var20_22 = var1_1;
                    var8_8.L$1 = var1_1;
                    var19_21 = var2_2;
                    var8_8.I$0 = var2_2;
                    var18_20 = var3_3;
                    var8_8.I$1 = var3_3;
                    var17_19 = (int)var4_4;
                    var8_8.Z$0 = var4_4;
                    var8_8.label = var10_10;
                    var21_23 = var0;
                    var22_24 = var1_1;
                    var11_11 = var2_2;
                    var21_23 = var0.c(var1_1, var2_2, var3_3, var4_4, var8_8);
                    if (var21_23 == var12_12) {
                        return var12_12;
                    }
                }
                var21_23 = (Number)var21_23;
                var9_9 = var21_23.intValue();
                if (var9_9 > 0) {
                    return Unit.a;
                }
                var22_24 = Boxing.a((boolean)var17_19);
                var11_11 = 0;
                var23_25 = Boxing.a(false);
                var0 = var21_23;
                var1_1 = var20_22;
                var2_2 = var18_20;
                var3_3 = var19_21;
                var5_5 = var23_25;
                var21_23 = new MemberResolutionBean(var20_22, var18_20, var19_21, (Boolean)var22_24, var23_25);
                try {
                    var8_8.L$0 = var6_6;
                }
                catch (SQLiteConstraintException v1) {}
                var8_8.L$1 = var20_22;
                var8_8.I$0 = var19_21;
                var8_8.I$1 = var18_20;
                var8_8.Z$0 = var17_19;
                var8_8.label = var14_14;
                var6_6 = var6_6.d((MemberResolutionBean)var21_23, var8_8);
                if (var6_6 == var12_12) {
                    return var12_12;
                }
                break block16;
            }
            var9_9 = 0;
            var21_23 = null;
            var8_8.L$0 = null;
            var8_8.L$1 = null;
            var8_8.label = var13_13;
            var0 = var6_6;
            var1_1 = var20_22;
            var2_2 = var19_21;
            var3_3 = var18_20;
            var4_4 = var17_19;
            var5_5 = var8_8;
            var6_6 = var6_6.c(var20_22, var19_21, var18_20, (boolean)var17_19, var8_8);
            if (var6_6 == var12_12) {
                return var12_12;
            }
        }
        return Unit.a;
    }
}

