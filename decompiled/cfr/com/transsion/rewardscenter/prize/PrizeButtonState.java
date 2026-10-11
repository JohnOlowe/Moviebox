/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PrizeButtonState
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PrizeButtonState[] $VALUES;
    public static final /* enum */ PrizeButtonState ACTIVE;
    public static final /* enum */ PrizeButtonState CLAIMED;
    public static final /* enum */ PrizeButtonState CLAIMING;

    private static final /* synthetic */ PrizeButtonState[] $values() {
        PrizeButtonState prizeButtonState = ACTIVE;
        prizeButtonState = CLAIMING;
        prizeButtonState = CLAIMED;
        PrizeButtonState[] prizeButtonStateArray = new PrizeButtonState[]{prizeButtonState, prizeButtonState, prizeButtonState};
        return prizeButtonStateArray;
    }

    static {
        Enum[] enumArray = new PrizeButtonState("ACTIVE", 0);
        ACTIVE = enumArray;
        enumArray = new PrizeButtonState("CLAIMING", 1);
        CLAIMING = enumArray;
        enumArray = new PrizeButtonState("CLAIMED", 2);
        CLAIMED = enumArray;
        enumArray = PrizeButtonState.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PrizeButtonState() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PrizeButtonState valueOf(String string2) {
        return Enum.valueOf(PrizeButtonState.class, string2);
    }

    public static PrizeButtonState[] values() {
        return (PrizeButtonState[])$VALUES.clone();
    }
}

