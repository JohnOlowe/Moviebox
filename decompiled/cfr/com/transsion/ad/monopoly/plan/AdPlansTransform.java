/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.plan;

import com.blankj.utilcode.util.o;
import com.google.gson.reflect.TypeToken;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.CtxAttributeConfig;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.plan.AdPlansTransform$transformPlanDb2Bean$1$adPlans$1;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

public final class AdPlansTransform {
    public static final AdPlansTransform a;

    static {
        AdPlansTransform adPlansTransform;
        a = adPlansTransform = new AdPlansTransform();
    }

    private AdPlansTransform() {
    }

    /*
     * Enabled aggressive block sorting
     */
    public final MbAdDbPlans a(AdPlans adPlans2) {
        boolean bl;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        Object object;
        Object object2;
        if (adPlans2 == null || (object2 = adPlans2.getId()) == null) {
            object2 = "";
        }
        String string7 = object2;
        object2 = null;
        if (adPlans2 != null) {
            object = adPlans2.getVersion();
            string6 = object;
        } else {
            string6 = null;
        }
        if (adPlans2 != null) {
            object = adPlans2.getName();
            string5 = object;
        } else {
            string5 = null;
        }
        if (adPlans2 != null) {
            object = adPlans2.getStartTime();
            string4 = object;
        } else {
            string4 = null;
        }
        if (adPlans2 != null) {
            object = adPlans2.getEndTime();
            string3 = object;
        } else {
            string3 = null;
        }
        if (adPlans2 != null) {
            object = adPlans2.getExtraConfig();
            string2 = object;
        } else {
            string2 = null;
        }
        Object object3 = adPlans2 != null ? (object = adPlans2.getDisplayTimes()) : null;
        Object object4 = adPlans2 != null ? (object = adPlans2.getShowedTimes()) : null;
        Object object5 = adPlans2 != null ? (object = adPlans2.getShowDate()) : null;
        Object object6 = adPlans2 != null ? (object = adPlans2.getAdvertiserName()) : null;
        Object object7 = adPlans2 != null ? (object = adPlans2.getAdvertiserAvatar()) : null;
        Object object8 = adPlans2 != null ? (object = adPlans2.getAdvertiserAvatarPath()) : null;
        Object object9 = adPlans2 != null ? (object = adPlans2.getBrand()) : null;
        Object object10 = adPlans2 != null ? (object = adPlans2.getDenyBrand()) : null;
        Object object11 = adPlans2 != null ? (object = adPlans2.getModel()) : null;
        Object object12 = adPlans2 != null ? (object = adPlans2.getDenyModel()) : null;
        Object object13 = adPlans2 != null ? (object = adPlans2.getCountry()) : null;
        Object object14 = adPlans2 != null ? (object = adPlans2.getScenes()) : null;
        Object object15 = adPlans2 != null ? (object = adPlans2.getAdPlanUpdateTime()) : null;
        Object object16 = adPlans2 != null ? (object = adPlans2.getAdSource()) : null;
        Object object17 = adPlans2 != null ? (object = adPlans2.getExtAdSlot()) : null;
        Object object18 = adPlans2 != null ? (object = adPlans2.getSort()) : null;
        if (adPlans2 != null) {
            object = adPlans2.getAdMaterialList();
        } else {
            bl = false;
            object = null;
        }
        String string8 = o.j(object);
        Object object19 = adPlans2 != null ? (object = adPlans2.getAdShowLevel()) : null;
        Object object20 = adPlans2 != null ? (object = adPlans2.getFilterClientVersion()) : null;
        Object object21 = adPlans2 != null ? (object = adPlans2.getAdPlanCreateTime()) : null;
        Object object22 = adPlans2 != null ? (object = adPlans2.getAppStarDesc()) : null;
        Object object23 = adPlans2 != null ? (object = adPlans2.getAppSizeDesc()) : null;
        Object object24 = adPlans2 != null ? (object = adPlans2.getDispatchTimeStart()) : null;
        Object object25 = adPlans2 != null ? (object = adPlans2.getDispatchTimeEnd()) : null;
        Object object26 = adPlans2 != null ? (object = adPlans2.getCtxEnableExpr()) : null;
        Object object27 = adPlans2 != null ? (object = adPlans2.getCtxDisableExpr()) : null;
        if (adPlans2 != null) {
            object = adPlans2.getCtxAttributeConfig();
        } else {
            bl = false;
            object = null;
        }
        String string9 = o.j(object);
        if (adPlans2 != null) {
            object = adPlans2.getExtImage();
        } else {
            bl = false;
            object = null;
        }
        String string10 = o.j(object);
        Object object28 = adPlans2 != null ? (object = adPlans2.getBidEcpmCent()) : null;
        Object object29 = adPlans2 != null ? (object = adPlans2.getEcpmCent()) : null;
        bl = false;
        object = null;
        boolean bl2 = adPlans2 != null ? adPlans2.isValid() : false;
        boolean bl3 = adPlans2 != null ? adPlans2.getH5LinkPreload() : false;
        if (adPlans2 != null) {
            bl = adPlans2.getH5LinkOpenByCct();
        }
        boolean bl4 = bl;
        if (adPlans2 != null) {
            object2 = adPlans2.getCountryCode();
        }
        String string11 = object2;
        object = object2;
        return new MbAdDbPlans(string7, string6, string5, string4, string3, string2, (Integer)object3, (Integer)object4, (String)object5, (String)object6, (String)object7, (String)object8, (List)object9, (List)object10, (List)object11, (List)object12, (List)object13, (List)object14, (String)object16, (String)object17, string8, (String)object15, (Integer)object18, (String)object19, (String)object20, (String)object21, (String)object22, (String)object23, (String)object26, (String)object27, string9, (String)object24, (String)object25, string10, (Double)object28, (Long)object29, bl2, bl3, bl4, string11);
    }

