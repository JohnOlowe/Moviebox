/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv_pugc.factory;

import ak.o;
import android.app.Application;
import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.utils.PlayMode;
import com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider$getHistory$1;
import com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider$saveHistory$1;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import my.e;
import st.f;

public final class PugcShortTvHistoryProvider
implements f {
    public Object a(String object, List object2, Continuation continuation) {
        Object object3 = object2;
        object3 = (Collection)object2;
        boolean bl = object3.isEmpty();
        if (!bl) {
            object3 = AppDatabase.p;
            Application application = Utils.a();
            String string2 = "getApp(...)";
            Intrinsics.g(application, string2);
            object3 = ((AppDatabase$g1)object3).b(application).B1();
            object = object3.a((String)object, (List)object2, continuation);
            object2 = IntrinsicsKt.f();
            if (object == object2) {
                return object;
            }
            return Unit.a;
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    public Object b(ShorttvModel$UGCVideo var1_1, long var2_2, Continuation var4_3) {
        block17: {
            block15: {
                block16: {
                    block13: {
                        block14: {
                            var5_4 = var4_3;
                            var6_5 = var4_3 instanceof PugcShortTvHistoryProvider$saveHistory$1;
                            if (var6_5) {
                                var7_6 = var4_3;
                                var7_6 = (PugcShortTvHistoryProvider$saveHistory$1)var4_3;
                                var8_7 = var7_6.label;
                                var9_8 = -1 << -1;
                                var10_9 = var8_7 & var9_8;
                                if (var10_9 != 0) {
                                    var7_6.label = var8_7 -= var9_8;
lbl11:
                                    // 2 sources

                                    while (true) {
                                        continue;
                                        break;
                                    }
                                }
                            }
                            var7_6 = new PugcShortTvHistoryProvider$saveHistory$1(this, (Continuation)var5_4);
                            ** while (true)
                            var11_10 = var7_6;
                            var5_4 = var7_6.result;
                            var7_6 = IntrinsicsKt.f();
                            var9_8 = var11_10.label;
                            var10_9 = 3;
                            var12_11 = 2;
                            var13_12 = "getApp(...)";
                            var14_13 = 1;
                            if (var9_8 == 0) break block13;
                            if (var9_8 == var14_13) break block14;
                            if (var9_8 != var12_11 && var9_8 != var10_9) {
                                var5_4 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var5_4;
                            }
                            ResultKt.b(var5_4);
                            break block15;
                        }
                        var15_14 = var11_10.J$0;
                        var17_15 = (String)var11_10.L$2;
                        var18_16 = (String)var11_10.L$1;
                        var19_17 = (ShorttvModel$UGCVideo)var11_10.L$0;
                        ResultKt.b(var5_4);
                        var20_18 = var17_15;
                        var21_19 = var15_14;
                        var23_20 = var18_16;
                        break block16;
                    }
                    ResultKt.b(var5_4);
                    var5_4 = var1_1.getUgcVideoId();
                    var17_15 = var1_1.getBelongToCollection();
                    if (var17_15 != null) {
                        var17_15 = var17_15.getCollectionId();
                    } else {
                        var9_8 = 0;
                        var17_15 = null;
                    }
                    if (var5_4 == null || (var24_21 = var5_4.length()) == 0 || var17_15 == null || (var24_21 = var17_15.length()) == 0) break block17;
                    var25_22 = AppDatabase.p;
                    var26_23 = Utils.a();
                    Intrinsics.g(var26_23, var13_12);
                    var25_22 = var25_22.b((Context)var26_23).C1();
                    var26_23 = var1_1;
                    var11_10.L$0 = var1_1;
                    var11_10.L$1 = var5_4;
                    var11_10.L$2 = var17_15;
                    var11_10.J$0 = var2_2;
                    var11_10.label = var14_13;
                    var25_22 = var25_22.c((String)var17_15, var11_10);
                    if (var25_22 == var7_6) {
                        return var7_6;
                    }
                    var23_20 = var5_4;
                    var20_18 = var17_15;
                    var5_4 = var25_22;
                    var21_19 = var2_2;
                    var19_17 = var1_1;
                }
                var5_4 = (UGCVideoDetailPlayBean)var5_4;
                if (var5_4 == null) {
                    var27_24 = var19_17.getDurationMillis();
                    var29_25 = var19_17.getTitle();
                    var30_26 = System.currentTimeMillis();
                    var5_4 = var19_17.getCover();
                    var32_27 = var5_4 != null ? (var5_4 = var5_4.getUrl()) : null;
                    var5_4 = var19_17.getCover();
                    var33_28 = var5_4 != null ? (var5_4 = var5_4.getThumbnail()) : null;
                    var34_29 = var19_17.getCategory();
                    var35_30 = PlayMode.STREAM.getValue();
                    var36_31 = var19_17.getOps();
                    var37_32 = var19_17.getEp();
                    var38_33 = o.a.d();
                    var39_34 = Boxing.e(var27_24);
                    var40_35 = 7;
                    var41_36 = 0L;
                    var43_37 = -537415936;
                    var5_4 = new UGCVideoDetailPlayBean((String)var20_18, (String)var23_20, var21_19, var29_25, (String)var32_27, (String)var33_28, var37_32, var34_29, null, null, null, null, var30_26, null, var39_34, null, null, null, false, var35_30, null, null, null, var41_36, null, null, false, false, false, var36_31, null, null, null, null, null, var38_33, var43_37, var40_35, null);
                    var17_15 = AppDatabase.p;
                    var44_38 = Utils.a();
                    Intrinsics.g(var44_38, var13_12);
                    var17_15 = var17_15.b(var44_38).C1();
                    var11_10.L$0 = null;
                    var11_10.L$1 = null;
                    var11_10.L$2 = null;
                    var11_10.label = var12_11;
                    var5_4 = var17_15.n((UGCVideoDetailPlayBean)var5_4, var11_10);
                    if (var5_4 == var7_6) {
                        return var7_6;
                    }
                } else {
                    var5_4 = AppDatabase.p;
                    var17_15 = Utils.a();
                    Intrinsics.g(var17_15, var13_12);
                    var17_15 = var5_4.b((Context)var17_15).C1();
                    var15_14 = System.currentTimeMillis();
                    var45_40 = var19_17.getEp();
                    var11_10.L$0 = null;
                    var11_10.L$1 = null;
                    var11_10.L$2 = null;
                    var11_10.label = var10_9;
                    var44_39 = var20_18;
                    var46_41 = var15_14;
                    var15_14 = var21_19;
                    var5_4 = var17_15.e((String)var20_18, (String)var23_20, var46_41, var21_19, var45_40, var11_10);
                    if (var5_4 == var7_6) {
                        return var7_6;
                    }
                }
            }
            var5_4 = new e((boolean)var14_13, false);
            var7_6 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            var17_15 = e.class.getName();
            Intrinsics.g(var17_15, "getName(...)");
            var7_6.postEvent((String)var17_15, var5_4, 0L);
            return Unit.a;
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    public Object c(String var1_1, Continuation var2_2) {
        block15: {
            block16: {
                block12: {
                    block13: {
                        block14: {
                            block8: {
                                block9: {
                                    block10: {
                                        block11: {
                                            var3_3 = var1_1;
                                            var4_4 = var2_2;
                                            var5_5 = var2_2 instanceof PugcShortTvHistoryProvider$getHistory$1;
                                            if (!var5_5) ** GOTO lbl-1000
                                            var6_6 = var2_2;
                                            var6_6 = (PugcShortTvHistoryProvider$getHistory$1)var2_2;
                                            var7_7 = var6_6.label;
                                            var8_8 = -1 << -1;
                                            var9_9 = var7_7 & var8_8;
                                            if (var9_9 != 0) {
                                                var6_6.label = var7_7 -= var8_8;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                var6_6 = new PugcShortTvHistoryProvider$getHistory$1(this, (Continuation)var4_4);
                                            }
                                            var4_4 = var6_6.result;
                                            var10_10 = IntrinsicsKt.f();
                                            var9_9 = var6_6.label;
                                            var11_11 = 3;
                                            var12_12 = 2;
                                            var13_13 = 1;
                                            var14_14 = null;
                                            if (var9_9 == 0) break block8;
                                            if (var9_9 == var13_13) break block9;
                                            if (var9_9 == var12_12) break block10;
                                            if (var9_9 != var11_11) break block11;
                                            ResultKt.b(var4_4);
                                            break block12;
                                        }
                                        var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var3_3;
                                    }
                                    var3_3 = (AppDatabase)var6_6.L$0;
                                    ResultKt.b(var4_4);
                                    break block13;
                                }
                                var3_3 = (AppDatabase)var6_6.L$1;
                                var15_15 = (String)var6_6.L$0;
                                ResultKt.b(var4_4);
                                var16_16 = var4_4;
                                var4_4 = var3_3;
                                var3_3 = var15_15;
                                var15_15 = var16_16;
                                break block14;
                            }
                            ResultKt.b(var4_4);
                            if (var3_3 == null) {
                                return null;
                            }
                            var4_4 = AppDatabase.p;
                            var15_15 = Utils.a();
                            var17_17 = "getApp(...)";
                            Intrinsics.g(var15_15, (String)var17_17);
                            var4_4 = var4_4.b((Context)var15_15);
                            var15_15 = var4_4.C1();
                            var6_6.L$0 = var3_3;
                            var6_6.L$1 = var4_4;
                            var6_6.label = var13_13;
                            var15_15 = var15_15.r((String)var3_3, var6_6);
                            if (var15_15 == var10_10) {
                                return var10_10;
                            }
                        }
                        var15_15 = (UGCVideoDetailPlayBean)var15_15;
                        if (var15_15 != null) break block15;
                        var15_15 = var4_4.B1();
                        var6_6.L$0 = var4_4;
                        var6_6.L$1 = null;
                        var6_6.label = var12_12;
                        if ((var3_3 = var15_15.c((String)var3_3, var6_6)) == var10_10) {
                            return var10_10;
                        }
                        var16_16 = var4_4;
                        var4_4 = var3_3;
                        var3_3 = var16_16;
                    }
                    var4_4 = (String)var4_4;
                    if (var4_4 != null) {
                        var3_3 = var3_3.C1();
                        var6_6.L$0 = null;
                        var6_6.label = var11_11;
                        if ((var4_4 = var3_3.c((String)var4_4, var6_6)) == var10_10) {
                            return var10_10;
                        } else {
                            ** GOTO lbl80
                        }
                    }
                    break block16;
                }
                var15_15 = var4_4;
                var15_15 = (UGCVideoDetailPlayBean)var4_4;
                break block15;
            }
            var9_9 = 0;
            var15_15 = null;
        }
        if (var15_15 != null) {
            var17_17 = var14_14;
            var18_18 = var15_15.getCollectionId();
            var19_19 = var15_15.getUgcVideoId();
            var20_20 = var15_15.getProgress();
            var22_21 = var15_15.getTitle();
            var23_22 = var15_15.getCoverUrl();
            var24_23 = var15_15.getThumbnail();
            var25_24 = var15_15.getPosition();
            var26_25 = var15_15.getType();
            var27_26 = var15_15.getTimeStamp();
            var29_27 = var15_15.getSubtitleSelectId();
            var30_28 = var15_15.getTotalDuration();
            var31_29 = var15_15.getSubjectDurationSeconds();
            var32_30 = var15_15.getAverageHueLight();
            var33_31 = var15_15.getSubjectType();
            var34_32 = var15_15.getHasDelete();
            var35_33 = var15_15.getDownloadUrl();
            var36_34 = var15_15.getDownloadResid();
            var37_35 = var15_15.getDownloadFilePath();
            var38_36 = var15_15.getDownloadSize();
            var40_37 = var15_15.getLastAdStartTimeStamp();
            var41_38 = var15_15.getLastAdEndTimeStamp();
            var42_39 = var15_15.getRewardPlayed();
            var43_40 = var15_15.getRewardUnlock();
            var44_41 = var15_15.getRewardFree();
            var14_14 = new ShortTvInnerPlayBean(var18_18, var19_19, var20_20, var22_21, var23_22, var24_23, var25_24, var26_25, var27_26, var29_27, var30_28, var31_29, var32_30, var33_31, var34_32, var35_33, var36_34, var37_35, var38_36, var40_37, var41_38, var42_39, var43_40, var44_41);
        }
        return var14_14;
    }
}

