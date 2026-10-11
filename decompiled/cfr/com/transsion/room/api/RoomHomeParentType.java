/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class RoomHomeParentType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RoomHomeParentType[] $VALUES;
    public static final /* enum */ RoomHomeParentType BOTTOM_TAB;
    public static final /* enum */ RoomHomeParentType SINGLE_PAGE;
    public static final /* enum */ RoomHomeParentType TOP_TAB;

    private static final /* synthetic */ RoomHomeParentType[] $values() {
        RoomHomeParentType roomHomeParentType = BOTTOM_TAB;
        roomHomeParentType = TOP_TAB;
        roomHomeParentType = SINGLE_PAGE;
        RoomHomeParentType[] roomHomeParentTypeArray = new RoomHomeParentType[]{roomHomeParentType, roomHomeParentType, roomHomeParentType};
        return roomHomeParentTypeArray;
    }

    static {
        Enum[] enumArray = new RoomHomeParentType("BOTTOM_TAB", 0);
        BOTTOM_TAB = enumArray;
        enumArray = new RoomHomeParentType("TOP_TAB", 1);
        TOP_TAB = enumArray;
        enumArray = new RoomHomeParentType("SINGLE_PAGE", 2);
        SINGLE_PAGE = enumArray;
        enumArray = RoomHomeParentType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RoomHomeParentType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RoomHomeParentType valueOf(String string2) {
        return Enum.valueOf(RoomHomeParentType.class, string2);
    }

    public static RoomHomeParentType[] values() {
        return (RoomHomeParentType[])$VALUES.clone();
    }
}

