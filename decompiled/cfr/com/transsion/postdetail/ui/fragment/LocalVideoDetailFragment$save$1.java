/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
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

final class LocalVideoDetailFragment$save$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $completed;
    final /* synthetic */ DownloadBean $cvideoBean;
    final /* synthetic */ long $playProgress;
    long J$0;
    int label;
    final /* synthetic */ LocalVideoDetailFragment this$0;

    LocalVideoDetailFragment$save$1(boolean bl, LocalVideoDetailFragment localVideoDetailFragment, long l8, DownloadBean downloadBean, Continuation continuation) {
        this.$completed = bl;
        this.this$0 = localVideoDetailFragment;
        this.$playProgress = l8;
        this.$cvideoBean = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$completed;
        LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
        long l8 = this.$playProgress;
        DownloadBean downloadBean = this.$cvideoBean;
        object = new LocalVideoDetailFragment$save$1(bl, localVideoDetailFragment, l8, downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoDetailFragment$save$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoDetailFragment$save$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block22: {
            block21: {
                block19: {
                    block20: {
                        block16: {
                            block17: {
                                block18: {
                                    var2_2 = this;
                                    var3_3 = IntrinsicsKt.f();
                                    var4_4 = this.label;
                                    var5_5 = 2;
                                    var6_6 = 0L;
                                    var8_7 = 1;
                                    if (var4_4 == 0) break block16;
                                    if (var4_4 == var8_7) break block17;
                                    if (var4_4 != var5_5) break block18;
                                    var9_8 = this.J$0;
                                    ResultKt.b(var1_1);
                                    break block19;
                                }
                                var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var3_3;
                            }
                            var11_9 = this.J$0;
                            ResultKt.b(var1_1);
                            break block20;
                        }
                        ResultKt.b(var1_1);
                        var4_4 = (int)this.$completed;
                        if (var4_4 != 0 && (var4_4 = (int)((cfr_temp_0 = (var11_9 = LocalVideoDetailFragment.S0((LocalVideoDetailFragment)(var13_10 = this.this$0))) - var6_6) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1))) > 0) {
                            var13_10 = this.this$0;
                            var11_9 = LocalVideoDetailFragment.S0((LocalVideoDetailFragment)var13_10);
                        } else {
                            var11_9 = var2_2.$playProgress;
                        }
                        var14_11 = a.a;
                        var13_10 = LocalVideoDetailFragment.e1(var2_2.this$0);
                        var15_12 = var2_2.$completed;
                        var16_13 = var2_2.this$0;
                        var17_14 = LocalVideoDetailFragment.S0((LocalVideoDetailFragment)var16_13);
                        var19_15 = var2_2.$playProgress;
                        var21_16 = var2_2.$cvideoBean;
                        if (var21_16 != null) {
                            var22_17 = var21_16.getEpse();
                            var21_16 = Boxing.d(var22_17);
                        } else {
                            var22_17 = 0;
                            var21_16 = null;
                        }
                        var23_18 = new StringBuilder();
                        var23_18.append("save completed = ");
                        var23_18.append(var15_12);
                        var23_18.append(", duration = ");
                        var23_18.append(var17_14);
                        var23_18.append(", playProgress= ");
                        var23_18.append(var19_15);
                        var23_18.append(", cur epse = ");
                        var23_18.append(var21_16);
                        var24_19 = " ";
                        var23_18.append((String)var24_19);
                        var23_18 = var23_18.toString();
                        var14_11.u((String)var13_10, (String)var23_18, (boolean)var8_7);
                        var13_10 = var2_2.$cvideoBean;
                        if (var13_10 != null) {
                            var13_10.setReadProgress(var11_9);
                        }
                        if ((var4_4 = (int)((cfr_temp_1 = (var25_20 = LocalVideoDetailFragment.S0((LocalVideoDetailFragment)(var13_10 = var2_2.this$0))) - (var6_6 = 0L)) == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1))) > 0 && (var13_10 = var2_2.$cvideoBean) != null) {
                            var27_21 = LocalVideoDetailFragment.S0(var2_2.this$0);
                            var23_18 = Boxing.e(var27_21);
                            var13_10.setDuration((Long)var23_18);
                        }
                        if ((var4_4 = LocalVideoDetailFragment.f1((LocalVideoDetailFragment)(var13_10 = var2_2.this$0))) > 0 && (var4_4 = LocalVideoDetailFragment.g1((LocalVideoDetailFragment)(var13_10 = var2_2.this$0))) > 0) {
                            var13_10 = var2_2.$cvideoBean;
                            if (var13_10 != null) {
                                var23_18 = var2_2.this$0;
                                var5_5 = LocalVideoDetailFragment.g1((LocalVideoDetailFragment)var23_18);
                                var13_10.setVideoWidth(var5_5);
                            }
                            if ((var13_10 = var2_2.$cvideoBean) != null) {
                                var23_18 = var2_2.this$0;
                                var5_5 = LocalVideoDetailFragment.f1((LocalVideoDetailFragment)var23_18);
                                var13_10.setVideoHeight(var5_5);
                            }
                        }
                        if ((var13_10 = var2_2.$cvideoBean) != null) {
                            var27_21 = System.currentTimeMillis();
                            var13_10.setLastPlayTimeStamp(var27_21);
                        }
                        if ((var13_10 = var2_2.$cvideoBean) != null) {
                            var29_22 = LocalVideoDetailFragment.e1(var2_2.this$0);
                            var13_10 = var2_2.$cvideoBean.getName();
                            var23_18 = new StringBuilder();
                            var24_19 = "---------update name = ";
                            var23_18.append((String)var24_19);
                            var23_18.append((String)var13_10);
                            var23_18.append(" , playProgress = ");
                            var23_18.append(var11_9);
                            var16_13 = var23_18.toString();
                            var30_23 = 4;
                            a$a.f(var14_11, var29_22, (String)var16_13, false, var30_23, null);
                            var13_10 = DownloadEsHelper.m.a();
                            var23_18 = var2_2.$cvideoBean;
                            var2_2.J$0 = var11_9;
                            var2_2.label = var8_7;
                            var13_10 = var13_10.b0((DownloadBean)var23_18, var2_2);
                            if (var13_10 == var3_3) {
                                return var3_3;
                            } else {
                                ** GOTO lbl107
                            }
                        }
                        break block21;
                    }
                    var13_10 = var2_2.this$0;
                    var23_18 = var2_2.$cvideoBean;
                    var2_2.J$0 = var11_9;
                    var2_2.label = var31_24 = 2;
                    var13_10 = LocalVideoDetailFragment.v1((LocalVideoDetailFragment)var13_10, (DownloadBean)var23_18, var2_2);
                    if (var13_10 == var3_3) {
                        return var3_3;
                    }
                    var9_8 = var11_9;
                }
                var32_25 = var9_8;
                break block22;
            }
            var32_25 = var11_9;
        }
        var13_10 = var2_2.$cvideoBean;
        if (var13_10 != null && (var13_10 = var13_10.getResourceId()) != null) lbl-1000:
        // 2 sources

        {
            while (true) {
                continue;
                break;
            }
        }
        var13_10 = "";
        ** while (true)
        var34_26 = var13_10;
        var17_14 = LocalVideoDetailFragment.S0(var2_2.this$0);
        var30_23 = LocalVideoDetailFragment.o1(var2_2.this$0);
        var22_17 = 16;
        var35_27 = var3_3;
        var3_3 = new LocalVideoEvent((String)var34_26, var32_25, var17_14, (boolean)var30_23, false, var22_17, null);
        var13_10 = AppScopeVMlProvider.INSTANCE;
        var23_18 = FlowEventBus.class;
        var24_19 = (FlowEventBus)var13_10.getApplicationScopeViewModel((Class)var23_18);
        var36_28 = LocalVideoEvent.class.getName();
        var35_27 = "getName(...)";
        Intrinsics.g(var36_28, (String)var35_27);
        var37_29 = 0L;
        var24_19.postEvent(var36_28, var3_3, var37_29);
        var24_19 = var2_2.$cvideoBean;
        var39_30 = 0;
        var36_28 = null;
        if (var24_19 != null && (var31_24 = (int)var24_19.isOutside()) == var8_7) {
            var39_30 = var8_7;
        }
        var3_3 = new e((boolean)var8_7, (boolean)var39_30);
        var13_10 = (FlowEventBus)var13_10.getApplicationScopeViewModel((Class)var23_18);
        var23_18 = e.class.getName();
        Intrinsics.g(var23_18, (String)var35_27);
        var13_10.postEvent((String)var23_18, var3_3, 0L);
        return Unit.a;
    }
}

