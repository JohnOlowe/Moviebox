/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class SubtitleAppType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SubtitleAppType[] $VALUES;
    public static final /* enum */ SubtitleAppType MB;
    public static final /* enum */ SubtitleAppType NOVEL;
    private final String value;

    private static final /* synthetic */ SubtitleAppType[] $values() {
        SubtitleAppType subtitleAppType = MB;
        subtitleAppType = NOVEL;
        SubtitleAppType[] subtitleAppTypeArray = new SubtitleAppType[]{subtitleAppType, subtitleAppType};
        return subtitleAppTypeArray;
    }

    static {
        Enum[] enumArray = new SubtitleAppType("MB", 0, "mb");
        MB = enumArray;
        enumArray = new SubtitleAppType("NOVEL", 1, "novel");
        NOVEL = enumArray;
        enumArray = SubtitleAppType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SubtitleAppType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SubtitleAppType valueOf(String string2) {
        return Enum.valueOf(SubtitleAppType.class, string2);
    }

    public static SubtitleAppType[] values() {
        return (SubtitleAppType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

