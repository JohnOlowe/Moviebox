/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PrizeItemType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PrizeItemType[] $VALUES;
    public static final /* enum */ PrizeItemType DRAW_CHANCE;
    public static final /* enum */ PrizeItemType FOOTER;
    public static final /* enum */ PrizeItemType ROW;
    private final int value;

    private static final /* synthetic */ PrizeItemType[] $values() {
        PrizeItemType prizeItemType = DRAW_CHANCE;
        prizeItemType = ROW;
        prizeItemType = FOOTER;
        PrizeItemType[] prizeItemTypeArray = new PrizeItemType[]{prizeItemType, prizeItemType, prizeItemType};
        return prizeItemTypeArray;
    }

    static {
        Enum[] enumArray = new PrizeItemType("DRAW_CHANCE", 0, 0);
        DRAW_CHANCE = enumArray;
        int n8 = 1;
        enumArray = new PrizeItemType("ROW", n8, n8);
        ROW = enumArray;
        n8 = 2;
        enumArray = new PrizeItemType("FOOTER", n8, n8);
        FOOTER = enumArray;
        enumArray = PrizeItemType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PrizeItemType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PrizeItemType valueOf(String string2) {
        return Enum.valueOf(PrizeItemType.class, string2);
    }

    public static PrizeItemType[] values() {
        return (PrizeItemType[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

