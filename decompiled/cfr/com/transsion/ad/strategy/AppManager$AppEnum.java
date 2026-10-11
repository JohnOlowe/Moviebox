/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class AppManager$AppEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppManager$AppEnum[] $VALUES;
    public static final /* enum */ AppManager$AppEnum APP_GO_DRAMA;
    public static final /* enum */ AppManager$AppEnum APP_HOLA;
    public static final /* enum */ AppManager$AppEnum APP_MB_TV;
    public static final /* enum */ AppManager$AppEnum APP_MOVIE_BOX;
    public static final /* enum */ AppManager$AppEnum APP_NOVEL_HUB;
    public static final /* enum */ AppManager$AppEnum APP_WOW_FM;
    private final String value;

    private static final /* synthetic */ AppManager$AppEnum[] $values() {
        AppManager$AppEnum appManager$AppEnum = APP_MOVIE_BOX;
        appManager$AppEnum = APP_NOVEL_HUB;
        appManager$AppEnum = APP_WOW_FM;
        appManager$AppEnum = APP_MB_TV;
        appManager$AppEnum = APP_HOLA;
        appManager$AppEnum = APP_GO_DRAMA;
        AppManager$AppEnum[] appManager$AppEnumArray = new AppManager$AppEnum[]{appManager$AppEnum, appManager$AppEnum, appManager$AppEnum, appManager$AppEnum, appManager$AppEnum, appManager$AppEnum};
        return appManager$AppEnumArray;
    }

    static {
        Enum[] enumArray = new AppManager$AppEnum("APP_MOVIE_BOX", 0, "movie_box");
        APP_MOVIE_BOX = enumArray;
        enumArray = new AppManager$AppEnum("APP_NOVEL_HUB", 1, "novel_hub");
        APP_NOVEL_HUB = enumArray;
        enumArray = new AppManager$AppEnum("APP_WOW_FM", 2, "wow_fm");
        APP_WOW_FM = enumArray;
        enumArray = new AppManager$AppEnum("APP_MB_TV", 3, "movie_tv");
        APP_MB_TV = enumArray;
        enumArray = new AppManager$AppEnum("APP_HOLA", 4, "hola");
        APP_HOLA = enumArray;
        enumArray = new AppManager$AppEnum("APP_GO_DRAMA", 5, "go_drama");
        APP_GO_DRAMA = enumArray;
        enumArray = AppManager$AppEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AppManager$AppEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AppManager$AppEnum valueOf(String string2) {
        return Enum.valueOf(AppManager$AppEnum.class, string2);
    }

    public static AppManager$AppEnum[] values() {
        return (AppManager$AppEnum[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

