/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfoList;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsnet.downloader.manager.DownloadEsHelper;
import ej.f;
import ej.f$a;
import ej.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import rv.a;
import rv.a$a;

final class UGCImmVideoDetailViewModel$fetchPlayInfoList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ UGCVideoList $videoData;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$fetchPlayInfoList$1$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, UGCVideoList uGCVideoList, Continuation continuation) {
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$videoData = uGCVideoList;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        UGCVideoList uGCVideoList = this.$videoData;
        UGCImmVideoDetailViewModel$fetchPlayInfoList$1$1 uGCImmVideoDetailViewModel$fetchPlayInfoList$1$1 = new UGCImmVideoDetailViewModel$fetchPlayInfoList$1$1(uGCImmVideoDetailViewModel, uGCVideoList, continuation);
        uGCImmVideoDetailViewModel$fetchPlayInfoList$1$1.L$0 = object;
        return uGCImmVideoDetailViewModel$fetchPlayInfoList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$fetchPlayInfoList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$fetchPlayInfoList$1$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block26: {
            block28: {
                block29: {
                    block27: {
                        block21: {
                            block22: {
                                block24: {
                                    block25: {
                                        block23: {
                                            var2_2 = this;
                                            var3_3 = IntrinsicsKt.f();
                                            var4_4 = this.label;
                                            var5_5 = 4;
                                            var6_6 = 3;
                                            var7_7 = 2;
                                            var8_8 = 1;
                                            if (var4_4 == 0) break block21;
                                            if (var4_4 == var8_8) break block22;
                                            if (var4_4 == var7_7) break block23;
                                            if (var4_4 == var6_6) break block24;
                                            if (var4_4 != var5_5) break block25;
                                        }
                                        ResultKt.b(var1_1);
                                        break block26;
                                    }
                                    var9_9 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var9_9;
                                }
                                var9_10 = (UGCVideoPlayInfo)this.L$4;
                                var10_11 = (Iterator)this.L$3;
                                var11_12 = (UGCImmVideoDetailViewModel)this.L$2;
                                var12_13 = (BaseDto)this.L$1;
                                var13_14 = (c)this.L$0;
                                ResultKt.b(var1_1);
                                var14_15 = var1_1;
                                ** GOTO lbl100
                            }
                            var9_10 = (c)this.L$0;
                            ResultKt.b(var1_1);
                            var15_16 = var9_10;
                            var9_10 = var1_1;
                            break block27;
                        }
                        ResultKt.b(var1_1);
                        var15_16 = var9_10 = this.L$0;
                        var15_16 = (c)var9_10;
                        var9_10 = UGCImmVideoDetailViewModel.t0(this.this$0);
                        var10_11 = this.$videoData;
                        if (var10_11 != null && (var10_11 = var10_11.getItems()) != null) {
                            var10_11 = (Iterable)var10_11;
                            var11_12 = new ArrayList();
                            var10_11 = var10_11.iterator();
                            while (var16_17 = var10_11.hasNext()) {
                                var12_13 = ((UGCVideo)var10_11.next()).getUgcVideoId();
                                if (var12_13 == null) continue;
                                var11_12.add(var12_13);
                            }
                            var10_11 = new String[]{};
                            var10_11 = var11_12.toArray((T[])var10_11);
                        } else {
                            var17_18 = false;
                            var10_11 = null;
                        }
                        var2_2.L$0 = var15_16;
                        var2_2.label = var8_8;
                        var11_12 = null;
                        var18_19 = 2;
                        var19_20 = 0;
                        var14_15 = null;
                        var12_13 = this;
                        var9_10 = a$a.a((a)var9_10, (String[])var10_11, null, this, var18_19, null);
                        if (var9_10 == var3_3) {
                            return var3_3;
                        }
                    }
                    var9_10 = (BaseDto)var9_10;
                    var10_11 = var9_10.getCode();
                    var11_12 = "0";
                    var17_18 = Intrinsics.c(var10_11, var11_12);
                    if (!var17_18) break block28;
                    var10_11 = (UGCVideoPlayInfoList)var9_10.getData();
                    if (var10_11 != null) {
                        var10_11 = var10_11.getItems();
                    } else {
                        var17_18 = false;
                        var10_11 = null;
                    }
                    var10_11 = (Collection)var10_11;
                    if (var10_11 == null || (var17_18 = var10_11.isEmpty())) break block28;
                    var10_11 = (UGCVideoPlayInfoList)var9_10.getData();
                    if (var10_11 == null || (var10_11 = var10_11.getItems()) == null) break block29;
                    var10_11 = (Iterable)var10_11;
                    var11_12 = var2_2.this$0;
                    var10_11 = var10_11.iterator();
                    var12_13 = var9_10;
                    var13_14 = var15_16;
                    while ((var4_4 = (int)var10_11.hasNext()) != 0) {
                        block30: {
                            var9_10 = (UGCVideoPlayInfo)var10_11.next();
                            var14_15 = var9_10.getUgcVideoId();
                            if (var14_15 != null) {
                                var15_16 = DownloadEsHelper.m.a();
                                var2_2.L$0 = var13_14;
                                var2_2.L$1 = var12_13;
                                var2_2.L$2 = var11_12;
                                var2_2.L$3 = var10_11;
                                var2_2.L$4 = var9_10;
                                var2_2.label = var6_6;
                                if ((var14_15 = var15_16.R((String)var14_15, var2_2)) == var3_3) {
                                    return var3_3;
                                } else {
                                    ** GOTO lbl100
                                }
                            }
                            break block30;
lbl100:
                            // 3 sources

                            var14_15 = (DownloadBean)var14_15;
                            if (var14_15 != null) {
                                var20_21 = var14_15.getStatus();
                            } else {
                                var20_21 = 0;
                                var15_16 = null;
                            }
                            var9_10.setDownloadStatus(var20_21);
                            if (var14_15 != null && (var15_16 = var14_15.getPath()) != null && (var20_21 = var15_16.length()) != 0 && (var20_21 = var14_15.getStatus()) == (var21_22 = 5)) {
                                var22_23 = var14_15.getResourceId();
                                var23_24 = "";
                                var24_25 = var22_23 == null ? var23_24 : var22_23;
                                var22_23 = var14_15.getPath();
                                var25_26 = var22_23 == null ? var23_24 : var22_23;
                                var21_22 = var14_15.getResolution();
                                var26_27 = String.valueOf(var21_22);
                                var27_28 = String.valueOf(var14_15.getSize());
                                var22_23 = var14_15.getDuration();
                                var28_29 = String.valueOf(var22_23);
                                if ((var14_15 = var14_15.getSubtitleIdType()) == null) {
                                    var14_15 = "ResourceId";
                                }
                                var29_30 = "Mp4";
                                var30_31 = "";
                                var31_32 = "";
                                var23_24 = var15_16;
                                var15_16 = new UGCVideoPlayStream(var29_30, (String)var24_25, (String)var25_26, var26_27, var27_28, var28_29, var30_31, var31_32, (String)var14_15);
                                var14_15 = CollectionsKt.e(var15_16);
                                var9_10.setResources((List)var14_15);
                            }
                        }
                        var19_20 = UGCImmVideoDetailViewModel.v0(var11_12) / var7_7;
                        var15_16 = var9_10.getFirstImage();
                        if (var15_16 != null && (var15_16 = var15_16.getWidth()) != null) {
                            var20_21 = var15_16.intValue();
                        } else {
                            var20_21 = 0;
                            var15_16 = null;
                        }
                        if (var20_21 <= 0) {
                            var32_33 = var19_20;
                        } else {
                            var15_16 = var9_10.getFirstImage();
                            if (var15_16 != null && (var15_16 = var15_16.getHeight()) != null) {
                                var20_21 = var15_16.intValue();
                            } else {
                                var20_21 = 0;
                                var15_16 = null;
                            }
                            var20_21 *= var19_20;
                            var22_23 = var9_10.getFirstImage();
                            var21_22 = var22_23 != null && (var22_23 = var22_23.getWidth()) != null ? var22_23.intValue() : var8_8;
                            var32_33 = var20_21 /= var21_22;
                        }
                        if ((var9_10 = var9_10.getFirstImage()) == null || (var9_10 = var9_10.getUrl()) == null) continue;
                        var15_16 = g.a;
                        var33_34 = 172;
                        var31_32 = null;
                        var29_30 = null;
                        var34_35 = true;
                        var28_29 = null;
                        var22_23 = var9_10;
                        var22_23 = g.e((g)var15_16, (String)var9_10, var19_20, false, false, var32_33, false, var34_35, 0, var33_34, null);
                        var15_16 = f.a;
                        var32_33 = 8;
                        var26_27 = null;
                        var24_25 = null;
                        var23_24 = var9_10;
                        f$a.j((f$a)var15_16, (String)var22_23, (String)var9_10, var19_20, null, var32_33, null);
                    }
                    var9_10 = var12_13;
                    var15_16 = var13_14;
                }
                var9_10 = var9_10.getData();
                var2_2.L$0 = null;
                var2_2.L$1 = null;
                var2_2.L$2 = null;
                var2_2.L$3 = null;
                var2_2.L$4 = null;
                var2_2.label = var5_5;
                if ((var9_10 = var15_16.emit(var9_10, var2_2)) == var3_3) {
                    return var3_3;
                }
                break block26;
            }
            var2_2.L$0 = null;
            var2_2.label = var7_7;
            var9_10 = var15_16.emit(null, var2_2);
            if (var9_10 == var3_3) {
                return var3_3;
            }
        }
        return Unit.a;
    }
}

