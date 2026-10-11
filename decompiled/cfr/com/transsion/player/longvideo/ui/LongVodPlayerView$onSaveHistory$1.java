/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.utils.PlayMode;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import go.a;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import my.e;

final class LongVodPlayerView$onSaveHistory$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $bean;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ LongVodPlayerView this$0;

    LongVodPlayerView$onSaveHistory$1(a a9, LongVodPlayerView longVodPlayerView, Continuation continuation) {
        this.$bean = a9;
        this.this$0 = longVodPlayerView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$bean;
        LongVodPlayerView longVodPlayerView = this.this$0;
        object = new LongVodPlayerView$onSaveHistory$1(a9, longVodPlayerView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVodPlayerView$onSaveHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVodPlayerView$onSaveHistory$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block18: {
            block17: {
                block13: {
                    block14: {
                        block15: {
                            block16: {
                                var2_2 = this;
                                var3_3 = IntrinsicsKt.f();
                                var4_4 = this.label;
                                var5_5 = 2;
                                var6_6 = 1;
                                if (var4_4 == 0) break block14;
                                if (var4_4 == var6_6) break block15;
                                if (var4_4 != var5_5) break block16;
                                ResultKt.b(var1_1);
                                break block17;
                            }
                            var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var3_3;
                        }
                        var7_7 = (ArrayList<E>)this.L$2;
                        var8_8 = (a)this.L$1;
                        var9_9 = (LongVodPlayerView)this.L$0;
                        ResultKt.b(var1_1);
                        var10_10 = var1_1;
                        while (true) {
                            break block13;
                            break;
                        }
                    }
                    ResultKt.b(var1_1);
                    var8_8 = this.$bean;
                    if (var8_8 != null) {
                        var9_9 = this.this$0;
                        var7_7 = new ArrayList();
                        var10_10 = ((Iterable)var8_8.a()).iterator();
                        while ((var12_11 = var10_10.hasNext()) != 0) {
                            var13_12 = ((DubsInfo)var10_10.next()).getSubjectId();
                            if (var13_12 == null) continue;
                            var7_7.add(var13_12);
                        }
                        var14_14 = var7_7.isEmpty();
                        if (var14_14) {
                            var10_10 = var8_8.o();
                            var7_7.add(var10_10);
                        }
                        var10_10 = LongVodPlayerView.access$getVideoDetailPlayDao(var9_9);
                        var13_12 = var8_8.o();
                        var15_15 = var8_8.l();
                        var16_16 = var8_8.e();
                        var2_2.L$0 = var9_9;
                        var2_2.L$1 = var8_8;
                        var2_2.L$2 = var7_7;
                        var2_2.label = var6_6;
                        if ((var10_10 = var10_10.l((String)var13_12, var15_15, var16_16, var2_2)) != var3_3) ** continue;
                        return var3_3;
                    }
                    break block18;
                }
                var11_13 = var7_7;
                var10_10 = (VideoDetailPlayBean)var10_10;
                var17_17 = var10_10 != null ? (var4_4 = var10_10.getRewardPlayed()) : 0;
                var18_18 = var10_10 != null ? (var4_4 = var10_10.getRewardFree()) : 0;
                if (var10_10 != null) {
                    var4_4 = var10_10.getRewardUnlock();
                } else {
                    var4_4 = 0;
                    var7_7 = null;
                }
                LongVodPlayerView.access$setRewardUnlock$p(var9_9, (boolean)var4_4);
                var7_7 = LongVodPlayerView.access$getCurPlayStream$p(var9_9);
                if (var7_7 != null) {
                    var19_19 = var8_8.o();
                    var20_20 = var7_7.c();
                    var21_21 = var8_8.e();
                    var22_22 = var8_8.l();
                    var23_23 = LongVodPlayerView.access$getPlayProgress$p(var9_9);
                    var25_24 = LongVodPlayerView.access$getTotalDuration$p(var9_9);
                    var12_11 = var8_8.n();
                    var27_25 = var12_11;
                    var29_26 = var8_8.p();
                    var30_27 = var7_7.h();
                    var31_28 = System.currentTimeMillis();
                    var7_7 = var8_8.c();
                    var33_29 = var8_8.s();
                    var34_30 = var8_8.b();
                    var35_31 = var8_8.r();
                    var36_32 = var8_8.g();
                    var13_12 = PlayMode.STREAM;
                    var37_33 = var13_12.getValue();
                    var38_34 = var10_10 != null && (var13_12 = var10_10.getLastAdStartTimeStamp()) != null ? var13_12.longValue() : 0L;
                    var40_35 = var10_10 != null && (var13_12 = var10_10.getLastAdEndTimeStamp()) != null ? var13_12.longValue() : 0L;
                    var42_36 = LongVodPlayerView.access$isRewardUnlock$p(var9_9);
                    var13_12 = var8_8.q();
                    var6_6 = 0;
                    if (var13_12 != null && (var12_11 = var13_12.length()) != 0) {
                        var8_8 = var8_8.q();
lbl89:
                        // 2 sources

                        while (true) {
                            var43_37 = var8_8;
                            break;
                        }
                    } else {
                        if (var10_10 != null) {
                            var8_8 = var10_10.getOps();
                            ** continue;
                        }
                        var43_37 = null;
                    }
                    var10_10 = Boxing.e(var25_24);
                    var44_38 = Boxing.e(var27_25);
                    var45_39 = Boxing.e(var38_34);
                    var46_40 = Boxing.e(var40_35);
                    var47_41 = 525312;
                    var40_35 = 0L;
                    var13_12 = var8_8;
                    var48_42 = var29_26;
                    var29_26 = var33_29;
                    var33_29 = var10_10;
                    var8_8 = new VideoDetailPlayBean(var19_19, var20_20, var21_21, var22_22, var23_23, var48_42, (String)var7_7, var29_26, var30_27, var31_28, null, (Long)var10_10, var44_38, var34_30, var35_31, var36_32, var37_33, null, null, var40_35, var11_13, var45_39, var46_40, (boolean)var17_17, var42_36, (boolean)var18_18, (String)var43_37, var47_41, null);
                    var7_7 = LongVodPlayerView.access$getSubSelectId$p(var9_9);
                    if (var7_7 != null) {
                        var7_7 = LongVodPlayerView.access$getSubSelectId$p(var9_9);
                        var8_8.setSubtitleSelectId((String)var7_7);
                    }
                    var7_7 = LongVodPlayerView.access$getVideoDetailPlayDao(var9_9);
                    var2_2.L$0 = null;
                    var2_2.L$1 = null;
                    var2_2.L$2 = null;
                    var2_2.label = var5_5;
                    if ((var7_7 = var7_7.p((VideoDetailPlayBean)var8_8, var2_2)) == var3_3) {
                        return var3_3;
                    } else {
                        ** GOTO lbl119
                    }
                }
                break block18;
            }
            var4_4 = 1;
            var3_3 = new e((boolean)var4_4, false);
            var7_7 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            var49_43 = e.class.getName();
            var50_44 = "getName(...)";
            Intrinsics.g(var49_43, var50_44);
            var27_25 = 0L;
            var7_7.postEvent(var49_43, var3_3, var27_25);
        }
        return Unit.a;
    }
}

