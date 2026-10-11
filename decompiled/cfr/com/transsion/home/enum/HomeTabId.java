/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.enum;

import com.transsion.home.enum.HomeTabId$a;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class HomeTabId
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HomeTabId[] $VALUES;
    public static final /* enum */ HomeTabId AD;
    public static final /* enum */ HomeTabId Animation;
    public static final /* enum */ HomeTabId Apps;
    public static final HomeTabId$a Companion;
    public static final /* enum */ HomeTabId Education;
    public static final /* enum */ HomeTabId Game;
    public static final /* enum */ HomeTabId Midnight;
    public static final /* enum */ HomeTabId Movie;
    public static final /* enum */ HomeTabId Music;
    public static final /* enum */ HomeTabId MusicOperate;
    public static final /* enum */ HomeTabId ShortTV;
    public static final /* enum */ HomeTabId ShortTVDiscover;
    public static final /* enum */ HomeTabId TVChannel;
    public static final /* enum */ HomeTabId TVShow;
    public static final /* enum */ HomeTabId Trending;
    public static final /* enum */ HomeTabId UGC_Education;
    public static final /* enum */ HomeTabId UGC_Kids_Animation;
    public static final /* enum */ HomeTabId UGC_Kids_Education;
    public static final /* enum */ HomeTabId UGC_Kids_Movie;
    public static final /* enum */ HomeTabId UGC_Movie;
    public static final /* enum */ HomeTabId UGC_Music;
    public static final /* enum */ HomeTabId UGC_ShortTV;
    public static final /* enum */ HomeTabId UGC_TVChannel;
    public static final /* enum */ HomeTabId UGC_TVShow;
    public static final /* enum */ HomeTabId UGC_Trending;
    private static Set educationList;
    private final int value;

    private static final /* synthetic */ HomeTabId[] $values() {
        HomeTabId homeTabId = Trending;
        homeTabId = Movie;
        homeTabId = Education;
        homeTabId = Music;
        homeTabId = TVShow;
        homeTabId = Apps;
        homeTabId = ShortTV;
        homeTabId = Animation;
        homeTabId = Midnight;
        homeTabId = AD;
        homeTabId = Game;
        homeTabId = MusicOperate;
        homeTabId = ShortTVDiscover;
        homeTabId = TVChannel;
        homeTabId = UGC_Trending;
        homeTabId = UGC_Movie;
        homeTabId = UGC_Education;
        homeTabId = UGC_Music;
        homeTabId = UGC_TVShow;
        homeTabId = UGC_ShortTV;
        homeTabId = UGC_TVChannel;
        homeTabId = UGC_Kids_Education;
        homeTabId = UGC_Kids_Movie;
        homeTabId = UGC_Kids_Animation;
        HomeTabId[] homeTabIdArray = new HomeTabId[]{homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId, homeTabId};
        return homeTabIdArray;
    }

    static {
        int n8 = 1;
        Object object = new HomeTabId("Trending", 0, n8);
        Trending = object;
        int n9 = 2;
        object = new HomeTabId("Movie", n8, n9);
        Movie = object;
        n8 = 3;
        object = new HomeTabId("Education", n9, n8);
        Education = object;
        n9 = 4;
        object = new HomeTabId("Music", n8, n9);
        Music = object;
        n8 = 5;
        object = new HomeTabId("TVShow", n9, n8);
        TVShow = object;
        n9 = 6;
        object = new HomeTabId("Apps", n8, n9);
        Apps = object;
        n8 = 7;
        object = new HomeTabId("ShortTV", n9, n8);
        ShortTV = object;
        n9 = 8;
        object = new HomeTabId("Animation", n8, n9);
        Animation = object;
        n8 = 9;
        object = new HomeTabId("Midnight", n9, n8);
        Midnight = object;
        n9 = 10;
        object = new HomeTabId("AD", n8, n9);
        AD = object;
        n8 = 11;
        object = new HomeTabId("Game", n9, n8);
        Game = object;
        n9 = 12;
        object = new HomeTabId("MusicOperate", n8, n9);
        MusicOperate = object;
        n8 = 13;
        object = new HomeTabId("ShortTVDiscover", n9, n8);
        ShortTVDiscover = object;
        object = new HomeTabId("TVChannel", n8, 42);
        TVChannel = object;
        object = new HomeTabId("UGC_Trending", 14, 1000);
        UGC_Trending = object;
        object = new HomeTabId("UGC_Movie", 15, 1001);
        UGC_Movie = object;
        object = new HomeTabId("UGC_Education", 16, 1002);
        UGC_Education = object;
        object = new HomeTabId("UGC_Music", 17, 1003);
        UGC_Music = object;
        object = new HomeTabId("UGC_TVShow", 18, 1004);
        UGC_TVShow = object;
        object = new HomeTabId("UGC_ShortTV", 19, 1005);
        UGC_ShortTV = object;
        object = new HomeTabId("UGC_TVChannel", 20, 1033);
        UGC_TVChannel = object;
        object = new HomeTabId("UGC_Kids_Education", 21, 1012);
        UGC_Kids_Education = object;
        object = new HomeTabId("UGC_Kids_Movie", 22, 1023);
        UGC_Kids_Movie = object;
        object = new HomeTabId("UGC_Kids_Animation", 23, 1024);
        UGC_Kids_Animation = object;
        object = HomeTabId.$values();
        $VALUES = object;
        $ENTRIES = EnumEntriesKt.a(object);
        Companion = object = new HomeTabId$a(null);
        educationList = object = new LinkedHashSet();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HomeTabId() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static final /* synthetic */ Set access$getEducationList$cp() {
        return educationList;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static HomeTabId valueOf(String string2) {
        return Enum.valueOf(HomeTabId.class, string2);
    }

    public static HomeTabId[] values() {
        return (HomeTabId[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

