/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1$invokeSuspend$$inlined$sortByDescending$1;
import com.transsnet.downloader.viewmodel.a0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isRefreshAll;
    final /* synthetic */ boolean $isWhole;
    Object L$0;
    int label;
    final /* synthetic */ HistoricalPlayRecordViewModel this$0;

    HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1(boolean bl, HistoricalPlayRecordViewModel historicalPlayRecordViewModel, boolean bl2, Continuation continuation) {
        this.$isRefreshAll = bl;
        this.this$0 = historicalPlayRecordViewModel;
        this.$isWhole = bl2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isRefreshAll;
        HistoricalPlayRecordViewModel historicalPlayRecordViewModel = this.this$0;
        boolean bl2 = this.$isWhole;
        object = new HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1(bl, historicalPlayRecordViewModel, bl2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block21: {
            block18: {
                block20: {
                    block19: {
                        block13: {
                            block14: {
                                block15: {
                                    block16: {
                                        block17: {
                                            var2_2 = this;
                                            var3_3 = IntrinsicsKt.f();
                                            var4_4 = this.label;
                                            var5_5 = 4 != 0;
                                            var6_6 = 3 != 0;
                                            var7_7 = 2 != 0;
                                            var8_8 = true;
                                            if (!var4_4) break block13;
                                            if (var4_4 == var8_8) break block14;
                                            if (var4_4 == var7_7) break block15;
                                            if (var4_4 == var6_6) break block16;
                                            if (var4_4 != var5_5) break block17;
                                            var3_3 = (List)this.L$0;
                                            ResultKt.b(var1_1);
                                            var9_9 = var1_1;
                                            ** GOTO lbl107
                                        }
                                        var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var3_3;
                                    }
                                    var3_3 = (List)this.L$0;
                                    ResultKt.b(var1_1);
                                    var9_9 = var1_1;
                                    ** GOTO lbl94
                                }
                                var10_10 = (List)this.L$0;
                                ResultKt.b(var1_1);
                                var11_11 = var1_1;
                                break block18;
                            }
                            var10_10 = (List)this.L$0;
                            ResultKt.b(var1_1);
                            var11_11 = var1_1;
                            break block19;
                        }
                        ResultKt.b(var1_1);
                        var10_10 = new ArrayList();
                        var12_12 = this.$isRefreshAll;
                        if (var12_12 != 0) {
                            var11_11 = HistoricalPlayRecordViewModel.w(this.this$0);
                            var13_13 = this.this$0;
                            var12_12 = var13_13.M();
                            this.L$0 = var10_10;
                            this.label = var8_8;
                            if ((var11_11 = var11_11.d(0, var12_12, this)) == var3_3) {
                                return var3_3;
                            } else {
                                ** GOTO lbl48
                            }
                        }
                        break block20;
                    }
                    var11_11 = (List)var11_11;
                    break block21;
                }
                var13_13 = HistoricalPlayRecordViewModel.w(this.this$0);
                var14_14 = this.this$0;
                var15_15 = var14_14.M();
                var16_16 = this.this$0;
                var17_17 = HistoricalPlayRecordViewModel.r((HistoricalPlayRecordViewModel)var16_16);
                this.L$0 = var10_10;
                this.label = var7_7;
                var11_11 = var13_13.d(var15_15, var17_17, this);
                if (var11_11 == var3_3) {
                    return var3_3;
                }
            }
            var11_11 = (List)var11_11;
        }
        if (var11_11 != null) {
            var11_11 = ((Iterable)var11_11).iterator();
            while ((var12_12 = (int)var11_11.hasNext()) != 0) {
                var18_18 = var13_13 = var11_11.next();
                var18_18 = (VideoDetailPlayBean)var13_13;
                var17_17 = (var13_13 = var18_18.getSubjectType()) != null && (var12_12 = var13_13.intValue()) == (var15_15 = 6) ? var15_15 : (var12_12 = 7);
                var19_19 = var18_18.getTimeStamp();
                var21_20 = Boxing.e(var19_19);
                var22_21 = var18_18.getTimeStamp();
                var24_22 = TimeUtilKt.m(var22_21);
                var14_14 = a0.a;
                var25_23 = var18_18.getTimeStamp();
                var27_24 = var14_14.z(var25_23);
                var28_25 = 320;
                var29_26 = 0;
                var14_14 = var13_13;
                var13_13 = new HistoricalPlayRecordBean(var17_17, (Long)var21_20, var24_22, var27_24, null, null, null, (VideoDetailPlayBean)var18_18, null, var28_25, null);
                var10_10.add(var13_13);
            }
        }
        if (var7_7 = (boolean)var2_2.$isRefreshAll) {
            var9_9 = HistoricalPlayRecordViewModel.v(var2_2.this$0);
            var11_11 = var2_2.this$0;
            var7_7 = var11_11.M();
            var2_2.L$0 = var10_10;
            var2_2.label = var6_6;
            if ((var9_9 = var9_9.d(0, (int)var7_7, var2_2)) == var3_3) {
                return var3_3;
            }
            var3_3 = var10_10;
lbl94:
            // 2 sources

            var9_9 = (List)var9_9;
        } else {
            var30_27 = HistoricalPlayRecordViewModel.v(var2_2.this$0);
            var11_11 = var2_2.this$0;
            var7_7 = var11_11.M();
            var13_13 = var2_2.this$0;
            var12_12 = HistoricalPlayRecordViewModel.r((HistoricalPlayRecordViewModel)var13_13);
            var2_2.L$0 = var10_10;
            var2_2.label = var5_5;
            var9_9 = var30_27.d((int)var7_7, var12_12, var2_2);
            if (var9_9 == var3_3) {
                return var3_3;
            }
            var3_3 = var10_10;
lbl107:
            // 2 sources

            var9_9 = (List)var9_9;
        }
        if (var9_9 != null) {
            var9_9 = (Iterable)var9_9;
            var10_10 = var9_9.iterator();
            while (var5_5 = (boolean)var10_10.hasNext()) {
                var18_18 = var9_9 = var10_10.next();
                var18_18 = (UGCVideoDetailPlayBean)var9_9;
                var16_16 = Boxing.e(var18_18.getTimeStamp());
                var31_28 = var18_18.getTimeStamp();
                var21_20 = TimeUtilKt.m(var31_28);
                var30_27 = a0.a;
                var33_29 = var18_18.getTimeStamp();
                var24_22 = var30_27.z(var33_29);
                var29_26 = 192;
                var28_25 = 0;
                var15_15 = 7;
                var27_24 = null;
                var13_13 = var9_9;
                var9_9 = new HistoricalPlayRecordBean(var15_15, (Long)var16_16, (String)var21_20, var24_22, null, null, null, null, (UGCVideoDetailPlayBean)var18_18, var29_26, null);
                var3_3.add(var9_9);
            }
        }
        if (var4_4 = (boolean)var2_2.$isRefreshAll) {
            var10_10 = var2_2.this$0;
            var10_10.i0(0);
        }
        if ((var4_4 = var3_3.size()) > var8_8) {
            var10_10 = new HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1$invokeSuspend$$inlined$sortByDescending$1();
            CollectionsKt.A((List)var3_3, (Comparator)var10_10);
        }
        var10_10 = var2_2.this$0;
        var5_5 = var10_10.M();
        var6_6 = var3_3.size();
        var10_10.i0((int)(var5_5 += var6_6));
        var10_10 = var2_2.this$0;
        var5_5 = var2_2.$isWhole;
        var3_3 = HistoricalPlayRecordViewModel.m((HistoricalPlayRecordViewModel)var10_10, (List)var3_3, var5_5);
        var2_2.this$0.I().n(var3_3);
        return Unit.a;
    }
}

