/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum[] $VALUES;
    public static final /* enum */ AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum OVERRIDE_PENDING_TRANSITION_1;

    private static final /* synthetic */ AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum[] $values() {
        AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum adOverridePendingTransitionManager$AdOverridePendingTransitionEnum = OVERRIDE_PENDING_TRANSITION_1;
        AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum[] adOverridePendingTransitionManager$AdOverridePendingTransitionEnumArray = new AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum[]{adOverridePendingTransitionManager$AdOverridePendingTransitionEnum};
        return adOverridePendingTransitionManager$AdOverridePendingTransitionEnumArray;
    }

    static {
        Enum[] enumArray = new AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum("OVERRIDE_PENDING_TRANSITION_1", 0);
        OVERRIDE_PENDING_TRANSITION_1 = enumArray;
        enumArray = AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum valueOf(String string2) {
        return Enum.valueOf(AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum.class, string2);
    }

    public static AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum[] values() {
        return (AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum[])$VALUES.clone();
    }
}

