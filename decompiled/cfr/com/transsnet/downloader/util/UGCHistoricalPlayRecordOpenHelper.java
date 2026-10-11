/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import ak.k;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2;
import com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4;
import com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$handleNavigation$1;
import com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$handleNavigation$2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public final class UGCHistoricalPlayRecordOpenHelper {
    public static final UGCHistoricalPlayRecordOpenHelper a;

    static {
        UGCHistoricalPlayRecordOpenHelper uGCHistoricalPlayRecordOpenHelper;
        a = uGCHistoricalPlayRecordOpenHelper = new UGCHistoricalPlayRecordOpenHelper();
    }

    private UGCHistoricalPlayRecordOpenHelper() {
    }

    public static final /* synthetic */ Object a(UGCHistoricalPlayRecordOpenHelper uGCHistoricalPlayRecordOpenHelper, String string2, Integer n8, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Continuation continuation) {
        return uGCHistoricalPlayRecordOpenHelper.f(string2, n8, string3, string4, string5, string6, string7, string8, string9, continuation);
    }

    public static final /* synthetic */ void b(UGCHistoricalPlayRecordOpenHelper uGCHistoricalPlayRecordOpenHelper, String string2, String string3, String string4, DownloadBean downloadBean) {
        uGCHistoricalPlayRecordOpenHelper.g(string2, string3, string4, downloadBean);
    }

    public static final /* synthetic */ void c(UGCHistoricalPlayRecordOpenHelper uGCHistoricalPlayRecordOpenHelper, String string2, String string3, String string4, String string5, String string6, String string7) {
        uGCHistoricalPlayRecordOpenHelper.h(string2, string3, string4, string5, string6, string7);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object f(String var1_1, Integer var2_2, String var3_3, String var4_4, String var5_5, String var6_6, String var7_7, String var8_8, String var9_9, Continuation var10_10) {
        block18: {
            block13: {
                block20: {
                    block21: {
                        block22: {
                            block19: {
                                block14: {
                                    block15: {
                                        block16: {
                                            block17: {
                                                var11_11 = var1_1;
                                                var12_12 = var2_2;
                                                var13_13 = var3_3;
                                                var14_14 = var4_4;
                                                var15_15 = var5_5;
                                                var16_16 = var6_6;
                                                var17_17 = var7_7;
                                                var18_18 = var8_8;
                                                var19_19 = var9_9;
                                                var20_20 = var10_10;
                                                var21_21 = var10_10 instanceof UGCHistoricalPlayRecordOpenHelper$handleNavigation$1;
                                                if (!var21_21) ** GOTO lbl-1000
                                                var22_22 = var10_10;
                                                var22_22 = (UGCHistoricalPlayRecordOpenHelper$handleNavigation$1)var10_10;
                                                var23_23 = var22_22.label;
                                                var24_24 = -1 << -1;
                                                var25_25 = var23_23 & var24_24;
                                                if (var25_25) {
                                                    var22_22.label = var23_23 -= var24_24;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    var22_22 = new UGCHistoricalPlayRecordOpenHelper$handleNavigation$1(this, (Continuation)var20_20);
                                                }
                                                var20_20 = var22_22.result;
                                                var26_26 = IntrinsicsKt.f();
                                                var25_25 = var22_22.label;
                                                var27_27 = true;
                                                if (!var25_25) break block14;
                                                if (var25_25 == var27_27) break block15;
                                                var28_28 = 2 != 0;
                                                if (var25_25 == var28_28) break block16;
                                                var28_28 = 3 != 0;
                                                if (var25_25 != var28_28) break block17;
                                                ResultKt.b(var20_20);
                                                break block18;
                                            }
                                            var11_11 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            throw var11_11;
                                        }
                                        var11_11 = (String)var22_22.L$8;
                                        var12_12 = (String)var22_22.L$7;
                                        var13_13 = (String)var22_22.L$6;
                                        var14_14 = (String)var22_22.L$5;
                                        var15_15 = (String)var22_22.L$4;
                                        var16_16 = (String)var22_22.L$3;
                                        var17_17 = (String)var22_22.L$2;
                                        var18_18 = (Integer)var22_22.L$1;
                                        var19_19 = (String)var22_22.L$0;
                                        ResultKt.b(var20_20);
                                        break block19;
                                    }
                                    var11_11 = (String)var22_22.L$8;
                                    var12_12 = (String)var22_22.L$7;
                                    var13_13 = (String)var22_22.L$6;
                                    var14_14 = (String)var22_22.L$5;
                                    var15_15 = (String)var22_22.L$4;
                                    var16_16 = (String)var22_22.L$3;
                                    var17_17 = (String)var22_22.L$2;
                                    var18_18 = (Integer)var22_22.L$1;
                                    var19_19 = (String)var22_22.L$0;
                                    ResultKt.b(var20_20);
                                    break block20;
                                }
                                ResultKt.b(var20_20);
                                if (var11_11 == null || !(var29_29 = var1_1.length())) break block21;
                                if (var13_13 == null) break block22;
                                var20_20 = DownloadEsHelper.m.a();
                                var22_22.L$0 = var11_11;
                                var22_22.L$1 = var12_12;
                                var22_22.L$2 = var13_13;
                                var22_22.L$3 = var14_14;
                                var22_22.L$4 = var15_15;
                                var22_22.L$5 = var16_16;
                                var22_22.L$6 = var17_17;
                                var22_22.L$7 = var18_18;
                                var22_22.L$8 = var19_19;
                                var22_22.label = var25_25 = 2 != 0;
                                if ((var20_20 = var20_20.p(var13_13, var22_22)) == var26_26) {
                                    return var26_26;
                                }
                                var30_30 = var19_19;
                                var19_19 = var11_11;
                                var11_11 = var30_30;
                                var31_33 = var18_18;
                                var18_18 = var12_12;
                                var12_12 = var31_33;
                                var32_36 = var17_17;
                                var17_17 = var13_13;
                                var13_13 = var32_36;
                                var33_39 = var16_16;
                                var16_16 = var14_14;
                                var14_14 = var33_39;
                            }
                            var20_20 = (DownloadBean)var20_20;
lbl92:
                            // 2 sources

                            while (true) {
                                var34_42 = var20_20;
                                break block13;
                                break;
                            }
                        }
lbl96:
                        // 2 sources

                        while (true) {
                            var34_42 = null;
                            var30_31 = var19_19;
                            var19_19 = var11_11;
                            var11_11 = var30_31;
                            var31_34 = var18_18;
                            var18_18 = var12_12;
                            var12_12 = var31_34;
                            var32_37 = var17_17;
                            var17_17 = var13_13;
                            var13_13 = var32_37;
                            var33_40 = var16_16;
                            var16_16 = var14_14;
                            var14_14 = var33_40;
                            break block13;
                            break;
                        }
                    }
                    ** while (var13_13 == null)
lbl113:
                    // 1 sources

                    var20_20 = DownloadEsHelper.m.a();
                    var22_22.L$0 = var11_11;
                    var22_22.L$1 = var12_12;
                    var22_22.L$2 = var13_13;
                    var22_22.L$3 = var14_14;
                    var22_22.L$4 = var15_15;
                    var22_22.L$5 = var16_16;
                    var22_22.L$6 = var17_17;
                    var22_22.L$7 = var18_18;
                    var22_22.L$8 = var19_19;
                    var22_22.label = var27_27;
                    if ((var20_20 = var20_20.R(var13_13, var22_22)) == var26_26) {
                        return var26_26;
                    }
                    var30_32 = var19_19;
                    var19_19 = var11_11;
                    var11_11 = var30_32;
                    var31_35 = var18_18;
                    var18_18 = var12_12;
                    var12_12 = var31_35;
                    var32_38 = var17_17;
                    var17_17 = var13_13;
                    var13_13 = var32_38;
                    var33_41 = var16_16;
                    var16_16 = var14_14;
                    var14_14 = var33_41;
                }
                var20_20 = (DownloadBean)var20_20;
                ** while (true)
            }
            if (var19_19 != null && (var25_25 = var19_19.length())) {
                var35_43 /* !! */  = SubjectType.SHORT_TV;
                var25_25 = var35_43 /* !! */ .getValue();
                if (var18_18 != null && (var29_29 = var18_18.intValue()) == var25_25) {
                    var29_29 = var27_27;
                } else {
                    var29_29 = false;
                    var20_20 = null;
                }
            } else {
                var20_20 = UGCVideoType.SHORT_TV.getValue();
                var29_29 = Intrinsics.c(var14_14, var20_20);
            }
            if (var34_42 == null || (var25_25 = (boolean)var34_42.isCompleted()) != var27_27) {
                var27_27 = false;
            }
            var35_43 /* !! */  = lg.a.a;
            var36_44 /* !! */  = new StringBuilder();
            var36_44 /* !! */ .append("\n                ");
            var36_44 /* !! */ .append((String)var11_11);
            var36_44 /* !! */ .append(" gotoUGCVideoDetail isDownloaded:");
            var36_44 /* !! */ .append(var27_27);
            var36_44 /* !! */ .append(",isShortTV");
            var36_44 /* !! */ .append(var29_29);
            var36_44 /* !! */ .append("\n                subjectId:");
            var36_44 /* !! */ .append((String)var19_19);
            var36_44 /* !! */ .append(",subjectType:");
            var36_44 /* !! */ .append(var18_18);
            var36_44 /* !! */ .append(",queryVideoId:");
            var36_44 /* !! */ .append(var17_17);
            var36_44 /* !! */ .append(",\n                ugcVideoId:");
            var36_44 /* !! */ .append(var16_16);
            var36_44 /* !! */ .append(",collectionId:");
            var36_44 /* !! */ .append(var15_15);
            var36_44 /* !! */ .append(",ugcVideoType:");
            var36_44 /* !! */ .append(var14_14);
            var36_44 /* !! */ .append(",\n                ops:");
            var36_44 /* !! */ .append(var13_13);
            var36_44 /* !! */ .append(", videoStyle:");
            var36_44 /* !! */ .append((String)var12_12);
            var36_44 /* !! */ .append("\n            ");
            var11_11 = StringsKt.n(var36_44 /* !! */ .toString());
            var37_45 = 4;
            var23_23 = 0;
            var36_44 /* !! */  = "UGCVideoOpen";
            var1_1 = var35_43 /* !! */ ;
            var2_2 = var36_44 /* !! */ ;
            var3_3 = var11_11;
            var4_4 = null;
            var6_6 = null;
            a$a.f((a$a)var35_43 /* !! */ , (String)var36_44 /* !! */ , (String)var11_11, false, var37_45, null);
            var11_11 = y0.c();
            var18_18 = new UGCHistoricalPlayRecordOpenHelper$handleNavigation$2((String)var12_12, var27_27, (DownloadBean)var34_42, var16_16, var17_17, (String)var19_19, var15_15, var13_13, var14_14, var29_29, null);
            var12_12 = null;
            var22_22.L$0 = null;
            var22_22.L$1 = null;
            var22_22.L$2 = null;
            var22_22.L$3 = null;
            var22_22.L$4 = null;
            var22_22.L$5 = null;
            var22_22.L$6 = null;
            var22_22.L$7 = null;
            var22_22.L$8 = null;
            var22_22.label = var38_46 = 3;
            var20_20 = i.g((CoroutineContext)var11_11, (Function2)var18_18, var22_22);
            if (var20_20 == var26_26) {
                return var26_26;
            }
        }
        return var20_20;
    }

    private final void g(String object, String string2, String string3, DownloadBean object2) {
        object = TheRouter.c("/ugc_video/local_detail").K("id", (String)object);
        object2 = ((DownloadBean)object2).getResourceId();
        k.p(((Navigator)object).K("resource_id", (String)object2).K("collection_id", string2).K("ops", string3));
    }

    private final void h(String string2, String string3, String string4, String string5, String string6, String string7) {
        k.p(TheRouter.c("/ugc_video/detail").K("id", string3).K("subject_id", string2).K("collection_id", string4).K("ugcCategory", string6).K("videoStyle", string7).K("ops", string5));
    }

    public final Object d(UGCVideoDetailPlayBean object, VideoDetailPlayBean object2, String string2, Continuation continuation) {
        UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4 uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4;
        i0 i02 = y0.b();
        object = i.g(i02, uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4 = new UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4((UGCVideoDetailPlayBean)object, (VideoDetailPlayBean)object2, string2, null), continuation);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    public final Object e(Object object, String object2, Continuation continuation) {
        UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2 uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2;
        i0 i02 = y0.b();
        object = i.g(i02, uGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2 = new UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$2(object, (String)object2, null), continuation);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

