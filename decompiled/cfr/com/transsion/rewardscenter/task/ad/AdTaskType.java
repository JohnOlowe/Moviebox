/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class AdTaskType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdTaskType[] $VALUES;
    public static final /* enum */ AdTaskType REGULAR_AD;
    public static final /* enum */ AdTaskType REWARD_AD;
    public static final /* enum */ AdTaskType STAGE_AD;
    public static final /* enum */ AdTaskType TITLE;
    private final int value;

    private static final /* synthetic */ AdTaskType[] $values() {
        AdTaskType adTaskType = TITLE;
        adTaskType = STAGE_AD;
        adTaskType = REGULAR_AD;
        adTaskType = REWARD_AD;
        AdTaskType[] adTaskTypeArray = new AdTaskType[]{adTaskType, adTaskType, adTaskType, adTaskType};
        return adTaskTypeArray;
    }

    static {
        Enum[] enumArray = new AdTaskType("TITLE", 0, 0);
        TITLE = enumArray;
        int n8 = 1;
        enumArray = new AdTaskType("STAGE_AD", n8, n8);
        STAGE_AD = enumArray;
        n8 = 2;
        enumArray = new AdTaskType("REGULAR_AD", n8, n8);
        REGULAR_AD = enumArray;
        n8 = 3;
        enumArray = new AdTaskType("REWARD_AD", n8, n8);
        REWARD_AD = enumArray;
        enumArray = AdTaskType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AdTaskType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AdTaskType valueOf(String string2) {
        return Enum.valueOf(AdTaskType.class, string2);
    }

    public static AdTaskType[] values() {
        return (AdTaskType[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

