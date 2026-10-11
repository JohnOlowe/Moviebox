/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean.ugc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class TrendingUGCItemStyle
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TrendingUGCItemStyle[] $VALUES;
    public static final /* enum */ TrendingUGCItemStyle BIG;
    public static final /* enum */ TrendingUGCItemStyle GRID;
    private final String value;

    private static final /* synthetic */ TrendingUGCItemStyle[] $values() {
        TrendingUGCItemStyle trendingUGCItemStyle = GRID;
        trendingUGCItemStyle = BIG;
        TrendingUGCItemStyle[] trendingUGCItemStyleArray = new TrendingUGCItemStyle[]{trendingUGCItemStyle, trendingUGCItemStyle};
        return trendingUGCItemStyleArray;
    }

    static {
        Enum[] enumArray = new TrendingUGCItemStyle("GRID", 0, "grid");
        GRID = enumArray;
        enumArray = new TrendingUGCItemStyle("BIG", 1, "big");
        BIG = enumArray;
        enumArray = TrendingUGCItemStyle.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TrendingUGCItemStyle() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TrendingUGCItemStyle valueOf(String string2) {
        return Enum.valueOf(TrendingUGCItemStyle.class, string2);
    }

    public static TrendingUGCItemStyle[] values() {
        return (TrendingUGCItemStyle[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

