/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayDao$getHistory$1;
import com.transsion.baselib.db.video.VideoDetailPlayDao$insertOrUpdate$1;
import com.transsion.baselib.db.video.VideoDetailPlayDao$insertOrUpdateProgress$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

public abstract class VideoDetailPlayDao$DefaultImpls {
    /*
     * Unable to fully structure code
     */
    public static Object a(VideoDetailPlayDao var0, String var1_1, Continuation var2_2) {
        block14: {
            block17: {
                block18: {
                    block15: {
                        block16: {
                            block10: {
                                block11: {
                                    block12: {
                                        block13: {
                                            var3_3 = var0;
                                            var4_4 = var1_1;
                                            var5_5 = var2_2;
                                            var6_6 = var2_2 instanceof VideoDetailPlayDao$getHistory$1;
                                            if (!var6_6) ** GOTO lbl-1000
                                            var7_7 = var2_2;
                                            var7_7 = (VideoDetailPlayDao$getHistory$1)var2_2;
                                            var8_8 = var7_7.label;
                                            var9_9 = -1 << -1;
                                            var10_10 = var8_8 & var9_9;
                                            if (var10_10 != 0) {
                                                var7_7.label = var8_8 -= var9_9;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                var7_7 = new VideoDetailPlayDao$getHistory$1((Continuation)var5_5);
                                            }
                                            var5_5 = var7_7.result;
                                            var11_11 = IntrinsicsKt.f();
                                            var9_9 = var7_7.label;
                                            var10_10 = 3;
                                            var12_12 = 2;
                                            var13_13 = 1;
                                            if (var9_9 == 0) break block10;
                                            if (var9_9 == var13_13) break block11;
                                            if (var9_9 == var12_12) break block12;
                                            if (var9_9 != var10_10) break block13;
                                            ResultKt.b(var5_5);
                                            break block14;
                                        }
                                        var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var3_3;
                                    }
                                    var3_3 = (VideoDetailPlayBean)var7_7.L$1;
                                    var4_4 = (String)var7_7.L$0;
                                    ResultKt.b(var5_5);
                                    var14_14 = var5_5;
                                    var5_5 = var4_4;
                                    var4_4 = var14_14;
                                    break block15;
                                }
                                var3_3 = (String)var7_7.L$1;
                                var4_4 = (VideoDetailPlayDao)var7_7.L$0;
                                ResultKt.b(var5_5);
                                var14_15 = var4_4;
                                var4_4 = var3_3;
                                var3_3 = var14_15;
                                break block16;
                            }
                            ResultKt.b(var5_5);
                            var7_7.L$0 = var3_3;
                            var7_7.L$1 = var4_4;
                            var7_7.label = var13_13;
                            var5_5 = var3_3.n((String)var4_4, (Continuation)var7_7);
                            if (var5_5 == var11_11) {
                                return var11_11;
                            }
                        }
                        var5_5 = (VideoDetailPlayBean)var5_5;
                        if (var5_5 == null) break block17;
                        var15_16 = var5_5.getSubjectId();
                        var9_9 = (int)Intrinsics.c(var15_16, var4_4);
                        if (var9_9 != 0) break block18;
                        var7_7.L$0 = var4_4;
                        var7_7.L$1 = var5_5;
                        var7_7.label = var12_12;
                        if ((var3_3 = var3_3.e((String)var4_4, (Continuation)var7_7)) == var11_11) {
                            return var11_11;
                        }
                        var14_15 = var4_4;
                        var4_4 = var3_3;
                        var3_3 = var5_5;
                        var5_5 = var14_15;
                    }
                    var4_4 = (VideoDetailPlayBean)var4_4;
                    if (var4_4 == null) {
                        var4_4 = var16_17;
                        var7_7 = var3_3.getId();
                        var8_8 = var3_3.getEp();
                        var9_9 = var3_3.getSe();
                        var17_18 = var3_3.getProgress();
                        var19_19 = var3_3.getTitle();
                        var20_20 = var3_3.getCoverUrl();
                        var21_21 = var3_3.getThumbnail();
                        var22_22 = var3_3.getVideoUrl();
                        var23_23 = var3_3.getTimeStamp();
                        var25_24 = var3_3.getSubtitleSelectId();
                        var26_25 = var3_3.getTotalDuration();
                        var27_26 = var3_3.getSubjectDurationSeconds();
                        var28_27 = var3_3.getAverageHueLight();
                        var29_28 = var3_3.getSubjectType();
                        var30_29 = var3_3.getHasDelete();
                        var31_30 = var3_3.getPlayMode();
                        var32_31 = var3_3.getDownloadUrl();
                        var33_32 = var3_3.getDownloadFilePath();
                        var34_33 = var3_3.getDownloadSize();
                        var36_34 = var3_3.getDubs();
                        var37_35 = 0x7E00000;
                        var16_17 = new VideoDetailPlayBean((String)var5_5, (String)var7_7, var8_8, var9_9, var17_18, var19_19, var20_20, var21_21, var22_22, var23_23, var25_24, var26_25, var27_26, var28_27, var29_28, var30_29, var31_30, var32_31, var33_32, var34_33, var36_34, null, null, false, false, false, null, var37_35, null);
                        var5_5 = var16_17;
                    } else {
                        var38_36 = var3_3.getProgress();
                        var4_4.setProgress(var38_36);
                        var5_5 = var4_4;
                    }
                }
                return var5_5;
            }
            var7_7.L$0 = null;
            var7_7.L$1 = null;
            var7_7.label = var10_10;
            var5_5 = var3_3.e((String)var4_4, (Continuation)var7_7);
            if (var5_5 == var11_11) {
                return var11_11;
            }
        }
        return var5_5;
    }

