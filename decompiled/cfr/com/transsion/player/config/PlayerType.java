/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PlayerType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayerType[] $VALUES;
    public static final /* enum */ PlayerType ALIYUN;
    public static final /* enum */ PlayerType EXO;

    private static final /* synthetic */ PlayerType[] $values() {
        PlayerType playerType = ALIYUN;
        playerType = EXO;
        PlayerType[] playerTypeArray = new PlayerType[]{playerType, playerType};
        return playerTypeArray;
    }

    static {
        Enum[] enumArray = new PlayerType("ALIYUN", 0);
        ALIYUN = enumArray;
        enumArray = new PlayerType("EXO", 1);
        EXO = enumArray;
        enumArray = PlayerType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PlayerType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PlayerType valueOf(String string2) {
        return Enum.valueOf(PlayerType.class, string2);
    }

    public static PlayerType[] values() {
        return (PlayerType[])$VALUES.clone();
    }
}

