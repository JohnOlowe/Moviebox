/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class MusicStateEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MusicStateEnum[] $VALUES;
    public static final /* enum */ MusicStateEnum CLOSE;
    public static final /* enum */ MusicStateEnum NORMAL;
    public static final /* enum */ MusicStateEnum OPEN;

    private static final /* synthetic */ MusicStateEnum[] $values() {
        MusicStateEnum musicStateEnum = NORMAL;
        musicStateEnum = CLOSE;
        musicStateEnum = OPEN;
        MusicStateEnum[] musicStateEnumArray = new MusicStateEnum[]{musicStateEnum, musicStateEnum, musicStateEnum};
        return musicStateEnumArray;
    }

    static {
        Enum[] enumArray = new MusicStateEnum("NORMAL", 0);
        NORMAL = enumArray;
        enumArray = new MusicStateEnum("CLOSE", 1);
        CLOSE = enumArray;
        enumArray = new MusicStateEnum("OPEN", 2);
        OPEN = enumArray;
        enumArray = MusicStateEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MusicStateEnum() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MusicStateEnum valueOf(String string2) {
        return Enum.valueOf(MusicStateEnum.class, string2);
    }

    public static MusicStateEnum[] values() {
        return (MusicStateEnum[])$VALUES.clone();
    }
}

