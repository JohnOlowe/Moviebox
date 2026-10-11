/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import com.transsion.shorttv_pugc.bean.ShortTvItemType$a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ShortTvItemType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShortTvItemType[] $VALUES;
    public static final /* enum */ ShortTvItemType APPOINTMENT_LIST;
    public static final /* enum */ ShortTvItemType BANNER;
    public static final /* enum */ ShortTvItemType CUSTOM_DATA;
    public static final ShortTvItemType$a Companion;
    public static final /* enum */ ShortTvItemType EDUCATION_SUBJECT;
    public static final /* enum */ ShortTvItemType FAVORITE;
    public static final /* enum */ ShortTvItemType FILTER;
    public static final /* enum */ ShortTvItemType GAME_LIST;
    public static final /* enum */ ShortTvItemType HONOR;
    public static final /* enum */ ShortTvItemType HORIZONTAL_BANNER;
    public static final /* enum */ ShortTvItemType MY_COURSE;
    public static final /* enum */ ShortTvItemType NO_NETWORK;
    public static final /* enum */ ShortTvItemType OP_RANKING;
    public static final /* enum */ ShortTvItemType OP_SUBJECTS_MOVIE;
    public static final /* enum */ ShortTvItemType PLAY_LIST;
    public static final /* enum */ ShortTvItemType RANKING_LIST;
    public static final /* enum */ ShortTvItemType RANKING_LIST_MUSIC;
    public static final /* enum */ ShortTvItemType RANKING_LIST_NUMBER;
    public static final /* enum */ ShortTvItemType RANKING_MOVIE_HORIZONTAL;
    public static final /* enum */ ShortTvItemType ROOM;
    public static final /* enum */ ShortTvItemType SINGLE_IMAGE;
    public static final /* enum */ ShortTvItemType SINGLE_SUBJECT;
    public static final /* enum */ ShortTvItemType SPORT_LIVE;
    public static final /* enum */ ShortTvItemType TRENDING;
    public static final /* enum */ ShortTvItemType TRENDING_NATIVE_AD;
    public static final /* enum */ ShortTvItemType TRENDING_TITLE;
    private final String value;

    private static final /* synthetic */ ShortTvItemType[] $values() {
        ShortTvItemType shortTvItemType = TRENDING;
        shortTvItemType = FAVORITE;
        shortTvItemType = OP_RANKING;
        shortTvItemType = FILTER;
        shortTvItemType = BANNER;
        shortTvItemType = CUSTOM_DATA;
        shortTvItemType = APPOINTMENT_LIST;
        shortTvItemType = OP_SUBJECTS_MOVIE;
        shortTvItemType = RANKING_MOVIE_HORIZONTAL;
        shortTvItemType = RANKING_LIST;
        shortTvItemType = RANKING_LIST_MUSIC;
        shortTvItemType = SPORT_LIVE;
        shortTvItemType = SINGLE_IMAGE;
        shortTvItemType = PLAY_LIST;
        shortTvItemType = RANKING_LIST_NUMBER;
        shortTvItemType = HORIZONTAL_BANNER;
        shortTvItemType = SINGLE_SUBJECT;
        shortTvItemType = EDUCATION_SUBJECT;
        shortTvItemType = GAME_LIST;
        shortTvItemType = NO_NETWORK;
        shortTvItemType = TRENDING_NATIVE_AD;
        shortTvItemType = HONOR;
        shortTvItemType = TRENDING_TITLE;
        shortTvItemType = MY_COURSE;
        shortTvItemType = ROOM;
        ShortTvItemType[] shortTvItemTypeArray = new ShortTvItemType[]{shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType, shortTvItemType};
        return shortTvItemTypeArray;
    }

    static {
        String string2 = "TRENDING";
        Object object = new ShortTvItemType(string2, 0, string2);
        TRENDING = object;
        string2 = "FAVORITE";
        object = new ShortTvItemType(string2, 1, string2);
        FAVORITE = object;
        object = new ShortTvItemType("OP_RANKING", 2, "RANKING");
        OP_RANKING = object;
        string2 = "FILTER";
        object = new ShortTvItemType(string2, 3, string2);
        FILTER = object;
        string2 = "BANNER";
        object = new ShortTvItemType(string2, 4, string2);
        BANNER = object;
        object = new ShortTvItemType("CUSTOM_DATA", 5, "CUSTOM");
        CUSTOM_DATA = object;
        string2 = "APPOINTMENT_LIST";
        object = new ShortTvItemType(string2, 6, string2);
        APPOINTMENT_LIST = object;
        object = new ShortTvItemType("OP_SUBJECTS_MOVIE", 7, "SUBJECTS_MOVIE");
        OP_SUBJECTS_MOVIE = object;
        object = new ShortTvItemType("RANKING_MOVIE_HORIZONTAL", 8, "SUBJ_MOVIE_HORIZ");
        RANKING_MOVIE_HORIZONTAL = object;
        string2 = "RANKING_LIST";
        object = new ShortTvItemType(string2, 9, string2);
        RANKING_LIST = object;
        object = new ShortTvItemType("RANKING_LIST_MUSIC", 10, "MUSIC_CHARTS");
        RANKING_LIST_MUSIC = object;
        string2 = "SPORT_LIVE";
        object = new ShortTvItemType(string2, 11, string2);
        SPORT_LIVE = object;
        string2 = "SINGLE_IMAGE";
        object = new ShortTvItemType(string2, 12, string2);
        SINGLE_IMAGE = object;
        string2 = "PLAY_LIST";
        object = new ShortTvItemType(string2, 13, string2);
        PLAY_LIST = object;
        object = new ShortTvItemType("RANKING_LIST_NUMBER", 14, "RANKING_HORIZ");
        RANKING_LIST_NUMBER = object;
        string2 = "HORIZONTAL_BANNER";
        object = new ShortTvItemType(string2, 15, string2);
        HORIZONTAL_BANNER = object;
        string2 = "SINGLE_SUBJECT";
        object = new ShortTvItemType(string2, 16, string2);
        SINGLE_SUBJECT = object;
        string2 = "EDUCATION_SUBJECT";
        object = new ShortTvItemType(string2, 17, string2);
        EDUCATION_SUBJECT = object;
        string2 = "GAME_LIST";
        object = new ShortTvItemType(string2, 18, string2);
        GAME_LIST = object;
        object = new ShortTvItemType("NO_NETWORK", 19, "no_network");
        NO_NETWORK = object;
        string2 = "TRENDING_NATIVE_AD";
        object = new ShortTvItemType(string2, 20, string2);
        TRENDING_NATIVE_AD = object;
        string2 = "HONOR";
        object = new ShortTvItemType(string2, 21, string2);
        HONOR = object;
        string2 = "TRENDING_TITLE";
        object = new ShortTvItemType(string2, 22, string2);
        TRENDING_TITLE = object;
        string2 = "MY_COURSE";
        object = new ShortTvItemType(string2, 23, string2);
        MY_COURSE = object;
        string2 = "ROOM";
        object = new ShortTvItemType(string2, 24, string2);
        ROOM = object;
        object = ShortTvItemType.$values();
        $VALUES = object;
        $ENTRIES = EnumEntriesKt.a(object);
        Companion = object = new ShortTvItemType$a(null);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ShortTvItemType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ShortTvItemType valueOf(String string2) {
        return Enum.valueOf(ShortTvItemType.class, string2);
    }

    public static ShortTvItemType[] values() {
        return (ShortTvItemType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

