/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ShorttvModel$UGCVideoType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShorttvModel$UGCVideoType[] $VALUES;
    public static final /* enum */ ShorttvModel$UGCVideoType BREAKDOWN;
    public static final /* enum */ ShorttvModel$UGCVideoType EDUCATION;
    public static final /* enum */ ShorttvModel$UGCVideoType KIDS;
    public static final /* enum */ ShorttvModel$UGCVideoType LIVE;
    public static final /* enum */ ShorttvModel$UGCVideoType MOVIE;
    public static final /* enum */ ShorttvModel$UGCVideoType MUSIC;
    public static final /* enum */ ShorttvModel$UGCVideoType NOVEL;
    public static final /* enum */ ShorttvModel$UGCVideoType ROOM;
    public static final /* enum */ ShorttvModel$UGCVideoType SHORT_TV;
    public static final /* enum */ ShorttvModel$UGCVideoType SPORT;
    public static final /* enum */ ShorttvModel$UGCVideoType TV;
    private final String value;

    private static final /* synthetic */ ShorttvModel$UGCVideoType[] $values() {
        ShorttvModel$UGCVideoType shorttvModel$UGCVideoType = MOVIE;
        shorttvModel$UGCVideoType = TV;
        shorttvModel$UGCVideoType = EDUCATION;
        shorttvModel$UGCVideoType = MUSIC;
        shorttvModel$UGCVideoType = SHORT_TV;
        shorttvModel$UGCVideoType = SPORT;
        shorttvModel$UGCVideoType = ROOM;
        shorttvModel$UGCVideoType = NOVEL;
        shorttvModel$UGCVideoType = LIVE;
        shorttvModel$UGCVideoType = KIDS;
        shorttvModel$UGCVideoType = BREAKDOWN;
        ShorttvModel$UGCVideoType[] shorttvModel$UGCVideoTypeArray = new ShorttvModel$UGCVideoType[]{shorttvModel$UGCVideoType, shorttvModel$UGCVideoType, shorttvModel$UGCVideoType, shorttvModel$UGCVideoType, shorttvModel$UGCVideoType, shorttvModel$UGCVideoType, shorttvModel$UGCVideoType, shorttvModel$UGCVideoType, shorttvModel$UGCVideoType, shorttvModel$UGCVideoType, shorttvModel$UGCVideoType};
        return shorttvModel$UGCVideoTypeArray;
    }

    static {
        Enum[] enumArray = new ShorttvModel$UGCVideoType("MOVIE", 0, "movie");
        MOVIE = enumArray;
        enumArray = new ShorttvModel$UGCVideoType("TV", 1, "tv");
        TV = enumArray;
        enumArray = new ShorttvModel$UGCVideoType("EDUCATION", 2, "education");
        EDUCATION = enumArray;
        enumArray = new ShorttvModel$UGCVideoType("MUSIC", 3, "music");
        MUSIC = enumArray;
        enumArray = new ShorttvModel$UGCVideoType("SHORT_TV", 4, "short_tv");
        SHORT_TV = enumArray;
        enumArray = new ShorttvModel$UGCVideoType("SPORT", 5, "sport");
        SPORT = enumArray;
        enumArray = new ShorttvModel$UGCVideoType("ROOM", 6, "room");
        ROOM = enumArray;
        enumArray = new ShorttvModel$UGCVideoType("NOVEL", 7, "novel");
        NOVEL = enumArray;
        enumArray = new ShorttvModel$UGCVideoType("LIVE", 8, "live");
        LIVE = enumArray;
        enumArray = new ShorttvModel$UGCVideoType("KIDS", 9, "kids");
        KIDS = enumArray;
        enumArray = new ShorttvModel$UGCVideoType("BREAKDOWN", 10, "Breakdown");
        BREAKDOWN = enumArray;
        enumArray = ShorttvModel$UGCVideoType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ShorttvModel$UGCVideoType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ShorttvModel$UGCVideoType valueOf(String string2) {
        return Enum.valueOf(ShorttvModel$UGCVideoType.class, string2);
    }

    public static ShorttvModel$UGCVideoType[] values() {
        return (ShorttvModel$UGCVideoType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

