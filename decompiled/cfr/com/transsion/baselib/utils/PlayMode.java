/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PlayMode
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayMode[] $VALUES;
    public static final /* enum */ PlayMode DOWNLOAD;
    public static final /* enum */ PlayMode STREAM;
    private final String value;

    private static final /* synthetic */ PlayMode[] $values() {
        PlayMode playMode = DOWNLOAD;
        playMode = STREAM;
        PlayMode[] playModeArray = new PlayMode[]{playMode, playMode};
        return playModeArray;
    }

    static {
        Enum[] enumArray = new PlayMode("DOWNLOAD", 0, "1");
        DOWNLOAD = enumArray;
        enumArray = new PlayMode("STREAM", 1, "2");
        STREAM = enumArray;
        enumArray = PlayMode.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PlayMode() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PlayMode valueOf(String string2) {
        return Enum.valueOf(PlayMode.class, string2);
    }

    public static PlayMode[] values() {
        return (PlayMode[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

