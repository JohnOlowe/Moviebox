/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class RoomListFrom
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RoomListFrom[] $VALUES;
    public static final /* enum */ RoomListFrom MY_ROOM;
    public static final /* enum */ RoomListFrom ROOM_LIST;

    private static final /* synthetic */ RoomListFrom[] $values() {
        RoomListFrom roomListFrom = MY_ROOM;
        roomListFrom = ROOM_LIST;
        RoomListFrom[] roomListFromArray = new RoomListFrom[]{roomListFrom, roomListFrom};
        return roomListFromArray;
    }

    static {
        Enum[] enumArray = new RoomListFrom("MY_ROOM", 0);
        MY_ROOM = enumArray;
        enumArray = new RoomListFrom("ROOM_LIST", 1);
        ROOM_LIST = enumArray;
        enumArray = RoomListFrom.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RoomListFrom() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RoomListFrom valueOf(String string2) {
        return Enum.valueOf(RoomListFrom.class, string2);
    }

    public static RoomListFrom[] values() {
        return (RoomListFrom[])$VALUES.clone();
    }
}

