/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import com.blankj.utilcode.util.o;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.ps.model.ItemDetail;
import com.transsion.ad.ps.model.PSAdTypeEnum;
import com.transsion.ad.ps.model.RecommendInfo;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdPsOfferActivity$a
extends BaseQuickAdapter {
    public TestAdPsOfferActivity$a() {
        int n8 = R$layout.test_item_ad_plan_layout;
        super(n8, null, 2, null);
    }

    protected void B1(BaseViewHolder baseViewHolder, PsLinkAdPlan object) {
        int n8;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        CharSequence charSequence = new StringBuilder();
        Object object2 = (RecommendInfo)o.d(((PsLinkAdPlan)object).getPsInfoJson(), RecommendInfo.class);
        int n9 = ((PsLinkAdPlan)object).getId();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("id = ");
        ((StringBuilder)object3).append(n9);
        String string2 = "\n";
        ((StringBuilder)object3).append(string2);
        object3 = ((StringBuilder)object3).toString();
        charSequence.append((String)object3);
        object3 = ((PsLinkAdPlan)object).getNonId();
        CharSequence charSequence2 = new StringBuilder();
        charSequence2.append("nonId = ");
        charSequence2.append((String)object3);
        charSequence2.append(string2);
        object3 = charSequence2.toString();
        charSequence.append((String)object3);
        object3 = ((PsLinkAdPlan)object).getAdSource();
        charSequence2 = new StringBuilder();
        charSequence2.append("adSource = ");
        charSequence2.append((String)object3);
        charSequence2.append(string2);
        object3 = charSequence2.toString();
        charSequence.append((String)object3);
        object3 = ((PsLinkAdPlan)object).getExtAdSlot();
        charSequence2 = new StringBuilder();
        charSequence2.append("extAdSlot = ");
        charSequence2.append((String)object3);
        charSequence2.append(string2);
        object3 = charSequence2.toString();
        charSequence.append((String)object3);
        object3 = ((PsLinkAdPlan)object).getShowMax();
        charSequence2 = new StringBuilder();
        charSequence2.append("showMax = ");
        charSequence2.append(object3);
        charSequence2.append(string2);
        object3 = charSequence2.toString();
        charSequence.append((String)object3);
        object3 = ((PsLinkAdPlan)object).getClickMax();
        charSequence2 = new StringBuilder();
        charSequence2.append("clickMax = ");
        charSequence2.append(object3);
        charSequence2.append(string2);
        object3 = charSequence2.toString();
        charSequence.append((String)object3);
        object3 = ((PsLinkAdPlan)object).getShowHours();
        charSequence2 = new StringBuilder();
        charSequence2.append("showHours = ");
        charSequence2.append((String)object3);
        charSequence2.append(string2);
        object3 = charSequence2.toString();
        charSequence.append((String)object3);
        int n10 = ((PsLinkAdPlan)object).getShowedTimes();
        charSequence2 = new StringBuilder();
        charSequence2.append("showedTimes = ");
        charSequence2.append(n10);
        charSequence2.append(string2);
        object3 = charSequence2.toString();
        charSequence.append((String)object3);
        n10 = ((PsLinkAdPlan)object).getClickedTimes();
        charSequence2 = new StringBuilder();
        charSequence2.append("clickedTimes = ");
        charSequence2.append(n10);
        charSequence2.append(string2);
        object3 = charSequence2.toString();
        charSequence.append((String)object3);
        object3 = ((PsLinkAdPlan)object).getShowDate();
        charSequence2 = new StringBuilder();
        charSequence2.append("showDate = ");
        charSequence2.append((String)object3);
        charSequence2.append(string2);
        object3 = charSequence2.toString();
        charSequence.append((String)object3);
        n10 = ((PsLinkAdPlan)object).getRank();
        charSequence2 = new StringBuilder();
        charSequence2.append("rank = ");
        charSequence2.append(n10);
        charSequence2.append(string2);
        object3 = charSequence2.toString();
        charSequence.append((String)object3);
        object3 = ((PsLinkAdPlan)object).getPsPlanId();
        charSequence2 = new StringBuilder();
        String string3 = "psPlanId = ";
        charSequence2.append(string3);
        charSequence2.append((String)object3);
        charSequence2.append(string2);
        object3 = charSequence2.toString();
        charSequence.append((String)object3);
        object = ((PsLinkAdPlan)object).getUpdateTimestamp();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("updateTimestamp = ");
        ((StringBuilder)object3).append(object);
        ((StringBuilder)object3).append(string2);
        object = ((StringBuilder)object3).toString();
        charSequence.append((String)object);
        object = ((RecommendInfo)object2).getPackageName();
        object3 = new StringBuilder();
        charSequence2 = "packageName = ";
        ((StringBuilder)object3).append((String)charSequence2);
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(string2);
        object = ((StringBuilder)object3).toString();
        charSequence.append((String)object);
        object = ((RecommendInfo)object2).getDetail();
        if (object != null) {
            object = ((ItemDetail)object).getName();
        } else {
            n8 = 0;
            object = null;
        }
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("name = ");
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(string2);
        object = ((StringBuilder)object3).toString();
        charSequence.append((String)object);
        object = ((RecommendInfo)object2).getShowAttributionLink();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("showAttributionLink = ");
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(string2);
        object = ((StringBuilder)object3).toString();
        charSequence.append((String)object);
        object = ((RecommendInfo)object2).getAttributionLink();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("attributionLink = ");
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(string2);
        object = ((StringBuilder)object3).toString();
        charSequence.append((String)object);
        object = ((RecommendInfo)object2).getDeepLink();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("deepLink = ");
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(string2);
        object = ((StringBuilder)object3).toString();
        charSequence.append((String)object);
        object = ((RecommendInfo)object2).getGpLink();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("gpLink = ");
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(string2);
        object = ((StringBuilder)object3).toString();
        charSequence.append((String)object);
        n8 = ((RecommendInfo)object2).isOffer();
        object3 = new StringBuilder();
        charSequence2 = "isOffer = ";
        ((StringBuilder)object3).append((String)charSequence2);
        ((StringBuilder)object3).append(n8);
        ((StringBuilder)object3).append(string2);
        object = ((StringBuilder)object3).toString();
        charSequence.append((String)object);
        object = ((RecommendInfo)object2).getAdType();
        object2 = PSAdTypeEnum.PS_AD_TYPE_USER_RETENTION_1;
        int n11 = ((PSAdTypeEnum)((Object)object2)).getValue();
        if (object != null && (n8 = ((Integer)object).intValue()) == n11) {
            object = "adType = \u62c9\u6d3b\n";
            charSequence.append((String)object);
        } else {
            object = "adType = \u62c9\u65b0\n";
            charSequence.append((String)object);
        }
        n8 = R$id.tvConfig;
        charSequence = charSequence.toString();
        baseViewHolder.setText(n8, charSequence);
    }
}

