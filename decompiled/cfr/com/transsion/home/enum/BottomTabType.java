/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.enum;

import com.transsion.home.enum.BottomTabType$a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class BottomTabType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BottomTabType[] $VALUES;
    public static final BottomTabType$a Companion;
    public static final /* enum */ BottomTabType DOWNLOAD;
    public static final /* enum */ BottomTabType H5TAB;
    public static final /* enum */ BottomTabType HOME;
    public static final /* enum */ BottomTabType ME;
    public static final /* enum */ BottomTabType NOVEL;
    public static final /* enum */ BottomTabType OPERATION;
    public static final /* enum */ BottomTabType PREMIUM;
    public static final /* enum */ BottomTabType ROOM;
    public static final /* enum */ BottomTabType SHORT_TV;
    public static final /* enum */ BottomTabType SUBSCRIPTION;
    public static final String TAB_CODE_COMMUNITY = "COMMUNITY";
    public static final String TAB_CODE_DOWNLOAD = "DOWNLOADS";
    public static final String TAB_CODE_HOME = "HOME";
    public static final String TAB_CODE_ME = "ME";
    public static final String TAB_CODE_MUSIC = "MUSIC";
    public static final String TAB_CODE_NOVEL = "NOVEL";
    public static final String TAB_CODE_PREMIUM = "PREMIUM";
    public static final String TAB_CODE_SHORT_TV = "SHORTTV";
    public static final String TAB_CODE_SUBSCRIPTION = "SUBSCRIPTION";
    public static final String TAB_OPEN_TYPE_LAND_PAGE = "NEW_PAGE";
    public static final String TAB_OPEN_TYPE_TAB = "REDIRECT";
    private final String value;

    private static final /* synthetic */ BottomTabType[] $values() {
        BottomTabType bottomTabType = HOME;
        bottomTabType = SHORT_TV;
        bottomTabType = H5TAB;
        bottomTabType = OPERATION;
        bottomTabType = DOWNLOAD;
        bottomTabType = PREMIUM;
        bottomTabType = ROOM;
        bottomTabType = NOVEL;
        bottomTabType = SUBSCRIPTION;
        bottomTabType = ME;
        BottomTabType[] bottomTabTypeArray = new BottomTabType[]{bottomTabType, bottomTabType, bottomTabType, bottomTabType, bottomTabType, bottomTabType, bottomTabType, bottomTabType, bottomTabType, bottomTabType};
        return bottomTabTypeArray;
    }

    static {
        Object object = new BottomTabType(TAB_CODE_HOME, 0, "BT_HOME");
        HOME = object;
        object = new BottomTabType("SHORT_TV", 1, "BT_SHORTTV");
        SHORT_TV = object;
        object = new BottomTabType("H5TAB", 2, "BT_H5");
        H5TAB = object;
        object = new BottomTabType("OPERATION", 3, "BT_OPERATE");
        OPERATION = object;
        object = new BottomTabType("DOWNLOAD", 4, "BT_DOWNLOADS");
        DOWNLOAD = object;
        object = new BottomTabType(TAB_CODE_PREMIUM, 5, "BT_PREMIUM");
        PREMIUM = object;
        object = new BottomTabType("ROOM", 6, "BT_COMMUNITY");
        ROOM = object;
        object = new BottomTabType(TAB_CODE_NOVEL, 7, "BT_NOVEL");
        NOVEL = object;
        object = new BottomTabType(TAB_CODE_SUBSCRIPTION, 8, "BT_SUBSCRIPTION");
        SUBSCRIPTION = object;
        object = new BottomTabType(TAB_CODE_ME, 9, "BT_ME");
        ME = object;
        object = BottomTabType.$values();
        $VALUES = object;
        $ENTRIES = EnumEntriesKt.a(object);
        Companion = object = new BottomTabType$a(null);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BottomTabType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BottomTabType valueOf(String string2) {
        return Enum.valueOf(BottomTabType.class, string2);
    }

    public static BottomTabType[] values() {
        return (BottomTabType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

