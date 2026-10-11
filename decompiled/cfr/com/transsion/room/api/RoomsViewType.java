/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class RoomsViewType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RoomsViewType[] $VALUES;
    public static final /* enum */ RoomsViewType TYPE_ROOM_HOME;
    public static final /* enum */ RoomsViewType TYPE_SUBJECT_DETAIL;
    public static final /* enum */ RoomsViewType TYPE_TRENDING;

    private static final /* synthetic */ RoomsViewType[] $values() {
        RoomsViewType roomsViewType = TYPE_ROOM_HOME;
        roomsViewType = TYPE_TRENDING;
        roomsViewType = TYPE_SUBJECT_DETAIL;
        RoomsViewType[] roomsViewTypeArray = new RoomsViewType[]{roomsViewType, roomsViewType, roomsViewType};
        return roomsViewTypeArray;
    }

    static {
        Enum[] enumArray = new RoomsViewType("TYPE_ROOM_HOME", 0);
        TYPE_ROOM_HOME = enumArray;
        enumArray = new RoomsViewType("TYPE_TRENDING", 1);
        TYPE_TRENDING = enumArray;
        enumArray = new RoomsViewType("TYPE_SUBJECT_DETAIL", 2);
        TYPE_SUBJECT_DETAIL = enumArray;
        enumArray = RoomsViewType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RoomsViewType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RoomsViewType valueOf(String string2) {
        return Enum.valueOf(RoomsViewType.class, string2);
    }

    public static RoomsViewType[] values() {
        return (RoomsViewType[])$VALUES.clone();
    }
}

