/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class HomePreferencesShowStyle
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HomePreferencesShowStyle[] $VALUES;
    public static final /* enum */ HomePreferencesShowStyle ENTER_POP;
    public static final /* enum */ HomePreferencesShowStyle OPT_INSERT;
    public static final /* enum */ HomePreferencesShowStyle POPUP;
    private final String value;

    private static final /* synthetic */ HomePreferencesShowStyle[] $values() {
        HomePreferencesShowStyle homePreferencesShowStyle = OPT_INSERT;
        homePreferencesShowStyle = POPUP;
        homePreferencesShowStyle = ENTER_POP;
        HomePreferencesShowStyle[] homePreferencesShowStyleArray = new HomePreferencesShowStyle[]{homePreferencesShowStyle, homePreferencesShowStyle, homePreferencesShowStyle};
        return homePreferencesShowStyleArray;
    }

    static {
        Enum[] enumArray = new HomePreferencesShowStyle("OPT_INSERT", 0, "OptInsert");
        OPT_INSERT = enumArray;
        enumArray = new HomePreferencesShowStyle("POPUP", 1, "Popup");
        POPUP = enumArray;
        enumArray = new HomePreferencesShowStyle("ENTER_POP", 2, "Bootstrap");
        ENTER_POP = enumArray;
        enumArray = HomePreferencesShowStyle.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HomePreferencesShowStyle() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static HomePreferencesShowStyle valueOf(String string2) {
        return Enum.valueOf(HomePreferencesShowStyle.class, string2);
    }

    public static HomePreferencesShowStyle[] values() {
        return (HomePreferencesShowStyle[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

