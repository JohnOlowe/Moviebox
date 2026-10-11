/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.plan;

import android.text.TextUtils;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;

public final class AdPlanSourceManager {
    public static final AdPlanSourceManager a;

    static {
        AdPlanSourceManager adPlanSourceManager;
        a = adPlanSourceManager = new AdPlanSourceManager();
    }

    private AdPlanSourceManager() {
    }

    public final boolean a(MbAdDbPlans object) {
        object = object != null ? ((MbAdDbPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_DEFAULT_AD_SRC.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }

    public final boolean b(AdPlans object) {
        object = object != null ? ((AdPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_DEFAULT_AD_SRC.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }

    public final boolean c(AdPlans object) {
        object = object != null ? ((AdPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_H5.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }

    public final boolean d(MbAdDbPlans object) {
        object = object != null ? ((MbAdDbPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }

    public final boolean e(AdPlans object) {
        object = object != null ? ((AdPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }

    public final boolean f(MbAdDbPlans object) {
        object = object != null ? ((MbAdDbPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_ICON.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }

    public final boolean g(AdPlans object) {
        object = object != null ? ((AdPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_ICON.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }

    public final boolean h(AdPlans object) {
        object = object != null ? ((AdPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_MB_PS.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }

    public final boolean i(MbAdDbPlans object) {
        object = object != null ? ((MbAdDbPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_PS.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }

    public final boolean j(AdPlans object) {
        object = object != null ? ((AdPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_PS.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }

    public final boolean k(MbAdDbPlans object) {
        object = object != null ? ((MbAdDbPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_PS_REFERRAL.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }

    public final boolean l(AdPlans object) {
        object = object != null ? ((AdPlans)object).getAdSource() : null;
        String string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_PS_REFERRAL.getValue();
        return TextUtils.equals((CharSequence)object, string2);
    }
}

