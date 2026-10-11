/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.transsion.ad.MBAd;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.ps.distribute.PsAdPlanRetryManager;
import com.transsion.ad.ps.distribute.PsDbManager;
import com.transsion.ad.ps.distribute.PsOfferProvider$getAvailablePsOffer$1;
import com.transsion.ad.ps.distribute.PsOfferProvider$getPsAdPlans$1;
import com.transsion.ad.ps.model.PSAdTypeEnum;
import com.transsion.ad.ps.model.PsLinkAdInfo;
import com.transsion.ad.ps.model.RecommendInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oi.a;
import ti.e;
import ti.p;

public final class PsOfferProvider {
    public static final PsOfferProvider a;

    static {
        PsOfferProvider psOfferProvider;
        a = psOfferProvider = new PsOfferProvider();
    }

    private PsOfferProvider() {
    }

    public static final /* synthetic */ Object a(PsOfferProvider psOfferProvider, AdPlans adPlans2, Continuation continuation) {
        return psOfferProvider.c(adPlans2, continuation);
    }

    private final void b(AdPlans adPlans2, AdMaterialList adMaterialList2, PsLinkAdPlan psLinkAdPlan) {
        AdPlans adPlans3 = adPlans2;
        Object object = adMaterialList2;
        if (psLinkAdPlan != null) {
            String string2;
            String string3;
            PsLinkAdInfo psLinkAdInfo = (PsLinkAdInfo)o.d(psLinkAdPlan.getPsLinkAdInfoStr(), PsLinkAdInfo.class);
            Object object2 = (RecommendInfo)o.d(psLinkAdPlan.getPsInfoJson(), RecommendInfo.class);
            adMaterialList2.setPsLinkAdPlan(psLinkAdPlan);
            adMaterialList2.setDownloadMaterialSuccess(true);
            adMaterialList2.setType("TextAdMaterial");
            String string4 = null;
            Object object3 = psLinkAdInfo != null ? psLinkAdInfo.getTitle() : null;
            ((AdMaterialList)object).setTitle((String)object3);
            object3 = psLinkAdInfo != null ? psLinkAdInfo.getDesc() : null;
            ((AdMaterialList)object).setDesc((String)object3);
            ((AdMaterialList)object).setPsRecommendInfo((RecommendInfo)object2);
            if (psLinkAdInfo != null) {
                object3 = psLinkAdInfo.getUrl();
                string3 = object3;
            } else {
                string3 = null;
            }
            if (psLinkAdInfo != null) {
                object3 = psLinkAdInfo.getPath();
                string2 = object3;
            } else {
                string2 = null;
            }
            int n8 = 3581;
            String string5 = null;
            String string6 = null;
            int n9 = 0;
            object2 = new MbAdImage(null, string3, null, null, null, null, null, null, null, string2, null, null, n8, null);
            ((AdMaterialList)object).setImage((MbAdImage)object2);
            object2 = psLinkAdInfo != null ? psLinkAdInfo.getButtonText() : null;
            ((AdMaterialList)object).setButtonText((String)object2);
            if (adPlans3 != null) {
                object = psLinkAdInfo != null ? psLinkAdInfo.getAdvertiserName() : null;
                adPlans3.setAdvertiserName((String)object);
                object = psLinkAdInfo != null ? psLinkAdInfo.getAdvertiserAvatar() : null;
                adPlans3.setAdvertiserAvatar((String)object);
                if (psLinkAdInfo != null) {
                    string4 = psLinkAdInfo.getAdvertiserAvatarPath();
                }
                adPlans3.setAdvertiserAvatarPath(string4);
            }
            if (adPlans3 != null) {
                string5 = adPlans2.getAdvertiserAvatar();
                string6 = adPlans2.getAdvertiserAvatarPath();
                n9 = 3581;
                n8 = 0;
                string3 = null;
                string2 = null;
                object3 = object;
                object = new MbAdImage(null, string5, null, null, null, null, null, null, null, string6, null, null, n9, null);
                adPlans3.setExtImage((MbAdImage)object);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object c(AdPlans var1_1, Continuation var2_2) {
        block25: {
            block21: {
                block24: {
                    block22: {
                        block23: {
                            var3_3 = this;
                            var4_4 = var1_1;
                            var5_5 = var2_2;
                            var6_6 = var2_2 instanceof PsOfferProvider$getAvailablePsOffer$1;
                            if (!var6_6) ** GOTO lbl-1000
                            var7_7 = var2_2;
                            var7_7 = (PsOfferProvider$getAvailablePsOffer$1)var2_2;
                            var8_8 = var7_7.label;
                            var9_9 = -1 << -1;
                            var10_10 = var8_8 & var9_9;
                            if (var10_10 != 0) {
                                var7_7.label = var8_8 -= var9_9;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var7_7 = new PsOfferProvider$getAvailablePsOffer$1(var3_3, (Continuation)var5_5);
                            }
                            var5_5 = var7_7.result;
                            var11_11 = IntrinsicsKt.f();
                            var9_9 = var7_7.label;
                            var10_10 = 3;
                            var12_12 = 2;
                            var13_13 = 1;
                            if (var9_9 == 0) break block22;
                            if (var9_9 == var13_13) break block23;
                            if (var9_9 != var12_12) {
                                if (var9_9 == var10_10) {
                                    var14_14 = var7_7.Z$0;
                                    var9_9 = var7_7.I$2;
                                    var13_13 = var7_7.I$1;
                                    var15_15 = var7_7.I$0;
                                    var16_16 = (RecommendInfo)var7_7.L$3;
                                    var17_17 = (PsLinkAdPlan)var7_7.L$2;
                                    var18_18 = (Application)var7_7.L$1;
                                    var19_19 = (String)var7_7.L$0;
                                    ResultKt.b(var5_5);
                                    while (true) {
                                        var5_5 = var19_19;
                                        var20_20 = var17_17;
                                        var21_21 = var9_9;
                                        var9_9 = var15_15;
                                        var22_22 = var18_18;
                                        var18_18 = var17_17;
                                        break block21;
                                        break;
                                    }
                                }
                                var4_4 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var4_4;
                            }
                            var14_14 = var7_7.Z$0;
                            var9_9 = var7_7.I$2;
                            var13_13 = var7_7.I$1;
                            var15_15 = var7_7.I$0;
                            var16_16 = (Application)var7_7.L$1;
                            var17_17 = (String)var7_7.L$0;
                            ResultKt.b(var5_5);
                            var18_18 = var16_16;
                            var19_19 = var17_17;
                            ** GOTO lbl133
                        }
                        var4_4 = (String)var7_7.L$1;
                        var23_23 = (AdPlans)var7_7.L$0;
                        ResultKt.b(var5_5);
                        var20_20 = var5_5;
                        var5_5 = var4_4;
                        var4_4 = var23_23;
                        var23_23 = var20_20;
                        break block24;
                    }
                    ResultKt.b(var5_5);
                    if (var4_4 != null && (var5_5 = var1_1.getExtAdSlot()) != null) {
                        var23_23 = PsDbManager.a;
                        var7_7.L$0 = var4_4;
                        var7_7.L$1 = var5_5;
                        var7_7.label = var13_13;
                        if ((var23_23 = var23_23.f((String)var5_5, var7_7)) == var11_11) {
                            return var11_11;
                        } else {
                            ** GOTO lbl73
                        }
                    }
                    break block25;
                }
                var23_23 = (Number)var23_23;
                var9_9 = var23_23.intValue();
                if (var9_9 == 0) {
                    PsAdPlanRetryManager.a.b((AdPlans)var4_4);
                    return null;
                }
                var13_13 = var9_9 * 5;
                var22_22 = MBAd.a;
                var15_15 = (int)var22_22.g();
                if (var15_15 != 0) {
                    var16_16 = oi.a.a;
                    var22_22 = this.d();
                    var17_17 = new StringBuilder();
                    var17_17.append((String)var22_22);
                    var22_22 = " --> getAvailableAdPlan() --> maxAttempts = ";
                    var17_17.append((String)var22_22);
                    var17_17.append(var13_13);
                    var17_17 = var17_17.toString();
                    var24_24 = 2;
                    var25_25 = null;
                    var18_18 = null;
                    var26_26 = 0;
                    var19_19 = null;
                    oi.a.k((a)var16_16, (String)var17_17, 0, false, var24_24, null);
                }
                var14_14 = var3_3.g((AdPlans)var4_4);
                var22_22 = Utils.a();
                var27_27 = 0;
                var16_16 = null;
lbl104:
                // 2 sources

                while (var27_27 < var9_9) {
                    if (++var27_27 > var13_13) {
                        var17_17 = oi.a.a;
                        var4_4 = this.d();
                        var5_5 = new StringBuilder();
                        var5_5.append((String)var4_4);
                        var5_5.append(" --> getAvailableAdPlan() --> \u8d76\u7d27\u627e\u5f00\u53d1\uff0c\u51fa\u73b0\u6b7b\u5faa\u73af\u4e86\u3001\u8d76\u7d27\u627e\u5f00\u53d1\uff0c\u51fa\u73b0\u6b7b\u5faa\u73af\u4e86\u3001\u8d76\u7d27\u627e\u5f00\u53d1\uff0c\u51fa\u73b0\u6b7b\u5faa\u73af\u4e86");
                        var18_18 = var5_5.toString();
                        oi.a.k((a)var17_17, (String)var18_18, 6, false, 4, null);
                        return null;
                    }
                    var17_17 = PsDbManager.a;
                    var7_7.L$0 = var5_5;
                    var7_7.L$1 = var22_22;
                    var7_7.L$2 = null;
                    var7_7.L$3 = null;
                    var7_7.I$0 = var9_9;
                    var7_7.I$1 = var13_13;
                    var7_7.I$2 = var27_27;
                    var7_7.Z$0 = var14_14;
                    var7_7.label = var12_12;
                    if ((var17_17 = var17_17.h((String)var5_5, var7_7)) == var11_11) {
                        return var11_11;
                    }
                    var19_19 = var5_5;
                    var18_18 = var22_22;
                    var5_5 = var17_17;
                    var15_15 = var9_9;
                    var9_9 = var27_27;
lbl133:
                    // 2 sources

                    var17_17 = var5_5;
                    var17_17 = (PsLinkAdPlan)var5_5;
                    if (var17_17 == null) {
                        return null;
                    }
                    var16_16 = var5_5 = o.d(var17_17.getPsInfoJson(), RecommendInfo.class);
                    var16_16 = (RecommendInfo)var5_5;
                    if (var16_16 == null) {
                        return null;
                    }
                    var7_7.L$0 = var19_19;
                    var7_7.L$1 = var18_18;
                    var7_7.L$2 = var17_17;
                    var7_7.L$3 = var16_16;
                    var7_7.I$0 = var15_15;
                    var7_7.I$1 = var13_13;
                    var7_7.I$2 = var9_9;
                    var7_7.Z$0 = var14_14;
                    var7_7.label = var10_10;
                    if ((var5_5 = var3_3.i((PsLinkAdPlan)var17_17, var7_7)) != var11_11) ** continue;
                    return var11_11;
                }
                break block25;
            }
            var26_26 = var3_3.h((PsLinkAdPlan)var17_17);
            if (var26_26 != 0) {
                var26_26 = var14_14 ^ 1;
                var24_24 = var16_16.isOffer();
                if (var24_24 != var26_26) {
                    var25_25 = oi.a.a;
                    var18_18 = this.d();
                    var27_27 = var16_16.isOffer();
                    var19_19 = new StringBuilder();
                    var19_19.append((String)var18_18);
                    var19_19.append(" --> getAvailablePsOffer() --> \u8ba1\u5212\u7c7b\u578b\u4e0eOffer\u7c7b\u578b\u4e0d\u5339\u914d\uff0c\u8df3\u8fc7 --> isReferral=");
                    var19_19.append((boolean)var14_14);
                    var18_18 = " --> isOffer=";
                    var19_19.append((String)var18_18);
                    var19_19.append(var27_27);
                    var28_28 = var19_19.toString();
                    var29_29 = 6;
                    oi.a.k(var25_25, var28_28, 0, false, var29_29, null);
                } else {
                    var19_19 = var16_16.getAdType();
                    var30_30 = PSAdTypeEnum.PS_AD_TYPE_USER_ACQUISITION_0;
                    var24_24 = var30_30.getValue();
                    if (var19_19 != null && (var10_10 = var19_19.intValue()) == var24_24) {
                        return var17_17;
                    }
                    var31_31 = PSAdTypeEnum.PS_AD_TYPE_USER_RETENTION_1;
                    var10_10 = var31_31.getValue();
                    if (var19_19 != null && (var26_26 = var19_19.intValue()) == var10_10) {
                        var31_31 = e.a;
                        var10_10 = (int)var31_31.a((Context)var22_22, (String)(var16_16 = var16_16.getPackageName()));
                        if (var10_10 != 0) {
                            return var18_18;
                        }
                    } else {
                        return null;
                    }
                }
            }
            var27_27 = var21_21;
            var10_10 = 3;
            ** GOTO lbl104
        }
        return null;
    }

    private final String d() {
        String string2 = PsOfferProvider.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean f(String object) {
        try {
            Serializable serializable = Result.Companion;
            if (object == null) return true;
            int n8 = StringsKt.q0((CharSequence)object);
            if (n8 != 0) {
                return true;
            }
            serializable = ",";
            String[] stringArray = new String[]{serializable};
            int n9 = 6;
            Object object2 = object;
            object = StringsKt.S0((CharSequence)object, stringArray, false, 0, n9, null);
            object = (Iterable)object;
            serializable = new ArrayList();
            object = object.iterator();
            while (true) {
                int n10;
                if ((n10 = object.hasNext()) == 0) {
                    object = CollectionsKt.W0(serializable);
                    serializable = Calendar.getInstance();
                    n10 = 11;
                    n8 = ((Calendar)serializable).get(n10);
                    serializable = Integer.valueOf(n8);
                    return object.contains(serializable);
                }
                object2 = object.next();
                object2 = StringsKt.n1((CharSequence)object2);
                object2 = object2.toString();
                if ((object2 = StringsKt.v((String)object2)) == null) continue;
                serializable.add(object2);
            }
        }
        catch (Throwable throwable) {}
        Object object3 = Result.Companion;
        Object object4 = Result.constructor-impl(ResultKt.a(throwable));
        object3 = Result.exceptionOrNull-impl(object4);
        if (object3 == null) {
            return (Boolean)object4;
        }
        object4 = Boolean.FALSE;
        return (Boolean)object4;
    }

    private final boolean h(PsLinkAdPlan object) {
        int n8;
        Object object2;
        int n9;
        Object object3 = ((PsLinkAdPlan)object).getShowMax();
        String string2 = " --> isTimesAvailable() --> \u4e0d\u7b26\u5408\u5c55\u793a\u6761\u4ef6 --> id = ";
        if (object3 == null || (n9 = ((Integer)object3).intValue()) != 0) {
            n9 = ((PsLinkAdPlan)object).getShowedTimes();
            object2 = ((PsLinkAdPlan)object).getShowMax();
            if (object2 != null) {
                n8 = (Integer)object2;
            } else {
                n8 = 0;
                object2 = null;
            }
            if (n9 >= n8) {
                a a9 = oi.a.a;
                object3 = this.d();
                n8 = ((PsLinkAdPlan)object).getId();
                int n10 = ((PsLinkAdPlan)object).getShowedTimes();
                object = ((PsLinkAdPlan)object).getShowMax();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object3);
                stringBuilder.append(string2);
                stringBuilder.append(n8);
                stringBuilder.append(" --> showedTimes = ");
                stringBuilder.append(n10);
                stringBuilder.append(" --> showMax = ");
                stringBuilder.append(object);
                String string3 = stringBuilder.toString();
                oi.a.k(a9, string3, 5, false, 4, null);
                return false;
            }
        }
        if ((object3 = ((PsLinkAdPlan)object).getClickMax()) == null || (n9 = ((Integer)object3).intValue()) != 0) {
            n9 = ((PsLinkAdPlan)object).getClickedTimes();
            object2 = ((PsLinkAdPlan)object).getClickMax();
            if (object2 != null) {
                n8 = (Integer)object2;
            } else {
                n8 = 0;
                object2 = null;
            }
            if (n9 >= n8) {
                a a10 = oi.a.a;
                object3 = this.d();
                n8 = ((PsLinkAdPlan)object).getId();
                int n11 = ((PsLinkAdPlan)object).getClickedTimes();
                object = ((PsLinkAdPlan)object).getClickMax();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object3);
                stringBuilder.append(string2);
                stringBuilder.append(n8);
                stringBuilder.append(" --> clickedTimes = ");
                stringBuilder.append(n11);
                stringBuilder.append(" --> clickMax = ");
                stringBuilder.append(object);
                String string4 = stringBuilder.toString();
                oi.a.k(a10, string4, 5, false, 4, null);
                return false;
            }
        }
        if ((n9 = (int)(this.f((String)(object3 = ((PsLinkAdPlan)object).getShowHours())) ? 1 : 0)) == 0) {
            n9 = Calendar.getInstance().get(11);
            object2 = oi.a.a;
            String string5 = this.d();
            int n12 = ((PsLinkAdPlan)object).getId();
            object = ((PsLinkAdPlan)object).getShowHours();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string5);
            stringBuilder.append(string2);
            stringBuilder.append(n12);
            stringBuilder.append(" --> showHours = ");
            stringBuilder.append((String)object);
            stringBuilder.append(" --> currentHour = ");
            stringBuilder.append(n9);
            string5 = stringBuilder.toString();
            oi.a.k((a)object2, string5, 5, false, 4, null);
            return false;
        }
        return true;
    }

    private final Object i(PsLinkAdPlan object, Continuation object2) {
        boolean bl;
        Object object3;
        if (object != null) {
            object3 = ((PsLinkAdPlan)object).getShowDate();
        } else {
            bl = false;
            object3 = null;
        }
        String string2 = p.a.c();
        bl = TextUtils.equals((CharSequence)object3, string2);
        if (!bl) {
            bl = false;
            object3 = null;
            if (object != null) {
                ((PsLinkAdPlan)object).setShowedTimes(0);
            }
            if (object != null) {
                ((PsLinkAdPlan)object).setClickedTimes(0);
            }
        }
        if (object != null) {
            long l8 = System.currentTimeMillis();
            object3 = Boxing.e(l8);
            ((PsLinkAdPlan)object).setUpdateTimestamp((Long)object3);
        }
        if ((object = ((PsDbManager)(object3 = PsDbManager.a)).n((PsLinkAdPlan)object, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    public final Object e(AdPlans var1_1, Continuation var2_2) {
        var3_3 = this;
        var4_4 = var1_1;
        var5_5 = var2_2;
        var6_6 = var2_2 instanceof PsOfferProvider$getPsAdPlans$1;
        if (!var6_6) ** GOTO lbl-1000
        var7_7 = var2_2;
        var7_7 = (PsOfferProvider$getPsAdPlans$1)var2_2;
        var8_8 = var7_7.label;
        var9_9 = -1 << -1;
        var10_10 = var8_8 & var9_9;
        if (var10_10) {
            var7_7.label = var8_8 -= var9_9;
        } else lbl-1000:
        // 2 sources

        {
            var7_7 = new PsOfferProvider$getPsAdPlans$1(var3_3, (Continuation)var5_5);
        }
        var5_5 = var7_7.result;
        var11_11 = IntrinsicsKt.f();
        var9_9 = var7_7.label;
        var10_10 = 1;
        if (var9_9 == 0) ** GOTO lbl26
        if (var9_9 == var10_10) {
            var4_4 = (AdPlans)var7_7.L$0;
            ResultKt.b(var5_5);
        } else {
            var4_4 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var4_4;
lbl26:
            // 1 sources

            ResultKt.b(var5_5);
            var7_7.L$0 = var4_4;
            var7_7.label = var10_10;
            var5_5 = var3_3.c((AdPlans)var4_4, (Continuation)var7_7);
            if (var5_5 == var11_11) {
                return var11_11;
            }
        }
        var5_5 = (PsLinkAdPlan)var5_5;
        if (var5_5 == null) {
            return Boxing.a(false);
        }
        var12_12 = 8191;
        var7_7 = new AdMaterialList(null, null, null, null, null, null, null, null, null, false, null, null, null, var12_12, null);
        if (var4_4 != null) {
            var11_11 = CollectionsKt.e(var7_7);
            var4_4.setAdMaterialList((List)var11_11);
        }
        var3_3.b((AdPlans)var4_4, (AdMaterialList)var7_7, (PsLinkAdPlan)var5_5);
        return Boxing.a((boolean)var10_10);
    }

    public final boolean g(AdPlans object) {
        object = object != null ? ((AdPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_PS_REFERRAL.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }
}

