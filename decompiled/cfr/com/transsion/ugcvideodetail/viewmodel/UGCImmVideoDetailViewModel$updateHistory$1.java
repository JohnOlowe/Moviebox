/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import ak.o;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import my.e;
import my.g;

final class UGCImmVideoDetailViewModel$updateHistory$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ UGCImmVideo $data;
    final /* synthetic */ long $playProgress;
    final /* synthetic */ long $totalDuration;
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$updateHistory$1(UGCImmVideo uGCImmVideo, long l8, long l9, UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, Continuation continuation) {
        this.$data = uGCImmVideo;
        this.$totalDuration = l8;
        this.$playProgress = l9;
        this.this$0 = uGCImmVideoDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideo uGCImmVideo = this.$data;
        long l8 = this.$totalDuration;
        long l9 = this.$playProgress;
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        object = new UGCImmVideoDetailViewModel$updateHistory$1(uGCImmVideo, l8, l9, uGCImmVideoDetailViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$updateHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$updateHistory$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block32: {
            block30: {
                block31: {
                    block25: {
                        block26: {
                            block28: {
                                block29: {
                                    block27: {
                                        var2_2 = this;
                                        var3_3 = IntrinsicsKt.f();
                                        var4_4 = this.label;
                                        var5_5 = 1000L;
                                        var7_6 = 4;
                                        var8_7 = 3;
                                        var9_8 = 2;
                                        var10_9 = ", progress ";
                                        var11_10 = ", ugcVideoId:";
                                        var12_11 = 1;
                                        if (var4_4 == 0) break block25;
                                        if (var4_4 == var12_11) break block26;
                                        if (var4_4 == var9_8) break block27;
                                        if (var4_4 == var8_7) break block28;
                                        if (var4_4 != var7_6) break block29;
                                    }
                                    var13_12 = var2_2.J$0;
                                    var15_13 = (String)var2_2.L$1;
                                    var16_14 = (String)var2_2.L$0;
                                    ResultKt.b(var1_1);
                                    break block30;
                                }
                                var17_15 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var17_15;
                            }
                            var13_12 = this.J$1;
                            var18_17 = this.I$0;
                            var19_18 = this.J$0;
                            var10_9 = (String)this.L$1;
                            var11_10 = (String)this.L$0;
                            ResultKt.b(var1_1);
                            var21_19 = var3_3;
                            ** GOTO lbl200
                        }
                        var22_20 = this.J$1;
                        var19_18 = this.J$0;
                        var17_16 = (String)this.L$2;
                        var21_19 = (String)this.L$1;
                        var24_21 = (UGCVideo)this.L$0;
                        ResultKt.b(var1_1);
                        var25_22 = var1_1;
                        var26_23 = var17_16;
                        var27_24 = var21_19;
                        break block31;
                    }
                    ResultKt.b(var1_1);
                    var17_16 = this.$data;
                    if (var17_16 == null || (var24_21 = var17_16.getUgcVideo()) == null) break block32;
                    var17_16 = var24_21.getUgcVideoId();
                    if (var17_16 == null) {
                        return Unit.a;
                    }
                    var19_18 = this.$totalDuration;
                    cfr_temp_0 = var19_18 - var5_5;
                    var28_25 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                    if (var28_25 < 0) {
                        var16_14 = this.$data.getPlayInfo();
                        var29_26 = var16_14 != null && (var16_14 = var16_14.getResources()) != null && (var16_14 = (UGCVideoPlayStream)CollectionsKt.k0((List)var16_14)) != null && (var16_14 = var16_14.getDuration()) != null && (var16_14 = StringsKt.x((String)var16_14)) != null ? var16_14.longValue() : 0L;
                        var8_7 = 1000;
                        var19_18 = (long)var8_7 * var29_26;
                    }
                    if ((var31_27 = (cfr_temp_1 = (var22_20 = var2_2.$playProgress) - var19_18) == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1)) > 0) {
                        var22_20 = var19_18;
                    }
                    if ((var21_19 = var24_21.getBelongToCollection()) != null) {
                        var21_19 = var21_19.getCollectionId();
                    } else {
                        var31_27 = 0;
                        var21_19 = null;
                    }
                    if (var21_19 == null) {
                        var21_19 = new StringBuilder();
                        var26_23 = "SINGLE_";
                        var21_19.append((String)var26_23);
                        var21_19.append((String)var17_16);
                        var21_19 = var21_19.toString();
                    }
                    var32_28 = a.a;
                    var5_5 = var2_2.$totalDuration;
                    var26_23 = new StringBuilder();
                    var26_23.append("imm saveUGCVideoHistory -------- collectionId:");
                    var26_23.append((String)var21_19);
                    var26_23.append((String)var11_10);
                    var26_23.append((String)var17_16);
                    var26_23.append((String)var10_9);
                    var26_23.append(var22_20);
                    var27_24 = "\uff0c totalDuration\uff1a";
                    var26_23.append((String)var27_24);
                    var26_23.append(var5_5);
                    var33_29 = var26_23.toString();
                    var34_30 = 4;
                    var35_31 = "UGCImmVideoDetailViewModel";
                    a$a.f((a$a)var32_28, var35_31, var33_29, false, var34_30, null);
                    var25_22 = var2_2.this$0.K();
                    var2_2.L$0 = var24_21;
                    var2_2.L$1 = var17_16;
                    var2_2.L$2 = var21_19;
                    var2_2.J$0 = var19_18;
                    var2_2.J$1 = var22_20;
                    var2_2.label = var12_11;
                    var25_22 = var25_22.c((String)var21_19, var2_2);
                    if (var25_22 == var3_3) {
                        return var3_3;
                    }
                    var27_24 = var17_16;
                    var26_23 = var21_19;
                }
                var25_22 = (UGCVideoDetailPlayBean)var25_22;
                var17_16 = a.a;
                if (var25_22 == null) {
                    var18_17 = var12_11;
                } else {
                    var18_17 = 0;
                    var15_13 = null;
                }
                var21_19 = new StringBuilder();
                var36_32 = "imm saveUGCVideoHistory2 -------- ";
                var21_19.append(var36_32);
                var21_19.append((boolean)var18_17);
                var33_29 = var21_19.toString();
                var34_30 = 4;
                var35_31 = "UGCImmVideoDetailViewModel";
                var32_28 = var17_16;
                a$a.f((a$a)var17_16, var35_31, var33_29, false, var34_30, null);
                var12_11 = var24_21.videoUGCPosition();
                if (var25_22 != null) {
                    var15_13 = var25_22.getUgcVideoId();
                } else {
                    var18_17 = 0;
                    var15_13 = null;
                }
                var21_19 = var2_2.$data.getUgcVideo();
                if (var21_19 != null) {
                    var21_19 = var21_19.getUgcVideoId();
                } else {
                    var31_27 = 0;
                    var21_19 = null;
                }
                var18_17 = (int)Intrinsics.c(var15_13, var21_19);
                if (var25_22 != null && var18_17 != 0) {
                    var37_33 = var3_3;
                    var38_34 = System.currentTimeMillis();
                    var15_13 = new StringBuilder();
                    var21_19 = "saveUGCVideoHistory old,collectionId:";
                    var15_13.append((String)var21_19);
                    var15_13.append((String)var26_23);
                    var15_13.append((String)var11_10);
                    var15_13.append((String)var27_24);
                    var15_13.append((String)var10_9);
                    var15_13.append(var22_20);
                    var10_9 = ", timeStamp:";
                    var15_13.append((String)var10_9);
                    var15_13.append(var38_34);
                    var33_29 = var15_13.toString();
                    var34_30 = 4;
                    var35_31 = "UGCImmVideoDetailViewModel";
                    var32_28 = var17_16;
                    a$a.f((a$a)var17_16, var35_31, var33_29, false, var34_30, null);
                    var17_16 = var25_22.getTotalDuration();
                    if (var17_16 != null) {
                        var13_12 = var17_16.longValue();
lbl173:
                        // 2 sources

                        while (true) {
                            continue;
                            break;
                        }
                    }
                    var13_12 = 0L;
                    ** continue;
                    var40_35 = 1000L;
                    var4_4 = var13_12 == var40_35 ? 0 : (var13_12 < var40_35 ? -1 : 1);
                    if (var4_4 < 0) {
                        var17_16 = var2_2.this$0.K();
                        var2_2.L$0 = var27_24;
                        var2_2.L$1 = var26_23;
                        var2_2.L$2 = null;
                        var2_2.J$0 = var22_20;
                        var2_2.I$0 = var12_11;
                        var2_2.J$1 = var38_34;
                        var2_2.label = var42_36 = 3;
                        var25_22 = var26_23;
                        var15_13 = var27_24;
                        var10_9 = this;
                        var17_16 = var17_16.h((String)var26_23, (String)var27_24, var19_18, this);
                        var21_19 = var37_33;
                        if (var17_16 == var37_33) {
                            return var37_33;
                        }
                        var10_9 = var26_23;
                        var11_10 = var27_24;
                        var13_12 = var38_34;
                        var18_17 = var12_11;
                        var19_18 = var22_20;
lbl200:
                        // 2 sources

                        var22_20 = var19_18;
                        var3_3 = var10_9;
                        var24_21 = var11_10;
                        var19_18 = var13_12;
                        var43_37 = var18_17;
                    } else {
                        var21_19 = var37_33;
                        var19_18 = var38_34;
                        var43_37 = var12_11;
                        var3_3 = var26_23;
                        var24_21 = var27_24;
                    }
                    var17_16 = var2_2.this$0.K();
                    var2_2.L$0 = var24_21;
                    var2_2.L$1 = var3_3;
                    var2_2.L$2 = null;
                    var2_2.J$0 = var22_20;
                    var2_2.label = var42_36 = 4;
                    var25_22 = var3_3;
                    var15_13 = var24_21;
                    var27_24 = this;
                    var17_16 = var17_16.e((String)var3_3, (String)var24_21, var19_18, var22_20, var43_37, this);
                    if (var17_16 == var21_19) {
                        return var21_19;
                    }
                    var15_13 = var3_3;
                    var16_14 = var24_21;
lbl225:
                    // 2 sources

                    while (true) {
                        var13_12 = var22_20;
                        break;
                    }
                } else {
                    var21_19 = var3_3;
                    var44_39 = var24_21.getTitle();
                    var45_40 = System.currentTimeMillis();
                    var25_22 = var24_21.getCover();
                    var47_41 = var25_22 != null ? (var25_22 = var25_22.getUrl()) : null;
                    var25_22 = var24_21.getCover();
                    var48_42 = var25_22 != null ? (var25_22 = var25_22.getThumbnail()) : null;
                    var25_22 = var24_21.getCover();
                    var49_43 = var25_22 != null ? (var25_22 = var25_22.getAverageHueLight()) : null;
                    var50_44 = var24_21.getCategory();
                    var51_45 = var24_21.getOps();
                    var25_22 = var24_21.getCreator();
                    var52_46 = var25_22 != null ? (var25_22 = var25_22.getUid()) : null;
                    var25_22 = var24_21.getCreator();
                    var53_47 = var25_22 != null ? (var25_22 = var25_22.getNickname()) : null;
                    var25_22 = var24_21.getCreator();
                    var54_48 = var25_22 != null ? (var25_22 = var25_22.getAvatar()) : null;
                    var55_49 = var24_21.getDescription();
                    var56_50 = var24_21.getVideoStyle();
                    var57_51 = o.a.d();
                    var58_52 = Boxing.e(var19_18);
                    var59_53 = 0L;
                    var61_54 = Boxing.e(var59_53);
                    var62_55 = Boxing.e(var59_53);
                    var15_13 = var21_19;
                    var63_56 = 0L;
                    var65_57 = true;
                    var66_58 = 11448064;
                    var25_22 = new UGCVideoDetailPlayBean((String)var26_23, (String)var27_24, var22_20, var44_39, (String)var47_41, (String)var48_42, var12_11, var50_44, null, null, null, null, var45_40, null, var58_52, null, (String)var49_43, null, false, null, null, null, null, var63_56, var61_54, var62_55, false, var65_57, false, var51_45, (String)var52_46, (String)var53_47, (String)var54_48, var55_49, var56_50, var57_51, var66_58, 0, null);
                    var16_14 = new StringBuilder();
                    var67_38 = "saveUGCVideoHistory new,collectionId:";
                    var16_14.append((String)var67_38);
                    var16_14.append((String)var26_23);
                    var16_14.append((String)var11_10);
                    var16_14.append((String)var27_24);
                    var16_14.append((String)var10_9);
                    var16_14.append(var22_20);
                    var33_29 = var16_14.toString();
                    var34_30 = 4;
                    var35_31 = "UGCImmVideoDetailViewModel";
                    var32_28 = var17_16;
                    a$a.f((a$a)var17_16, var35_31, var33_29, false, var34_30, null);
                    var17_16 = var2_2.this$0.K();
                    var2_2.L$0 = var27_24;
                    var2_2.L$1 = var26_23;
                    var16_14 = null;
                    var2_2.L$2 = null;
                    var2_2.J$0 = var22_20;
                    var2_2.label = var8_7 = 2;
                    var17_16 = var17_16.n((UGCVideoDetailPlayBean)var25_22, var2_2);
                    if (var17_16 == var21_19) {
                        return var21_19;
                    }
                    var15_13 = var26_23;
                    var16_14 = var27_24;
                    ** continue;
                }
            }
            var67_38 = new e(true, false);
            var10_9 = AppScopeVMlProvider.INSTANCE;
            var26_23 = FlowEventBus.class;
            var11_10 = (FlowEventBus)var10_9.getApplicationScopeViewModel((Class)var26_23);
            var27_24 = e.class.getName();
            var3_3 = "getName(...)";
            Intrinsics.g(var27_24, (String)var3_3);
            var68_59 = 0L;
            var11_10.postEvent((String)var27_24, var67_38, var68_59);
            var67_38 = new g((String)var16_14, (String)var15_13, var13_12);
            var17_16 = (FlowEventBus)var10_9.getApplicationScopeViewModel((Class)var26_23);
            var25_22 = g.class.getName();
            Intrinsics.g(var25_22, (String)var3_3);
            var17_16.postEvent((String)var25_22, var67_38, var68_59);
            return Unit.a;
        }
        return Unit.a;
    }
}