    /*
     * Unable to fully structure code
     */
    public static Object b(VideoDetailPlayDao var0, VideoDetailPlayBean var1_1, Continuation var2_2) {
        block10: {
            block13: {
                block11: {
                    block12: {
                        block6: {
                            block7: {
                                block8: {
                                    block9: {
                                        var3_3 = var2_2 instanceof VideoDetailPlayDao$insertOrUpdate$1;
                                        if (!var3_3) ** GOTO lbl-1000
                                        var4_4 = var2_2;
                                        var4_4 = (VideoDetailPlayDao$insertOrUpdate$1)var2_2;
                                        var5_5 = var4_4.label;
                                        var6_6 = -1 << -1;
                                        var7_7 = var5_5 & var6_6;
                                        if (var7_7 != 0) {
                                            var4_4.label = var5_5 -= var6_6;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var4_4 = new VideoDetailPlayDao$insertOrUpdate$1((Continuation)var2_2);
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
                            var1_1 = (VideoDetailPlayBean)var0;
                            var0 = (VideoDetailPlayDao)var4_4.L$0;
                            ResultKt.b(var2_2);
                            break block12;
                        }
                        ResultKt.b(var2_2);
                        var2_2 = var1_1.getSubjectId();
                        var6_6 = var1_1.getSe();
                        var11_11 = var1_1.getEp();
                        var4_4.L$0 = var0;
                        var4_4.L$1 = var1_1;
                        var4_4.label = var10_10;
                        var2_2 = var0.m((String)var2_2, var6_6, var11_11, var4_4);
                        if (var2_2 == var8_8) {
                            return var8_8;
                        }
                    }
                    var6_6 = 0;
                    if (var2_2 == null) {
                        var4_4.L$0 = null;
                        var4_4.L$1 = null;
                        var4_4.label = var9_9;
                        if ((var0 = var0.o((VideoDetailPlayBean)var1_1, var4_4)) == var8_8) {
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
            if ((var0 = var0.k((VideoDetailPlayBean)var1_1, var4_4)) == var8_8) {
                return var8_8;
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    public static Object c(VideoDetailPlayDao var0, String var1_1, int var2_2, int var3_3, long var4_4, long var6_5, Continuation var8_6) {
        block18: {
            block19: {
                block23: {
                    block20: {
                        block21: {
                            block22: {
                                block12: {
                                    block13: {
                                        block14: {
                                            block15: {
                                                block16: {
                                                    block17: {
                                                        var9_7 = var0;
                                                        var10_8 = var1_1;
                                                        var11_9 = var2_2;
                                                        var12_10 = var3_3;
                                                        var13_11 = var8_6;
                                                        var14_12 = var8_6 instanceof VideoDetailPlayDao$insertOrUpdateProgress$1;
                                                        if (!var14_12) ** GOTO lbl-1000
                                                        var15_13 = var8_6;
                                                        var15_13 = (VideoDetailPlayDao$insertOrUpdateProgress$1)var8_6;
                                                        var16_14 = var15_13.label;
                                                        var17_15 = -1 << -1;
                                                        var18_16 = var16_14 & var17_15;
                                                        if (var18_16 != 0) {
                                                            var15_13.label = var16_14 -= var17_15;
                                                        } else lbl-1000:
                                                        // 2 sources

                                                        {
                                                            var15_13 = new VideoDetailPlayDao$insertOrUpdateProgress$1((Continuation)var13_11);
                                                        }
                                                        var13_11 = var15_13.result;
                                                        var19_17 = IntrinsicsKt.f();
                                                        var17_15 = var15_13.label;
                                                        var18_16 = 5;
                                                        var20_18 = 4;
                                                        var21_19 = 3;
                                                        var22_20 = 2;
                                                        var23_21 = 1;
                                                        if (var17_15 == 0) break block12;
                                                        if (var17_15 == var23_21) break block13;
                                                        if (var17_15 == var22_20) break block14;
                                                        if (var17_15 == var21_19) break block15;
                                                        if (var17_15 == var20_18) break block16;
                                                        if (var17_15 != var18_16) break block17;
                                                        ResultKt.b(var13_11);
                                                        break block18;
                                                    }
                                                    var9_7 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    throw var9_7;
                                                }
                                                var24_22 = var15_13.J$0;
                                                var26_24 = (VideoDetailPlayDao)var15_13.L$0;
                                                ResultKt.b(var13_11);
                                                var27_25 = var13_11;
                                                break block19;
                                            }
                                            ResultKt.b(var13_11);
                                            break block20;
                                        }
                                        var24_23 = var15_13.J$1;
                                        var28_26 = var15_13.J$0;
                                        var17_15 = var15_13.I$1;
                                        var18_16 = var15_13.I$0;
                                        var30_28 = (String)var15_13.L$1;
                                        var31_29 = (VideoDetailPlayDao)var15_13.L$0;
                                        ResultKt.b(var13_11);
                                        var32_30 = var24_23;
                                        var34_31 = var28_26;
                                        var36_32 = var17_15;
                                        var37_33 = var18_16;
                                        var38_34 = var30_28;
                                        break block21;
                                    }
                                    var24_22 = var15_13.J$1;
                                    var28_27 = var15_13.J$0;
                                    var17_15 = var15_13.I$1;
                                    var23_21 = var15_13.I$0;
                                    var39_35 = (String)var15_13.L$1;
                                    var40_36 = (VideoDetailPlayDao)var15_13.L$0;
                                    ResultKt.b(var13_11);
                                    var41_37 = var24_22;
                                    var9_7 = var13_11;
                                    break block22;
                                }
                                ResultKt.b(var13_11);
                                var15_13.L$0 = var9_7;
                                var15_13.L$1 = var10_8;
                                var15_13.I$0 = var11_9;
                                var15_13.I$1 = var12_10;
                                var15_13.J$0 = var4_4;
                                var41_37 = var6_5;
                                var15_13.J$1 = var6_5;
                                var15_13.label = var23_21;
                                var43_38 = var9_7.m(var10_8, var11_9, var12_10, var15_13);
                                if (var43_38 == var19_17) {
                                    return var19_17;
                                }
                                var23_21 = var11_9;
                                var40_36 = var9_7;
                                var39_35 = var10_8;
                                var9_7 = var43_38;
                                var17_15 = var12_10;
                                var28_27 = var4_4;
                            }
                            if (var9_7 != null) break block23;
                            var15_13.L$0 = var40_36;
                            var15_13.L$1 = var39_35;
                            var15_13.I$0 = var23_21;
                            var15_13.I$1 = var17_15;
                            var15_13.J$0 = var28_27;
                            var15_13.J$1 = var41_37;
                            var15_13.label = var22_20;
                            var13_11 = var40_36.c(var39_35, var15_13);
                            if (var13_11 == var19_17) {
                                return var19_17;
                            }
                            var34_31 = var28_27;
                            var36_32 = var17_15;
                            var32_30 = var41_37;
                            var37_33 = var23_21;
                            var38_34 = var39_35;
                            var31_29 = var40_36;
                        }
                        var13_11 = (VideoDetailPlayBean)var13_11;
                        if (var13_11 != null) {
                            var38_34 = var13_11.getSubjectId();
                            var44_39 = var13_11.getId();
                            var45_41 = 134217184;
                            var46_43 = 0L;
                            var9_7 = new VideoDetailPlayBean(var38_34, var44_39, var36_32, var37_33, var32_30, null, null, null, null, var34_31, null, null, null, null, null, false, null, null, null, var46_43, null, null, null, false, false, false, null, var45_41, null);
                        } else {
                            var45_42 = 134217184;
                            var44_40 = "";
                            var46_44 = 0L;
                            var9_7 = new VideoDetailPlayBean(var38_34, var44_40, var36_32, var37_33, var32_30, null, null, null, null, var34_31, null, null, null, null, null, false, null, null, null, var46_44, null, null, null, false, false, false, null, var45_42, null);
                        }
                        var15_13.L$0 = null;
                        var15_13.L$1 = null;
                        var15_13.label = var21_19;
                        var9_7 = var31_29.o((VideoDetailPlayBean)var9_7, var15_13);
                        if (var9_7 == var19_17) {
                            return var19_17;
                        }
                    }
                    return Unit.a;
                }
                var15_13.L$0 = var40_36;
                var15_13.L$1 = null;
                var15_13.J$0 = var41_37;
                var15_13.label = var48_45 = 4;
                var9_7 = var40_36.l(var39_35, var23_21, var17_15, var15_13);
                if (var9_7 == var19_17) {
                    return var19_17;
                }
                var27_25 = var9_7;
                var24_22 = var41_37;
                var26_24 = var40_36;
            }
            var27_25 = (VideoDetailPlayBean)var27_25;
            if (var27_25 != null) {
                var27_25.setProgress(var24_22);
                var15_13.L$0 = null;
                var15_13.label = var48_45 = 5;
                var9_7 = var26_24.k((VideoDetailPlayBean)var27_25, var15_13);
                if (var9_7 == var19_17) {
                    return var19_17;
                }
            }
        }
        return Unit.a;
    }
}

