/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import android.text.TextUtils;
import com.blankj.utilcode.util.o;
import com.cloud.hisavana.sdk.common.util.a0;
import com.transsion.ad.a;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.ps.PSReportUtil;
import com.transsion.ad.ps.PSReportUtil$PSRequestState;
import com.transsion.ad.ps.PSReportUtil$PsDistributeSceneEnum;
import com.transsion.ad.ps.distribute.PsDbManager;
import com.transsion.ad.ps.distribute.PsDistributeRequestManager$analyzeData$1;
import com.transsion.ad.ps.distribute.PsDistributeRequestManager$getPsLinkAdPlan$1;
import com.transsion.ad.ps.distribute.PsDistributeRequestManager$getPsLinkListBySlot$2;
import com.transsion.ad.ps.model.PsLinkAdInfo;
import com.transsion.ad.ps.model.PsLinkDto;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.strategy.h;
import hi.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import org.json.JSONObject;
import qi.a$a;
import qi.b;
import zg.c;

public final class PsDistributeRequestManager {
    public static final PsDistributeRequestManager a;
    private static final Lazy b;
    private static final ConcurrentHashMap c;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        a = concurrentHashMap;
        concurrentHashMap = new ConcurrentHashMap();
        b = LazyKt.b((Function0)((Object)concurrentHashMap));
        c = concurrentHashMap = new ConcurrentHashMap();
    }

    private PsDistributeRequestManager() {
    }

    public static /* synthetic */ qi.a a() {
        return PsDistributeRequestManager.p();
    }

    public static final /* synthetic */ Object b(PsDistributeRequestManager psDistributeRequestManager, String string2, String string3, PsLinkDto psLinkDto, Continuation continuation) {
        return psDistributeRequestManager.h(string2, string3, psLinkDto, continuation);
    }

    public static final /* synthetic */ String c(PsDistributeRequestManager psDistributeRequestManager) {
        return psDistributeRequestManager.k();
    }

    public static final /* synthetic */ JSONObject d(PsDistributeRequestManager psDistributeRequestManager, int n8, int n9, Integer n10) {
        return psDistributeRequestManager.l(n8, n9, n10);
    }

    public static final /* synthetic */ Object e(PsDistributeRequestManager psDistributeRequestManager, String string2, String string3, RecommendInfo recommendInfo, Continuation continuation) {
        return psDistributeRequestManager.m(string2, string3, recommendInfo, continuation);
    }

    public static final /* synthetic */ ConcurrentHashMap f() {
        return c;
    }

    public static final /* synthetic */ qi.a g(PsDistributeRequestManager psDistributeRequestManager) {
        return psDistributeRequestManager.o();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object h(String var1_1, String var2_2, PsLinkDto var3_3, Continuation var4_4) {
        block25: {
            block22: {
                block23: {
                    block18: {
                        block19: {
                            block20: {
                                block21: {
                                    var5_5 = var4_4;
                                    var6_6 = var4_4 instanceof PsDistributeRequestManager$analyzeData$1;
                                    if (!var6_6) ** GOTO lbl-1000
                                    var7_7 = var4_4;
                                    var7_7 = (PsDistributeRequestManager$analyzeData$1)var4_4;
                                    var8_8 = var7_7.label;
                                    var9_9 = -1 << -1;
                                    var10_10 = var8_8 & var9_9;
                                    if (var10_10 != 0) {
                                        var7_7.label = var8_8 -= var9_9;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var7_7 = new PsDistributeRequestManager$analyzeData$1(this, (Continuation)var5_5);
                                    }
                                    var5_5 = var7_7.result;
                                    var11_11 = IntrinsicsKt.f();
                                    var10_10 = var7_7.label;
                                    var12_12 = 3;
                                    var13_13 = 2;
                                    var14_14 = 1;
                                    if (var10_10 == 0) break block18;
                                    if (var10_10 == var14_14) break block19;
                                    if (var10_10 == var13_13) break block20;
                                    if (var10_10 != var12_12) break block21;
                                    var7_7 = (String)var7_7.L$0;
                                    ResultKt.b(var5_5);
                                    break block22;
                                }
                                var5_5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var5_5;
                            }
                            var15_15 = (PsLinkAdPlan)var7_7.L$4;
                            var16_16 = (Iterator)var7_7.L$3;
                            var17_17 = (List)var7_7.L$2;
                            var18_18 = (String)var7_7.L$1;
                            var19_19 = (String)var7_7.L$0;
                            ResultKt.b(var5_5);
                            ** GOTO lbl149
                        }
                        var15_15 = (Iterator)var7_7.L$3;
                        var16_16 = (List)var7_7.L$2;
                        var17_17 = (String)var7_7.L$1;
                        var18_18 = (String)var7_7.L$0;
                        ResultKt.b(var5_5);
                        var19_19 = var18_18;
                        var18_18 = var17_17;
                        var17_17 = var16_16;
                        var16_16 = var15_15;
                        ** GOTO lbl136
                    }
                    ResultKt.b(var5_5);
                    var5_5 = f.a;
                    var20_20 = var5_5.b();
                    if (var20_20) {
                        var16_16 = oi.a.a;
                        var5_5 = this.k();
                        if (var3_3 != null && (var15_15 = var3_3.getData()) != null) {
                            var10_10 = var15_15.size();
                            var15_15 = Boxing.d(var10_10);
                        } else {
                            var10_10 = 0;
                            var15_15 = null;
                        }
                        var17_17 = new StringBuilder();
                        var17_17.append((String)var5_5);
                        var17_17.append(" --> analyzeData() --> PS\u63a5\u53e3\u8fd4\u56de --> psScene = ");
                        var5_5 = var1_1;
                        var17_17.append(var1_1);
                        var17_17.append(" --> adPlanId = ");
                        var21_21 = var2_2;
                        var17_17.append(var2_2);
                        var17_17.append(" --> data.size = ");
                        var17_17.append(var15_15);
                        var15_15 = " --> \u5f00\u59cb\u589e\u91cf\u66f4\u65b0";
                        var17_17.append((String)var15_15);
                        var17_17 = var17_17.toString();
                        var22_22 = 6;
                        var23_23 /* !! */  = null;
                        var24_24 = 0;
                        var18_18 = null;
                        var19_19 = null;
                        oi.a.k((oi.a)var16_16, (String)var17_17, 0, false, var22_22, null);
                    } else {
                        var5_5 = var1_1;
                        var21_21 = var2_2;
                    }
                    var15_15 = new ArrayList();
                    if (var3_3 == null || (var16_16 = var3_3.getData()) == null) break block23;
                    var16_16 = ((Iterable)var16_16).iterator();
                    while (var25_25 = var16_16.hasNext()) {
                        block24: {
                            var17_17 = (RecommendInfo)var16_16.next();
                            var18_18 = qi.b.a;
                            var24_24 = var18_18.n();
                            if (var24_24 == 0 && (var24_24 = TextUtils.isEmpty((CharSequence)(var18_18 = var17_17.getGpLink()))) != 0) {
                                var26_26 = oi.a.a;
                                var17_17 = PsDistributeRequestManager.a.k();
                                var18_18 = new StringBuilder();
                                var18_18.append((String)var17_17);
                                var17_17 = " --> analyzeData() --> \u5982\u679c\u4e0d\u652f\u6301pslink \u4e14\u6ca1\u6709gplink\u94fe\u63a5 \u8fc7\u6ee4\u6389\u5546\u5355";
                                var18_18.append((String)var17_17);
                                var27_27 = var18_18.toString();
                                var28_28 = 4;
                                var29_29 = 6;
                                oi.a.k(var26_26, var27_27, var29_29, false, var28_28, null);
                                continue;
                            }
                            var30_30 = var17_17.getId();
                            var32_31 = new StringBuilder();
                            var32_31.append((String)var5_5);
                            var32_31.append(var30_30);
                            var24_24 = var32_31.toString().hashCode();
                            var18_18 = Boxing.d(var24_24);
                            var15_15.add(var18_18);
                            var18_18 = PsDistributeRequestManager.a;
                            var7_7.L$0 = var5_5;
                            var7_7.L$1 = var21_21;
                            var7_7.L$2 = var15_15;
                            var7_7.L$3 = var16_16;
                            var7_7.L$4 = null;
                            var7_7.label = var14_14;
                            var17_17 = super.m((String)var5_5, (String)var21_21, (RecommendInfo)var17_17, (Continuation)var7_7);
                            if (var17_17 == var11_11) {
                                return var11_11;
                            }
                            var19_19 = var5_5;
                            var5_5 = var17_17;
                            var18_18 = var21_21;
                            var17_17 = var15_15;
lbl136:
                            // 2 sources

                            var15_15 = var5_5;
                            var15_15 = (PsLinkAdPlan)var5_5;
                            if (var15_15 != null) {
                                var5_5 = PsDbManager.a;
                                var7_7.L$0 = var19_19;
                                var7_7.L$1 = var18_18;
                                var7_7.L$2 = var17_17;
                                var7_7.L$3 = var16_16;
                                var7_7.L$4 = var15_15;
                                var7_7.label = var13_13;
                                if ((var5_5 = var5_5.j((PsLinkAdPlan)var15_15, (Continuation)var7_7)) == var11_11) {
                                    return var11_11;
                                } else {
                                    ** GOTO lbl149
                                }
                            }
                            break block24;
lbl149:
                            // 3 sources

                            var5_5 = f.a;
                            var20_20 = var5_5.b();
                            if (var20_20) {
                                var32_31 = oi.a.a;
                                var5_5 = PsDistributeRequestManager.a.k();
                                var23_23 /* !! */  = new StringBuilder();
                                var23_23 /* !! */ .append((String)var5_5);
                                var5_5 = " --> analyzeData() --> PS\u63a5\u53e3\u8fd4\u56de --> \u6570\u636e\u5e93\u66f4\u65b0 --> it = ";
                                var23_23 /* !! */ .append((String)var5_5);
                                var23_23 /* !! */ .append(var15_15);
                                var23_23 /* !! */  = var23_23 /* !! */ .toString();
                                var33_32 = 6;
                                var29_29 = 0;
                                var21_21 = null;
                                var26_26 = null;
                                oi.a.k((oi.a)var32_31, (String)var23_23 /* !! */ , 0, false, var33_32, null);
                            }
                        }
                        var15_15 = var17_17;
                        var21_21 = var18_18;
                        var5_5 = var19_19;
                    }
                }
                var34_33 = var15_15;
                var34_33 = (Collection)var15_15;
                var13_13 = (int)var34_33.isEmpty();
                if (var13_13 != 0) break block25;
                var34_33 = PsDbManager.a;
                var7_7.L$0 = var5_5;
                var7_7.L$1 = null;
                var7_7.L$2 = null;
                var7_7.L$3 = null;
                var7_7.L$4 = null;
                var7_7.label = var12_12;
                if ((var7_7 = var34_33.c((String)var5_5, (List)var15_15, (Continuation)var7_7)) == var11_11) {
                    return var11_11;
                }
                var7_7 = var5_5;
            }
            var5_5 = var7_7;
        }
        if (var6_6 = (var7_7 = f.a).b()) {
            var11_11 = oi.a.a;
            var7_7 = this.k();
            var15_15 = new StringBuilder();
            var15_15.append((String)var7_7);
            var7_7 = " --> analyzeData() --> \u5220\u9664\u6570\u636e\u5e93\u65e0\u6548Offer --> sceneStr = ";
            var15_15.append((String)var7_7);
            var15_15.append((String)var5_5);
            var15_15 = var15_15.toString();
            var14_14 = 6;
            var12_12 = 0;
            var13_13 = 0;
            var34_33 = null;
            oi.a.k((oi.a)var11_11, (String)var15_15, 0, false, var14_14, null);
        }
        return Unit.a;
    }

    private final String i(String string2) {
        String string3 = a0.c(string2);
        Object object = com.transsion.ad.a.a.a();
        char c9 = File.separatorChar;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(c9);
        stringBuilder.append(string3);
        stringBuilder.append(".");
        stringBuilder.append("mineType");
        string3 = stringBuilder.toString();
        object = ti.h.a;
        boolean bl = ((ti.h)object).h(string3);
        if (bl) {
            return string3;
        }
        object = h.a;
        boolean bl2 = ((h)object).a(string2, string3);
        if (!bl2) {
            string3 = "";
        }
        return string3;
    }

    private final boolean j(MbAdImage object) {
        long l8;
        long l9;
        long l10;
        String string2 = ((MbAdImage)object).getUrl();
        String string3 = a0.c(string2);
        Object object2 = com.transsion.ad.a.a.a();
        char c9 = File.separatorChar;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(c9);
        stringBuilder.append(string3);
        stringBuilder.append(".");
        stringBuilder.append("mineType");
        string3 = stringBuilder.toString();
        object2 = new File(string3);
        c9 = (char)(((File)object2).isFile() ? 1 : 0);
        boolean bl = true;
        long l11 = 0L;
        if (c9 != '\u0000' && (c9 = (char)(((File)object2).exists() ? 1 : 0)) != '\u0000' && (c9 = (char)((l10 = (l9 = ((File)object2).length()) - l11) == 0L ? 0 : (l10 < 0L ? -1 : 1))) > '\u0000') {
            ((MbAdImage)object).setPath(string3);
            return bl;
        }
        h h9 = h.a;
        boolean bl2 = h9.a(string2, string3);
        long l12 = ((File)object2).length();
        if (bl2 && (l8 = l12 == l11 ? 0 : (l12 < l11 ? -1 : 1)) > 0) {
            ((MbAdImage)object).setPath(string3);
            return bl;
        }
        oi.a a9 = oi.a.a;
        object = this.k();
        stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> downloadAdPlan() --> \u56fe\u7247\u7d20\u6750\u4e0b\u8f7d\u5931\u8d25 --  downloadFileSuccess = ");
        stringBuilder.append(bl2);
        stringBuilder.append(" -- localFileSize = ");
        stringBuilder.append(l12);
        stringBuilder.append(" -- destination = ");
        stringBuilder.append(string3);
        String string4 = stringBuilder.toString();
        oi.a.k(a9, string4, 6, false, 4, null);
        return false;
    }

    private final String k() {
        String string2 = PsDistributeRequestManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final JSONObject l(int n8, int n9, Integer object) {
        JSONObject jSONObject = new JSONObject();
        String string2 = "mb";
        jSONObject.put("bu", string2);
        String string3 = "pageIndex";
        jSONObject.put(string3, n8);
        jSONObject.put("pageSize", n9);
        n9 = 1;
        jSONObject.put("media", n9);
        jSONObject.put("scene", object);
        Object object2 = qi.a.a;
        long l8 = System.currentTimeMillis();
        object2 = ((a$a)object2).a(l8).entrySet().iterator();
        while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
            Map.Entry entry = (Map.Entry)object2.next();
            object = (String)entry.getKey();
            entry = entry.getValue();
            jSONObject.put((String)object, entry);
        }
        return jSONObject;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object m(String var1_1, String var2_2, RecommendInfo var3_3, Continuation var4_4) {
        block15: {
            block16: {
                var5_5 = this;
                var6_6 /* !! */  = var1_1;
                var7_7 = var2_2;
                var8_8 = var3_3;
                var9_9 = var4_4;
                var10_10 = var4_4 instanceof PsDistributeRequestManager$getPsLinkAdPlan$1;
                if (var10_10 != 0) {
                    var11_11 = var4_4;
                    var11_11 = (PsDistributeRequestManager$getPsLinkAdPlan$1)var4_4;
                    var12_12 = var11_11.label;
                    var13_13 = -1 << -1;
                    var14_14 = var12_12 & var13_13;
                    if (var14_14 != 0) {
                        var11_11.label = var12_12 -= var13_13;
lbl15:
                        // 2 sources

                        while (true) {
                            continue;
                            break;
                        }
                    }
                }
                var11_11 = new PsDistributeRequestManager$getPsLinkAdPlan$1((PsDistributeRequestManager)var5_5, (Continuation)var9_9);
                ** while (true)
                var15_15 = var11_11;
                var9_9 = var11_11.result;
                var16_16 = IntrinsicsKt.f();
                var10_10 = var11_11.label;
                var17_17 = 1;
                var18_18 = null;
                if (var10_10 == 0) break block15;
                if (var10_10 != var17_17) break block16;
                var11_11 = (PsLinkAdPlan)var11_11.L$3;
                var7_7 = (RecommendInfo)var15_15.L$2;
                var19_19 = (String)var15_15.L$1;
                var6_6 /* !! */  = (String)var15_15.L$0;
                ResultKt.b(var9_9);
                var5_5 = var6_6 /* !! */ ;
                var20_20 = var19_19;
                var19_19 = var7_7;
                var7_7 = var20_20;
                ** GOTO lbl123
            }
            var9_9 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var9_9;
        }
        ResultKt.b(var9_9);
        var9_9 = PSReportUtil.a;
        var11_11 = PSReportUtil$PSRequestState.REQUEST_TRIGGER;
        var9_9.c((PSReportUtil$PSRequestState)var11_11, var8_8, var6_6 /* !! */ , (String)var7_7);
        var11_11 = var3_3.getDetail();
        var21_21 = 4095;
        var22_22 = null;
        var23_23 = null;
        var24_24 = null;
        var25_25 = null;
        var26_26 = null;
        var27_27 = null;
        var28_28 = null;
        var29_29 = null;
        var19_19 = new MbAdImage(null, null, null, null, null, null, null, null, null, null, null, null, var21_21, null);
        var30_30 = var3_3.getShowContent();
        if (var30_30 == null) {
            if (var11_11 != null) {
                var30_30 = var11_11.getImg0();
            } else {
                var14_14 = 0;
                var30_30 = null;
            }
        }
        var19_19.setUrl((String)var30_30);
        var14_14 = (int)super.j((MbAdImage)var19_19);
        if (var14_14 != 0) {
            var22_22 = var3_3.getName();
            var23_23 = var3_3.getIconUrl();
            var9_9 = var3_3.getIconUrl();
            var24_24 = super.i((String)var9_9);
            var25_25 = var11_11 != null ? (var9_9 = var11_11.getName()) : null;
            var26_26 = var11_11 != null ? (var9_9 = var11_11.getSimpleDescription()) : null;
            var27_27 = var3_3.getButtonText();
            var28_28 = var19_19.getUrl();
            var29_29 = var19_19.getPath();
            var31_31 = new PsLinkAdInfo(var22_22, var23_23, var24_24, (String)var25_25, (String)var26_26, var27_27, var28_28, var29_29);
            var32_32 = var3_3.getId();
            var19_19 = new StringBuilder();
            var19_19.append(var6_6 /* !! */ );
            var19_19.append(var32_32);
            var10_10 = var34_33 = var19_19.toString().hashCode();
            var9_9 = var35_34;
            var19_19 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_PS.getValue();
            var36_35 = var3_3.getId();
            var30_30 = String.valueOf(var36_35);
            var31_31 = o.j(var31_31);
            var38_36 = o.j(var3_3);
            var39_37 = System.currentTimeMillis();
            var41_38 = Boxing.e(var39_37);
            var42_39 = var3_3.getShowMax();
            var43_40 = var35_34;
            var35_34 = var42_39;
            var44_41 /* !! */  = var3_3.getClickMax();
            var45_42 = var3_3.getShowHours();
            var46_43 = var3_3.isOffer();
            var47_44 = 28672;
            var48_45 = var16_16;
            var16_16 = null;
            var49_46 = var15_15;
            var15_15 = null;
            var8_8 = null;
            var42_39 = null;
            var7_7 = var2_2;
            var5_5 = var6_6 /* !! */ ;
            var6_6 /* !! */  = var1_1;
            var9_9 = new PsLinkAdPlan(var34_33, var2_2, (String)var19_19, var1_1, 0, (String)var30_30, (String)var31_31, var38_36, var41_38, (Integer)var35_34, (Integer)var44_41 /* !! */ , var45_42, 0, 0, null, var46_43, var47_44, null);
            var9_9 = PsDbManager.a;
            var11_11 = var49_46;
            var49_46.L$0 = var5_5;
            var49_46.L$1 = var2_2;
            var19_19 = var3_3;
            var49_46.L$2 = var3_3;
            var6_6 /* !! */  = var43_40;
            var49_46.L$3 = var43_40;
            var49_46.label = 1;
            var13_13 = var34_33;
            var9_9 = var9_9.g(var34_33, var49_46);
            var11_11 = var48_45;
            if (var9_9 == var48_45) {
                return var48_45;
            }
            var11_11 = var43_40;
lbl123:
            // 2 sources

            var9_9 = (PsLinkAdPlan)var9_9;
            var6_6 /* !! */  = " --> getPsLinkAdPlan() --> name = ";
            if (var9_9 == null) {
                var9_9 = f.a;
                var50_47 = var9_9.b();
                if (var50_47) {
                    var16_16 = oi.a.a;
                    var9_9 = this.k();
                    var30_30 = var19_19.getDetail();
                    if (var30_30 != null) {
                        var18_18 = var30_30.getName();
                    }
                    var30_30 = var18_18;
                    var31_31 = new StringBuilder();
                    var31_31.append((String)var9_9);
                    var31_31.append(var6_6 /* !! */ );
                    var31_31.append((String)var18_18);
                    var9_9 = " --> \u6570\u636e\u5e93 \u4e0d\u5b58\u5728 --> \u76f4\u63a5\u4fdd\u5b58";
                    var31_31.append((String)var9_9);
                    var30_30 = var31_31.toString();
                    var51_48 = 6;
                    var52_50 = false;
                    var35_34 = null;
                    var31_31 = null;
                    var53_52 = false;
                    var38_36 = null;
                    oi.a.k((oi.a)var16_16, (String)var30_30, 0, false, var51_48, null);
                }
            } else {
                var16_16 = f.a;
                var13_13 = (int)var16_16.b();
                if (var13_13 != 0) {
                    var30_30 = oi.a.a;
                    var16_16 = this.k();
                    var31_31 = var19_19.getDetail();
                    if (var31_31 != null) {
                        var18_18 = var31_31.getName();
                    }
                    var31_31 = var18_18;
                    var53_53 = var9_9.getShowedTimes();
                    var51_49 = var9_9.getClickedTimes();
                    var35_34 = var9_9.getShowDate();
                    var44_41 /* !! */  = new StringBuilder();
                    var44_41 /* !! */ .append((String)var16_16);
                    var44_41 /* !! */ .append(var6_6 /* !! */ );
                    var44_41 /* !! */ .append((String)var18_18);
                    var44_41 /* !! */ .append(" --> \u6570\u636e\u5e93 \u5b58\u5728\u3001\u66ff\u6362\u6570\u636e\u518d\u4fdd\u5b58 --> showedTimes = ");
                    var44_41 /* !! */ .append(var53_53);
                    var44_41 /* !! */ .append(" --> clickedTimes = ");
                    var44_41 /* !! */ .append(var51_49);
                    var6_6 /* !! */  = " --> showDate = ";
                    var44_41 /* !! */ .append(var6_6 /* !! */ );
                    var44_41 /* !! */ .append((String)var35_34);
                    var31_31 = var44_41 /* !! */ .toString();
                    var52_51 = 6;
                    var34_33 = 0;
                    var44_41 /* !! */  = null;
                    var53_53 = 0;
                    var38_36 = null;
                    var51_49 = 0;
                    var41_38 = null;
                    oi.a.k((oi.a)var30_30, (String)var31_31, 0, false, var52_51, null);
                }
                var54_54 = var9_9.getShowedTimes();
                var11_11.setShowedTimes(var54_54);
                var54_54 = var9_9.getClickedTimes();
                var11_11.setClickedTimes(var54_54);
                var9_9 = var9_9.getShowDate();
                var11_11.setShowDate((String)var9_9);
            }
            var9_9 = PSReportUtil.a;
            var6_6 /* !! */  = PSReportUtil$PSRequestState.REQUEST_SUCCESS;
            var9_9.c((PSReportUtil$PSRequestState)var6_6 /* !! */ , (RecommendInfo)var19_19, (String)var5_5, (String)var7_7);
            var18_18 = var11_11;
        } else {
            var5_5 = var6_6 /* !! */ ;
            var19_19 = var8_8;
            var11_11 = PSReportUtil$PSRequestState.REQUEST_FAIL;
            var9_9.c((PSReportUtil$PSRequestState)var11_11, var8_8, var6_6 /* !! */ , (String)var7_7);
        }
        return var18_18;
    }

    private final qi.a o() {
        return (qi.a)b.getValue();
    }

    private static final qi.a p() {
        return (qi.a)zg.c.e.a().h(qi.a.class);
    }

    public final Object n(int n8, int n9, Integer n10, String string2, Continuation continuation) {
        PsDistributeRequestManager$getPsLinkListBySlot$2 psDistributeRequestManager$getPsLinkListBySlot$2;
        Object object = c;
        boolean bl = true;
        Object object2 = Boxing.a(bl);
        if ((object = ((ConcurrentHashMap)object).putIfAbsent(n10, object2)) != null) {
            Object object3 = f.a;
            n8 = ((f)object3).b() ? 1 : 0;
            if (n8 != 0) {
                object = oi.a.a;
                object3 = this.k();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object3);
                stringBuilder.append(" --> getPsLinkListBySlot() --> psScene=");
                stringBuilder.append(n10);
                object3 = " --> \u6b63\u5728\u8bf7\u6c42\u4e2d\uff0c\u5df2\u62e6\u622a";
                stringBuilder.append((String)object3);
                object2 = stringBuilder.toString();
                int n11 = 4;
                Object var12_14 = null;
                int n12 = 5;
                oi.a.k((oi.a)object, (String)object2, n12, false, n11, null);
            }
            return Unit.a;
        }
        object = PSReportUtil.a;
        object2 = PSReportUtil$PSRequestState.REQUEST_TRIGGER;
        Object object4 = String.valueOf(n10);
        String string3 = PSReportUtil$PsDistributeSceneEnum.PS_DISTRIBUTE_SCENE_AD_PLAN.getValue();
        ((PSReportUtil)object).d((PSReportUtil$PSRequestState)((Object)object2), null, null, (String)object4, string3);
        object = y0.b();
        object2 = psDistributeRequestManager$getPsLinkListBySlot$2;
        int n13 = n8;
        object4 = n10;
        string3 = string2;
        psDistributeRequestManager$getPsLinkListBySlot$2 = new PsDistributeRequestManager$getPsLinkListBySlot$2(n8, n9, n10, string2, null);
        Object object5 = i.g((CoroutineContext)object, psDistributeRequestManager$getPsLinkListBySlot$2, continuation);
        Object object6 = IntrinsicsKt.f();
        if (object5 == object6) {
            return object5;
        }
        return Unit.a;
    }
}

