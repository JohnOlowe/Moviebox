/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.transsion.moviedetailapi.bean.PostItemType$a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PostItemType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PostItemType[] $VALUES;
    public static final /* enum */ PostItemType APPOINTMENT_LIST;
    public static final /* enum */ PostItemType BANNER;
    public static final /* enum */ PostItemType CUSTOM_DATA;
    public static final PostItemType$a Companion;
    public static final /* enum */ PostItemType EDUCATION_SUBJECT;
    public static final /* enum */ PostItemType FEEDS_TITLE;
    public static final /* enum */ PostItemType FILTER;
    public static final /* enum */ PostItemType GRID_SUBJECT;
    public static final /* enum */ PostItemType HASH_TAG;
    public static final /* enum */ PostItemType HORIZONTAL_BANNER;
    public static final /* enum */ PostItemType MEMBER_BANNER;
    public static final /* enum */ PostItemType MULTILINE_SUBJECTS_LIST;
    public static final /* enum */ PostItemType MY_COURSE;
    public static final /* enum */ PostItemType NO_NETWORK;
    public static final /* enum */ PostItemType OP_RANKING;
    public static final /* enum */ PostItemType OP_SUBJECTS_MOVIE;
    public static final /* enum */ PostItemType POST_LIST;
    public static final /* enum */ PostItemType PREFERENCES;
    public static final /* enum */ PostItemType RANKING_LIST;
    public static final /* enum */ PostItemType RANKING_LIST_MULTI_TAB;
    public static final /* enum */ PostItemType RANKING_LIST_MUSIC;
    public static final /* enum */ PostItemType RANKING_MOVIE_HORIZONTAL;
    public static final /* enum */ PostItemType ROOM;
    public static final /* enum */ PostItemType SINGLE_IMAGE;
    public static final /* enum */ PostItemType SINGLE_SUBJECT;
    public static final /* enum */ PostItemType SPORT_LIVE;
    public static final /* enum */ PostItemType SUBJECT;
    public static final /* enum */ PostItemType TRENDING_FEES_BIG;
    public static final /* enum */ PostItemType TRENDING_FEES_GRID;
    public static final /* enum */ PostItemType TRENDING_MARGIN;
    public static final /* enum */ PostItemType TRENDING_NATIVE_AD;
    public static final /* enum */ PostItemType TV_CHANNEL_HEADER;
    public static final /* enum */ PostItemType TV_CHANNEL_ITEM;
    public static final /* enum */ PostItemType UGC_BANNER;
    public static final /* enum */ PostItemType UGC_CUSTOM;
    public static final /* enum */ PostItemType UGC_FILTER;
    public static final /* enum */ PostItemType UGC_MOVIE_RANK;
    public static final /* enum */ PostItemType UGC_MUSIC_RANK;
    public static final /* enum */ PostItemType UGC_PORTRAIT_GRID;
    public static final /* enum */ PostItemType UGC_RANKING_LIST;
    public static final /* enum */ PostItemType UGC_SINGLE_IMAGE;
    public static final /* enum */ PostItemType UGC_SPORT_LIVE;
    public static final /* enum */ PostItemType UGC_SUBJECT_LIST;
    public static final /* enum */ PostItemType UGC_VERTICAL_OPT_LIST;
    private final String value;

    private static final /* synthetic */ PostItemType[] $values() {
        PostItemType postItemType = FILTER;
        postItemType = BANNER;
        postItemType = CUSTOM_DATA;
        postItemType = APPOINTMENT_LIST;
        postItemType = OP_SUBJECTS_MOVIE;
        postItemType = RANKING_MOVIE_HORIZONTAL;
        postItemType = SPORT_LIVE;
        postItemType = SINGLE_IMAGE;
        postItemType = SUBJECT;
        postItemType = RANKING_LIST_MULTI_TAB;
        postItemType = POST_LIST;
        postItemType = MY_COURSE;
        postItemType = RANKING_LIST;
        postItemType = EDUCATION_SUBJECT;
        postItemType = OP_RANKING;
        postItemType = RANKING_LIST_MUSIC;
        postItemType = TRENDING_FEES_GRID;
        postItemType = TRENDING_FEES_BIG;
        postItemType = HASH_TAG;
        postItemType = UGC_BANNER;
        postItemType = UGC_MOVIE_RANK;
        postItemType = UGC_MUSIC_RANK;
        postItemType = UGC_FILTER;
        postItemType = UGC_SINGLE_IMAGE;
        postItemType = UGC_CUSTOM;
        postItemType = UGC_SPORT_LIVE;
        postItemType = UGC_RANKING_LIST;
        postItemType = UGC_SUBJECT_LIST;
        postItemType = UGC_PORTRAIT_GRID;
        postItemType = UGC_VERTICAL_OPT_LIST;
        postItemType = MULTILINE_SUBJECTS_LIST;
        postItemType = HORIZONTAL_BANNER;
        postItemType = SINGLE_SUBJECT;
        postItemType = GRID_SUBJECT;
        postItemType = NO_NETWORK;
        postItemType = TRENDING_NATIVE_AD;
        postItemType = FEEDS_TITLE;
        postItemType = TRENDING_MARGIN;
        postItemType = ROOM;
        postItemType = PREFERENCES;
        postItemType = MEMBER_BANNER;
        postItemType = TV_CHANNEL_ITEM;
        postItemType = TV_CHANNEL_HEADER;
        PostItemType[] postItemTypeArray = new PostItemType[]{postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType, postItemType};
        return postItemTypeArray;
    }

    static {
        String string2 = "FILTER";
        Object object = new PostItemType(string2, 0, string2);
        FILTER = object;
        string2 = "BANNER";
        object = new PostItemType(string2, 1, string2);
        BANNER = object;
        object = new PostItemType("CUSTOM_DATA", 2, "CUSTOM");
        CUSTOM_DATA = object;
        string2 = "APPOINTMENT_LIST";
        object = new PostItemType(string2, 3, string2);
        APPOINTMENT_LIST = object;
        object = new PostItemType("OP_SUBJECTS_MOVIE", 4, "SUBJECTS_MOVIE");
        OP_SUBJECTS_MOVIE = object;
        object = new PostItemType("RANKING_MOVIE_HORIZONTAL", 5, "SUBJ_MOVIE_HORIZ");
        RANKING_MOVIE_HORIZONTAL = object;
        string2 = "SPORT_LIVE";
        object = new PostItemType(string2, 6, string2);
        SPORT_LIVE = object;
        string2 = "SINGLE_IMAGE";
        object = new PostItemType(string2, 7, string2);
        SINGLE_IMAGE = object;
        string2 = "SUBJECT";
        object = new PostItemType(string2, 8, string2);
        SUBJECT = object;
        string2 = "RANKING_LIST_MULTI_TAB";
        object = new PostItemType(string2, 9, string2);
        RANKING_LIST_MULTI_TAB = object;
        string2 = "POST_LIST";
        object = new PostItemType(string2, 10, string2);
        POST_LIST = object;
        string2 = "MY_COURSE";
        object = new PostItemType(string2, 11, string2);
        MY_COURSE = object;
        string2 = "RANKING_LIST";
        object = new PostItemType(string2, 12, string2);
        RANKING_LIST = object;
        string2 = "EDUCATION_SUBJECT";
        object = new PostItemType(string2, 13, string2);
        EDUCATION_SUBJECT = object;
        object = new PostItemType("OP_RANKING", 14, "RANKING");
        OP_RANKING = object;
        object = new PostItemType("RANKING_LIST_MUSIC", 15, "MUSIC_CHARTS");
        RANKING_LIST_MUSIC = object;
        string2 = "TRENDING_FEES_GRID";
        object = new PostItemType(string2, 16, string2);
        TRENDING_FEES_GRID = object;
        string2 = "TRENDING_FEES_BIG";
        object = new PostItemType(string2, 17, string2);
        TRENDING_FEES_BIG = object;
        object = new PostItemType("HASH_TAG", 18, "UGC_VIDEO_HASHTAG");
        HASH_TAG = object;
        object = new PostItemType("UGC_BANNER", 19, "UGC_VIDEO_BANNER");
        UGC_BANNER = object;
        object = new PostItemType("UGC_MOVIE_RANK", 20, "UGC_VIDEO_SUBJECTS_MOVIE");
        UGC_MOVIE_RANK = object;
        object = new PostItemType("UGC_MUSIC_RANK", 21, "UGC_VIDEO_MUSIC_CHARTS");
        UGC_MUSIC_RANK = object;
        object = new PostItemType("UGC_FILTER", 22, "UGC_VIDEO_FILTER");
        UGC_FILTER = object;
        object = new PostItemType("UGC_SINGLE_IMAGE", 23, "UGC_VIDEO_SINGLE_IMAGE");
        UGC_SINGLE_IMAGE = object;
        object = new PostItemType("UGC_CUSTOM", 24, "UGC_VIDEO_CUSTOM");
        UGC_CUSTOM = object;
        object = new PostItemType("UGC_SPORT_LIVE", 25, "UGC_VIDEO_SPORT_LIVE");
        UGC_SPORT_LIVE = object;
        object = new PostItemType("UGC_RANKING_LIST", 26, "UGC_VIDEO_RANKING_LIST");
        UGC_RANKING_LIST = object;
        object = new PostItemType("UGC_SUBJECT_LIST", 27, "UGC_VIDEO_SUBJECTS_LIST");
        UGC_SUBJECT_LIST = object;
        object = new PostItemType("UGC_PORTRAIT_GRID", 28, "UGC_VIDEO_SUBJECTS_LIST_PORTRAIT_GRID");
        UGC_PORTRAIT_GRID = object;
        object = new PostItemType("UGC_VERTICAL_OPT_LIST", 29, "UGC_VERTICA_VIDEO_SUBJECTS_MOVIE");
        UGC_VERTICAL_OPT_LIST = object;
        string2 = "MULTILINE_SUBJECTS_LIST";
        object = new PostItemType(string2, 30, string2);
        MULTILINE_SUBJECTS_LIST = object;
        string2 = "HORIZONTAL_BANNER";
        object = new PostItemType(string2, 31, string2);
        HORIZONTAL_BANNER = object;
        string2 = "SINGLE_SUBJECT";
        object = new PostItemType(string2, 32, string2);
        SINGLE_SUBJECT = object;
        string2 = "GRID_SUBJECT";
        object = new PostItemType(string2, 33, string2);
        GRID_SUBJECT = object;
        object = new PostItemType("NO_NETWORK", 34, "no_network");
        NO_NETWORK = object;
        string2 = "TRENDING_NATIVE_AD";
        object = new PostItemType(string2, 35, string2);
        TRENDING_NATIVE_AD = object;
        string2 = "FEEDS_TITLE";
        object = new PostItemType(string2, 36, string2);
        FEEDS_TITLE = object;
        string2 = "TRENDING_MARGIN";
        object = new PostItemType(string2, 37, string2);
        TRENDING_MARGIN = object;
        string2 = "ROOM";
        object = new PostItemType(string2, 38, string2);
        ROOM = object;
        string2 = "PREFERENCES";
        object = new PostItemType(string2, 39, string2);
        PREFERENCES = object;
        object = new PostItemType("MEMBER_BANNER", 40, "MEMBER_BANNER");
        MEMBER_BANNER = object;
        object = new PostItemType("TV_CHANNEL_ITEM", 41, "TV_CHANNEL_ITEM");
        TV_CHANNEL_ITEM = object;
        object = new PostItemType("TV_CHANNEL_HEADER", 42, "TV_CHANNEL_HEADER");
        TV_CHANNEL_HEADER = object;
        object = PostItemType.$values();
        $VALUES = object;
        $ENTRIES = EnumEntriesKt.a(object);
        Companion = object = new PostItemType$a(null);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PostItemType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PostItemType valueOf(String string2) {
        return Enum.valueOf(PostItemType.class, string2);
    }

    public static PostItemType[] values() {
        return (PostItemType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

