/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class RoomImageType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RoomImageType[] $VALUES;
    public static final /* enum */ RoomImageType AUTHOR_IMAGE;
    public static final /* enum */ RoomImageType POST_MORE;
    public static final /* enum */ RoomImageType POST_SINGLE;
    public static final /* enum */ RoomImageType ROOM_IMAGE;
    private final int value;

    private static final /* synthetic */ RoomImageType[] $values() {
        RoomImageType roomImageType = ROOM_IMAGE;
        roomImageType = AUTHOR_IMAGE;
        roomImageType = POST_SINGLE;
        roomImageType = POST_MORE;
        RoomImageType[] roomImageTypeArray = new RoomImageType[]{roomImageType, roomImageType, roomImageType, roomImageType};
        return roomImageTypeArray;
    }

    static {
        int n8 = 1;
        Enum[] enumArray = new RoomImageType("ROOM_IMAGE", 0, n8);
        ROOM_IMAGE = enumArray;
        int n9 = 2;
        enumArray = new RoomImageType("AUTHOR_IMAGE", n8, n9);
        AUTHOR_IMAGE = enumArray;
        n8 = 3;
        enumArray = new RoomImageType("POST_SINGLE", n9, n8);
        POST_SINGLE = enumArray;
        enumArray = new RoomImageType("POST_MORE", n8, 4);
        POST_MORE = enumArray;
        enumArray = RoomImageType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RoomImageType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RoomImageType valueOf(String string2) {
        return Enum.valueOf(RoomImageType.class, string2);
    }

    public static RoomImageType[] values() {
        return (RoomImageType[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

