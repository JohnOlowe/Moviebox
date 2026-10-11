/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class MusicLikedItemStateEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MusicLikedItemStateEnum[] $VALUES;
    public static final /* enum */ MusicLikedItemStateEnum NONE;
    public static final /* enum */ MusicLikedItemStateEnum PAUSE;
    public static final /* enum */ MusicLikedItemStateEnum PLAYING;
    private final int value;

    private static final /* synthetic */ MusicLikedItemStateEnum[] $values() {
        MusicLikedItemStateEnum musicLikedItemStateEnum = NONE;
        musicLikedItemStateEnum = PLAYING;
        musicLikedItemStateEnum = PAUSE;
        MusicLikedItemStateEnum[] musicLikedItemStateEnumArray = new MusicLikedItemStateEnum[]{musicLikedItemStateEnum, musicLikedItemStateEnum, musicLikedItemStateEnum};
        return musicLikedItemStateEnumArray;
    }

    static {
        int n8 = 1;
        Enum[] enumArray = new MusicLikedItemStateEnum("NONE", 0, n8);
        NONE = enumArray;
        int n9 = 2;
        enumArray = new MusicLikedItemStateEnum("PLAYING", n8, n9);
        PLAYING = enumArray;
        enumArray = new MusicLikedItemStateEnum("PAUSE", n9, 3);
        PAUSE = enumArray;
        enumArray = MusicLikedItemStateEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MusicLikedItemStateEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MusicLikedItemStateEnum valueOf(String string2) {
        return Enum.valueOf(MusicLikedItemStateEnum.class, string2);
    }

    public static MusicLikedItemStateEnum[] values() {
        return (MusicLikedItemStateEnum[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

