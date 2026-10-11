package com.transsion.ad.monopoly.plan;

import com.blankj.utilcode.util.o;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.CtxAttributeConfig;
import com.transsion.ad.monopoly.model.MbAdImage;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: source */
public final class AdPlansTransform {

    /* renamed from: a  reason: collision with root package name */
    public static final AdPlansTransform f51526a = new AdPlansTransform();

    private AdPlansTransform() {
    }

    public final MbAdDbPlans a(AdPlans adPlans) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Integer num;
        Integer num2;
        String str7;
        String str8;
        String str9;
        String str10;
        List<String> list;
        List<String> list2;
        List<String> list3;
        List<String> list4;
        List<String> list5;
        List<String> list6;
        String str11;
        String str12;
        String str13;
        Integer num3;
        List<AdMaterialList> list7;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        CtxAttributeConfig ctxAttributeConfig;
        MbAdImage mbAdImage;
        Double d11;
        Long l11;
        boolean z10;
        boolean z11;
        if (adPlans == null || (str = adPlans.getId()) == null) {
            str = "";
        }
        String str23 = str;
        String str24 = null;
        if (adPlans != null) {
            str2 = adPlans.getVersion();
        } else {
            str2 = null;
        }
        if (adPlans != null) {
            str3 = adPlans.getName();
        } else {
            str3 = null;
        }
        if (adPlans != null) {
            str4 = adPlans.getStartTime();
        } else {
            str4 = null;
        }
        if (adPlans != null) {
            str5 = adPlans.getEndTime();
        } else {
            str5 = null;
        }
        if (adPlans != null) {
            str6 = adPlans.getExtraConfig();
        } else {
            str6 = null;
        }
        if (adPlans != null) {
            num = adPlans.getDisplayTimes();
        } else {
            num = null;
        }
        if (adPlans != null) {
            num2 = adPlans.getShowedTimes();
        } else {
            num2 = null;
        }
        if (adPlans != null) {
            str7 = adPlans.getShowDate();
        } else {
            str7 = null;
        }
        if (adPlans != null) {
            str8 = adPlans.getAdvertiserName();
        } else {
            str8 = null;
        }
        if (adPlans != null) {
            str9 = adPlans.getAdvertiserAvatar();
        } else {
            str9 = null;
        }
        if (adPlans != null) {
            str10 = adPlans.getAdvertiserAvatarPath();
        } else {
            str10 = null;
        }
        if (adPlans != null) {
            list = adPlans.getBrand();
        } else {
            list = null;
        }
        if (adPlans != null) {
            list2 = adPlans.getDenyBrand();
        } else {
            list2 = null;
        }
        if (adPlans != null) {
            list3 = adPlans.getModel();
        } else {
            list3 = null;
        }
        if (adPlans != null) {
            list4 = adPlans.getDenyModel();
        } else {
            list4 = null;
        }
        if (adPlans != null) {
            list5 = adPlans.getCountry();
        } else {
            list5 = null;
        }
        if (adPlans != null) {
            list6 = adPlans.getScenes();
        } else {
            list6 = null;
        }
        if (adPlans != null) {
            str11 = adPlans.getAdPlanUpdateTime();
        } else {
            str11 = null;
        }
        if (adPlans != null) {
            str12 = adPlans.getAdSource();
        } else {
            str12 = null;
        }
        if (adPlans != null) {
            str13 = adPlans.getExtAdSlot();
        } else {
            str13 = null;
        }
        if (adPlans != null) {
            num3 = adPlans.getSort();
        } else {
            num3 = null;
        }
        if (adPlans != null) {
            list7 = adPlans.getAdMaterialList();
        } else {
            list7 = null;
        }
        String j11 = o.j(list7);
        if (adPlans != null) {
            str14 = adPlans.getAdShowLevel();
        } else {
            str14 = null;
        }
        if (adPlans != null) {
            str15 = adPlans.getFilterClientVersion();
        } else {
            str15 = null;
        }
        if (adPlans != null) {
            str16 = adPlans.getAdPlanCreateTime();
        } else {
            str16 = null;
        }
        if (adPlans != null) {
            str17 = adPlans.getAppStarDesc();
        } else {
            str17 = null;
        }
        if (adPlans != null) {
            str18 = adPlans.getAppSizeDesc();
        } else {
            str18 = null;
        }
        if (adPlans != null) {
            str19 = adPlans.getDispatchTimeStart();
        } else {
            str19 = null;
        }
        if (adPlans != null) {
            str20 = adPlans.getDispatchTimeEnd();
        } else {
            str20 = null;
        }
        if (adPlans != null) {
            str21 = adPlans.getCtxEnableExpr();
        } else {
            str21 = null;
        }
        if (adPlans != null) {
            str22 = adPlans.getCtxDisableExpr();
        } else {
            str22 = null;
        }
        if (adPlans != null) {
            ctxAttributeConfig = adPlans.getCtxAttributeConfig();
        } else {
            ctxAttributeConfig = null;
        }
        String j12 = o.j(ctxAttributeConfig);
        if (adPlans != null) {
            mbAdImage = adPlans.getExtImage();
        } else {
            mbAdImage = null;
        }
        String j13 = o.j(mbAdImage);
        if (adPlans != null) {
            d11 = adPlans.getBidEcpmCent();
        } else {
            d11 = null;
        }
        if (adPlans != null) {
            l11 = adPlans.getEcpmCent();
        } else {
            l11 = null;
        }
        boolean z12 = false;
        if (adPlans != null) {
            z10 = adPlans.isValid();
        } else {
            z10 = false;
        }
        if (adPlans != null) {
            z11 = adPlans.getH5LinkPreload();
        } else {
            z11 = false;
        }
        if (adPlans != null) {
            z12 = adPlans.getH5LinkOpenByCct();
        }
        boolean z13 = z12;
        if (adPlans != null) {
            str24 = adPlans.getCountryCode();
        }
        return new MbAdDbPlans(str23, str2, str3, str4, str5, str6, num, num2, str7, str8, str9, str10, list, list2, list3, list4, list5, list6, str12, str13, j11, str11, num3, str14, str15, str16, str17, str18, str21, str22, j12, str19, str20, j13, d11, l11, z10, z11, z13, str24);
    }

    public final AdPlans b(MbAdDbPlans mbAdDbPlans) {
        Object obj;
        AdPlans adPlans = null;
        if (mbAdDbPlans == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            String id2 = mbAdDbPlans.getId();
            String version = mbAdDbPlans.getVersion();
            String name = mbAdDbPlans.getName();
            String advertiserName = mbAdDbPlans.getAdvertiserName();
            String advertiserAvatar = mbAdDbPlans.getAdvertiserAvatar();
            String advertiserAvatarPath = mbAdDbPlans.getAdvertiserAvatarPath();
            Integer displayTimes = mbAdDbPlans.getDisplayTimes();
            Integer showedTimes = mbAdDbPlans.getShowedTimes();
            String showDate = mbAdDbPlans.getShowDate();
            List<String> scenes = mbAdDbPlans.getScenes();
            List<String> country = mbAdDbPlans.getCountry();
            List<String> brand = mbAdDbPlans.getBrand();
            List<String> denyBrand = mbAdDbPlans.getDenyBrand();
            List<String> model = mbAdDbPlans.getModel();
            List<String> denyModel = mbAdDbPlans.getDenyModel();
            String startTime = mbAdDbPlans.getStartTime();
            String endTime = mbAdDbPlans.getEndTime();
            String extraConfig = mbAdDbPlans.getExtraConfig();
            String adPlanUpdateTime = mbAdDbPlans.getAdPlanUpdateTime();
            String adSource = mbAdDbPlans.getAdSource();
            String extAdSlot = mbAdDbPlans.getExtAdSlot();
            Integer sort = mbAdDbPlans.getSort();
            String adShowLevel = mbAdDbPlans.getAdShowLevel();
            String filterClientVersion = mbAdDbPlans.getFilterClientVersion();
            String adPlanCreateTime = mbAdDbPlans.getAdPlanCreateTime();
            String appStarDesc = mbAdDbPlans.getAppStarDesc();
            String appSizeDesc = mbAdDbPlans.getAppSizeDesc();
            String dispatchTimeStart = mbAdDbPlans.getDispatchTimeStart();
            String dispatchTimeEnd = mbAdDbPlans.getDispatchTimeEnd();
            obj = Result.m1constructorimpl(new AdPlans(id2, name, sort, advertiserName, advertiserAvatar, advertiserAvatarPath, showedTimes, showDate, scenes, displayTimes, country, brand, denyBrand, model, denyModel, filterClientVersion, startTime, endTime, extraConfig, (List) o.e(mbAdDbPlans.getAdMaterialList(), new AdPlansTransform$transformPlanDb2Bean$1$adPlans$1().getType()), adPlanCreateTime, adPlanUpdateTime, adShowLevel, appStarDesc, appSizeDesc, mbAdDbPlans.getCtxEnableExpr(), mbAdDbPlans.getCtxDisableExpr(), (CtxAttributeConfig) o.d(mbAdDbPlans.getCtxAttributeConfig(), CtxAttributeConfig.class), dispatchTimeStart, dispatchTimeEnd, adSource, extAdSlot, (MbAdImage) o.d(mbAdDbPlans.getExtImage(), MbAdImage.class), version, mbAdDbPlans.getBidEcpmCent(), mbAdDbPlans.getEcpmCent(), mbAdDbPlans.isValid(), mbAdDbPlans.getH5LinkPreload(), mbAdDbPlans.getH5LinkOpenByCct(), mbAdDbPlans.getCountryCode()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) == null) {
            adPlans = obj;
        }
        return adPlans;
    }
}
