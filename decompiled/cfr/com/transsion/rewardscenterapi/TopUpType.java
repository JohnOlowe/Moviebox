/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class TopUpType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TopUpType[] $VALUES;
    public static final /* enum */ TopUpType BANNER;
    public static final /* enum */ TopUpType PHONE_CREDIT;
    public static final /* enum */ TopUpType REDEEM;
    private final int value;

    private static final /* synthetic */ TopUpType[] $values() {
        TopUpType topUpType = BANNER;
        topUpType = PHONE_CREDIT;
        topUpType = REDEEM;
        TopUpType[] topUpTypeArray = new TopUpType[]{topUpType, topUpType, topUpType};
        return topUpTypeArray;
    }

    static {
        Enum[] enumArray = new TopUpType("BANNER", 0, 0);
        BANNER = enumArray;
        int n8 = 1;
        enumArray = new TopUpType("PHONE_CREDIT", n8, n8);
        PHONE_CREDIT = enumArray;
        n8 = 2;
        enumArray = new TopUpType("REDEEM", n8, n8);
        REDEEM = enumArray;
        enumArray = TopUpType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TopUpType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TopUpType valueOf(String string2) {
        return Enum.valueOf(TopUpType.class, string2);
    }

    public static TopUpType[] values() {
        return (TopUpType[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

