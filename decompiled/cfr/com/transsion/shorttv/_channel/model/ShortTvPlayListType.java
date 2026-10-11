/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ShortTvPlayListType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShortTvPlayListType[] $VALUES;
    public static final /* enum */ ShortTvPlayListType CAST;
    public static final /* enum */ ShortTvPlayListType FORYOU;
    public static final /* enum */ ShortTvPlayListType IMDB;
    public static final /* enum */ ShortTvPlayListType MOVIE;
    public static final /* enum */ ShortTvPlayListType TVSHOW;
    private final String value;

    private static final /* synthetic */ ShortTvPlayListType[] $values() {
        ShortTvPlayListType shortTvPlayListType = IMDB;
        shortTvPlayListType = FORYOU;
        shortTvPlayListType = TVSHOW;
        shortTvPlayListType = MOVIE;
        shortTvPlayListType = CAST;
        ShortTvPlayListType[] shortTvPlayListTypeArray = new ShortTvPlayListType[]{shortTvPlayListType, shortTvPlayListType, shortTvPlayListType, shortTvPlayListType, shortTvPlayListType};
        return shortTvPlayListTypeArray;
    }

    static {
        String string2 = "IMDB";
        Enum[] enumArray = new ShortTvPlayListType(string2, 0, string2);
        IMDB = enumArray;
        string2 = "FORYOU";
        enumArray = new ShortTvPlayListType(string2, 1, string2);
        FORYOU = enumArray;
        string2 = "TVSHOW";
        enumArray = new ShortTvPlayListType(string2, 2, string2);
        TVSHOW = enumArray;
        string2 = "MOVIE";
        enumArray = new ShortTvPlayListType(string2, 3, string2);
        MOVIE = enumArray;
        string2 = "CAST";
        enumArray = new ShortTvPlayListType(string2, 4, string2);
        CAST = enumArray;
        enumArray = ShortTvPlayListType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ShortTvPlayListType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ShortTvPlayListType valueOf(String string2) {
        return Enum.valueOf(ShortTvPlayListType.class, string2);
    }

    public static ShortTvPlayListType[] values() {
        return (ShortTvPlayListType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

