/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class UGCVideoType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UGCVideoType[] $VALUES;
    public static final /* enum */ UGCVideoType EDUCATION;
    public static final /* enum */ UGCVideoType KIDS;
    public static final /* enum */ UGCVideoType LIVE;
    public static final /* enum */ UGCVideoType MOVIE;
    public static final /* enum */ UGCVideoType MUSIC;
    public static final /* enum */ UGCVideoType NOVEL;
    public static final /* enum */ UGCVideoType POST;
    public static final /* enum */ UGCVideoType RECREATION;
    public static final /* enum */ UGCVideoType ROOM;
    public static final /* enum */ UGCVideoType SHORT_TV;
    public static final /* enum */ UGCVideoType SPORT;
    public static final /* enum */ UGCVideoType TV;
    private final String value;

    private static final /* synthetic */ UGCVideoType[] $values() {
        UGCVideoType uGCVideoType = MOVIE;
        uGCVideoType = TV;
        uGCVideoType = EDUCATION;
        uGCVideoType = MUSIC;
        uGCVideoType = SHORT_TV;
        uGCVideoType = SPORT;
        uGCVideoType = POST;
        uGCVideoType = ROOM;
        uGCVideoType = NOVEL;
        uGCVideoType = LIVE;
        uGCVideoType = KIDS;
        uGCVideoType = RECREATION;
        UGCVideoType[] uGCVideoTypeArray = new UGCVideoType[]{uGCVideoType, uGCVideoType, uGCVideoType, uGCVideoType, uGCVideoType, uGCVideoType, uGCVideoType, uGCVideoType, uGCVideoType, uGCVideoType, uGCVideoType, uGCVideoType};
        return uGCVideoTypeArray;
    }

    static {
        Enum[] enumArray = new UGCVideoType("MOVIE", 0, "Movie");
        MOVIE = enumArray;
        enumArray = new UGCVideoType("TV", 1, "Tv");
        TV = enumArray;
        enumArray = new UGCVideoType("EDUCATION", 2, "Education");
        EDUCATION = enumArray;
        enumArray = new UGCVideoType("MUSIC", 3, "Music");
        MUSIC = enumArray;
        enumArray = new UGCVideoType("SHORT_TV", 4, "ShortTV");
        SHORT_TV = enumArray;
        enumArray = new UGCVideoType("SPORT", 5, "Sport");
        SPORT = enumArray;
        enumArray = new UGCVideoType("POST", 6, "Post");
        POST = enumArray;
        enumArray = new UGCVideoType("ROOM", 7, "Room");
        ROOM = enumArray;
        enumArray = new UGCVideoType("NOVEL", 8, "Novel");
        NOVEL = enumArray;
        enumArray = new UGCVideoType("LIVE", 9, "Live");
        LIVE = enumArray;
        enumArray = new UGCVideoType("KIDS", 10, "Kids");
        KIDS = enumArray;
        enumArray = new UGCVideoType("RECREATION", 11, "Recreation");
        RECREATION = enumArray;
        enumArray = UGCVideoType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private UGCVideoType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static UGCVideoType valueOf(String string2) {
        return Enum.valueOf(UGCVideoType.class, string2);
    }

    public static UGCVideoType[] values() {
        return (UGCVideoType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

