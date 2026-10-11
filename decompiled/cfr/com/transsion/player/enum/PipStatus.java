/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PipStatus
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PipStatus[] $VALUES;
    public static final /* enum */ PipStatus DEFAULT;
    public static final /* enum */ PipStatus FLOAT;
    public static final /* enum */ PipStatus PIP;

    private static final /* synthetic */ PipStatus[] $values() {
        PipStatus pipStatus = DEFAULT;
        pipStatus = PIP;
        pipStatus = FLOAT;
        PipStatus[] pipStatusArray = new PipStatus[]{pipStatus, pipStatus, pipStatus};
        return pipStatusArray;
    }

    static {
        Enum[] enumArray = new PipStatus("DEFAULT", 0);
        DEFAULT = enumArray;
        enumArray = new PipStatus("PIP", 1);
        PIP = enumArray;
        enumArray = new PipStatus("FLOAT", 2);
        FLOAT = enumArray;
        enumArray = PipStatus.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PipStatus() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PipStatus valueOf(String string2) {
        return Enum.valueOf(PipStatus.class, string2);
    }

    public static PipStatus[] values() {
        return (PipStatus[])$VALUES.clone();
    }
}

