/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class LongVodUiType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LongVodUiType[] $VALUES;
    public static final /* enum */ LongVodUiType LAND;
    public static final /* enum */ LongVodUiType MIDDLE;
    public static final /* enum */ LongVodUiType PORTRAIT;

    private static final /* synthetic */ LongVodUiType[] $values() {
        LongVodUiType longVodUiType = LAND;
        longVodUiType = PORTRAIT;
        longVodUiType = MIDDLE;
        LongVodUiType[] longVodUiTypeArray = new LongVodUiType[]{longVodUiType, longVodUiType, longVodUiType};
        return longVodUiTypeArray;
    }

    static {
        Enum[] enumArray = new LongVodUiType("LAND", 0);
        LAND = enumArray;
        enumArray = new LongVodUiType("PORTRAIT", 1);
        PORTRAIT = enumArray;
        enumArray = new LongVodUiType("MIDDLE", 2);
        MIDDLE = enumArray;
        enumArray = LongVodUiType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LongVodUiType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LongVodUiType valueOf(String string2) {
        return Enum.valueOf(LongVodUiType.class, string2);
    }

    public static LongVodUiType[] values() {
        return (LongVodUiType[])$VALUES.clone();
    }
}

