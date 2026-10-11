/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class MusicLikedUITypeEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MusicLikedUITypeEnum[] $VALUES;
    public static final /* enum */ MusicLikedUITypeEnum MUSIC_DETAIL;
    public static final /* enum */ MusicLikedUITypeEnum MUSIC_TAB;

    private static final /* synthetic */ MusicLikedUITypeEnum[] $values() {
        MusicLikedUITypeEnum musicLikedUITypeEnum = MUSIC_TAB;
        musicLikedUITypeEnum = MUSIC_DETAIL;
        MusicLikedUITypeEnum[] musicLikedUITypeEnumArray = new MusicLikedUITypeEnum[]{musicLikedUITypeEnum, musicLikedUITypeEnum};
        return musicLikedUITypeEnumArray;
    }

    static {
        Enum[] enumArray = new MusicLikedUITypeEnum("MUSIC_TAB", 0);
        MUSIC_TAB = enumArray;
        enumArray = new MusicLikedUITypeEnum("MUSIC_DETAIL", 1);
        MUSIC_DETAIL = enumArray;
        enumArray = MusicLikedUITypeEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MusicLikedUITypeEnum() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MusicLikedUITypeEnum valueOf(String string2) {
        return Enum.valueOf(MusicLikedUITypeEnum.class, string2);
    }

    public static MusicLikedUITypeEnum[] values() {
        return (MusicLikedUITypeEnum[])$VALUES.clone();
    }
}

