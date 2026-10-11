package com.transsion.ad.strategy;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.d;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.cloud.tmc.ad.Constants;
import com.transsion.ad.MBAd;
import com.transsion.ad.db.pslink.AppInstalledBean;
import com.transsion.ad.db.pslink.AttributionPoint;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.ps.attribution.AttributionProduceManager;
import com.transsion.ad.ps.installed.AppInstallManager;
import com.transsion.ad.ps.model.PSAdTypeEnum;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager;
import com.transsion.ad.web.cct.CustomTabsHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.mvel2.ast.ASTNode;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f51585a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static final List f51586b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private static final String f51587c = "{\n            \"adSource\": \"ps_candidate\",\n            \"buttonText\": \"Go\",\n            \"categoryCode\": \"1896ff1657b2408daeb264ba6d370bf2\",\n            \"categoryName\": \"Finance\",\n            \"detail\": {\n                \"downloadCount\": \"27073080\",\n                \"iconUrl\": \"https://cdn2.palmplaystore.com/static/59/42d6df6edbe84bdd926fab309aa48261-V02222_512~512.webp?blurhash=LVRpFBkB%5E%23j%5BbHjaoLfQ%7ESa%7C9Jjt\",\n                \"img0\": \"https://cdn2.palmplaystore.com/static/889/0a4a8ed888f04551bcef55e4d31187ff-V02222_288~512.webp?blurhash=LWC%5D6r0f%2BYRO*JkWXos.5q%3FGNGXn\",\n                \"img1\": \"https://cdn2.palmplaystore.com/static/881/b88eab70ee8e445a836225f7fd7c7180-V02222_288~512.webp?blurhash=LqHM4j%7EpXnRj4oI%5Bxtx%5DNeM%7BShae\",\n                \"img2\": \"https://cdn2.palmplaystore.com/static/791/41db2f5cea9549f584c0bae3a7b1b1c9-V02222_288~512.webp?blurhash=LQFj%24.WU4mS7*woHMcRll.tQR%3BR-\",\n                \"img3\": \"https://cdn2.palmplaystore.com/static/181/e99237f24ede40f4a9fd56a08a1c30a5-V02222_288~512.webp?blurhash=LE9ums%7D5Uu9b4p9IPBxZm%25kryDvd\",\n                \"img4\": \"https://cdn2.palmplaystore.com/static/574/2bddbb51c7874e7a906ceb55a75b9124-V02222_288~512.webp?blurhash=LVGTa6n301RP3ERP_3n%23PXo%7DxBW%3D\",\n                \"isOffer\": 1,\n                \"itemID\": \"s_b7801ad36c0a0e4c7fc1f1e72bb04b2d\",\n                \"lan\": \"EN\",\n                \"name\": \"Moniepoint Personal Banking\",\n                \"packageName\": \"com.moniepoint.personal\",\n                \"safeTagList\": [\n                    {\n                        \"icon\": \"https://cdn2.palmplaystore.com/static/673/fa007ff1d5c14939b7d52a5d87247b5f.webp\",\n                        \"id\": 100033,\n                        \"isDeleted\": 0,\n                        \"name\": \"Free\",\n                        \"priority\": 90,\n                        \"type\": 4\n                    }\n                ],\n                \"safetyStyle\": 1,\n                \"score\": \"4.0\",\n                \"screenshotMode\": [\n                    0,\n                    0,\n                    0,\n                    0,\n                    0\n                ],\n                \"simpleDescription\": \"Send money & airtime, request a debit card & manage your savings from one place\",\n                \"sourceSize\": \"71526348\",\n                \"star\": \"4\",\n                \"tagList\": [],\n                \"versionCode\": \"2068\"\n            },\n            \"downloadCount\": 27061226,\n            \"exists\": null,\n            \"gpLink\": \"https://play.google.com/store/apps/details?id=com.moniepoint.personal&hl=en\",\n            \"iconUrl\": \"https://cdn2.palmplaystore.com/static/59/42d6df6edbe84bdd926fab309aa48261-V02222_512~512.webp?blurhash=LVRpFBkB%5E%23j%5BbHjaoLfQ%7ESa%7C9Jjt\",\n            \"id\": 580,\n            \"isOffer\": 1,\n            \"itemID\": \"s_b7801ad36c0a0e4c7fc1f1e72bb04b2d\",\n            \"name\": null,\n            \"offerDesc\": \"\",\n            \"packageName\": \"com.moniepoint.personal\",\n            \"planName\": \"Moniepoint上线测试20250313-MB信息流竖屏\",\n            \"showContent\": \"https://cdn2.palmplaystore.com/static/403/f2d43eb546cb4cd9ad61fe9adec150d4.webp?blurhash=LXE%7B%5EdOtxrR401rpIVtl%7EUtRkCaK\",\n            \"showType\": 9,\n            \"simpleDescription\": \"Send money & airtime, request a debit card & manage your savings from one place\",\n            \"size\": 71526348,\n            \"star\": \"4.0\",\n            \"verifyGoogle\": \"F\",\n            \"versionCode\": 2068,\n            \"versionName\": \"1.23.0\"\n        }";

    /* compiled from: source */
    public interface a {
        void onAdClick(AdPlans adPlans);
    }

    private b() {
    }

    public static /* synthetic */ void b(b bVar, String str, String str2, AdPlans adPlans, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            adPlans = null;
        }
        bVar.a(str, str2, adPlans);
    }

    private final String d() {
        String simpleName = b.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final boolean e(AdPlans adPlans) {
        String str;
        AdMaterialList a11 = AdPlanUtil.f51525a.a(adPlans);
        if (!AdPlanSourceManager.f51524a.h(adPlans)) {
            return false;
        }
        if (a11 == null || (str = a11.getPsLink()) == null) {
            str = "";
        }
        qi.b.f62987a.p((RecommendInfo) o.d(str, RecommendInfo.class), true, String.valueOf(adPlans.getExtAdSlot()), adPlans.getBidEcpmCent());
        return true;
    }

    private final boolean f(AdPlans adPlans) {
        RecommendInfo recommendInfo;
        String str;
        String str2;
        AttributionPoint.AttributionType attributionType;
        AdMaterialList a11 = AdPlanUtil.f51525a.a(adPlans);
        if (a11 != null) {
            a11.getDeeplink();
        }
        AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.f51524a;
        if (!adPlanSourceManager.j(adPlans) && !adPlanSourceManager.l(adPlans)) {
            return false;
        }
        Integer num = null;
        if (a11 != null) {
            recommendInfo = a11.getPsRecommendInfo();
        } else {
            recommendInfo = null;
        }
        if (recommendInfo != null) {
            str = recommendInfo.getGpLink();
        } else {
            str = null;
        }
        if (recommendInfo != null) {
            str2 = recommendInfo.getDeepLink();
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = str;
        }
        if (recommendInfo != null) {
            num = recommendInfo.getAdType();
        }
        int value = PSAdTypeEnum.PS_AD_TYPE_USER_RETENTION_1.getValue();
        if (num == null || num.intValue() != value) {
            int value2 = PSAdTypeEnum.PS_AD_TYPE_USER_ACQUISITION_0.getValue();
            if (num != null && num.intValue() == value2) {
                qi.b bVar = qi.b.f62987a;
                if (bVar.n()) {
                    bVar.p(recommendInfo, true, String.valueOf(adPlans.getExtAdSlot()), adPlans.getBidEcpmCent());
                } else {
                    g(str);
                    AttributionProduceManager.f51538c.l(adPlans, AttributionPoint.AttributionType.GP_CLICK);
                    AppInstallManager appInstallManager = AppInstallManager.f51554a;
                    String packageName = recommendInfo.getPackageName();
                    if (packageName == null) {
                        packageName = "PS_GP没有获取到包名";
                    }
                    AppInstalledBean a12 = appInstallManager.a(packageName);
                    a12.setSource(AppInstalledBean.APP_INSTALLED_BEAN_SOURCE_MB);
                    Application a13 = Utils.a();
                    Intrinsics.g(a13, "getApp(...)");
                    appInstallManager.e(a13, a12);
                }
            }
        } else if (!g(str2)) {
            qi.b bVar2 = qi.b.f62987a;
            if (bVar2.n()) {
                bVar2.p(recommendInfo, true, String.valueOf(adPlans.getExtAdSlot()), adPlans.getBidEcpmCent());
            } else {
                g(str);
                AttributionProduceManager.f51538c.l(adPlans, AttributionPoint.AttributionType.GP_CLICK);
            }
        } else {
            if (TextUtils.isEmpty(str2)) {
                attributionType = AttributionPoint.AttributionType.GP_CLICK;
            } else {
                attributionType = AttributionPoint.AttributionType.CLICK;
            }
            AttributionProduceManager.f51538c.l(adPlans, attributionType);
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: android.net.Uri} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v8 */
    /* JADX WARNING: type inference failed for: r2v9 */
    /* JADX WARNING: type inference failed for: r2v10 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void h(java.lang.String r11, com.transsion.ad.strategy.AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum r12, com.transsion.ad.monopoly.model.AdPlans r13, java.lang.String r14) {
        /*
            r10 = this;
            nh.m r0 = nh.m.f34545a
            boolean r1 = r0.e()
            r2 = 0
            if (r1 == 0) goto L_0x00ba
            android.app.Application r1 = com.blankj.utilcode.util.Utils.a()
            java.lang.String r3 = "getApp(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r3)
            boolean r0 = r0.j(r1)
            if (r0 != 0) goto L_0x001a
            goto L_0x00ba
        L_0x001a:
            com.transsion.ad.strategy.AdUrlParameterManager r0 = com.transsion.ad.strategy.AdUrlParameterManager.f51571a
            boolean r1 = r0.a(r11)
            if (r1 == 0) goto L_0x003c
            if (r11 == 0) goto L_0x0028
            android.net.Uri r2 = android.net.Uri.parse(r11)
        L_0x0028:
            android.content.Intent r11 = new android.content.Intent
            java.lang.String r12 = "android.intent.action.VIEW"
            r11.<init>(r12, r2)
            r12 = 268435456(0x10000000, float:2.524355E-29)
            r11.addFlags(r12)
            android.app.Application r12 = com.blankj.utilcode.util.Utils.a()
            r12.startActivity(r11)
            return
        L_0x003c:
            java.lang.String r1 = ""
            if (r11 != 0) goto L_0x0042
            r3 = r1
            goto L_0x0043
        L_0x0042:
            r3 = r11
        L_0x0043:
            java.lang.String r0 = r0.b(r3, r14)
            oi.a r3 = oi.a.f62864a
            if (r14 != 0) goto L_0x004d
            r4 = r1
            goto L_0x004e
        L_0x004d:
            r4 = r14
        L_0x004e:
            java.lang.String r1 = r10.d()
            if (r13 == 0) goto L_0x005c
            boolean r2 = r13.getH5LinkOpenByCct()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
        L_0x005c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            java.lang.String r1 = " --> jumpH5() --> h5LinkOpenByCCT = "
            r5.append(r1)
            r5.append(r2)
            java.lang.String r1 = " --> newUrl = "
            r5.append(r1)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r8 = 8
            r9 = 0
            r6 = 6
            r7 = 0
            oi.a.o(r3, r4, r5, r6, r7, r8, r9)
            r1 = 1
            if (r13 == 0) goto L_0x0096
            boolean r13 = r13.getH5LinkOpenByCct()
            if (r13 != r1) goto L_0x0096
            if (r11 == 0) goto L_0x00b9
            int r12 = r11.length()
            if (r12 != 0) goto L_0x0092
            goto L_0x00b9
        L_0x0092:
            r10.l(r11)
            goto L_0x00b9
        L_0x0096:
            com.transsion.ad.MBAd r11 = com.transsion.ad.MBAd.f51109a
            com.transsion.ad.MBAd$a r13 = r11.c()
            if (r13 == 0) goto L_0x00b4
            boolean r13 = r13.i()
            if (r13 != r1) goto L_0x00b4
            com.transsion.ad.MBAd$a r11 = r11.c()
            if (r11 == 0) goto L_0x00b9
            hi.a r11 = r11.e()
            if (r11 == 0) goto L_0x00b9
            r11.a(r0, r12)
            goto L_0x00b9
        L_0x00b4:
            com.transsion.ad.web.AdWebActivity$a r11 = com.transsion.ad.web.AdWebActivity.f51798a
            r11.a(r0, r12, r14)
        L_0x00b9:
            return
        L_0x00ba:
            android.app.Activity r11 = com.blankj.utilcode.util.a.b()
            if (r11 == 0) goto L_0x00c6
            int r12 = com.transsion.ad.R$string.ad_no_network
            java.lang.String r2 = r11.getString(r12)
        L_0x00c6:
            r11 = 0
            java.lang.Object[] r11 = new java.lang.Object[r11]
            com.blankj.utilcode.util.ToastUtils.s(r2, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.strategy.b.h(java.lang.String, com.transsion.ad.strategy.AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum, com.transsion.ad.monopoly.model.AdPlans, java.lang.String):void");
    }

    static /* synthetic */ void i(b bVar, String str, AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum adOverridePendingTransitionEnum, AdPlans adPlans, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            adOverridePendingTransitionEnum = null;
        }
        if ((i11 & 8) != 0) {
            str2 = "";
        }
        bVar.h(str, adOverridePendingTransitionEnum, adPlans, str2);
    }

    private final boolean n(AdPlans adPlans) {
        Object obj;
        List<AdMaterialList> list;
        try {
            Result.Companion companion = Result.Companion;
            if (!AdPlanSourceManager.f51524a.h(adPlans)) {
                return false;
            }
            if (adPlans != null) {
                list = adPlans.getAdMaterialList();
            } else {
                list = null;
            }
            Collection collection = list;
            if (collection != null) {
                if (!collection.isEmpty()) {
                    String psLink = list.get(0).getPsLink();
                    if (TextUtils.isEmpty(psLink)) {
                        return false;
                    }
                    qi.b.f62987a.p((RecommendInfo) o.d(psLink, RecommendInfo.class), true, String.valueOf(adPlans.getExtAdSlot()), adPlans.getBidEcpmCent());
                    obj = Result.m1constructorimpl(Boolean.TRUE);
                    if (Result.m4exceptionOrNullimpl(obj) != null) {
                        obj = Boolean.FALSE;
                    }
                    return ((Boolean) obj).booleanValue();
                }
            }
            return false;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public final void a(String str, String str2, AdPlans adPlans) {
        String str3;
        RecommendInfo recommendInfo;
        String str4;
        List<AdMaterialList> adMaterialList;
        AdMaterialList adMaterialList2;
        List<AdMaterialList> adMaterialList3;
        AdMaterialList adMaterialList4;
        RecommendInfo psRecommendInfo;
        oi.a.g(oi.a.f62864a, (String) null, "AdClickManager --> adClick() --> deeplink = " + str + " --> h5Url = " + str2, 0, false, 13, (Object) null);
        if (!n(adPlans)) {
            Double d11 = null;
            if (adPlans == null || (adMaterialList3 = adPlans.getAdMaterialList()) == null || (adMaterialList4 = (AdMaterialList) CollectionsKt.k0(adMaterialList3)) == null || (psRecommendInfo = adMaterialList4.getPsRecommendInfo()) == null) {
                str3 = null;
            } else {
                str3 = psRecommendInfo.getGpLink();
            }
            AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.f51524a;
            if (adPlanSourceManager.j(adPlans) || adPlanSourceManager.l(adPlans)) {
                qi.b bVar = qi.b.f62987a;
                if (bVar.n() || str3 == null || !StringsKt.c0(str3, Constants.GP_DEEPLINK, false, 2, (Object) null)) {
                    if (adPlans == null || (adMaterialList = adPlans.getAdMaterialList()) == null || (adMaterialList2 = (AdMaterialList) CollectionsKt.k0(adMaterialList)) == null) {
                        recommendInfo = null;
                    } else {
                        recommendInfo = adMaterialList2.getPsRecommendInfo();
                    }
                    if (adPlans != null) {
                        str4 = adPlans.getExtAdSlot();
                    } else {
                        str4 = null;
                    }
                    String valueOf = String.valueOf(str4);
                    if (adPlans != null) {
                        d11 = adPlans.getBidEcpmCent();
                    }
                    bVar.p(recommendInfo, true, valueOf, d11);
                    return;
                }
                g(str3);
            } else if (!g(str)) {
                i(this, str2, (AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum) null, adPlans, (String) null, 10, (Object) null);
            }
        }
    }

    public final void c(a aVar) {
        if (aVar != null) {
            List list = f51586b;
            if (!list.contains(aVar)) {
                list.add(aVar);
            }
        }
    }

    public final boolean g(String str) {
        Object obj;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            Uri parse = Uri.parse(str);
            Intent intent = new Intent();
            intent.setData(parse);
            intent.setAction("android.intent.action.VIEW");
            intent.setFlags(ASTNode.DEOP);
            Utils.a().startActivity(intent);
            obj = Result.m1constructorimpl(Boolean.TRUE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj);
        if (r02 != null) {
            oi.a aVar = oi.a.f62864a;
            String d11 = f51585a.d();
            oi.a.g(aVar, (String) null, d11 + " --> jumpDeeplink() --> e = " + r02, 0, false, 13, (Object) null);
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final void j(AdPlans adPlans, AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum adOverridePendingTransitionEnum, String str, String str2) {
        Intrinsics.h(str, "logTag");
        Intrinsics.h(str2, "sceneId");
        if (adPlans == null) {
            oi.a aVar = oi.a.f62864a;
            String d11 = d();
            oi.a.o(aVar, str, d11 + " --> onBiddingAdClick() --> sceneId = " + str2 + " --> adPlan == null", 6, false, 8, (Object) null);
            return;
        }
        AdMaterialList a11 = AdPlanUtil.f51525a.a(adPlans);
        if (a11 == null) {
            oi.a aVar2 = oi.a.f62864a;
            String d12 = d();
            oi.a.o(aVar2, str, d12 + " --> onBiddingAdClick() --> sceneId = " + str2 + " --> adMaterial == null", 6, false, 8, (Object) null);
            return;
        }
        k(adPlans);
        String deeplink = a11.getDeeplink();
        String h5Link = a11.getH5Link();
        String adSource = adPlans.getAdSource();
        oi.a aVar3 = oi.a.f62864a;
        String d13 = d();
        String name = adPlans.getName();
        oi.a.o(aVar3, str, d13 + " --> onBiddingAdClick() --> sceneId = " + str2 + " --> name = " + name + " --> adSource = " + adSource + " --> deeplink = " + deeplink + " --> h5Url = " + h5Link, 0, false, 12, (Object) null);
        if (!e(adPlans) && !f(adPlans) && !g(deeplink)) {
            h(h5Link, adOverridePendingTransitionEnum, adPlans, str);
        }
    }

    public final void k(AdPlans adPlans) {
        for (a onAdClick : f51586b) {
            onAdClick.onAdClick(adPlans);
        }
    }

    public final void l(String str) {
        Object obj;
        Unit unit;
        Intrinsics.h(str, "h5Url");
        try {
            Result.Companion companion = Result.Companion;
            if (MBAd.f51109a.g()) {
                oi.a aVar = oi.a.f62864a;
                String d11 = d();
                oi.a.e(aVar, d11 + " --> openH5InCustomTab() --> h5Url = " + str, 0, false, 6, (Object) null);
            }
            Activity b11 = com.blankj.utilcode.util.a.b();
            if (b11 != null) {
                CustomTabsHelper.Companion companion2 = CustomTabsHelper.f51816a;
                d a11 = new d.b().a();
                Intrinsics.g(a11, "build(...)");
                CustomTabsHelper.Companion.f(companion2, b11, a11, Uri.parse(str), new xi.b(), (CustomTabsHelper.Companion.Mode) null, 16, (Object) null);
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            obj = Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r92 = Result.m4exceptionOrNullimpl(obj);
        if (r92 != null && MBAd.f51109a.g()) {
            oi.a aVar2 = oi.a.f62864a;
            String d12 = f51585a.d();
            oi.a.e(aVar2, d12 + " --> openH5InCustomTab() --> it = " + r92, 0, false, 6, (Object) null);
        }
    }

    public final void m(a aVar) {
        TypeIntrinsics.a(f51586b).remove(aVar);
    }
}
