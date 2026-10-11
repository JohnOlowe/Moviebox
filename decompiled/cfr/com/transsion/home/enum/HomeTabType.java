/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.enum;

import com.transsion.home.enum.HomeTabType$a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class HomeTabType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HomeTabType[] $VALUES;
    public static final HomeTabType$a Companion;
    public static final /* enum */ HomeTabType H5TAB;
    public static final /* enum */ HomeTabType SHORT_TV_TAB;
    public static final /* enum */ HomeTabType SUBJECT;
    public static final /* enum */ HomeTabType SUB_NOVEL;
    public static final /* enum */ HomeTabType SUB_OPERATION;
    public static final /* enum */ HomeTabType SUB_ROOM;
    public static final /* enum */ HomeTabType SUB_SPORTS_LIVE;
    public static final /* enum */ HomeTabType TRENDING;
    public static final /* enum */ HomeTabType TV_CHANNEL_TAB;
    private final String value;

    private static final /* synthetic */ HomeTabType[] $values() {
        HomeTabType homeTabType = TRENDING;
        homeTabType = SUBJECT;
        homeTabType = H5TAB;
        homeTabType = SUB_OPERATION;
        homeTabType = SUB_ROOM;
        homeTabType = TV_CHANNEL_TAB;
        homeTabType = SUB_SPORTS_LIVE;
        homeTabType = SUB_NOVEL;
        homeTabType = SHORT_TV_TAB;
        HomeTabType[] homeTabTypeArray = new HomeTabType[]{homeTabType, homeTabType, homeTabType, homeTabType, homeTabType, homeTabType, homeTabType, homeTabType, homeTabType};
        return homeTabTypeArray;
    }

    static {
        Object object = new HomeTabType("TRENDING", 0, "TrenTab");
        TRENDING = object;
        object = new HomeTabType("SUBJECT", 1, "SubjTab");
        SUBJECT = object;
        object = new HomeTabType("H5TAB", 2, "H5Tab");
        H5TAB = object;
        object = new HomeTabType("SUB_OPERATION", 3, "OperateTab");
        SUB_OPERATION = object;
        object = new HomeTabType("SUB_ROOM", 4, "CommunityTab");
        SUB_ROOM = object;
        object = new HomeTabType("TV_CHANNEL_TAB", 5, "TVChannelTab");
        TV_CHANNEL_TAB = object;
        object = new HomeTabType("SUB_SPORTS_LIVE", 6, "LiveTab");
        SUB_SPORTS_LIVE = object;
        object = new HomeTabType("SUB_NOVEL", 7, "NovelTab");
        SUB_NOVEL = object;
        object = new HomeTabType("SHORT_TV_TAB", 8, "ShortTvTab");
        SHORT_TV_TAB = object;
        object = HomeTabType.$values();
        $VALUES = object;
        $ENTRIES = EnumEntriesKt.a(object);
        Companion = object = new HomeTabType$a(null);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HomeTabType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static HomeTabType valueOf(String string2) {
        return Enum.valueOf(HomeTabType.class, string2);
    }

    public static HomeTabType[] values() {
        return (HomeTabType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

