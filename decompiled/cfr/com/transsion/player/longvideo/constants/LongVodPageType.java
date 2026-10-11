/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class LongVodPageType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LongVodPageType[] $VALUES;
    public static final /* enum */ LongVodPageType LOCAL_VIDEO;
    public static final /* enum */ LongVodPageType MUSIC;
    public static final /* enum */ LongVodPageType STREAM;
    public static final /* enum */ LongVodPageType TRAILER;

    private static final /* synthetic */ LongVodPageType[] $values() {
        LongVodPageType longVodPageType = STREAM;
        longVodPageType = LOCAL_VIDEO;
        longVodPageType = TRAILER;
        longVodPageType = MUSIC;
        LongVodPageType[] longVodPageTypeArray = new LongVodPageType[]{longVodPageType, longVodPageType, longVodPageType, longVodPageType};
        return longVodPageTypeArray;
    }

    static {
        Enum[] enumArray = new LongVodPageType("STREAM", 0);
        STREAM = enumArray;
        enumArray = new LongVodPageType("LOCAL_VIDEO", 1);
        LOCAL_VIDEO = enumArray;
        enumArray = new LongVodPageType("TRAILER", 2);
        TRAILER = enumArray;
        enumArray = new LongVodPageType("MUSIC", 3);
        MUSIC = enumArray;
        enumArray = LongVodPageType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LongVodPageType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LongVodPageType valueOf(String string2) {
        return Enum.valueOf(LongVodPageType.class, string2);
    }

    public static LongVodPageType[] values() {
        return (LongVodPageType[])$VALUES.clone();
    }
}

