/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ShortTvVideoCtrType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShortTvVideoCtrType[] $VALUES;
    public static final /* enum */ ShortTvVideoCtrType RESOLUTION;
    public static final /* enum */ ShortTvVideoCtrType SPEED;

    private static final /* synthetic */ ShortTvVideoCtrType[] $values() {
        ShortTvVideoCtrType shortTvVideoCtrType = SPEED;
        shortTvVideoCtrType = RESOLUTION;
        ShortTvVideoCtrType[] shortTvVideoCtrTypeArray = new ShortTvVideoCtrType[]{shortTvVideoCtrType, shortTvVideoCtrType};
        return shortTvVideoCtrTypeArray;
    }

    static {
        Enum[] enumArray = new ShortTvVideoCtrType("SPEED", 0);
        SPEED = enumArray;
        enumArray = new ShortTvVideoCtrType("RESOLUTION", 1);
        RESOLUTION = enumArray;
        enumArray = ShortTvVideoCtrType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ShortTvVideoCtrType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ShortTvVideoCtrType valueOf(String string2) {
        return Enum.valueOf(ShortTvVideoCtrType.class, string2);
    }

    public static ShortTvVideoCtrType[] values() {
        return (ShortTvVideoCtrType[])$VALUES.clone();
    }
}

