/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ShortTvPlayMode
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShortTvPlayMode[] $VALUES;
    public static final /* enum */ ShortTvPlayMode DOWNLOAD;
    public static final /* enum */ ShortTvPlayMode STREAM;
    private final String value;

    private static final /* synthetic */ ShortTvPlayMode[] $values() {
        ShortTvPlayMode shortTvPlayMode = DOWNLOAD;
        shortTvPlayMode = STREAM;
        ShortTvPlayMode[] shortTvPlayModeArray = new ShortTvPlayMode[]{shortTvPlayMode, shortTvPlayMode};
        return shortTvPlayModeArray;
    }

    static {
        Enum[] enumArray = new ShortTvPlayMode("DOWNLOAD", 0, "1");
        DOWNLOAD = enumArray;
        enumArray = new ShortTvPlayMode("STREAM", 1, "2");
        STREAM = enumArray;
        enumArray = ShortTvPlayMode.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ShortTvPlayMode() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ShortTvPlayMode valueOf(String string2) {
        return Enum.valueOf(ShortTvPlayMode.class, string2);
    }

    public static ShortTvPlayMode[] values() {
        return (ShortTvPlayMode[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

