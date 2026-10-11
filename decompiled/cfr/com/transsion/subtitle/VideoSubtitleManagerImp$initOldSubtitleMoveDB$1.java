/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleBean;
import com.transsion.baselib.report.a;
import com.transsion.baselib.report.launch.b;
import com.transsion.subtitle.VideoSubtitleManagerImp;
import com.transsion.subtitle.helper.e;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class VideoSubtitleManagerImp$initOldSubtitleMoveDB$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ VideoSubtitleManagerImp this$0;

    VideoSubtitleManagerImp$initOldSubtitleMoveDB$1(VideoSubtitleManagerImp videoSubtitleManagerImp, Continuation continuation) {
        this.this$0 = videoSubtitleManagerImp;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoSubtitleManagerImp videoSubtitleManagerImp = this.this$0;
        object = new VideoSubtitleManagerImp$initOldSubtitleMoveDB$1(videoSubtitleManagerImp, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoSubtitleManagerImp$initOldSubtitleMoveDB$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoSubtitleManagerImp$initOldSubtitleMoveDB$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block24: {
            block23: {
                block19: {
                    block20: {
                        block21: {
                            block22: {
                                var2_2 = this;
                                var3_3 = IntrinsicsKt.f();
                                var4_4 = this.label;
                                var5_5 = 3;
                                var6_6 = 4.2E-45f;
                                var7_7 = 2;
                                var8_8 = 2.8E-45f;
                                var9_9 = 1;
                                if (var4_4 == 0) break block19;
                                if (var4_4 == var9_9) break block20;
                                if (var4_4 == var7_7) break block21;
                                if (var4_4 != var5_5) break block22;
                                var10_10 = (SubtitleDownloadTable)this.L$2;
                                var10_10 = (Iterator)this.L$1;
                                var11_11 = (String)this.L$0;
                                ResultKt.b(var1_1);
                                while (true) {
                                    var7_7 = var5_5;
                                    var8_8 = var6_6;
                                    ** GOTO lbl213
                                    break;
                                }
                            }
                            var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var3_3;
                        }
                        var10_10 = (SubtitleBean)this.L$2;
                        var11_11 = (Iterator)this.L$1;
                        var12_12 = (String)this.L$0;
                        ResultKt.b(var1_1);
                        var13_13 = var1_1;
                        ** GOTO lbl76
                    }
                    ResultKt.b(var1_1);
                    var10_10 = var1_1;
                    break block23;
                }
                ResultKt.b(var1_1);
                var10_10 = VideoSubtitleManagerImp.q(this.this$0);
                this.label = var9_9;
                var10_10 = var10_10.b(this);
                if (var10_10 == var3_3) {
                    return var3_3;
                }
            }
            var10_10 = (List)var10_10;
            var11_11 = b.a.b();
            var12_12 = "subtitle_old_db_move";
            var11_11.putBoolean((String)var12_12, (boolean)var9_9);
            var11_11 = var10_10;
            var11_11 = (Collection)var10_10;
            if (var11_11 == null || (var14_14 = var11_11.isEmpty())) break block24;
            var11_11 = e.a().getLanguage();
            Intrinsics.e(var11_11);
            var15_15 = e.c((String)var11_11, (List)var10_10);
            if (!var15_15 && !(var15_15 = e.c((String)(var11_11 = "en"), var10_10))) {
                var14_14 = false;
                var11_11 = null;
            }
            var10_10 = var10_10.iterator();
            while (var15_15 = var10_10.hasNext()) {
                block27: {
                    block26: {
                        block25: {
                            if ((var13_13 = (var12_12 = (SubtitleBean)var10_10.next()).getSubjectId()) == null || (var16_16 = var13_13.length()) == 0) ** continue;
                            var13_13 = DownloadEsHelper.m.a();
                            var17_17 = var12_12.getSubjectId();
                            Intrinsics.e(var17_17);
                            var18_18 = var12_12.getSe();
                            var19_19 = var12_12.getEp();
                            var2_2.L$0 = var11_11;
                            var2_2.L$1 = var10_10;
                            var2_2.L$2 = var12_12;
                            var2_2.label = var7_7;
                            var13_13 = var13_13.J((String)var17_17, var18_18, var19_19, var2_2);
                            if (var13_13 == var3_3) {
                                return var3_3;
                            }
                            var20_20 = var11_11;
                            var11_11 = var10_10;
                            var10_10 = var12_12;
                            var12_12 = var20_20;
lbl76:
                            // 2 sources

                            var13_13 = (DownloadBean)var13_13;
                            if (var13_13 != null) break block25;
                            var13_13 = lg.a.a;
                            var17_17 = a.a.a();
                            var21_21 = VideoSubtitleManagerImp.p(var2_2.this$0);
                            var10_10 = var10_10.getSubjectId();
                            var22_22 = new StringBuilder();
                            var22_22.append(var21_21);
                            var21_21 = " \u8f6c\u79fb\u6570\u636e\u5e93,\u8d44\u6e90\u4e3a\u7a7a\uff0csubjectId:";
                            var22_22.append(var21_21);
                            var22_22.append((String)var10_10);
                            var10_10 = var22_22.toString();
                            var13_13.c((String)var17_17, (String)var10_10, (boolean)var9_9);
                            break block26;
                        }
                        if (var12_12 == null || (var23_23 = Intrinsics.c(var12_12, var17_17 = var10_10.getLan())) != 0 || (var23_23 = var10_10.isDownloaded()) == 0) break block27;
                    }
                    var10_10 = var11_11;
                    var11_11 = var12_12;
                    continue;
                }
                var23_23 = var13_13.isUGCVideo();
                var18_18 = 4;
                var24_24 = var23_23 != 0 ? var18_18 : ((var23_23 = var13_13.isStream()) != 0 ? var7_7 : var9_9);
                var25_25 = var10_10.getResourceId();
                var26_26 = var13_13.getSubtitleResId();
                var23_23 = var13_13.isOutside();
                if (var23_23 != 0) {
                    var17_17 = var13_13.getPostIdNotNull();
lbl108:
                    // 3 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var17_17 = var13_13.getPostId();
                if (var17_17 != null) ** GOTO lbl108
                var17_17 = var13_13.getResourceId();
                ** continue;
                var27_27 = var17_17;
                var17_17 = var10_10.getUrl();
                var22_22 = "";
                var28_28 = var17_17 == null ? var22_22 : var17_17;
                var29_29 = var10_10.getPath();
                var30_30 = var10_10.getLan();
                var31_31 = var10_10.getLanName();
                var32_32 = var10_10.getName();
                var33_33 = var10_10.getSize();
                var17_17 = var13_13.getSubjectId();
                if (var17_17 == null) {
                    var17_17 = var10_10.getSubjectId();
                }
                var34_34 = var17_17;
                var35_35 = var10_10.getEp();
                var36_36 = var10_10.getSe();
                var17_17 = var13_13.getName();
                var37_37 = var17_17 == null ? var22_22 : var17_17;
                var23_23 = var10_10.getStatus();
                var19_19 = 5;
                if (var23_23 != var9_9) {
                    if (var23_23 != var7_7) {
                        if (var23_23 != var5_5) {
                            var23_23 = 0;
                            var17_17 = null;
lbl138:
                            // 2 sources

                            while (true) {
                                var38_38 = var23_23;
                                break;
                            }
                        } else {
                            var38_38 = var7_7;
                        }
                    } else {
                        var38_38 = var19_19;
                    }
                } else {
                    var23_23 = 6;
                    ** continue;
                }
                var4_4 = var10_10.getType();
                var39_39 = var4_4 != var7_7 ? (var4_4 != var5_5 ? (var4_4 != var18_18 ? (var4_4 != var19_19 ? var9_9 : var19_19) : var18_18) : var5_5) : var7_7;
                var40_40 = var13_13.getUgcVideoId();
                var41_41 = var13_13.getUgcVideoCollectionId();
                var42_42 = var13_13.getOps();
                var22_22 = var10_10;
                var43_43 = 7635328;
                var10_10 = new SubtitleDownloadTable(var25_25, var24_24, var26_26, var30_30, var31_31, (String)var28_28, var33_33, null, null, var39_39, var27_27, var32_32, var34_34, var35_35, var36_36, 0, (String)var37_37, var38_38, null, var29_29, null, null, 0, var40_40, var41_41, var42_42, var43_43, null);
                var13_13 = var2_2.this$0;
                var17_17 = lg.a.a;
                var21_21 = a.a.a();
                var13_13 = VideoSubtitleManagerImp.p((VideoSubtitleManagerImp)var13_13);
                var22_22 = var10_10.getName();
                var25_25 = var10_10.getSubjectId();
                var24_24 = var10_10.getEp();
                var44_44 = var10_10.getSe();
                var30_30 = var10_10.getLan();
                var7_7 = var10_10.getType();
                var5_5 = var10_10.getStatus();
                var45_45 = new StringBuilder();
                var45_45.append((String)var13_13);
                var45_45.append(" \u8f6c\u79fb\u6570\u636e\u5e93,name = ");
                var45_45.append((String)var22_22);
                var45_45.append(" subjectId:");
                var45_45.append(var25_25);
                var45_45.append(" ep:");
                var45_45.append(var24_24);
                var45_45.append(" se:");
                var45_45.append(var44_44);
                var45_45.append("\uff0csubLan:");
                var45_45.append(var30_30);
                var13_13 = "\uff0ctype:";
                var45_45.append((String)var13_13);
                var45_45.append(var7_7);
                var46_46 = "\uff0cstatus:";
                var45_45.append(var46_46);
                var45_45.append(var5_5);
                var47_48 = var45_45.toString();
                var17_17.c(var21_21, (String)var47_48, true);
                var47_48 = SubtitleDownloadManager.a;
                var2_2.L$0 = var12_12;
                var2_2.L$1 = var11_11;
                var2_2.L$2 = var10_10;
                var7_7 = 3;
                var8_8 = 4.2E-45f;
                var2_2.label = var7_7;
                var10_10 = var47_48.m((SubtitleDownloadTable)var10_10, var2_2);
                if (var10_10 == var3_3) {
                    return var3_3;
                }
                var10_10 = var11_11;
                var11_11 = var12_12;
lbl213:
                // 2 sources

                var5_5 = var7_7;
                var6_6 = var8_8;
                var7_7 = 2;
                var8_8 = 2.8E-45f;
                var9_9 = 1;
            }
            return Unit.a;
        }
        var3_3 = lg.a.a;
        var10_10 = a.a.a();
        var47_49 = VideoSubtitleManagerImp.p(var2_2.this$0);
        var46_47 = new StringBuilder();
        var46_47.append(var47_49);
        var46_47.append(" \u8f6c\u79fb\u6570\u636e\u5e93, \u539f\u59cb\u6570\u636e\u5e93\u5217\u8868\u4e3a\u7a7a");
        var47_49 = var46_47.toString();
        var3_3.c((String)var10_10, var47_49, true);
        return Unit.a;
    }
}

