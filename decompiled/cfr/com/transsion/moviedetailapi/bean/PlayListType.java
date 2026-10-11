/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PlayListType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayListType[] $VALUES;
    public static final /* enum */ PlayListType CAST;
    public static final /* enum */ PlayListType FORYOU;
    public static final /* enum */ PlayListType IMDB;
    public static final /* enum */ PlayListType MOVIE;
    public static final /* enum */ PlayListType TVSHOW;
    private final String value;

    private static final /* synthetic */ PlayListType[] $values() {
        PlayListType playListType = IMDB;
        playListType = FORYOU;
        playListType = TVSHOW;
        playListType = MOVIE;
        playListType = CAST;
        PlayListType[] playListTypeArray = new PlayListType[]{playListType, playListType, playListType, playListType, playListType};
        return playListTypeArray;
    }

    static {
        String string2 = "IMDB";
        Enum[] enumArray = new PlayListType(string2, 0, string2);
        IMDB = enumArray;
        string2 = "FORYOU";
        enumArray = new PlayListType(string2, 1, string2);
        FORYOU = enumArray;
        string2 = "TVSHOW";
        enumArray = new PlayListType(string2, 2, string2);
        TVSHOW = enumArray;
        string2 = "MOVIE";
        enumArray = new PlayListType(string2, 3, string2);
        MOVIE = enumArray;
        string2 = "CAST";
        enumArray = new PlayListType(string2, 4, string2);
        CAST = enumArray;
        enumArray = PlayListType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PlayListType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PlayListType valueOf(String string2) {
        return Enum.valueOf(PlayListType.class, string2);
    }

    public static PlayListType[] values() {
        return (PlayListType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

