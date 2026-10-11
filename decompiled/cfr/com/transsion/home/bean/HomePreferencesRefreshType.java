/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class HomePreferencesRefreshType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HomePreferencesRefreshType[] $VALUES;
    public static final /* enum */ HomePreferencesRefreshType ALL_TOP_TAB;
    public static final /* enum */ HomePreferencesRefreshType CUR_PAGE;
    public static final /* enum */ HomePreferencesRefreshType NO_REFRESH;
    private final String value;

    private static final /* synthetic */ HomePreferencesRefreshType[] $values() {
        HomePreferencesRefreshType homePreferencesRefreshType = ALL_TOP_TAB;
        homePreferencesRefreshType = CUR_PAGE;
        homePreferencesRefreshType = NO_REFRESH;
        HomePreferencesRefreshType[] homePreferencesRefreshTypeArray = new HomePreferencesRefreshType[]{homePreferencesRefreshType, homePreferencesRefreshType, homePreferencesRefreshType};
        return homePreferencesRefreshTypeArray;
    }

    static {
        Enum[] enumArray = new HomePreferencesRefreshType("ALL_TOP_TAB", 0, "AllTopTab");
        ALL_TOP_TAB = enumArray;
        enumArray = new HomePreferencesRefreshType("CUR_PAGE", 1, "CurPage");
        CUR_PAGE = enumArray;
        enumArray = new HomePreferencesRefreshType("NO_REFRESH", 2, "NoRefresh");
        NO_REFRESH = enumArray;
        enumArray = HomePreferencesRefreshType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HomePreferencesRefreshType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static HomePreferencesRefreshType valueOf(String string2) {
        return Enum.valueOf(HomePreferencesRefreshType.class, string2);
    }

    public static HomePreferencesRefreshType[] values() {
        return (HomePreferencesRefreshType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

