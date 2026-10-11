/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.content.Context;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsnet.downloader.manager.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class VideoDetailViewModel$fetchEpisodeMediaList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $seasons;
    final /* synthetic */ String $subjectId;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ VideoDetailViewModel this$0;

    VideoDetailViewModel$fetchEpisodeMediaList$1(VideoDetailViewModel videoDetailViewModel, List list2, String string2, Continuation continuation) {
        this.this$0 = videoDetailViewModel;
        this.$seasons = list2;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoDetailViewModel videoDetailViewModel = this.this$0;
        List list2 = this.$seasons;
        String string2 = this.$subjectId;
        object = new VideoDetailViewModel$fetchEpisodeMediaList$1(videoDetailViewModel, list2, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoDetailViewModel$fetchEpisodeMediaList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoDetailViewModel$fetchEpisodeMediaList$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block29: {
            block38: {
                block40: {
                    block30: {
                        block28: {
                            block39: {
                                block37: {
                                    block31: {
                                        block32: {
                                            block33: {
                                                block34: {
                                                    block35: {
                                                        block36: {
                                                            var2_2 = this;
                                                            var3_3 = 1;
                                                            var4_4 = IntrinsicsKt.f();
                                                            var5_5 = this.label;
                                                            var6_6 = ",";
                                                            var7_7 = 5;
                                                            var8_8 = 4;
                                                            var9_9 = 3;
                                                            var10_10 = 2;
                                                            var11_11 = 0;
                                                            var12_12 = null;
                                                            if (var5_5 == 0) break block31;
                                                            if (var5_5 == var3_3) break block32;
                                                            if (var5_5 == var10_10) break block33;
                                                            if (var5_5 == var9_9) break block34;
                                                            if (var5_5 == var8_8) break block35;
                                                            if (var5_5 != var7_7) break block36;
                                                            var5_5 = this.I$3;
                                                            var9_9 = this.I$2;
                                                            var10_10 = this.I$1;
                                                            var11_11 = this.I$0;
                                                            var13_13 = (b0)this.L$11;
                                                            var14_14 /* !! */  = (VideoDetailMediaSource)this.L$10;
                                                            var15_15 = (VideoDetailMediaSource)this.L$9;
                                                            var16_16 = (Integer)this.L$8;
                                                            var17_17 = (Iterator)this.L$7;
                                                            var18_18 = (List)this.L$6;
                                                            var19_19 /* !! */  = (List)this.L$5;
                                                            var20_21 = (Map)this.L$4;
                                                            var21_22 /* !! */  = (ResourcesSeason)this.L$3;
                                                            var22_23 /* !! */  = var19_19 /* !! */ ;
                                                            var23_24 /* !! */  = (List)this.L$2;
                                                            var24_25 /* !! */  = (VideoDetailViewModel)this.L$1;
                                                            var19_19 /* !! */  = (String)this.L$0;
                                                            ResultKt.b(var1_1);
                                                            var25_27 = var6_6;
                                                            var6_6 = var4_4;
                                                            var4_4 = var19_19 /* !! */ ;
                                                            var19_19 /* !! */  = var22_23 /* !! */ ;
                                                            var22_23 /* !! */  = var16_16;
                                                            var16_16 = var15_15;
                                                            var15_15 = var14_14 /* !! */ ;
                                                            var14_14 /* !! */  = var20_21;
                                                            var20_21 = var18_18;
                                                            var18_18 = var24_25 /* !! */ ;
                                                            var24_25 /* !! */  = var21_22 /* !! */ ;
                                                            var21_22 /* !! */  = var1_1;
                                                            ** GOTO lbl462
                                                        }
                                                        var19_20 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                        throw var19_20;
                                                    }
                                                    var26_28 = this.I$4;
                                                    var3_3 = this.I$3;
                                                    var5_5 = this.I$2;
                                                    var7_7 = this.I$1;
                                                    var8_8 = this.I$0;
                                                    var27_29 = (b0)this.L$9;
                                                    var28_30 = (VideoDetailMediaSource)this.L$8;
                                                    var12_12 = (VideoDetailMediaSource)this.L$7;
                                                    var20_21 = (List)this.L$6;
                                                    var13_13 = (List)this.L$5;
                                                    var14_14 /* !! */  = (Map)this.L$4;
                                                    var15_15 = (ResourcesSeason)this.L$3;
                                                    var16_16 = (List)this.L$2;
                                                    var29_31 = var26_28;
                                                    var23_24 /* !! */  = (VideoDetailViewModel)this.L$1;
                                                    var19_19 /* !! */  = (String)this.L$0;
                                                    ResultKt.b(var1_1);
                                                    var25_27 = var6_6;
                                                    var6_6 = var4_4;
                                                    var4_4 = var1_1;
                                                    var30_32 = var3_3;
                                                    var21_22 /* !! */  = var19_19 /* !! */ ;
                                                    var22_23 /* !! */  = var15_15;
                                                    var15_15 = var14_14 /* !! */ ;
                                                    var14_14 /* !! */  = var13_13;
                                                    var13_13 = var20_21;
                                                    var31_33 = var7_7;
lbl80:
                                                    // 2 sources

                                                    while (true) {
                                                        var7_7 = var5_5;
                                                        var5_5 = var30_32;
                                                        break block28;
                                                        break;
                                                    }
                                                }
                                                var19_19 /* !! */  = (b0)this.L$10;
                                                var21_22 /* !! */  = (VideoDetailMediaSource)this.L$9;
                                                var32_35 = (List)this.L$8;
                                                var18_18 = (VideoDetailMediaSource)this.L$7;
                                                var17_17 = (Iterator)this.L$6;
                                                var20_21 = (ResourcesSeason)this.L$5;
                                                var13_13 = (Iterator)this.L$4;
                                                var14_14 /* !! */  = (List)this.L$3;
                                                var15_15 = (List)this.L$2;
                                                var16_16 = (VideoDetailViewModel)this.L$1;
                                                var28_30 = (String)this.L$0;
                                                ResultKt.b(var1_1);
                                                var11_11 = var9_9;
                                                var27_29 = var17_17;
                                                var17_17 = var18_18;
                                                var18_18 = var1_1;
                                                ** GOTO lbl246
                                            }
                                            var26_28 = this.I$1;
                                            var3_3 = this.I$0;
                                            var32_35 = (b0)this.L$9;
                                            var18_18 = (VideoDetailMediaSource)this.L$8;
                                            var17_17 = (VideoDetailMediaSource)this.L$7;
                                            var28_30 = (List)this.L$6;
                                            var20_21 = (ResourcesSeason)this.L$5;
                                            var13_13 = (Iterator)this.L$4;
                                            var14_14 /* !! */  = (List)this.L$3;
                                            var15_15 = (List)this.L$2;
                                            var16_16 = (VideoDetailViewModel)this.L$1;
                                            var27_29 = (String)this.L$0;
                                            ResultKt.b(var1_1);
                                            var33_36 /* !! */  = var32_35;
                                            var12_12 = var28_30;
                                            var5_5 = 2;
                                            var28_30 = var27_29;
                                            var27_29 = var17_17;
                                            var17_17 = var1_1;
                                            ** GOTO lbl324
                                        }
                                        var19_19 /* !! */  = (b0)this.L$4;
                                        var21_22 /* !! */  = (VideoDetailMediaSource)this.L$3;
                                        var4_4 = (List)this.L$2;
                                        var32_35 = (VideoDetailMediaSource)this.L$1;
                                        var6_6 = (List)this.L$0;
                                        ResultKt.b(var1_1);
                                        var17_17 = var6_6;
                                        var6_6 = var21_22 /* !! */ ;
                                        var21_22 /* !! */  = var1_1;
                                        break block37;
                                    }
                                    ResultKt.b(var1_1);
                                    var19_19 /* !! */  = VideoDetailViewModel.f(this.this$0);
                                    var21_22 /* !! */  = this.$seasons;
                                    if (var21_22 /* !! */  == null) break block38;
                                    var32_35 = this.$subjectId;
                                    var18_18 = this.this$0;
                                    var17_17 = new ArrayList();
                                    var9_9 = (int)var21_22 /* !! */ .isEmpty();
                                    if (var9_9 != 0) {
                                        var21_22 /* !! */  = Unit.a;
lbl145:
                                        // 3 sources

                                        while (true) {
                                            var20_21 = var17_17;
                                            break block29;
                                            break;
                                        }
                                    }
                                    var9_9 = var21_22 /* !! */ .size();
                                    if (var9_9 != (var10_10 = 1) || (var10_10 = (var27_29 = (ResourcesSeason)var21_22 /* !! */ .get(0)).getSe()) != 0 || (var9_9 = var27_29.getMaxEp()) != 0) break block39;
                                    var34_39 = ((ResourcesSeason)var21_22 /* !! */ .get(0)).getVipInfo();
                                    var35_41 = 8;
                                    var36_43 = false;
                                    var37_45 = false;
                                    var38_47 = false;
                                    var39_49 = null;
                                    var40_51 = false;
                                    var24_26 = var6_6;
                                    var33_37 = var32_35;
                                    var6_6 = new VideoDetailMediaSource((String)var32_35, 0, 0, null, var34_39, var35_41, null);
                                    var21_22 /* !! */  = p.a;
                                    var18_18 = Utils.a();
                                    var21_22 /* !! */  = var21_22 /* !! */ .a((Context)var18_18);
                                    var7_7 = var6_6.getSe();
                                    var9_9 = var6_6.getEp();
                                    this.L$0 = var17_17;
                                    this.L$1 = var6_6;
                                    this.L$2 = var17_17;
                                    this.L$3 = var6_6;
                                    this.L$4 = var19_19 /* !! */ ;
                                    this.label = var10_10 = 1;
                                    if ((var21_22 /* !! */  = var21_22 /* !! */ .u((String)var32_35, var7_7, var9_9, this)) == var4_4) {
                                        return var4_4;
                                    }
                                    var32_35 = var6_6;
                                    var4_4 = var17_17;
                                }
                                var21_22 /* !! */  = (DownloadBean)var21_22 /* !! */ ;
                                var6_6.setDownloadBean((DownloadBean)var21_22 /* !! */ );
                                var3_3 = (int)var4_4.add(var32_35);
                                Boxing.a((boolean)var3_3);
                                ** GOTO lbl145
                            }
                            var27_29 = var21_22 /* !! */ .iterator();
                            while ((var10_10 = (int)var27_29.hasNext()) != 0) {
                                var28_30 = (ResourcesSeason)var27_29.next();
                                var20_21 = var28_30.getAllEp();
                                if (var20_21 == null || (var31_33 = var20_21.length()) == 0) ** GOTO lbl271
                                var24_25 /* !! */  = var28_30.getAllEp();
                                if (var24_25 /* !! */  == null) ** GOTO lbl-1000
                                var33_36 /* !! */  = new String[]{var6_6};
                                var40_50 = 6;
                                var34_38 = null;
                                var37_44 = 0;
                                var38_46 = 0;
                                var39_48 = null;
                                var20_21 = StringsKt.S0((CharSequence)var24_25 /* !! */ , var33_36 /* !! */ , false, 0, var40_50, null);
                                if (var20_21 != null) {
                                    var20_21 = ((Iterable)var20_21).iterator();
                                    var15_15 = var21_22 /* !! */ ;
                                    var16_16 = var18_18;
                                    var13_13 = var27_29;
                                    var41_52 = var28_30;
                                    var28_30 = var32_35;
                                    var32_35 = var17_17;
                                    var17_17 = var20_21;
                                    var20_21 = var41_52;
                                    while ((var3_3 = (int)var17_17.hasNext()) != 0) {
                                        var21_22 /* !! */  = StringsKt.v((String)var17_17.next());
                                        if (var21_22 /* !! */  != null) {
                                            var38_46 = var21_22 /* !! */ .intValue();
                                            var37_44 = var20_21.getSe();
                                            var34_38 = var20_21.getVipInfo();
                                            var35_40 = 8;
                                            var36_42 = 0;
                                            var40_50 = 0;
                                            var24_25 /* !! */  = var21_22 /* !! */ ;
                                            var33_36 /* !! */  = var28_30;
                                            var21_22 /* !! */  = new VideoDetailMediaSource((String)var28_30, var37_44, var38_46, null, var34_38, var35_40, null);
                                            var7_7 = var21_22 /* !! */ .getEp();
                                            var18_18 = Boxing.d(var7_7);
                                            var18_18 = VideoDetailViewModel.d((VideoDetailViewModel)var16_16, (Integer)var18_18);
                                            var21_22 /* !! */ .setName((String)var18_18);
                                            var18_18 = p.a;
                                            var27_29 = Utils.a();
                                            var18_18 = var18_18.a((Context)var27_29);
                                            var9_9 = var21_22 /* !! */ .getSe();
                                            var42_53 = var21_22 /* !! */ .getEp();
                                            var2_2.L$0 = var28_30;
                                            var2_2.L$1 = var16_16;
                                            var2_2.L$2 = var15_15;
                                            var2_2.L$3 = var32_35;
                                            var2_2.L$4 = var13_13;
                                            var2_2.L$5 = var20_21;
                                            var2_2.L$6 = var17_17;
                                            var2_2.L$7 = var21_22 /* !! */ ;
                                            var2_2.L$8 = var32_35;
                                            var2_2.L$9 = var21_22 /* !! */ ;
                                            var2_2.L$10 = var19_19 /* !! */ ;
                                            var2_2.label = var11_11 = 3;
                                            var18_18 = var18_18.u((String)var28_30, var9_9, var42_53, (Continuation)var2_2);
                                            if (var18_18 == var4_4) {
                                                return var4_4;
                                            }
                                            var14_14 /* !! */  = var32_35;
                                            var27_29 = var17_17;
                                            var17_17 = var21_22 /* !! */ ;
lbl246:
                                            // 2 sources

                                            var18_18 = (DownloadBean)var18_18;
                                            var21_22 /* !! */ .setDownloadBean((DownloadBean)var18_18);
                                            var32_35.add(var17_17);
                                            var21_22 /* !! */  = Unit.a;
                                            var17_17 = var27_29;
                                            var32_35 = var14_14 /* !! */ ;
                                        } else {
                                            var11_11 = 3;
                                        }
                                        var11_11 = 0;
                                        var12_12 = null;
                                    }
                                    var11_11 = 3;
                                    var21_22 /* !! */  = Unit.a;
                                    var17_17 = var32_35;
                                    var32_35 = var28_30;
                                    var27_29 = var13_13;
                                    var21_22 /* !! */  = var15_15;
                                    var18_18 = var16_16;
lbl265:
                                    // 2 sources

                                    while (true) {
                                        var10_10 = 2;
                                        var11_11 = 1;
                                        break;
                                    }
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var11_11 = 3;
                                    ** continue;
lbl271:
                                    // 1 sources

                                    var11_11 = 3;
                                    var31_33 = var28_30.getMaxEp();
                                    var43_54 = 1;
                                    if (var43_54 <= var31_33) {
                                        var15_15 = var21_22 /* !! */ ;
                                        var16_16 = var18_18;
                                        var13_13 = var27_29;
                                        var3_3 = 1;
                                        var27_29 = var32_35;
                                        var32_35 = var19_19 /* !! */ ;
                                        var26_28 = var31_33;
                                        var20_21 = var28_30;
                                        var28_30 = var17_17;
                                        while (true) {
                                            var38_46 = var20_21.getSe();
                                            var44_55 = var20_21.getVipInfo();
                                            var36_42 = 8;
                                            var34_38 = null;
                                            var33_36 /* !! */  = var18_18;
                                            var40_50 = var3_3;
                                            var18_18 = new VideoDetailMediaSource((String)var27_29, var38_46, var3_3, null, (VipInfo)var44_55, var36_42, null);
                                            var8_8 = var18_18.getEp();
                                            var17_17 = Boxing.d(var8_8);
                                            var17_17 = VideoDetailViewModel.d((VideoDetailViewModel)var16_16, (Integer)var17_17);
                                            var18_18.setName((String)var17_17);
                                            var17_17 = p.a;
                                            var14_14 /* !! */  = Utils.a();
                                            var17_17 = var17_17.a((Context)var14_14 /* !! */ );
                                            var42_53 = var18_18.getSe();
                                            var11_11 = var18_18.getEp();
                                            var2_2.L$0 = var27_29;
                                            var2_2.L$1 = var16_16;
                                            var2_2.L$2 = var15_15;
                                            var2_2.L$3 = var28_30;
                                            var2_2.L$4 = var13_13;
                                            var2_2.L$5 = var20_21;
                                            var2_2.L$6 = var28_30;
                                            var2_2.L$7 = var18_18;
                                            var2_2.L$8 = var18_18;
                                            var2_2.L$9 = var32_35;
                                            var33_36 /* !! */  = var32_35;
                                            var32_35 = null;
                                            var2_2.L$10 = null;
                                            var2_2.I$0 = var3_3;
                                            var2_2.I$1 = var26_28;
                                            var2_2.label = var5_5 = 2;
                                            var17_17 = var17_17.u((String)var27_29, var42_53, var11_11, (Continuation)var2_2);
                                            if (var17_17 == var4_4) {
                                                return var4_4;
                                            }
                                            var12_12 = var28_30;
                                            var14_14 /* !! */  = var28_30;
                                            var28_30 = var27_29;
                                            var27_29 = var18_18;
lbl324:
                                            // 2 sources

                                            var17_17 = (DownloadBean)var17_17;
                                            var18_18.setDownloadBean((DownloadBean)var17_17);
                                            var12_12.add(var27_29);
                                            var11_11 = 1;
                                            if (var3_3 == var26_28) break;
                                            var3_3 += var11_11;
                                            var27_29 = var28_30;
                                            var28_30 = var14_14 /* !! */ ;
                                            var32_35 = var33_36 /* !! */ ;
                                            var11_11 = 3;
                                        }
                                        var27_29 = var13_13;
                                        var17_17 = var14_14 /* !! */ ;
                                        var21_22 /* !! */  = var15_15;
                                        var18_18 = var16_16;
                                        var19_19 /* !! */  = var33_36 /* !! */ ;
                                        var41_52 = var28_30;
                                        var10_10 = var5_5;
                                        var32_35 = var28_30;
                                    } else {
                                        var11_11 = var43_54;
                                        var10_10 = 2;
                                    }
                                    var20_21 = Unit.a;
                                }
                                var11_11 = 0;
                                var12_12 = null;
                            }
                            var11_11 = 1;
                            var9_9 = var21_22 /* !! */ .size();
                            if (var9_9 != var11_11 || (var9_9 = (var27_29 = (ResourcesSeason)CollectionsKt.i0((List)var21_22 /* !! */ )).getMaxEp()) <= (var10_10 = 50)) break block40;
                            var21_22 /* !! */  = (ResourcesSeason)CollectionsKt.i0((List)var21_22 /* !! */ );
                            var9_9 = (var21_22 /* !! */ .getMaxEp() + 49) / var10_10;
                            var12_12 = a.a;
                            var28_30 = new StringBuilder();
                            var28_30.append("--------\u5355\u5b63\u8d85\u8fc750\u96c6, titleCount:");
                            var28_30.append(var9_9);
                            var13_13 = var28_30.toString();
                            var45_56 = 4;
                            var46_57 = 0;
                            var16_16 = null;
                            var20_21 = "VideoDetailEpisode";
                            var42_53 = 0;
                            var14_14 /* !! */  = null;
                            a$a.v((a$a)var12_12, (String)var20_21, (String)var13_13, false, var45_56, null);
                            var28_30 = new LinkedHashMap();
                            var11_11 = 0;
                            var12_12 = null;
lbl373:
                            // 2 sources

                            while (var11_11 < var9_9) {
                                block41: {
                                    var20_21 = new ArrayList();
                                    var43_54 = 50;
                                    var42_53 = var11_11 * 50;
                                    var46_57 = var42_53 + 1;
                                    var42_53 += var43_54;
                                    var45_56 = var21_22 /* !! */ .getMaxEp();
                                    var42_53 = RangesKt.i(var42_53, var45_56);
                                    var15_15 = var21_22 /* !! */ .getAllEp();
                                    if (var15_15 == null || (var45_56 = var15_15.length()) == 0) break block41;
                                    var22_23 /* !! */  = var21_22 /* !! */ .getAllEp();
                                    Intrinsics.e(var22_23 /* !! */ );
                                    var23_24 /* !! */  = new String[]{var6_6};
                                    var37_44 = 6;
                                    var38_46 = 0;
                                    var39_48 = null;
                                    var47_58 = 0;
                                    var24_25 /* !! */  = null;
                                    var48_59 = 0;
                                    var33_36 /* !! */  = null;
                                    var15_15 = StringsKt.S0((CharSequence)var22_23 /* !! */ , var23_24 /* !! */ , false, 0, var37_44, null).iterator();
                                    var30_32 = var46_57;
                                    var16_16 = var19_19 /* !! */ ;
                                    var19_19 /* !! */  = var32_35;
                                    var5_5 = var42_53;
                                    var14_14 /* !! */  = var28_30;
                                    var10_10 = var11_11;
                                    var11_11 = var9_9;
                                    var9_9 = var46_57;
                                    block7: while (var49_60 = var15_15.hasNext()) {
                                        block42: {
                                            var25_27 = (String)var15_15.next();
                                            var13_13 = StringsKt.v((String)var25_27);
                                            if (var13_13 == null) break block42;
                                            var25_27 = var6_6;
                                            var6_6 = new IntRange(var9_9, var5_5);
                                            var44_55 = var4_4;
                                            var50_61 = var13_13.intValue();
                                            if ((var50_61 = (int)var6_6.o(var50_61)) != 0) {
                                                var47_58 = var21_22 /* !! */ .getSe();
                                                var48_59 = var13_13.intValue();
                                                var39_48 = var21_22 /* !! */ .getVipInfo();
                                                var40_50 = 8;
                                                var34_38 = null;
                                                var37_44 = 0;
                                                var22_23 /* !! */  = var4_4;
                                                var23_24 /* !! */  = var19_19 /* !! */ ;
                                                var4_4 = new VideoDetailMediaSource((String)var19_19 /* !! */ , var47_58, var48_59, null, var39_48, var40_50, null);
                                                var6_6 = VideoDetailViewModel.d((VideoDetailViewModel)var18_18, (Integer)var13_13);
                                                var4_4.setName((String)var6_6);
                                                var6_6 = p.a;
                                                var29_31 = var5_5;
                                                var32_35 = Utils.a();
                                                var32_35 = var6_6.a((Context)var32_35);
                                                var51_62 = var4_4.getSe();
                                                var23_24 /* !! */  = var32_35;
                                                var5_5 = var13_13.intValue();
                                                var2_2.L$0 = var19_19 /* !! */ ;
                                                var2_2.L$1 = var18_18;
                                                var2_2.L$2 = var17_17;
                                                var2_2.L$3 = var21_22 /* !! */ ;
                                                var2_2.L$4 = var14_14 /* !! */ ;
                                                var2_2.L$5 = var20_21;
                                                var2_2.L$6 = var20_21;
                                                var2_2.L$7 = var15_15;
                                                var2_2.L$8 = var13_13;
                                                var2_2.L$9 = var4_4;
                                                var2_2.L$10 = var4_4;
                                                var2_2.L$11 = var16_16;
                                                var2_2.I$0 = var11_11;
                                                var2_2.I$1 = var10_10;
                                                var2_2.I$2 = var9_9;
                                                var24_25 /* !! */  = var21_22 /* !! */ ;
                                                var3_3 = var29_31;
                                                var2_2.I$3 = var29_31;
                                                var2_2.label = var3_3 = 5;
                                                var21_22 /* !! */  = var32_35;
                                                var21_22 /* !! */  = var32_35.u((String)var19_19 /* !! */ , var51_62, var5_5, (Continuation)var2_2);
                                                var6_6 = var44_55;
                                                if (var21_22 /* !! */  == var44_55) {
                                                    return var44_55;
                                                }
                                                var23_24 /* !! */  = var17_17;
                                                var17_17 = var15_15;
                                                var5_5 = var29_31;
                                                var15_15 = var4_4;
                                                var22_23 /* !! */  = var13_13;
                                                var13_13 = var16_16;
                                                var16_16 = var4_4;
                                                var4_4 = var19_19 /* !! */ ;
                                                var19_19 /* !! */  = var20_21;
lbl462:
                                                // 2 sources

                                                var21_22 /* !! */  = (DownloadBean)var21_22 /* !! */ ;
                                                var15_15.setDownloadBean((DownloadBean)var21_22 /* !! */ );
                                                var19_19 /* !! */ .add(var16_16);
                                                var19_19 /* !! */  = var4_4;
                                                var15_15 = var17_17;
                                                var16_16 = var13_13;
                                                var13_13 = var22_23 /* !! */ ;
                                                var17_17 = var23_24 /* !! */ ;
                                                var21_22 /* !! */  = var24_25 /* !! */ ;
                                            } else {
                                                var24_25 /* !! */  = var21_22 /* !! */ ;
                                                var29_31 = var5_5;
                                                var6_6 = var4_4;
                                            }
                                            var50_61 = var13_13.intValue();
                                            if (var50_61 > var5_5) {
                                                var30_32 = var5_5;
                                                var32_35 = var19_19 /* !! */ ;
                                                var19_19 /* !! */  = var16_16;
                                                var46_57 = var9_9;
                                                var9_9 = var11_11;
                                                var11_11 = var10_10;
                                                var28_30 = var14_14 /* !! */ ;
                                                var42_53 = var5_5;
                                                break block30;
                                            }
                                            var4_4 = var6_6;
                                            var6_6 = var25_27;
lbl489:
                                            // 2 sources

                                            while (true) {
                                                var43_54 = 50;
                                                continue block7;
                                                break;
                                            }
                                        }
                                        var24_25 /* !! */  = var21_22 /* !! */ ;
                                        var29_31 = var5_5;
                                        ** continue;
                                    }
                                    var24_25 /* !! */  = var21_22 /* !! */ ;
                                    var29_31 = var5_5;
                                    var25_27 = var6_6;
                                    var32_35 = var19_19 /* !! */ ;
                                    var6_6 = var4_4;
                                    var19_19 /* !! */  = var16_16;
                                    var46_57 = var9_9;
                                    var9_9 = var11_11;
                                    var11_11 = var10_10;
                                    var28_30 = var14_14 /* !! */ ;
                                    var42_53 = var5_5;
                                    break block30;
                                }
                                var25_27 = var6_6;
                                var6_6 = var4_4;
                                if (var46_57 > var42_53) break block30;
                                var15_15 = var21_22 /* !! */ ;
                                var4_4 = var17_17;
                                var8_8 = var9_9;
                                var3_3 = var42_53;
                                var27_29 = var19_19 /* !! */ ;
                                var19_19 /* !! */  = var32_35;
                                var14_14 /* !! */  = var28_30;
                                var5_5 = var46_57;
lbl520:
                                // 2 sources

                                while (true) {
                                    var47_58 = var15_15.getSe();
                                    var39_48 = var15_15.getVipInfo();
                                    var40_50 = 8;
                                    var34_38 = null;
                                    var37_44 = 0;
                                    var22_23 /* !! */  = var28_30;
                                    var23_24 /* !! */  = var19_19 /* !! */ ;
                                    var48_59 = var46_57;
                                    var28_30 = new VideoDetailMediaSource((String)var19_19 /* !! */ , var47_58, var46_57, null, var39_48, var40_50, null);
                                    var13_13 = Boxing.d(var28_30.getEp());
                                    var13_13 = VideoDetailViewModel.d((VideoDetailViewModel)var18_18, (Integer)var13_13);
                                    var28_30.setName((String)var13_13);
                                    var13_13 = p.a;
                                    var44_55 = var6_6;
                                    var6_6 = Utils.a();
                                    var6_6 = var13_13.a((Context)var6_6);
                                    var43_54 = var28_30.getSe();
                                    var22_23 /* !! */  = var6_6;
                                    var51_62 = var28_30.getEp();
                                    var2_2.L$0 = var19_19 /* !! */ ;
                                    var2_2.L$1 = var18_18;
                                    var2_2.L$2 = var4_4;
                                    var2_2.L$3 = var15_15;
                                    var2_2.L$4 = var14_14 /* !! */ ;
                                    var2_2.L$5 = var20_21;
                                    var2_2.L$6 = var20_21;
                                    var2_2.L$7 = var28_30;
                                    var2_2.L$8 = var28_30;
                                    var2_2.L$9 = var27_29;
                                    var23_24 /* !! */  = var4_4;
                                    var2_2.L$10 = null;
                                    var2_2.L$11 = null;
                                    var2_2.I$0 = var8_8;
                                    var2_2.I$1 = var11_11;
                                    var2_2.I$2 = var5_5;
                                    var2_2.I$3 = var3_3;
                                    var2_2.I$4 = var46_57;
                                    var2_2.label = var50_61 = 4;
                                    var4_4 = var6_6;
                                    var4_4 = var6_6.u((String)var19_19 /* !! */ , var43_54, var51_62, (Continuation)var2_2);
                                    var6_6 = var44_55;
                                    if (var4_4 == var44_55) {
                                        return var44_55;
                                    }
                                    var13_13 = var20_21;
                                    var22_23 /* !! */  = var15_15;
                                    var31_33 = var11_11;
                                    var15_15 = var14_14 /* !! */ ;
                                    var12_12 = var28_30;
                                    var14_14 /* !! */  = var20_21;
                                    var30_32 = var3_3;
                                    var21_22 /* !! */  = var19_19 /* !! */ ;
                                    var26_28 = var46_57;
                                    var16_16 = var23_24 /* !! */ ;
                                    var23_24 /* !! */  = var18_18;
                                    ** continue;
                                    break;
                                }
lbl576:
                                // 1 sources

                                ** GOTO lbl80
                            }
                            break block40;
                        }
                        var4_4 = (DownloadBean)var4_4;
                        var28_30.setDownloadBean((DownloadBean)var4_4);
                        var14_14 /* !! */ .add(var12_12);
                        if (var26_28 != var30_32) {
                            var50_61 = 1;
                            var26_28 += var50_61;
                            var11_11 = var31_33;
                            var20_21 = var13_13;
                            var14_14 /* !! */  = var15_15;
                            var4_4 = var16_16;
                            var15_15 = var22_23 /* !! */ ;
                            var46_57 = var26_28;
                            var19_19 /* !! */  = var21_22 /* !! */ ;
                            var3_3 = var30_32;
                            var5_5 = var7_7;
                            var18_18 = var23_24 /* !! */ ;
                            ** continue;
                        }
                        var42_53 = var30_32;
                        var19_19 /* !! */  = var27_29;
                        var11_11 = var31_33;
                        var20_21 = var13_13;
                        var28_30 = var15_15;
                        var32_35 = var21_22 /* !! */ ;
                        var9_9 = var8_8;
                        var17_17 = var16_16;
                        var21_22 /* !! */  = var22_23 /* !! */ ;
                        var46_57 = var7_7;
                        var18_18 = var23_24 /* !! */ ;
                    }
                    var22_23 /* !! */  = a.a;
                    var50_61 = var20_21.size();
                    var13_13 = new StringBuilder();
                    var13_13.append("--------title:");
                    var13_13.append(var46_57);
                    var15_15 = "-";
                    var13_13.append((String)var15_15);
                    var13_13.append(var42_53);
                    var13_13.append(", list:");
                    var13_13.append(var50_61);
                    var24_25 /* !! */  = var13_13.toString();
                    var37_44 = 4;
                    var38_46 = 0;
                    var39_48 = null;
                    var23_24 /* !! */  = "VideoDetailEpisode";
                    var48_59 = 0;
                    var33_36 /* !! */  = null;
                    a$a.f((a$a)var22_23 /* !! */ , (String)var23_24 /* !! */ , (String)var24_25 /* !! */ , false, var37_44, null);
                    var2_2 = new StringBuilder();
                    var2_2.append(var46_57);
                    var2_2.append((String)var15_15);
                    var2_2.append(var42_53);
                    var2_2 = var2_2.toString();
                    var28_30.put(var2_2, var20_21);
                    VideoDetailViewModel.g((VideoDetailViewModel)var18_18).q(var28_30);
                    var52_63 = 1;
                    var11_11 += var52_63;
                    var2_2 = this;
                    var4_4 = var6_6;
                    var6_6 = var25_27;
                    ** GOTO lbl373
                }
                var2_2 = Unit.a;
                ** while (true)
            }
            var31_34 = false;
            var20_21 = null;
        }
        var19_19 /* !! */ .q(var20_21);
        return Unit.a;
    }
}

