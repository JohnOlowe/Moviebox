/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import ak.o;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao$DefaultImpls$getHistoryDataOffset$$inlined$sortedByDescending$1;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getDataByUGCVideoId$1;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getHistory$1;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao$getHistoryDataOffset$1;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao$insertOrUpdate$1;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao$insertOrUpdateProgress$1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

public abstract class UGCVideoDetailPlayDao$DefaultImpls {
    /*
     * Unable to fully structure code
     */
    public static Object a(UGCVideoDetailPlayDao var0, String var1_1, Continuation var2_2) {
        block9: {
            block10: {
                block6: {
                    block7: {
                        block8: {
                            var3_3 = var2_2 instanceof UGCVideoDetailPlayDao$getDataByUGCVideoId$1;
                            if (!var3_3) ** GOTO lbl-1000
                            var4_4 = var2_2;
                            var4_4 = (UGCVideoDetailPlayDao$getDataByUGCVideoId$1)var2_2;
                            var5_5 = var4_4.label;
                            var6_6 = -1 << -1;
                            var7_7 = var5_5 & var6_6;
                            if (var7_7 != 0) {
                                var4_4.label = var5_5 -= var6_6;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var4_4 = new UGCVideoDetailPlayDao$getDataByUGCVideoId$1((Continuation)var2_2);
                            }
                            var2_2 = var4_4.result;
                            var8_8 = IntrinsicsKt.f();
                            var6_6 = var4_4.label;
                            var7_7 = 2;
                            var9_9 = 1;
                            var10_10 = null;
                            if (var6_6 == 0) break block6;
                            if (var6_6 == var9_9) break block7;
                            if (var6_6 != var7_7) break block8;
                            ResultKt.b(var2_2);
                            break block9;
                        }
                        var0 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var0;
                    }
                    var1_1 = var0 = var4_4.L$1;
                    var1_1 = (String)var0;
                    var0 = (UGCVideoDetailPlayDao)var4_4.L$0;
                    ResultKt.b(var2_2);
                    break block10;
                }
                ResultKt.b(var2_2);
                var2_2 = new StringBuilder();
                var11_11 = "SINGLE_";
                var2_2.append(var11_11);
                var2_2.append((String)var1_1);
                var2_2 = var2_2.toString();
                var4_4.L$0 = var0;
                var4_4.L$1 = var1_1;
                var4_4.label = var9_9;
                var2_2 = var0.g((String)var2_2, var4_4);
                if (var2_2 == var8_8) {
                    return var8_8;
                }
            }
            var2_2 = (UGCVideoDetailPlayBean)var2_2;
            if (var2_2 != null) {
                return var2_2.toBusinessBean();
            }
            var4_4.L$0 = null;
            var4_4.L$1 = null;
            var4_4.label = var7_7;
            var2_2 = var0.m((String)var1_1, var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
        }
        var2_2 = (UGCVideoDetailPlayBean)var2_2;
        if (var2_2 != null) {
            var10_10 = var2_2.toBusinessBean();
        }
        return var10_10;
    }

    /*
     * Unable to fully structure code
     */
    public static Object b(UGCVideoDetailPlayDao var0, String var1_1, Continuation var2_2) {
        block31: {
            block23: {
                block34: {
                    block24: {
                        block29: {
                            block33: {
                                block25: {
                                    block32: {
                                        block26: {
                                            block30: {
                                                block27: {
                                                    block28: {
                                                        var3_3 = var2_2 instanceof UGCVideoDetailPlayDao$getHistory$1;
                                                        if (!var3_3) ** GOTO lbl-1000
                                                        var4_4 = var2_2;
                                                        var4_4 = (UGCVideoDetailPlayDao$getHistory$1)var2_2;
                                                        var5_5 = var4_4.label;
                                                        var6_6 = -1 << -1;
                                                        var7_7 = var5_5 & var6_6;
                                                        if (var7_7 != 0) {
                                                            var4_4.label = var5_5 -= var6_6;
                                                        } else lbl-1000:
                                                        // 2 sources

                                                        {
                                                            var4_4 = new UGCVideoDetailPlayDao$getHistory$1((Continuation)var2_2);
                                                        }
                                                        var2_2 = var4_4.result;
                                                        var8_8 = IntrinsicsKt.f();
                                                        var6_6 = var4_4.label;
                                                        var7_7 = 0;
                                                        var9_9 = null;
                                                        switch (var6_6) {
                                                            default: {
                                                                var0 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                throw var0;
                                                            }
                                                            case 6: {
                                                                ResultKt.b(var2_2);
                                                                break block23;
                                                            }
                                                            case 5: {
                                                                ResultKt.b(var2_2);
                                                                break block24;
                                                            }
                                                            case 4: {
                                                                var0 = (UGCVideoDetailPlayBean)var4_4.L$0;
                                                                ResultKt.b(var2_2);
                                                                break block25;
                                                            }
                                                            case 3: {
                                                                var0 = (UGCVideoDetailPlayBean)var4_4.L$0;
                                                                ResultKt.b(var2_2);
                                                                break block26;
                                                            }
                                                            case 2: {
                                                                var0 = (String)var4_4.L$2;
                                                                var1_1 = (String)var4_4.L$1;
                                                                var10_10 = (UGCVideoDetailPlayDao)var4_4.L$0;
                                                                ResultKt.b(var2_2);
                                                                break block27;
                                                            }
                                                            case 1: {
                                                                var0 = (String)var4_4.L$2;
                                                                var1_1 = (String)var4_4.L$1;
                                                                var10_10 = (UGCVideoDetailPlayDao)var4_4.L$0;
                                                                ResultKt.b(var2_2);
                                                                break;
                                                            }
                                                            case 0: {
                                                                ResultKt.b(var2_2);
                                                                var2_2 = o.a.d();
                                                                if (var2_2 == null) break block28;
                                                                var4_4.L$0 = var0;
                                                                var4_4.L$1 = var1_1;
                                                                var4_4.L$2 = var2_2;
                                                                var4_4.label = var6_6 = 1;
                                                                var10_10 = var0.l((String)var1_1, (String)var2_2, var4_4);
                                                                if (var10_10 == var8_8) {
                                                                    return var8_8;
                                                                }
                                                                var11_11 = var10_10;
                                                                var10_10 = var0;
                                                                var0 = var2_2;
                                                                var2_2 = var11_11;
                                                            }
                                                        }
                                                        var2_2 = (UGCVideoDetailPlayBean)var2_2;
lbl63:
                                                        // 2 sources

                                                        while (true) {
                                                            continue;
                                                            break;
                                                        }
                                                    }
                                                    var4_4.L$0 = var0;
                                                    var4_4.L$1 = var1_1;
                                                    var4_4.L$2 = var2_2;
                                                    var4_4.label = var6_6 = 2;
                                                    var10_10 = var0.u((String)var1_1, var4_4);
                                                    if (var10_10 == var8_8) {
                                                        return var8_8;
                                                    }
                                                    var11_11 = var10_10;
                                                    var10_10 = var0;
                                                    var0 = var2_2;
                                                    var2_2 = var11_11;
                                                }
                                                var2_2 = (UGCVideoDetailPlayBean)var2_2;
                                                ** while (true)
                                                var11_11 = var1_1;
                                                var1_1 = var0;
                                                var0 = var2_2;
                                                var2_2 = var11_11;
                                                if (var0 == null) break block29;
                                                var12_12 = var0.getCollectionId();
                                                var13_13 = Intrinsics.c(var12_12, var11_11);
                                                if (var13_13 == 0) break block30;
                                                var9_9 = var0.toBusinessBean();
                                                break block31;
                                            }
                                            if (var1_1 != null) {
                                                var4_4.L$0 = var0;
                                                var4_4.L$1 = null;
                                                var4_4.L$2 = null;
                                                var4_4.label = var13_13 = 3;
                                                var2_2 = var10_10.l((String)var11_11, (String)var1_1, var4_4);
                                                if (var2_2 == var8_8) {
                                                    return var8_8;
                                                } else {
                                                    ** GOTO lbl100
                                                }
                                            }
                                            break block32;
                                        }
                                        var2_2 = (UGCVideoDetailPlayBean)var2_2;
                                        break block33;
                                    }
                                    var4_4.L$0 = var0;
                                    var4_4.L$1 = null;
                                    var4_4.L$2 = null;
                                    var4_4.label = var14_14 = 4;
                                    var2_2 = var10_10.u((String)var11_11, var4_4);
                                    if (var2_2 == var8_8) {
                                        return var8_8;
                                    }
                                }
                                var2_2 = (UGCVideoDetailPlayBean)var2_2;
                            }
                            if (var2_2 != null) {
                                var15_15 = var0.getProgress();
                                var2_2.setProgress(var15_15);
                                var9_9 = var2_2.toBusinessBean();
                            }
                            break block31;
                        }
                        if (var1_1 != null) {
                            var4_4.L$0 = null;
                            var4_4.L$1 = null;
                            var4_4.L$2 = null;
                            var4_4.label = var17_16 = 5;
                            var2_2 = var10_10.l((String)var11_11, (String)var1_1, var4_4);
                            if (var2_2 == var8_8) {
                                return var8_8;
                            } else {
                                ** GOTO lbl129
                            }
                        }
                        break block34;
                    }
                    var2_2 = (UGCVideoDetailPlayBean)var2_2;
                    if (var2_2 != null) {
                        var9_9 = var2_2.toBusinessBean();
                    }
                    break block31;
                }
                var4_4.L$0 = null;
                var4_4.L$1 = null;
                var4_4.L$2 = null;
                var4_4.label = var17_17 = 6;
                var2_2 = var10_10.u((String)var11_11, var4_4);
                if (var2_2 == var8_8) {
                    return var8_8;
                }
            }
            var2_2 = (UGCVideoDetailPlayBean)var2_2;
            if (var2_2 != null) {
                var9_9 = var2_2.toBusinessBean();
            }
        }
        return var9_9;
    }

    /*
     * Unable to fully structure code
     */
    public static Object c(UGCVideoDetailPlayDao var0, int var1_1, int var2_2, Continuation var3_3) {
        block21: {
            block16: {
                block17: {
                    block20: {
                        block18: {
                            block19: {
                                block11: {
                                    block12: {
                                        block13: {
                                            block14: {
                                                block15: {
                                                    var4_4 = var3_3 instanceof UGCVideoDetailPlayDao$getHistoryDataOffset$1;
                                                    if (!var4_4) ** GOTO lbl-1000
                                                    var5_5 = var3_3;
                                                    var5_5 = (UGCVideoDetailPlayDao$getHistoryDataOffset$1)var3_3;
                                                    var6_6 = var5_5.label;
                                                    var7_7 = -1 << -1;
                                                    var8_8 = var6_6 & var7_7;
                                                    if (var8_8 != 0) {
                                                        var5_5.label = var6_6 -= var7_7;
                                                    } else lbl-1000:
                                                    // 2 sources

                                                    {
                                                        var5_5 = new UGCVideoDetailPlayDao$getHistoryDataOffset$1((Continuation)var3_3);
                                                    }
                                                    var3_3 = var5_5.result;
                                                    var9_9 = IntrinsicsKt.f();
                                                    var7_7 = var5_5.label;
                                                    var8_8 = 4;
                                                    var10_10 = 3;
                                                    var11_11 = 2;
                                                    var12_12 = 1;
                                                    if (var7_7 == 0) break block11;
                                                    if (var7_7 == var12_12) break block12;
                                                    if (var7_7 == var11_11) break block13;
                                                    if (var7_7 == var10_10) break block14;
                                                    if (var7_7 != var8_8) break block15;
                                                    var13_13 = var5_5.I$0;
                                                    var14_14 = (List)var5_5.L$0;
                                                    ResultKt.b(var3_3);
                                                    break block16;
                                                }
                                                var0 = new Iterator<T>("call to 'resume' before 'invoke' with coroutine");
                                                throw var0;
                                            }
                                            var2_2 = var5_5.I$1;
                                            var1_1 = var5_5.I$0;
                                            var0 = (UGCVideoDetailPlayDao)var5_5.L$0;
                                            ResultKt.b(var3_3);
                                            break block17;
                                        }
                                        var13_13 = var5_5.I$0;
                                        var14_14 = (List)var5_5.L$0;
                                        ResultKt.b(var3_3);
                                        break block18;
                                    }
                                    var2_2 = var5_5.I$1;
                                    var1_1 = var5_5.I$0;
                                    var0 = (String)var5_5.L$1;
                                    var15_15 = (UGCVideoDetailPlayDao)var5_5.L$0;
                                    ResultKt.b(var3_3);
                                    var16_16 = var3_3;
                                    var3_3 = var0;
                                    var0 = var15_15;
                                    var15_15 = var16_16;
                                    break block19;
                                }
                                ResultKt.b(var3_3);
                                var3_3 = o.a.d();
                                if (var3_3 != null) {
                                    var5_5.L$0 = var0;
                                    var5_5.L$1 = var3_3;
                                    var5_5.I$0 = var1_1;
                                    var5_5.I$1 = var2_2;
                                    var5_5.label = var12_12;
                                    var15_15 = var0.w(var1_1, var2_2, (String)var3_3, var5_5);
                                    if (var15_15 == var9_9) {
                                        return var9_9;
                                    } else {
                                        ** GOTO lbl66
                                    }
                                }
                                break block20;
                            }
                            var5_5.L$0 = var15_15 = (List)var15_15;
                            var8_8 = 0;
                            var5_5.L$1 = null;
                            var5_5.I$0 = var2_2;
                            var5_5.label = var11_11;
                            var3_3 = var0.i(var1_1, var2_2, (String)var3_3, var5_5);
                            if (var3_3 == var9_9) {
                                return var9_9;
                            }
                            var13_13 = var2_2;
                            var14_14 = var15_15;
                        }
                        var3_3 = (List)var3_3;
                        break block21;
                    }
                    var5_5.L$0 = var0;
                    var5_5.I$0 = var1_1;
                    var5_5.I$1 = var2_2;
                    var5_5.label = var10_10;
                    var3_3 = var0.f(var1_1, var2_2, var5_5);
                    if (var3_3 == var9_9) {
                        return var9_9;
                    }
                }
                var5_5.L$0 = var3_3 = (List)var3_3;
                var5_5.I$0 = var2_2;
                var5_5.label = var8_8;
                var0 = var0.o(var1_1, var2_2, var5_5);
                if (var0 == var9_9) {
                    return var9_9;
                }
                var14_14 = var3_3;
                var3_3 = var0;
                var13_13 = var2_2;
            }
            var3_3 = (List)var3_3;
        }
        if (var14_14 == null) {
            var14_14 = CollectionsKt.l();
        }
        var14_14 = (Collection)var14_14;
        if (var3_3 != null) {
            var3_3 = (Iterable)var3_3;
        } else {
            var3_3 = var17_17 = CollectionsKt.l();
            var3_3 = (Iterable)var17_17;
        }
        var14_14 = CollectionsKt.B0((Collection)var14_14, (Iterable)var3_3);
        var17_17 = new UGCVideoDetailPlayDao$DefaultImpls$getHistoryDataOffset$$inlined$sortedByDescending$1();
        var0 = CollectionsKt.K0(CollectionsKt.I0((Iterable)var14_14, (Comparator)var17_17), var13_13);
        var2_2 = CollectionsKt.v((Iterable)var0, 10);
        var14_14 = new ArrayList(var2_2);
        var0 = var0.iterator();
        while ((var2_2 = (int)var0.hasNext()) != 0) {
            var17_17 = ((UGCVideoDetailPlayBean)var0.next()).toBusinessBean();
            var14_14.add(var17_17);
        }
        return var14_14;
    }

    /*
     * Unable to fully structure code
     */
    public static Object d(UGCVideoDetailPlayDao var0, UGCVideoDetailPlayBean var1_1, Continuation var2_2) {
        block10: {
            block13: {
                block11: {
                    block12: {
                        block6: {
                            block7: {
                                block8: {
                                    block9: {
                                        var3_3 = var2_2 instanceof UGCVideoDetailPlayDao$insertOrUpdate$1;
                                        if (!var3_3) ** GOTO lbl-1000
                                        var4_4 = var2_2;
                                        var4_4 = (UGCVideoDetailPlayDao$insertOrUpdate$1)var2_2;
                                        var5_5 = var4_4.label;
                                        var6_6 = -1 << -1;
                                        var7_7 = var5_5 & var6_6;
                                        if (var7_7 != 0) {
                                            var4_4.label = var5_5 -= var6_6;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var4_4 = new UGCVideoDetailPlayDao$insertOrUpdate$1((Continuation)var2_2);
                                        }
                                        var2_2 = var4_4.result;
                                        var8_8 = IntrinsicsKt.f();
                                        var6_6 = var4_4.label;
                                        var7_7 = 3;
                                        var9_9 = 2;
                                        var10_10 = 1;
                                        if (var6_6 == 0) break block6;
                                        if (var6_6 == var10_10) break block7;
                                        if (var6_6 == var9_9) break block8;
                                        if (var6_6 != var7_7) break block9;
                                        ResultKt.b(var2_2);
                                        break block10;
                                    }
                                    var0 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var0;
                                }
                                ResultKt.b(var2_2);
                                break block11;
                            }
                            var1_1 = var0 = var4_4.L$1;
                            var1_1 = (UGCVideoDetailPlayBean)var0;
                            var0 = (UGCVideoDetailPlayDao)var4_4.L$0;
                            ResultKt.b(var2_2);
                            break block12;
                        }
                        ResultKt.b(var2_2);
                        var2_2 = var1_1.getCollectionId();
                        var11_11 = var1_1.getUgcVideoId();
                        var4_4.L$0 = var0;
                        var4_4.L$1 = var1_1;
                        var4_4.label = var10_10;
                        var2_2 = var0.s((String)var2_2, var11_11, var4_4);
                        if (var2_2 == var8_8) {
                            return var8_8;
                        }
                    }
                    var6_6 = 0;
                    var11_11 = null;
                    if (var2_2 == null) {
                        var4_4.L$0 = null;
                        var4_4.L$1 = null;
                        var4_4.label = var9_9;
                        if ((var0 = var0.p((UGCVideoDetailPlayBean)var1_1, var4_4)) == var8_8) {
                            return var8_8;
                        } else {
                            ** GOTO lbl56
                        }
                    }
                    break block13;
                }
                return Unit.a;
            }
            var4_4.L$0 = null;
            var4_4.L$1 = null;
            var4_4.label = var7_7;
            if ((var0 = var0.v((UGCVideoDetailPlayBean)var1_1, var4_4)) == var8_8) {
                return var8_8;
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    public static Object e(UGCVideoDetailPlayDao var0, String var1_1, String var2_2, long var3_3, long var5_4, Continuation var7_5) {
        block16: {
            block19: {
                block17: {
                    block18: {
                        block11: {
                            block12: {
                                block13: {
                                    block14: {
                                        block15: {
                                            var8_6 = var0;
                                            var9_7 = var1_1;
                                            var10_8 = var2_2;
                                            var11_9 = var3_3;
                                            var13_10 = var5_4;
                                            var15_11 = var7_5;
                                            var16_12 = var7_5 instanceof UGCVideoDetailPlayDao$insertOrUpdateProgress$1;
                                            if (!var16_12) ** GOTO lbl-1000
                                            var17_13 = var7_5;
                                            var17_13 = (UGCVideoDetailPlayDao$insertOrUpdateProgress$1)var7_5;
                                            var18_14 = var17_13.label;
                                            var19_15 = -1 << -1;
                                            var20_16 = var18_14 & var19_15;
                                            if (var20_16 != 0) {
                                                var17_13.label = var18_14 -= var19_15;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                var17_13 = new UGCVideoDetailPlayDao$insertOrUpdateProgress$1((Continuation)var15_11);
                                            }
                                            var15_11 = var17_13.result;
                                            var21_17 = IntrinsicsKt.f();
                                            var19_15 = var17_13.label;
                                            var20_16 = 4;
                                            var22_18 = 3;
                                            var23_19 = 2;
                                            var24_20 = 1;
                                            if (var19_15 == 0) break block11;
                                            if (var19_15 == var24_20) break block12;
                                            if (var19_15 == var23_19) break block13;
                                            if (var19_15 == var22_18) break block14;
                                            if (var19_15 != var20_16) break block15;
                                            ResultKt.b(var15_11);
                                            break block16;
                                        }
                                        var8_6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var8_6;
                                    }
                                    ResultKt.b(var15_11);
                                    break block17;
                                }
                                var25_21 = var17_13.J$1;
                                var27_23 = var17_13.J$0;
                                var29_25 = (String)var17_13.L$3;
                                var30_27 = (String)var17_13.L$2;
                                var31_29 = (String)var17_13.L$1;
                                var32_31 = (UGCVideoDetailPlayDao)var17_13.L$0;
                                ResultKt.b(var15_11);
                                var33_32 = var15_11;
                                var15_11 = var29_25;
                                var11_9 = var27_23;
                                var10_8 = var30_27;
                                var9_7 = var31_29;
                                var13_10 = var25_21;
lbl52:
                                // 2 sources

                                while (true) {
                                    continue;
                                    break;
                                }
                            }
                            var25_22 = var17_13.J$1;
                            var27_24 = var17_13.J$0;
                            var29_26 = (String)var17_13.L$3;
                            var30_28 = (String)var17_13.L$2;
                            var31_30 = (String)var17_13.L$1;
                            var32_31 = (UGCVideoDetailPlayDao)var17_13.L$0;
                            ResultKt.b(var15_11);
                            var33_33 = var15_11;
                            var15_11 = var29_26;
                            var11_9 = var27_24;
                            var10_8 = var30_28;
                            var9_7 = var31_30;
                            var13_10 = var25_22;
lbl68:
                            // 2 sources

                            while (true) {
                                continue;
                                break;
                            }
                        }
                        ResultKt.b(var15_11);
                        var15_11 = o.a.d();
                        if (var15_11 != null) {
                            var17_13.L$0 = var8_6;
                            var17_13.L$1 = var9_7;
                            var17_13.L$2 = var10_8;
                            var17_13.L$3 = var15_11;
                            var17_13.J$0 = var11_9;
                            var17_13.J$1 = var13_10;
                            var17_13.label = var24_20;
                            var32_31 = var8_6.t(var9_7, var10_8, (String)var15_11, var17_13);
                            if (var32_31 == var21_17) {
                                return var21_17;
                            }
                            var33_33 = var32_31;
                            var32_31 = var8_6;
                            ** continue;
                        }
                        break block18;
                        var8_6 = var33_33;
                        var8_6 = (UGCVideoDetailPlayBean)var33_33;
lbl90:
                        // 2 sources

                        while (true) {
                            continue;
                            break;
                        }
                    }
                    var17_13.L$0 = var8_6;
                    var17_13.L$1 = var9_7;
                    var17_13.L$2 = var10_8;
                    var17_13.L$3 = var15_11;
                    var17_13.J$0 = var11_9;
                    var17_13.J$1 = var13_10;
                    var17_13.label = var23_19;
                    var32_31 = var8_6.q(var9_7, var10_8, var17_13);
                    if (var32_31 == var21_17) {
                        return var21_17;
                    }
                    var33_32 = var32_31;
                    var32_31 = var8_6;
                    ** while (true)
                    var8_6 = var33_32;
                    var8_6 = (UGCVideoDetailPlayBean)var33_32;
                    ** while (true)
                    var34_34 = var9_7;
                    var9_7 = null;
                    if (var8_6 == null) {
                        var35_35 = 7;
                        var36_36 = 0L;
                        var38_37 = -4104;
                        var8_6 = new UGCVideoDetailPlayBean(var34_34, var10_8, var13_10, null, null, null, 0, null, null, null, null, null, var11_9, null, null, null, null, null, false, null, null, null, null, var36_36, null, null, false, false, false, null, null, null, null, null, null, (String)var15_11, var38_37, var35_35, null);
                        var17_13.L$0 = null;
                        var17_13.L$1 = null;
                        var17_13.L$2 = null;
                        var17_13.L$3 = null;
                        var17_13.label = var22_18;
                        if ((var8_6 = var32_31.p((UGCVideoDetailPlayBean)var8_6, var17_13)) == var21_17) {
                            return var21_17;
                        } else {
                            ** GOTO lbl124
                        }
                    }
                    break block19;
                }
                return Unit.a;
            }
            var8_6.setProgress(var13_10);
            var17_13.L$0 = null;
            var17_13.L$1 = null;
            var17_13.L$2 = null;
            var17_13.L$3 = null;
            var17_13.label = var20_16;
            var8_6 = var32_31.v((UGCVideoDetailPlayBean)var8_6, var17_13);
            if (var8_6 == var21_17) {
                return var21_17;
            }
        }
        return Unit.a;
    }
}

