/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class TrendingRespItemType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TrendingRespItemType[] $VALUES;
    public static final /* enum */ TrendingRespItemType PLAY_LIST;
    public static final /* enum */ TrendingRespItemType SUBJECT;
    private final int value;

    private static final /* synthetic */ TrendingRespItemType[] $values() {
        TrendingRespItemType trendingRespItemType = SUBJECT;
        trendingRespItemType = PLAY_LIST;
        TrendingRespItemType[] trendingRespItemTypeArray = new TrendingRespItemType[]{trendingRespItemType, trendingRespItemType};
        return trendingRespItemTypeArray;
    }

    static {
        int n8 = 1;
        Enum[] enumArray = new TrendingRespItemType("SUBJECT", 0, n8);
        SUBJECT = enumArray;
        enumArray = new TrendingRespItemType("PLAY_LIST", n8, 2);
        PLAY_LIST = enumArray;
        enumArray = TrendingRespItemType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TrendingRespItemType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TrendingRespItemType valueOf(String string2) {
        return Enum.valueOf(TrendingRespItemType.class, string2);
    }

    public static TrendingRespItemType[] values() {
        return (TrendingRespItemType[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

