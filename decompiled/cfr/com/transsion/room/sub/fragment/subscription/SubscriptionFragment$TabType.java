/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.fragment.subscription;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class SubscriptionFragment$TabType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SubscriptionFragment$TabType[] $VALUES;
    public static final /* enum */ SubscriptionFragment$TabType FOR_U;
    public static final /* enum */ SubscriptionFragment$TabType HOTTEST;
    public static final /* enum */ SubscriptionFragment$TabType LATEST;
    private final String apiValue;

    private static final /* synthetic */ SubscriptionFragment$TabType[] $values() {
        SubscriptionFragment$TabType subscriptionFragment$TabType = FOR_U;
        subscriptionFragment$TabType = LATEST;
        subscriptionFragment$TabType = HOTTEST;
        SubscriptionFragment$TabType[] subscriptionFragment$TabTypeArray = new SubscriptionFragment$TabType[]{subscriptionFragment$TabType, subscriptionFragment$TabType, subscriptionFragment$TabType};
        return subscriptionFragment$TabTypeArray;
    }

    static {
        Enum[] enumArray = new SubscriptionFragment$TabType("FOR_U", 0, "ForYou");
        FOR_U = enumArray;
        enumArray = new SubscriptionFragment$TabType("LATEST", 1, "Latest");
        LATEST = enumArray;
        enumArray = new SubscriptionFragment$TabType("HOTTEST", 2, "New");
        HOTTEST = enumArray;
        enumArray = SubscriptionFragment$TabType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SubscriptionFragment$TabType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.apiValue = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SubscriptionFragment$TabType valueOf(String string2) {
        return Enum.valueOf(SubscriptionFragment$TabType.class, string2);
    }

    public static SubscriptionFragment$TabType[] values() {
        return (SubscriptionFragment$TabType[])$VALUES.clone();
    }

    public final String getApiValue() {
        return this.apiValue;
    }
}

