/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class HomePreferencesSelectType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HomePreferencesSelectType[] $VALUES;
    public static final /* enum */ HomePreferencesSelectType MULTI;
    public static final /* enum */ HomePreferencesSelectType SINGLE;
    private final String value;

    private static final /* synthetic */ HomePreferencesSelectType[] $values() {
        HomePreferencesSelectType homePreferencesSelectType = SINGLE;
        homePreferencesSelectType = MULTI;
        HomePreferencesSelectType[] homePreferencesSelectTypeArray = new HomePreferencesSelectType[]{homePreferencesSelectType, homePreferencesSelectType};
        return homePreferencesSelectTypeArray;
    }

    static {
        Enum[] enumArray = new HomePreferencesSelectType("SINGLE", 0, "Single");
        SINGLE = enumArray;
        enumArray = new HomePreferencesSelectType("MULTI", 1, "Multi");
        MULTI = enumArray;
        enumArray = HomePreferencesSelectType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HomePreferencesSelectType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static HomePreferencesSelectType valueOf(String string2) {
        return Enum.valueOf(HomePreferencesSelectType.class, string2);
    }

    public static HomePreferencesSelectType[] values() {
        return (HomePreferencesSelectType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

