/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class FeedsLayoutType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FeedsLayoutType[] $VALUES;
    public static final /* enum */ FeedsLayoutType FULL;
    public static final /* enum */ FeedsLayoutType HALF;
    private final String value;

    private static final /* synthetic */ FeedsLayoutType[] $values() {
        FeedsLayoutType feedsLayoutType = FULL;
        feedsLayoutType = HALF;
        FeedsLayoutType[] feedsLayoutTypeArray = new FeedsLayoutType[]{feedsLayoutType, feedsLayoutType};
        return feedsLayoutTypeArray;
    }

    static {
        Enum[] enumArray = new FeedsLayoutType("FULL", 0, "LAYOUT_FULL_WIDTH");
        FULL = enumArray;
        enumArray = new FeedsLayoutType("HALF", 1, "LAYOUT_HALF_WIDTH");
        HALF = enumArray;
        enumArray = FeedsLayoutType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FeedsLayoutType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static FeedsLayoutType valueOf(String string2) {
        return Enum.valueOf(FeedsLayoutType.class, string2);
    }

    public static FeedsLayoutType[] values() {
        return (FeedsLayoutType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

