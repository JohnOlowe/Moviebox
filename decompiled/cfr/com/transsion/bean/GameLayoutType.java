/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class GameLayoutType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GameLayoutType[] $VALUES;
    public static final /* enum */ GameLayoutType ITEM_AD;
    public static final /* enum */ GameLayoutType ITEM_INFO;
    public static final /* enum */ GameLayoutType ITEM_TITLE;
    public static final /* enum */ GameLayoutType PEOPLE_PLAYING;

    private static final /* synthetic */ GameLayoutType[] $values() {
        GameLayoutType gameLayoutType = ITEM_INFO;
        gameLayoutType = ITEM_AD;
        gameLayoutType = ITEM_TITLE;
        gameLayoutType = PEOPLE_PLAYING;
        GameLayoutType[] gameLayoutTypeArray = new GameLayoutType[]{gameLayoutType, gameLayoutType, gameLayoutType, gameLayoutType};
        return gameLayoutTypeArray;
    }

    static {
        Enum[] enumArray = new GameLayoutType("ITEM_INFO", 0);
        ITEM_INFO = enumArray;
        enumArray = new GameLayoutType("ITEM_AD", 1);
        ITEM_AD = enumArray;
        enumArray = new GameLayoutType("ITEM_TITLE", 2);
        ITEM_TITLE = enumArray;
        enumArray = new GameLayoutType("PEOPLE_PLAYING", 3);
        PEOPLE_PLAYING = enumArray;
        enumArray = GameLayoutType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GameLayoutType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static GameLayoutType valueOf(String string2) {
        return Enum.valueOf(GameLayoutType.class, string2);
    }

    public static GameLayoutType[] values() {
        return (GameLayoutType[])$VALUES.clone();
    }
}

