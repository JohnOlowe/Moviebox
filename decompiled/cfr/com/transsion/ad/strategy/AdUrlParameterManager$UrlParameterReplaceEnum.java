/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class AdUrlParameterManager$UrlParameterReplaceEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdUrlParameterManager$UrlParameterReplaceEnum[] $VALUES;
    public static final /* enum */ AdUrlParameterManager$UrlParameterReplaceEnum CUSTOM_USER_ID;
    public static final /* enum */ AdUrlParameterManager$UrlParameterReplaceEnum GAID;
    public static final /* enum */ AdUrlParameterManager$UrlParameterReplaceEnum TIME_STAMP;
    private final String value;

    private static final /* synthetic */ AdUrlParameterManager$UrlParameterReplaceEnum[] $values() {
        AdUrlParameterManager$UrlParameterReplaceEnum adUrlParameterManager$UrlParameterReplaceEnum = GAID;
        adUrlParameterManager$UrlParameterReplaceEnum = CUSTOM_USER_ID;
        adUrlParameterManager$UrlParameterReplaceEnum = TIME_STAMP;
        AdUrlParameterManager$UrlParameterReplaceEnum[] adUrlParameterManager$UrlParameterReplaceEnumArray = new AdUrlParameterManager$UrlParameterReplaceEnum[]{adUrlParameterManager$UrlParameterReplaceEnum, adUrlParameterManager$UrlParameterReplaceEnum, adUrlParameterManager$UrlParameterReplaceEnum};
        return adUrlParameterManager$UrlParameterReplaceEnumArray;
    }

    static {
        String string2 = "GAID";
        Enum[] enumArray = new AdUrlParameterManager$UrlParameterReplaceEnum(string2, 0, string2);
        GAID = enumArray;
        string2 = "CUSTOM_USER_ID";
        enumArray = new AdUrlParameterManager$UrlParameterReplaceEnum(string2, 1, string2);
        CUSTOM_USER_ID = enumArray;
        string2 = "TIME_STAMP";
        enumArray = new AdUrlParameterManager$UrlParameterReplaceEnum(string2, 2, string2);
        TIME_STAMP = enumArray;
        enumArray = AdUrlParameterManager$UrlParameterReplaceEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AdUrlParameterManager$UrlParameterReplaceEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AdUrlParameterManager$UrlParameterReplaceEnum valueOf(String string2) {
        return Enum.valueOf(AdUrlParameterManager$UrlParameterReplaceEnum.class, string2);
    }

    public static AdUrlParameterManager$UrlParameterReplaceEnum[] values() {
        return (AdUrlParameterManager$UrlParameterReplaceEnum[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

