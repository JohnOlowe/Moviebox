/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.plan;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class AdPlanSourceManager$AdPlanEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdPlanSourceManager$AdPlanEnum[] $VALUES;
    public static final /* enum */ AdPlanSourceManager$AdPlanEnum AD_PLAN_AD_SOURCE_H5;
    public static final /* enum */ AdPlanSourceManager$AdPlanEnum AD_PLAN_AD_SOURCE_HI;
    public static final /* enum */ AdPlanSourceManager$AdPlanEnum AD_PLAN_AD_SOURCE_ICON;
    public static final /* enum */ AdPlanSourceManager$AdPlanEnum AD_PLAN_AD_SOURCE_MB_PS;
    public static final /* enum */ AdPlanSourceManager$AdPlanEnum AD_PLAN_AD_SOURCE_PS;
    public static final /* enum */ AdPlanSourceManager$AdPlanEnum AD_PLAN_AD_SOURCE_PS_REFERRAL;
    public static final /* enum */ AdPlanSourceManager$AdPlanEnum AD_PLAN_DEFAULT_AD_SRC;
    private final String value;

    private static final /* synthetic */ AdPlanSourceManager$AdPlanEnum[] $values() {
        AdPlanSourceManager$AdPlanEnum adPlanSourceManager$AdPlanEnum = AD_PLAN_DEFAULT_AD_SRC;
        adPlanSourceManager$AdPlanEnum = AD_PLAN_AD_SOURCE_PS;
        adPlanSourceManager$AdPlanEnum = AD_PLAN_AD_SOURCE_MB_PS;
        adPlanSourceManager$AdPlanEnum = AD_PLAN_AD_SOURCE_HI;
        adPlanSourceManager$AdPlanEnum = AD_PLAN_AD_SOURCE_ICON;
        adPlanSourceManager$AdPlanEnum = AD_PLAN_AD_SOURCE_PS_REFERRAL;
        adPlanSourceManager$AdPlanEnum = AD_PLAN_AD_SOURCE_H5;
        AdPlanSourceManager$AdPlanEnum[] adPlanSourceManager$AdPlanEnumArray = new AdPlanSourceManager$AdPlanEnum[]{adPlanSourceManager$AdPlanEnum, adPlanSourceManager$AdPlanEnum, adPlanSourceManager$AdPlanEnum, adPlanSourceManager$AdPlanEnum, adPlanSourceManager$AdPlanEnum, adPlanSourceManager$AdPlanEnum, adPlanSourceManager$AdPlanEnum};
        return adPlanSourceManager$AdPlanEnumArray;
    }

    static {
        Enum[] enumArray = new AdPlanSourceManager$AdPlanEnum("AD_PLAN_DEFAULT_AD_SRC", 0, "_DefaultAdSrc");
        AD_PLAN_DEFAULT_AD_SRC = enumArray;
        enumArray = new AdPlanSourceManager$AdPlanEnum("AD_PLAN_AD_SOURCE_PS", 1, "AdSourcePS");
        AD_PLAN_AD_SOURCE_PS = enumArray;
        enumArray = new AdPlanSourceManager$AdPlanEnum("AD_PLAN_AD_SOURCE_MB_PS", 2, "AdSourceMBPS");
        AD_PLAN_AD_SOURCE_MB_PS = enumArray;
        enumArray = new AdPlanSourceManager$AdPlanEnum("AD_PLAN_AD_SOURCE_HI", 3, "AdSourceHI");
        AD_PLAN_AD_SOURCE_HI = enumArray;
        enumArray = new AdPlanSourceManager$AdPlanEnum("AD_PLAN_AD_SOURCE_ICON", 4, "AdSourceIcon");
        AD_PLAN_AD_SOURCE_ICON = enumArray;
        enumArray = new AdPlanSourceManager$AdPlanEnum("AD_PLAN_AD_SOURCE_PS_REFERRAL", 5, "AdSourcePSReferral");
        AD_PLAN_AD_SOURCE_PS_REFERRAL = enumArray;
        enumArray = new AdPlanSourceManager$AdPlanEnum("AD_PLAN_AD_SOURCE_H5", 6, "AdSourceH5");
        AD_PLAN_AD_SOURCE_H5 = enumArray;
        enumArray = AdPlanSourceManager$AdPlanEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AdPlanSourceManager$AdPlanEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AdPlanSourceManager$AdPlanEnum valueOf(String string2) {
        return Enum.valueOf(AdPlanSourceManager$AdPlanEnum.class, string2);
    }

    public static AdPlanSourceManager$AdPlanEnum[] values() {
        return (AdPlanSourceManager$AdPlanEnum[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

