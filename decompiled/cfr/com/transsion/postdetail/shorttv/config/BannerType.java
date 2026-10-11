/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class BannerType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BannerType[] $VALUES;
    public static final /* enum */ BannerType AD;
    public static final /* enum */ BannerType BANNER;
    public static final /* enum */ BannerType GUIDE;

    private static final /* synthetic */ BannerType[] $values() {
        BannerType bannerType = BANNER;
        bannerType = AD;
        bannerType = GUIDE;
        BannerType[] bannerTypeArray = new BannerType[]{bannerType, bannerType, bannerType};
        return bannerTypeArray;
    }

    static {
        Enum[] enumArray = new BannerType("BANNER", 0);
        BANNER = enumArray;
        enumArray = new BannerType("AD", 1);
        AD = enumArray;
        enumArray = new BannerType("GUIDE", 2);
        GUIDE = enumArray;
        enumArray = BannerType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BannerType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BannerType valueOf(String string2) {
        return Enum.valueOf(BannerType.class, string2);
    }

    public static BannerType[] values() {
        return (BannerType[])$VALUES.clone();
    }
}