    public final AdPlans b(MbAdDbPlans mbAdDbPlans) {
        Object object = null;
        if (mbAdDbPlans == null) {
            return null;
        }
        Object object2 = Result.Companion;
        String string2 = mbAdDbPlans.getId();
        String string3 = mbAdDbPlans.getVersion();
        String string4 = mbAdDbPlans.getName();
        String string5 = mbAdDbPlans.getAdvertiserName();
        String string6 = mbAdDbPlans.getAdvertiserAvatar();
        String string7 = mbAdDbPlans.getAdvertiserAvatarPath();
        Integer n8 = mbAdDbPlans.getDisplayTimes();
        Integer n9 = mbAdDbPlans.getShowedTimes();
        String string8 = mbAdDbPlans.getShowDate();
        List list2 = mbAdDbPlans.getScenes();
        List list3 = mbAdDbPlans.getCountry();
        List list4 = mbAdDbPlans.getBrand();
        List list5 = mbAdDbPlans.getDenyBrand();
        List list6 = mbAdDbPlans.getModel();
        List list7 = mbAdDbPlans.getDenyModel();
        String string9 = mbAdDbPlans.getStartTime();
        String string10 = mbAdDbPlans.getEndTime();
        String string11 = mbAdDbPlans.getExtraConfig();
        String string12 = mbAdDbPlans.getAdPlanUpdateTime();
        String string13 = mbAdDbPlans.getAdSource();
        String string14 = mbAdDbPlans.getExtAdSlot();
        Integer n10 = mbAdDbPlans.getSort();
        String string15 = mbAdDbPlans.getAdShowLevel();
        String string16 = mbAdDbPlans.getFilterClientVersion();
        String string17 = mbAdDbPlans.getAdPlanCreateTime();
        String string18 = mbAdDbPlans.getAppStarDesc();
        String string19 = mbAdDbPlans.getAppSizeDesc();
        String string20 = mbAdDbPlans.getDispatchTimeStart();
        String string21 = mbAdDbPlans.getDispatchTimeEnd();
        String string22 = mbAdDbPlans.getCtxEnableExpr();
        String string23 = mbAdDbPlans.getCtxDisableExpr();
        object2 = mbAdDbPlans.getCtxAttributeConfig();
        Object object3 = CtxAttributeConfig.class;
        Object object4 = object2 = o.d((String)object2, object3);
        object4 = (CtxAttributeConfig)object2;
        object2 = mbAdDbPlans.getAdMaterialList();
        object3 = new AdPlansTransform$transformPlanDb2Bean$1$adPlans$1();
        object3 = ((TypeToken)object3).getType();
        Object object5 = object2 = o.e((String)object2, (Type)object3);
        object5 = (List)object2;
        object2 = mbAdDbPlans.getExtImage();
        object3 = MbAdImage.class;
        Object object6 = object2 = o.d((String)object2, object3);
        object6 = (MbAdImage)object2;
        Double d9 = mbAdDbPlans.getBidEcpmCent();
        Long l8 = mbAdDbPlans.getEcpmCent();
        boolean bl = mbAdDbPlans.isValid();
        boolean bl2 = mbAdDbPlans.getH5LinkPreload();
        boolean bl3 = mbAdDbPlans.getH5LinkOpenByCct();
        String string24 = mbAdDbPlans.getCountryCode();
        object3 = object2;
        try {
            object2 = new AdPlans(string2, string4, n10, string5, string6, string7, n9, string8, list2, n8, list3, list4, list5, list6, list7, string16, string9, string10, string11, (List)object5, string17, string12, string15, string18, string19, string22, string23, (CtxAttributeConfig)object4, string20, string21, string13, string14, (MbAdImage)object6, string3, d9, l8, bl, bl2, bl3, string24);
            object2 = Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object3 = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable));
        }
        object3 = Result.exceptionOrNull-impl(object2);
        if (object3 == null) {
            object = object2;
        }
        return (AdPlans)object;
    }
}

