/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class RedeemType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RedeemType[] $VALUES;
    public static final /* enum */ RedeemType LOTTERY;
    public static final /* enum */ RedeemType SKU;
    public static final /* enum */ RedeemType TITLE;
    private final int value;

    private static final /* synthetic */ RedeemType[] $values() {
        RedeemType redeemType = TITLE;
        redeemType = SKU;
        redeemType = LOTTERY;
        RedeemType[] redeemTypeArray = new RedeemType[]{redeemType, redeemType, redeemType};
        return redeemTypeArray;
    }

    static {
        Enum[] enumArray = new RedeemType("TITLE", 0, 0);
        TITLE = enumArray;
        int n8 = 1;
        enumArray = new RedeemType("SKU", n8, n8);
        SKU = enumArray;
        n8 = 2;
        enumArray = new RedeemType("LOTTERY", n8, n8);
        LOTTERY = enumArray;
        enumArray = RedeemType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RedeemType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RedeemType valueOf(String string2) {
        return Enum.valueOf(RedeemType.class, string2);
    }

    public static RedeemType[] values() {
        return (RedeemType[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

