/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class RoomTabId
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RoomTabId[] $VALUES;
    public static final /* enum */ RoomTabId DISCOVER;
    public static final /* enum */ RoomTabId EXPLORE;
    public static final /* enum */ RoomTabId IMAGES;
    public static final /* enum */ RoomTabId NEARBY;
    private final String value;

    private static final /* synthetic */ RoomTabId[] $values() {
        RoomTabId roomTabId = EXPLORE;
        roomTabId = NEARBY;
        roomTabId = DISCOVER;
        roomTabId = IMAGES;
        RoomTabId[] roomTabIdArray = new RoomTabId[]{roomTabId, roomTabId, roomTabId, roomTabId};
        return roomTabIdArray;
    }

    static {
        Enum[] enumArray = new RoomTabId("EXPLORE", 0, "explore");
        EXPLORE = enumArray;
        enumArray = new RoomTabId("NEARBY", 1, "nearby");
        NEARBY = enumArray;
        enumArray = new RoomTabId("DISCOVER", 2, "discover");
        DISCOVER = enumArray;
        enumArray = new RoomTabId("IMAGES", 3, "images");
        IMAGES = enumArray;
        enumArray = RoomTabId.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RoomTabId() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RoomTabId valueOf(String string2) {
        return Enum.valueOf(RoomTabId.class, string2);
    }

    public static RoomTabId[] values() {
        return (RoomTabId[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

