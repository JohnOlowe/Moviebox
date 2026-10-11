/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class LongVodContentType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LongVodContentType[] $VALUES;
    public static final /* enum */ LongVodContentType SUBJECT;
    public static final /* enum */ LongVodContentType UGC_VIDEO_LOCAL;
    public static final /* enum */ LongVodContentType UGC_VIDEO_ONLINE;

    private static final /* synthetic */ LongVodContentType[] $values() {
        LongVodContentType longVodContentType = SUBJECT;
        longVodContentType = UGC_VIDEO_LOCAL;
        longVodContentType = UGC_VIDEO_ONLINE;
        LongVodContentType[] longVodContentTypeArray = new LongVodContentType[]{longVodContentType, longVodContentType, longVodContentType};
        return longVodContentTypeArray;
    }

    static {
        Enum[] enumArray = new LongVodContentType("SUBJECT", 0);
        SUBJECT = enumArray;
        enumArray = new LongVodContentType("UGC_VIDEO_LOCAL", 1);
        UGC_VIDEO_LOCAL = enumArray;
        enumArray = new LongVodContentType("UGC_VIDEO_ONLINE", 2);
        UGC_VIDEO_ONLINE = enumArray;
        enumArray = LongVodContentType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LongVodContentType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LongVodContentType valueOf(String string2) {
        return Enum.valueOf(LongVodContentType.class, string2);
    }

    public static LongVodContentType[] values() {
        return (LongVodContentType[])$VALUES.clone();
    }
}

