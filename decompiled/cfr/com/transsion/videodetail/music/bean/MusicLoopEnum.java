/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class MusicLoopEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MusicLoopEnum[] $VALUES;
    public static final /* enum */ MusicLoopEnum LIST_LOOP;
    public static final /* enum */ MusicLoopEnum NORMAL;
    public static final /* enum */ MusicLoopEnum SINGLE_LOOP;

    private static final /* synthetic */ MusicLoopEnum[] $values() {
        MusicLoopEnum musicLoopEnum = NORMAL;
        musicLoopEnum = LIST_LOOP;
        musicLoopEnum = SINGLE_LOOP;
        MusicLoopEnum[] musicLoopEnumArray = new MusicLoopEnum[]{musicLoopEnum, musicLoopEnum, musicLoopEnum};
        return musicLoopEnumArray;
    }

    static {
        Enum[] enumArray = new MusicLoopEnum("NORMAL", 0);
        NORMAL = enumArray;
        enumArray = new MusicLoopEnum("LIST_LOOP", 1);
        LIST_LOOP = enumArray;
        enumArray = new MusicLoopEnum("SINGLE_LOOP", 2);
        SINGLE_LOOP = enumArray;
        enumArray = MusicLoopEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MusicLoopEnum() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MusicLoopEnum valueOf(String string2) {
        return Enum.valueOf(MusicLoopEnum.class, string2);
    }

    public static MusicLoopEnum[] values() {
        return (MusicLoopEnum[])$VALUES.clone();
    }
}

