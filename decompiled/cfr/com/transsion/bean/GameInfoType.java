/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class GameInfoType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GameInfoType[] $VALUES;
    public static final /* enum */ GameInfoType AHA;
    public static final /* enum */ GameInfoType PS;
    private final String value;

    private static final /* synthetic */ GameInfoType[] $values() {
        GameInfoType gameInfoType = PS;
        gameInfoType = AHA;
        GameInfoType[] gameInfoTypeArray = new GameInfoType[]{gameInfoType, gameInfoType};
        return gameInfoTypeArray;
    }

    static {
        Enum[] enumArray = new GameInfoType("PS", 0, "PSGame");
        PS = enumArray;
        enumArray = new GameInfoType("AHA", 1, "AHAGame");
        AHA = enumArray;
        enumArray = GameInfoType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GameInfoType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static GameInfoType valueOf(String string2) {
        return Enum.valueOf(GameInfoType.class, string2);
    }

    public static GameInfoType[] values() {
        return (GameInfoType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

