/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.d;
import androidx.browser.customtabs.d$b;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.transsion.ad.MBAd;
import com.transsion.ad.MBAd$a;
import com.transsion.ad.R$string;
import com.transsion.ad.db.pslink.AppInstalledBean;
import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.ps.attribution.AttributionProduceManager;
import com.transsion.ad.ps.installed.AppInstallManager;
import com.transsion.ad.ps.model.PSAdTypeEnum;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum;
import com.transsion.ad.strategy.AdUrlParameterManager;
import com.transsion.ad.strategy.b$a;
import com.transsion.ad.web.AdWebActivity;
import com.transsion.ad.web.AdWebActivity$a;
import com.transsion.ad.web.cct.CustomTabsHelper;
import com.transsion.ad.web.cct.CustomTabsHelper$Companion;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import nh.m;
import oi.a;

public final class b {
    public static final b a;
    private static final List b;
    private static final String c;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        b = arrayList = new ArrayList();
        c = "{\n            \"adSource\": \"ps_candidate\",\n            \"buttonText\": \"Go\",\n            \"categoryCode\": \"1896ff1657b2408daeb264ba6d370bf2\",\n            \"categoryName\": \"Finance\",\n            \"detail\": {\n                \"downloadCount\": \"27073080\",\n                \"iconUrl\": \"https://cdn2.palmplaystore.com/static/59/42d6df6edbe84bdd926fab309aa48261-V02222_512~512.webp?blurhash=LVRpFBkB%5E%23j%5BbHjaoLfQ%7ESa%7C9Jjt\",\n                \"img0\": \"https://cdn2.palmplaystore.com/static/889/0a4a8ed888f04551bcef55e4d31187ff-V02222_288~512.webp?blurhash=LWC%5D6r0f%2BYRO*JkWXos.5q%3FGNGXn\",\n                \"img1\": \"https://cdn2.palmplaystore.com/static/881/b88eab70ee8e445a836225f7fd7c7180-V02222_288~512.webp?blurhash=LqHM4j%7EpXnRj4oI%5Bxtx%5DNeM%7BShae\",\n                \"img2\": \"https://cdn2.palmplaystore.com/static/791/41db2f5cea9549f584c0bae3a7b1b1c9-V02222_288~512.webp?blurhash=LQFj%24.WU4mS7*woHMcRll.tQR%3BR-\",\n                \"img3\": \"https://cdn2.palmplaystore.com/static/181/e99237f24ede40f4a9fd56a08a1c30a5-V02222_288~512.webp?blurhash=LE9ums%7D5Uu9b4p9IPBxZm%25kryDvd\",\n                \"img4\": \"https://cdn2.palmplaystore.com/static/574/2bddbb51c7874e7a906ceb55a75b9124-V02222_288~512.webp?blurhash=LVGTa6n301RP3ERP_3n%23PXo%7DxBW%3D\",\n                \"isOffer\": 1,\n                \"itemID\": \"s_b7801ad36c0a0e4c7fc1f1e72bb04b2d\",\n                \"lan\": \"EN\",\n                \"name\": \"Moniepoint Personal Banking\",\n                \"packageName\": \"com.moniepoint.personal\",\n                \"safeTagList\": [\n                    {\n                        \"icon\": \"https://cdn2.palmplaystore.com/static/673/fa007ff1d5c14939b7d52a5d87247b5f.webp\",\n                        \"id\": 100033,\n                        \"isDeleted\": 0,\n                        \"name\": \"Free\",\n                        \"priority\": 90,\n                        \"type\": 4\n                    }\n                ],\n                \"safetyStyle\": 1,\n                \"score\": \"4.0\",\n                \"screenshotMode\": [\n                    0,\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"simpleDescription\": \"Send money & airtime, request a debit card & manage your savings from one place\",\n                \"sourceSize\": \"71526348\",\n                \"star\": \"4\",\n                \"tagList\": [],\n                \"versionCode\": \"2068\"\n            },\n            \"downloadCount\": 27061226,\n            \"exists\": null,\n            \"gpLink\": \"https://play.google.com/store/apps/details?id=com.moniepoint.personal&hl=en\",\n            \"iconUrl\": \"https://cdn2.palmplaystore.com/static/59/42d6df6edbe84bdd926fab309aa48261-V02222_512~512.webp?blurhash=LVRpFBkB%5E%23j%5BbHjaoLfQ%7ESa%7C9Jjt\",\n            \"id\": 580,\n            \"isOffer\": 1,\n            \"itemID\": \"s_b7801ad36c0a0e4c7fc1f1e72bb04b2d\",\n            \"name\": null,\n            \"offerDesc\": \"\",\n            \"packageName\": \"com.moniepoint.personal\",\n            \"planName\": \"Moniepoint\u4e0a\u7ebf\u6d4b\u8bd520250313-MB\u4fe1\u606f\u6d41\u7ad6\u5c4f\",\n            \"showContent\": \"https://cdn2.palmplaystore.com/static/403/f2d43eb546cb4cd9ad61fe9adec150d4.webp?blurhash=LXE%7B%5EdOtxrR401rpIVtl%7EUtRkCaK\",\n            \"showType\": 9,\n            \"simpleDescription\": \"Send money & airtime, request a debit card & manage your savings from one place\",\n            \"size\": 71526348,\n            \"star\": \"4.0\",\n            \"verifyGoogle\": \"F\",\n            \"versionCode\": 2068,\n            \"versionName\": \"1.23.0\"\n        }";
    }

    private b() {
    }

    public static /* synthetic */ void b(b b9, String string2, String string3, AdPlans adPlans2, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            adPlans2 = null;
        }
        b9.a(string2, string3, adPlans2);
    }

    private final String d() {
        String string2 = b.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final boolean e(AdPlans object) {
        Object object2 = AdPlanUtil.a.a((AdPlans)object);
        Object object3 = AdPlanSourceManager.a;
        boolean bl = ((AdPlanSourceManager)object3).h((AdPlans)object);
        if (bl) {
            if (object2 == null || (object2 = ((AdMaterialList)object2).getPsLink()) == null) {
                object2 = "";
            }
            object2 = (RecommendInfo)o.d((String)object2, RecommendInfo.class);
            object3 = qi.b.a;
            String string2 = String.valueOf(((AdPlans)object).getExtAdSlot());
            object = ((AdPlans)object).getBidEcpmCent();
            boolean bl2 = true;
            ((qi.b)object3).p((RecommendInfo)object2, bl2, string2, (Double)object);
            return bl2;
        }
        return false;
    }

    private final boolean f(AdPlans object) {
        int n8;
        int n9;
        Object object2;
        Object object3;
        boolean bl;
        int n10;
        Object object4;
        boolean bl2;
        Object object5 = AdPlanUtil.a.a((AdPlans)object);
        if (object5 != null) {
            object5.getDeeplink();
        }
        if (!(bl2 = ((AdPlanSourceManager)(object4 = AdPlanSourceManager.a)).j((AdPlans)object)) && (n10 = ((AdPlanSourceManager)object4).l((AdPlans)object)) == 0) {
            return false;
        }
        n10 = 0;
        object4 = null;
        if (object5 != null) {
            object5 = object5.getPsRecommendInfo();
        } else {
            bl = false;
            object5 = null;
        }
        if (object5 != null) {
            object3 = ((RecommendInfo)object5).getGpLink();
        } else {
            bl2 = false;
            object3 = null;
        }
        if (object5 != null) {
            object2 = ((RecommendInfo)object5).getDeepLink();
        } else {
            n9 = 0;
            object2 = null;
        }
        int n11 = TextUtils.isEmpty((CharSequence)object2);
        if (n11 != 0) {
            object2 = object3;
        }
        if (object5 != null) {
            object4 = ((RecommendInfo)object5).getAdType();
        }
        PSAdTypeEnum pSAdTypeEnum = PSAdTypeEnum.PS_AD_TYPE_USER_RETENTION_1;
        n11 = pSAdTypeEnum.getValue();
        boolean bl3 = true;
        if (object4 != null && (n8 = ((Integer)object4).intValue()) == n11) {
            n10 = this.g((String)object2);
            if (n10 == 0) {
                object4 = qi.b.a;
                n9 = ((qi.b)object4).n() ? 1 : 0;
                if (n9 != 0) {
                    object3 = String.valueOf(((AdPlans)object).getExtAdSlot());
                    object = ((AdPlans)object).getBidEcpmCent();
                    ((qi.b)object4).p((RecommendInfo)object5, bl3, (String)object3, (Double)object);
                } else {
                    this.g((String)object3);
                    object5 = AttributionProduceManager.c;
                    object4 = AttributionPoint$AttributionType.GP_CLICK;
                    ((AttributionProduceManager)object5).l((AdPlans)object, (AttributionPoint$AttributionType)((Object)object4));
                }
            } else {
                bl = TextUtils.isEmpty((CharSequence)object2);
                object5 = bl ? AttributionPoint$AttributionType.GP_CLICK : AttributionPoint$AttributionType.CLICK;
                object4 = AttributionProduceManager.c;
                ((AttributionProduceManager)object4).l((AdPlans)object, (AttributionPoint$AttributionType)((Object)object5));
            }
        } else {
            object2 = PSAdTypeEnum.PS_AD_TYPE_USER_ACQUISITION_0;
            n9 = ((PSAdTypeEnum)((Object)object2)).getValue();
            if (object4 != null && (n10 = ((Integer)object4).intValue()) == n9) {
                object4 = qi.b.a;
                n9 = ((qi.b)object4).n() ? 1 : 0;
                if (n9 != 0) {
                    object3 = String.valueOf(((AdPlans)object).getExtAdSlot());
                    object = ((AdPlans)object).getBidEcpmCent();
                    ((qi.b)object4).p((RecommendInfo)object5, bl3, (String)object3, (Double)object);
                } else {
                    this.g((String)object3);
                    object4 = AttributionProduceManager.c;
                    object3 = AttributionPoint$AttributionType.GP_CLICK;
                    ((AttributionProduceManager)object4).l((AdPlans)object, (AttributionPoint$AttributionType)((Object)object3));
                    object = AppInstallManager.a;
                    object5 = ((RecommendInfo)object5).getPackageName();
                    if (object5 == null) {
                        object5 = "PS_GP\u6ca1\u6709\u83b7\u53d6\u5230\u5305\u540d";
                    }
                    object5 = ((AppInstallManager)object).a((String)object5);
                    ((AppInstalledBean)object5).setSource("MB");
                    object4 = Utils.a();
                    object3 = "getApp(...)";
                    Intrinsics.g(object4, object3);
                    ((AppInstallManager)object).e((Context)object4, (AppInstalledBean)object5);
                }
            }
        }
        return bl3;
    }

    private final void h(String object, AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum adOverridePendingTransitionManager$AdOverridePendingTransitionEnum, AdPlans object2, String string2) {
        Object object3 = m.a;
        boolean bl = ((m)object3).e();
        boolean bl2 = false;
        Object object4 = null;
        if (bl) {
            Object object5 = Utils.a();
            Object object6 = "getApp(...)";
            Intrinsics.g(object5, (String)object6);
            boolean bl3 = ((m)object3).j((Context)object5);
            if (bl3) {
                boolean bl4;
                object3 = AdUrlParameterManager.a;
                bl = ((AdUrlParameterManager)object3).a((String)object);
                if (bl) {
                    if (object != null) {
                        object4 = Uri.parse((String)object);
                    }
                    object = new Intent("android.intent.action.VIEW", (Uri)object4);
                    ((Intent)object).addFlags(0x10000000);
                    ((Context)Utils.a()).startActivity((Intent)object);
                    return;
                }
                object5 = "";
                object6 = object == null ? object5 : object;
                object3 = ((AdUrlParameterManager)object3).b((String)object6, string2);
                object6 = oi.a.a;
                Object object7 = string2 == null ? object5 : string2;
                object5 = this.d();
                if (object2 != null) {
                    bl2 = ((AdPlans)object2).getH5LinkOpenByCct();
                    object4 = bl2;
                }
                CharSequence charSequence = new StringBuilder();
                charSequence.append((String)object5);
                charSequence.append(" --> jumpH5() --> h5LinkOpenByCCT = ");
                charSequence.append(object4);
                object5 = " --> newUrl = ";
                charSequence.append((String)object5);
                charSequence.append((String)object3);
                charSequence = charSequence.toString();
                int n8 = 8;
                int n9 = 6;
                oi.a.o((a)object6, (String)object7, (String)charSequence, n9, false, n8, null);
                bl = true;
                if (object2 != null && (bl4 = ((AdPlans)object2).getH5LinkOpenByCct()) == bl) {
                    int n10;
                    if (object != null && (n10 = object.length()) != 0) {
                        this.l((String)object);
                    }
                } else {
                    object = MBAd.a;
                    object2 = ((MBAd)object).c();
                    if (object2 != null && (bl4 = ((MBAd$a)object2).i()) == bl) {
                        if ((object = ((MBAd)object).c()) != null && (object = ((MBAd$a)object).e()) != null) {
                            object.a((String)object3, adOverridePendingTransitionManager$AdOverridePendingTransitionEnum);
                        }
                    } else {
                        object = AdWebActivity.a;
                        ((AdWebActivity$a)object).a((String)object3, adOverridePendingTransitionManager$AdOverridePendingTransitionEnum, string2);
                    }
                }
                return;
            }
        }
        if ((object = com.blankj.utilcode.util.a.b()) != null) {
            int n11 = R$string.ad_no_network;
            object4 = ((Context)object).getString(n11);
        }
        object = new Object[]{};
        ToastUtils.s((String)object4, (Object[])object);
    }

    static /* synthetic */ void i(b b9, String string2, AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum adOverridePendingTransitionManager$AdOverridePendingTransitionEnum, AdPlans adPlans2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            adOverridePendingTransitionManager$AdOverridePendingTransitionEnum = null;
        }
        if ((n8 &= 8) != 0) {
            string3 = "";
        }
        b9.h(string2, adOverridePendingTransitionManager$AdOverridePendingTransitionEnum, adPlans2, string3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean n(AdPlans object) {
        Object object2;
        block9: {
            Throwable throwable2;
            block8: {
                Object object3;
                block7: {
                    boolean bl;
                    block6: {
                        try {
                            object2 = Result.Companion;
                            object2 = AdPlanSourceManager.a;
                            bl = ((AdPlanSourceManager)object2).h((AdPlans)object);
                            object3 = null;
                            if (!bl) {
                                return false;
                            }
                            if (object == null) break block6;
                            object2 = ((AdPlans)object).getAdMaterialList();
                            break block7;
                        }
                        catch (Throwable throwable2) {
                            break block8;
                        }
                    }
                    bl = false;
                    object2 = null;
                }
                Object object4 = object2;
                object4 = (Collection)object2;
                if (object4 == null) return false;
                boolean bl = object4.isEmpty();
                if (bl) {
                    return false;
                }
                object2 = object2.get(0);
                object2 = (AdMaterialList)object2;
                bl = TextUtils.isEmpty((CharSequence)(object2 = ((AdMaterialList)object2).getPsLink()));
                if (bl) {
                    return false;
                }
                object3 = RecommendInfo.class;
                object2 = o.d((String)object2, object3);
                object2 = (RecommendInfo)object2;
                object3 = qi.b.a;
                object4 = ((AdPlans)object).getExtAdSlot();
                object4 = String.valueOf(object4);
                object = ((AdPlans)object).getBidEcpmCent();
                boolean bl2 = true;
                ((qi.b)object3).p((RecommendInfo)object2, bl2, (String)object4, (Double)object);
                object = Boolean.TRUE;
                object = Result.constructor-impl(object);
                break block9;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return (Boolean)object;
        }
        object = Boolean.FALSE;
        return (Boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(String object, String object2, AdPlans adPlans2) {
        boolean bl;
        Object object3 = oi.a.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("AdClickManager --> adClick() --> deeplink = ");
        ((StringBuilder)object4).append((String)object);
        ((StringBuilder)object4).append(" --> h5Url = ");
        ((StringBuilder)object4).append((String)object2);
        Object object5 = ((StringBuilder)object4).toString();
        int n8 = 13;
        object4 = null;
        int n9 = 0;
        String string2 = null;
        oi.a.g((a)object3, null, (String)object5, 0, false, n8, null);
        boolean bl2 = this.n(adPlans2);
        if (bl2) {
            return;
        }
        bl2 = false;
        object3 = null;
        object4 = adPlans2 != null && (object4 = adPlans2.getAdMaterialList()) != null && (object4 = (AdMaterialList)CollectionsKt.k0((List)object4)) != null && (object4 = ((AdMaterialList)object4).getPsRecommendInfo()) != null ? ((RecommendInfo)object4).getGpLink() : null;
        object5 = AdPlanSourceManager.a;
        n9 = ((AdPlanSourceManager)object5).j(adPlans2);
        if (n9 == 0 && !(bl = ((AdPlanSourceManager)object5).l(adPlans2))) {
            boolean bl3 = this.g((String)object);
            if (bl3) return;
            n8 = 10;
            bl = false;
            object5 = null;
            string2 = null;
            object3 = this;
            object4 = object2;
            com.transsion.ad.strategy.b.i(this, (String)object2, null, adPlans2, null, n8, null);
            return;
        }
        object = qi.b.a;
        boolean bl4 = ((qi.b)object).n();
        bl = true;
        if (!bl4 && object4 != null) {
            object2 = null;
            string2 = "play.google.com";
            n9 = 2;
            bl4 = StringsKt.c0((CharSequence)object4, string2, false, n9, null);
            if (bl4 == bl) {
                this.g((String)object4);
                return;
            }
        }
        if (adPlans2 != null && (object2 = adPlans2.getAdMaterialList()) != null && (object2 = (AdMaterialList)CollectionsKt.k0((List)object2)) != null) {
            object2 = ((AdMaterialList)object2).getPsRecommendInfo();
        } else {
            bl4 = false;
            object2 = null;
        }
        object4 = adPlans2 != null ? adPlans2.getExtAdSlot() : null;
        object4 = String.valueOf(object4);
        if (adPlans2 != null) {
            object3 = adPlans2.getBidEcpmCent();
        }
        ((qi.b)object).p((RecommendInfo)object2, bl, (String)object4, (Double)object3);
    }

    public final void c(b$a b$a) {
        if (b$a == null) {
            return;
        }
        List list2 = b;
        boolean bl = list2.contains(b$a);
        if (!bl) {
            list2.add(b$a);
        }
    }

    public final boolean g(String object) {
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            return false;
        }
        Object object2 = Result.Companion;
        object = Uri.parse((String)object);
        object2 = new Intent();
        ((Intent)object2).setData((Uri)object);
        object = "android.intent.action.VIEW";
        ((Intent)object2).setAction((String)object);
        int n8 = 0x10000000;
        ((Intent)object2).setFlags(n8);
        object = Utils.a();
        ((Context)object).startActivity((Intent)object2);
        object = Boolean.TRUE;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 != null) {
            a a9 = oi.a.a;
            object = a.d();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" --> jumpDeeplink() --> e = ");
            stringBuilder.append(object2);
            String string2 = stringBuilder.toString();
            int n9 = 13;
            stringBuilder = null;
            oi.a.g(a9, null, string2, 0, false, n9, null);
            object = Boolean.FALSE;
        }
        return (Boolean)object;
    }

    public final void j(AdPlans object, AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum object2, String string2, String string3) {
        Intrinsics.h(string2, "logTag");
        Intrinsics.h(string3, "sceneId");
        String string4 = " --> onBiddingAdClick() --> sceneId = ";
        if (object == null) {
            a a9 = oi.a.a;
            object = this.d();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(string4);
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(" --> adPlan == null");
            String string5 = ((StringBuilder)object2).toString();
            String string6 = string2;
            oi.a.o(a9, string2, string5, 6, false, 8, null);
            return;
        }
        Object object3 = AdPlanUtil.a.a((AdPlans)object);
        if (object3 == null) {
            a a10 = oi.a.a;
            object = this.d();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(string4);
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(" --> adMaterial == null");
            String string7 = ((StringBuilder)object2).toString();
            String string8 = string2;
            oi.a.o(a10, string2, string7, 6, false, 8, null);
            return;
        }
        this.k((AdPlans)object);
        String string9 = ((AdMaterialList)object3).getDeeplink();
        object3 = ((AdMaterialList)object3).getH5Link();
        String string10 = ((AdPlans)object).getAdSource();
        a a11 = oi.a.a;
        String string11 = this.d();
        String string12 = ((AdPlans)object).getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string11);
        stringBuilder.append(string4);
        stringBuilder.append(string3);
        stringBuilder.append(" --> name = ");
        stringBuilder.append(string12);
        stringBuilder.append(" --> adSource = ");
        stringBuilder.append(string10);
        stringBuilder.append(" --> deeplink = ");
        stringBuilder.append(string9);
        string3 = " --> h5Url = ";
        stringBuilder.append(string3);
        stringBuilder.append((String)object3);
        string12 = stringBuilder.toString();
        int n8 = 12;
        stringBuilder = null;
        string11 = string2;
        oi.a.o(a11, string2, string12, 0, false, n8, null);
        boolean bl = this.e((AdPlans)object);
        if (bl) {
            return;
        }
        bl = this.f((AdPlans)object);
        if (bl) {
            return;
        }
        bl = this.g(string9);
        if (!bl) {
            this.h((String)object3, (AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum)((Object)object2), (AdPlans)object, string2);
        }
    }

    public final void k(AdPlans adPlans2) {
        boolean bl;
        Iterator iterator = ((Iterable)b).iterator();
        while (bl = iterator.hasNext()) {
            b$a b$a = (b$a)iterator.next();
            b$a.onAdClick(adPlans2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void l(String object) {
        xi.b b9;
        Object object2;
        int n8;
        int n9;
        Object object3;
        Object object4;
        boolean bl;
        Object object5;
        block7: {
            Throwable throwable2;
            block6: {
                block5: {
                    object5 = "h5Url";
                    Intrinsics.h(object, (String)object5);
                    try {
                        object5 = Result.Companion;
                        object5 = MBAd.a;
                        bl = ((MBAd)object5).g();
                        if (!bl) break block5;
                        object4 = oi.a.a;
                        object5 = this.d();
                        object3 = new StringBuilder();
                        ((StringBuilder)object3).append((String)object5);
                        object5 = " --> openH5InCustomTab() --> h5Url = ";
                        ((StringBuilder)object3).append((String)object5);
                        ((StringBuilder)object3).append((String)object);
                        object3 = ((StringBuilder)object3).toString();
                        n9 = 6;
                        n8 = 0;
                        object2 = null;
                        b9 = null;
                        oi.a.e((a)object4, (String)object3, 0, false, n9, null);
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                if ((object4 = com.blankj.utilcode.util.a.b()) != null) {
                    object5 = CustomTabsHelper.a;
                    object3 = new d$b();
                    object3 = ((d$b)object3).a();
                    object2 = "build(...)";
                    Intrinsics.g(object3, (String)object2);
                    object2 = Uri.parse((String)object);
                    b9 = new xi.b();
                    n8 = 16;
                    n9 = 0;
                    CustomTabsHelper$Companion.f((CustomTabsHelper$Companion)object5, (Activity)object4, (d)object3, (Uri)object2, b9, null, n8, null);
                    object = Unit.a;
                } else {
                    object = null;
                }
                object = Result.constructor-impl(object);
                break block7;
            }
            object5 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return;
        }
        object5 = MBAd.a;
        bl = ((MBAd)object5).g();
        if (!bl) return;
        object4 = oi.a.a;
        object5 = a.d();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object5);
        object5 = " --> openH5InCustomTab() --> it = ";
        ((StringBuilder)object3).append((String)object5);
        ((StringBuilder)object3).append(object);
        object3 = ((StringBuilder)object3).toString();
        n9 = 6;
        n8 = 0;
        object2 = null;
        b9 = null;
        oi.a.e((a)object4, (String)object3, 0, false, n9, null);
    }

    public final void m(b$a b$a) {
        TypeIntrinsics.a(b).remove(b$a);
    }
}

