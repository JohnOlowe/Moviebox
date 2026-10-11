/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class RoomTabType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RoomTabType[] $VALUES;
    public static final /* enum */ RoomTabType H5;
    public static final /* enum */ RoomTabType POST;
    private final String value;

    private static final /* synthetic */ RoomTabType[] $values() {
        RoomTabType roomTabType = POST;
        roomTabType = H5;
        RoomTabType[] roomTabTypeArray = new RoomTabType[]{roomTabType, roomTabType};
        return roomTabTypeArray;
    }

    static {
        Enum[] enumArray = new RoomTabType("POST", 0, "post");
        POST = enumArray;
        enumArray = new RoomTabType("H5", 1, "h5");
        H5 = enumArray;
        enumArray = RoomTabType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RoomTabType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RoomTabType valueOf(String string2) {
        return Enum.valueOf(RoomTabType.class, string2);
    }

    public static RoomTabType[] values() {
        return (RoomTabType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

