/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PinInputDialog$PinMode
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PinInputDialog$PinMode[] $VALUES;
    public static final /* enum */ PinInputDialog$PinMode SET;
    public static final /* enum */ PinInputDialog$PinMode VERIFY;

    private static final /* synthetic */ PinInputDialog$PinMode[] $values() {
        PinInputDialog$PinMode pinInputDialog$PinMode = SET;
        pinInputDialog$PinMode = VERIFY;
        PinInputDialog$PinMode[] pinInputDialog$PinModeArray = new PinInputDialog$PinMode[]{pinInputDialog$PinMode, pinInputDialog$PinMode};
        return pinInputDialog$PinModeArray;
    }

    static {
        Enum[] enumArray = new PinInputDialog$PinMode("SET", 0);
        SET = enumArray;
        enumArray = new PinInputDialog$PinMode("VERIFY", 1);
        VERIFY = enumArray;
        enumArray = PinInputDialog$PinMode.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PinInputDialog$PinMode() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PinInputDialog$PinMode valueOf(String string2) {
        return Enum.valueOf(PinInputDialog$PinMode.class, string2);
    }

    public static PinInputDialog$PinMode[] values() {
        return (PinInputDialog$PinMode[])$VALUES.clone();
    }
}

