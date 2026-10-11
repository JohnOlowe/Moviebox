package com.transsion.ad.monopoly.plan;

import android.text.TextUtils;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.model.AdPlans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: source */
public final class AdPlanSourceManager {

    /* renamed from: a  reason: collision with root package name */
    public static final AdPlanSourceManager f51524a = new AdPlanSourceManager();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/transsion/ad/monopoly/plan/AdPlanSourceManager$AdPlanEnum;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "AD_PLAN_DEFAULT_AD_SRC", "AD_PLAN_AD_SOURCE_PS", "AD_PLAN_AD_SOURCE_MB_PS", "AD_PLAN_AD_SOURCE_HI", "AD_PLAN_AD_SOURCE_ICON", "AD_PLAN_AD_SOURCE_PS_REFERRAL", "AD_PLAN_AD_SOURCE_H5", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum AdPlanEnum {
        AD_PLAN_DEFAULT_AD_SRC("_DefaultAdSrc"),
        AD_PLAN_AD_SOURCE_PS("AdSourcePS"),
        AD_PLAN_AD_SOURCE_MB_PS("AdSourceMBPS"),
        AD_PLAN_AD_SOURCE_HI("AdSourceHI"),
        AD_PLAN_AD_SOURCE_ICON("AdSourceIcon"),
        AD_PLAN_AD_SOURCE_PS_REFERRAL("AdSourcePSReferral"),
        AD_PLAN_AD_SOURCE_H5("AdSourceH5");
        
        private final String value;

        static {
            AdPlanEnum[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        private AdPlanEnum(String str) {
            this.value = str;
        }

        public static EnumEntries<AdPlanEnum> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    private AdPlanSourceManager() {
    }

    public final boolean a(MbAdDbPlans mbAdDbPlans) {
        String str;
        if (mbAdDbPlans != null) {
            str = mbAdDbPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanEnum.AD_PLAN_DEFAULT_AD_SRC.getValue());
    }

    public final boolean b(AdPlans adPlans) {
        String str;
        if (adPlans != null) {
            str = adPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanEnum.AD_PLAN_DEFAULT_AD_SRC.getValue());
    }

    public final boolean c(AdPlans adPlans) {
        String str;
        if (adPlans != null) {
            str = adPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanEnum.AD_PLAN_AD_SOURCE_H5.getValue());
    }

    public final boolean d(MbAdDbPlans mbAdDbPlans) {
        String str;
        if (mbAdDbPlans != null) {
            str = mbAdDbPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue());
    }

    public final boolean e(AdPlans adPlans) {
        String str;
        if (adPlans != null) {
            str = adPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue());
    }

    public final boolean f(MbAdDbPlans mbAdDbPlans) {
        String str;
        if (mbAdDbPlans != null) {
            str = mbAdDbPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanEnum.AD_PLAN_AD_SOURCE_ICON.getValue());
    }

    public final boolean g(AdPlans adPlans) {
        String str;
        if (adPlans != null) {
            str = adPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanEnum.AD_PLAN_AD_SOURCE_ICON.getValue());
    }

    public final boolean h(AdPlans adPlans) {
        String str;
        if (adPlans != null) {
            str = adPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanEnum.AD_PLAN_AD_SOURCE_MB_PS.getValue());
    }

    public final boolean i(MbAdDbPlans mbAdDbPlans) {
        String str;
        if (mbAdDbPlans != null) {
            str = mbAdDbPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanEnum.AD_PLAN_AD_SOURCE_PS.getValue());
    }

    public final boolean j(AdPlans adPlans) {
        String str;
        if (adPlans != null) {
            str = adPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanEnum.AD_PLAN_AD_SOURCE_PS.getValue());
    }

    public final boolean k(MbAdDbPlans mbAdDbPlans) {
        String str;
        if (mbAdDbPlans != null) {
            str = mbAdDbPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanEnum.AD_PLAN_AD_SOURCE_PS_REFERRAL.getValue());
    }

    public final boolean l(AdPlans adPlans) {
        String str;
        if (adPlans != null) {
            str = adPlans.getAdSource();
        } else {
            str = null;
        }
        return TextUtils.equals(str, AdPlanEnum.AD_PLAN_AD_SOURCE_PS_REFERRAL.getValue());
    }
}
