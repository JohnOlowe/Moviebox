/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import ak.o;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.utils.PlayMode;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import my.e;
import my.g;

final class LongVodPlayerView$saveUGCVideoHistory$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LongVodPlayerView this$0;

    LongVodPlayerView$saveUGCVideoHistory$1(LongVodPlayerView longVodPlayerView, Continuation continuation) {
        this.this$0 = longVodPlayerView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LongVodPlayerView longVodPlayerView = this.this$0;
        object = new LongVodPlayerView$saveUGCVideoHistory$1(longVodPlayerView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVodPlayerView$saveUGCVideoHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVodPlayerView$saveUGCVideoHistory$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block31: {
            block32: {
                block29: {
                    block30: {
                        var2_2 = this;
                        var3_3 = IntrinsicsKt.f();
                        var4_4 = this.label;
                        var5_5 = 3;
                        var6_6 = 2;
                        var7_7 = 0L;
                        var9_8 = 1;
                        var10_9 = null;
                        if (var4_4 == 0) break block29;
                        if (var4_4 == var9_8) break block30;
                        if (var4_4 != var6_6 && var4_4 != var5_5) {
                            var11_10 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var11_10;
                        }
                        var11_11 = (String)var2_2.L$1;
                        var12_12 = (String)var2_2.L$0;
                        ResultKt.b(var1_1);
                        break block31;
                    }
                    var11_11 = (String)this.L$1;
                    var13_13 = (String)this.L$0;
                    ResultKt.b(var1_1);
                    var14_14 = var1_1;
                    var15_15 = var11_11;
                    var16_16 = var13_13;
                    break block32;
                }
                ResultKt.b(var1_1);
                var11_11 = LongVodPlayerView.access$getCurBean$p(this.this$0);
                if (var11_11 == null || (var11_11 = var11_11.u()) == null || (var11_11 = var11_11.getUgcVideoId()) == null) {
                    var11_11 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                    if (var11_11 != null && (var11_11 = var11_11.d()) != null) {
                        var11_11 = var11_11.getUgcVideoId();
                    } else {
                        var4_4 = 0;
                        var11_11 = null;
                    }
                    if (var11_11 == null) {
                        return Unit.a;
                    }
                }
                if ((var13_13 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0)) == null || (var13_13 = var13_13.u()) == null || (var13_13 = var13_13.getBelongToCollection()) == null || (var13_13 = var13_13.getCollectionId()) == null) {
                    var13_13 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                    var13_13 = var13_13 != null && (var13_13 = var13_13.d()) != null ? var13_13.getUgcVideoCollectionId() : null;
                }
                if (var13_13 == null) {
                    var13_13 = new StringBuilder();
                    var14_14 = "SINGLE_";
                    var13_13.append((String)var14_14);
                    var13_13.append((String)var11_11);
                    var13_13 = var13_13.toString();
                }
                var14_14 = LongVodPlayerView.access$getUgcVideoDetailPlayDao(var2_2.this$0);
                var2_2.L$0 = var11_11;
                var2_2.L$1 = var13_13;
                var2_2.label = var9_8;
                if ((var14_14 = var14_14.c((String)var13_13, var2_2)) == var3_3) {
                    return var3_3;
                }
                var16_16 = var11_11;
                var15_15 = var13_13;
            }
            var14_14 = (UGCVideoDetailPlayBean)var14_14;
            var11_11 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
            if (var11_11 != null && (var11_11 = var11_11.u()) != null) {
                var4_4 = var11_11.videoUGCPosition();
lbl62:
                // 2 sources

                while (true) {
                    var17_17 = var4_4;
                    break;
                }
            } else {
                var11_11 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                if (var11_11 != null && (var11_11 = var11_11.d()) != null) {
                    var11_11 = var11_11.getUgcVideoPosition();
                } else {
                    var4_4 = 0;
                    var11_11 = null;
                }
                if (var11_11 != null) {
                    var4_4 = var11_11.intValue();
                    ** continue;
                }
                var17_17 = var9_8;
            }
            var11_11 = ", ugcVideoId:";
            if (var14_14 == null) {
                var18_18 = LongVodPlayerView.access$getPlayProgress$p(var2_2.this$0);
                var20_19 = LongVodPlayerView.access$getTotalDuration$p(var2_2.this$0);
                var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                if (var12_12 != null) {
                    var5_5 = var12_12.n();
                    var22_20 = var5_5;
                    var24_21 = var12_12 = Boxing.e(var22_20);
                } else {
                    var24_21 = null;
                }
                var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                if (var12_12 != null && (var12_12 = var12_12.u()) != null && (var12_12 = var12_12.getTitle()) != null) lbl-1000:
                // 2 sources

                {
                    while (true) {
                        var25_22 = var12_12;
                        break;
                    }
                } else {
                    var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                    if (var12_12 != null && (var12_12 = var12_12.d()) != null) {
                        var12_12 = var12_12.getName();
                        ** continue;
                    }
                    var25_22 = null;
                }
                var26_23 = System.currentTimeMillis();
                var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                var28_24 = var12_12 != null ? (var12_12 = var12_12.c()) : null;
                var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                var29_25 = var12_12 != null ? (var12_12 = var12_12.s()) : null;
                var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                var30_26 = var12_12 != null ? (var12_12 = var12_12.b()) : null;
                var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                if (var12_12 != null && (var12_12 = var12_12.u()) != null && (var12_12 = var12_12.getCategory()) != null) lbl-1000:
                // 2 sources

                {
                    while (true) {
                        var31_27 = var12_12;
                        break;
                    }
                } else {
                    var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                    if (var12_12 != null && (var12_12 = var12_12.d()) != null) {
                        var12_12 = var12_12.getUgcVideoType();
                        ** continue;
                    }
                    var31_27 = null;
                }
                var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                var32_28 = var12_12 != null && (var12_12 = var12_12.u()) != null && (var12_12 = var12_12.getCateLev1()) != null ? (var12_12 = var12_12.getId()) : null;
                var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                var33_29 = var12_12 != null && (var12_12 = var12_12.u()) != null && (var12_12 = var12_12.getCateLev2()) != null ? (var12_12 = var12_12.getId()) : null;
                var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                var34_30 = var12_12 != null && (var12_12 = var12_12.u()) != null && (var12_12 = var12_12.getCateLev3()) != null ? (var12_12 = var12_12.getId()) : null;
                var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                var35_31 = var12_12 != null && (var12_12 = var12_12.u()) != null && (var12_12 = var12_12.getCateLev4()) != null ? (var12_12 = var12_12.getId()) : null;
                var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                var36_32 = var12_12 != null ? (var5_5 = (int)var12_12.g()) : 0;
                var37_33 = PlayMode.STREAM.getValue();
                var38_34 = LongVodPlayerView.access$isRewardUnlock$p(var2_2.this$0);
                var12_12 = LongVodPlayerView.access$getCurBean$p(var2_2.this$0);
                if (var12_12 != null) {
                    var10_9 = var12_12.q();
                }
                var39_35 = o.a.d();
                var40_36 = Boxing.e(var20_19);
                var41_37 = Boxing.e(var7_7);
                var42_38 = Boxing.e(var7_7);
                var43_39 = 7;
                var44_40 = 0L;
                var46_41 = -1063116800;
                var47_42 = var12_12;
                var48_44 = var15_15;
                var12_12 = new UGCVideoDetailPlayBean((String)var15_15, (String)var16_16, var18_18, (String)var25_22, (String)var28_24, (String)var29_25, var17_17, (String)var31_27, (Integer)var32_28, (Integer)var33_29, (Integer)var34_30, (Integer)var35_31, var26_23, null, var40_36, (Long)var24_21, (String)var30_26, null, (boolean)var36_32, var37_33, null, null, null, var44_40, var41_37, var42_38, false, var38_34, false, (String)var10_9, null, null, null, null, null, var39_35, var46_41, var43_39, null);
                var49_46 = a.a;
                var10_9 = var2_2.this$0;
                var50_47 = LongVodPlayerView.access$getPlayProgress$p((LongVodPlayerView)var10_9);
                var14_14 = new StringBuilder();
                var52_49 = "saveUGCVideoHistory new,collectionId:";
                var14_14.append(var52_49);
                var14_14.append((String)var15_15);
                var14_14.append((String)var11_11);
                var14_14.append((String)var16_16);
                var14_14.append(" , progress ");
                var14_14.append(var50_47);
                var53_50 = var14_14.toString();
                var54_51 = 4;
                var55_52 = "LongVodPlayerView";
                a$a.f(var49_46, var55_52, var53_50, false, var54_51, null);
                var11_11 = LongVodPlayerView.access$getUgcVideoDetailPlayDao(var2_2.this$0);
                var2_2.L$0 = var16_16;
                var2_2.L$1 = var15_15;
                var2_2.label = var6_6;
                var11_11 = var11_11.n((UGCVideoDetailPlayBean)var12_12, var2_2);
                if (var11_11 == var3_3) {
                    return var3_3;
                }
                var12_12 = var16_16;
                var11_11 = var15_15;
            } else {
                var56_53 = a.a;
                var57_54 = LongVodPlayerView.access$getPlayProgress$p(var2_2.this$0);
                var13_13 = new StringBuilder();
                var14_14 = "saveUGCVideoHistory old,collectionId:";
                var13_13.append((String)var14_14);
                var13_13.append((String)var15_15);
                var13_13.append((String)var11_11);
                var13_13.append((String)var16_16);
                var13_13.append(", progress ");
                var13_13.append(var57_54);
                var48_45 = var13_13.toString();
                var59_55 = 4;
                a$a.f((a$a)var56_53, "LongVodPlayerView", var48_45, false, var59_55, null);
                var11_11 = LongVodPlayerView.access$getUgcVideoDetailPlayDao(var2_2.this$0);
                var50_48 = System.currentTimeMillis();
                var60_56 = LongVodPlayerView.access$getPlayProgress$p(var2_2.this$0);
                var2_2.L$0 = var16_16;
                var2_2.L$1 = var15_15;
                var2_2.label = var5_5;
                var12_12 = var15_15;
                var62_57 = var16_16;
                var56_53 = var16_16;
                var47_43 = var15_15;
                var15_15 = this;
                var11_11 = var11_11.e((String)var12_12, (String)var16_16, var50_48, var60_56, var17_17, this);
                if (var11_11 == var3_3) {
                    return var3_3;
                }
                var12_12 = var16_16;
                var11_11 = var47_43;
            }
        }
        var62_57 = new e(true, false);
        var10_9 = AppScopeVMlProvider.INSTANCE;
        var13_13 = FlowEventBus.class;
        var14_14 = (FlowEventBus)var10_9.getApplicationScopeViewModel((Class)var13_13);
        var52_49 = e.class.getName();
        var16_16 = "getName(...)";
        Intrinsics.g(var52_49, (String)var16_16);
        var14_14.postEvent(var52_49, var62_57, var7_7);
        var60_56 = LongVodPlayerView.access$getPlayProgress$p(var2_2.this$0);
        var62_57 = new g((String)var12_12, (String)var11_11, var60_56);
        var11_11 = (FlowEventBus)var10_9.getApplicationScopeViewModel((Class)var13_13);
        var12_12 = g.class.getName();
        Intrinsics.g(var12_12, (String)var16_16);
        var11_11.postEvent((String)var12_12, var62_57, var7_7);
        return Unit.a;
    }
}

