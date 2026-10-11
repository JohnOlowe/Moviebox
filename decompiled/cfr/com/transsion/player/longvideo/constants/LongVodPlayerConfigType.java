/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class LongVodPlayerConfigType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LongVodPlayerConfigType[] $VALUES;
    public static final /* enum */ LongVodPlayerConfigType BITRATE;
    public static final /* enum */ LongVodPlayerConfigType SPEED;

    private static final /* synthetic */ LongVodPlayerConfigType[] $values() {
        LongVodPlayerConfigType longVodPlayerConfigType = SPEED;
        longVodPlayerConfigType = BITRATE;
        LongVodPlayerConfigType[] longVodPlayerConfigTypeArray = new LongVodPlayerConfigType[]{longVodPlayerConfigType, longVodPlayerConfigType};
        return longVodPlayerConfigTypeArray;
    }

    static {
        Enum[] enumArray = new LongVodPlayerConfigType("SPEED", 0);
        SPEED = enumArray;
        enumArray = new LongVodPlayerConfigType("BITRATE", 1);
        BITRATE = enumArray;
        enumArray = LongVodPlayerConfigType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LongVodPlayerConfigType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LongVodPlayerConfigType valueOf(String string2) {
        return Enum.valueOf(LongVodPlayerConfigType.class, string2);
    }

    public static LongVodPlayerConfigType[] values() {
        return (LongVodPlayerConfigType[])$VALUES.clone();
    }
}

