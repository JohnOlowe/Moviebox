/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class OpType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OpType[] $VALUES;
    public static final /* enum */ OpType LOTTERY_DRAW;
    public static final /* enum */ OpType OP_AD;
    public static final /* enum */ OpType OP_DOWNLOAD;
    public static final /* enum */ OpType OP_INSTALL;
    public static final /* enum */ OpType OP_VIP;
    private final String value;

    private static final /* synthetic */ OpType[] $values() {
        OpType opType = OP_AD;
        opType = OP_INSTALL;
        opType = OP_VIP;
        opType = LOTTERY_DRAW;
        opType = OP_DOWNLOAD;
        OpType[] opTypeArray = new OpType[]{opType, opType, opType, opType, opType};
        return opTypeArray;
    }

    static {
        Enum[] enumArray = new OpType("OP_AD", 0, "AD");
        OP_AD = enumArray;
        enumArray = new OpType("OP_INSTALL", 1, "Install");
        OP_INSTALL = enumArray;
        enumArray = new OpType("OP_VIP", 2, "VIP");
        OP_VIP = enumArray;
        enumArray = new OpType("LOTTERY_DRAW", 3, "lottery_draw");
        LOTTERY_DRAW = enumArray;
        enumArray = new OpType("OP_DOWNLOAD", 4, "Download");
        OP_DOWNLOAD = enumArray;
        enumArray = OpType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private OpType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OpType valueOf(String string2) {
        return Enum.valueOf(OpType.class, string2);
    }

    public static OpType[] values() {
        return (OpType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }

    public String toString() {
        return this.value;
    }
}

