/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetailapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class RoomPostAdapterType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RoomPostAdapterType[] $VALUES;
    public static final /* enum */ RoomPostAdapterType ROOM_DETAIL_POST;
    public static final /* enum */ RoomPostAdapterType ROOM_HOME_EXPLORE;
    public static final /* enum */ RoomPostAdapterType ROOM_HOME_NEARBY;

    private static final /* synthetic */ RoomPostAdapterType[] $values() {
        RoomPostAdapterType roomPostAdapterType = ROOM_HOME_EXPLORE;
        roomPostAdapterType = ROOM_HOME_NEARBY;
        roomPostAdapterType = ROOM_DETAIL_POST;
        RoomPostAdapterType[] roomPostAdapterTypeArray = new RoomPostAdapterType[]{roomPostAdapterType, roomPostAdapterType, roomPostAdapterType};
        return roomPostAdapterTypeArray;
    }

    static {
        Enum[] enumArray = new RoomPostAdapterType("ROOM_HOME_EXPLORE", 0);
        ROOM_HOME_EXPLORE = enumArray;
        enumArray = new RoomPostAdapterType("ROOM_HOME_NEARBY", 1);
        ROOM_HOME_NEARBY = enumArray;
        enumArray = new RoomPostAdapterType("ROOM_DETAIL_POST", 2);
        ROOM_DETAIL_POST = enumArray;
        enumArray = RoomPostAdapterType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RoomPostAdapterType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RoomPostAdapterType valueOf(String string2) {
        return Enum.valueOf(RoomPostAdapterType.class, string2);
    }

    public static RoomPostAdapterType[] values() {
        return (RoomPostAdapterType[])$VALUES.clone();
    }
}

