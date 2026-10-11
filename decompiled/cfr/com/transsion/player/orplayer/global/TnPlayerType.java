/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer.global;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class TnPlayerType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TnPlayerType[] $VALUES;
    public static final /* enum */ TnPlayerType ALIYUN;
    public static final /* enum */ TnPlayerType EXO;

    private static final /* synthetic */ TnPlayerType[] $values() {
        TnPlayerType tnPlayerType = EXO;
        tnPlayerType = ALIYUN;
        TnPlayerType[] tnPlayerTypeArray = new TnPlayerType[]{tnPlayerType, tnPlayerType};
        return tnPlayerTypeArray;
    }

    static {
        Enum[] enumArray = new TnPlayerType("EXO", 0);
        EXO = enumArray;
        enumArray = new TnPlayerType("ALIYUN", 1);
        ALIYUN = enumArray;
        enumArray = TnPlayerType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TnPlayerType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TnPlayerType valueOf(String string2) {
        return Enum.valueOf(TnPlayerType.class, string2);
    }

    public static TnPlayerType[] values() {
        return (TnPlayerType[])$VALUES.clone();
    }
}

