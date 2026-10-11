/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class EnumPayChannel
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumPayChannel[] $VALUES;
    public static final /* enum */ EnumPayChannel PAY_CHANNEL_GP;
    public static final /* enum */ EnumPayChannel PAY_CHANNEL_PAYNICORN;
    private final String values;

    private static final /* synthetic */ EnumPayChannel[] $values() {
        EnumPayChannel enumPayChannel = PAY_CHANNEL_PAYNICORN;
        enumPayChannel = PAY_CHANNEL_GP;
        EnumPayChannel[] enumPayChannelArray = new EnumPayChannel[]{enumPayChannel, enumPayChannel};
        return enumPayChannelArray;
    }

    static {
        Enum[] enumArray = new EnumPayChannel("PAY_CHANNEL_PAYNICORN", 0, "paynicorn");
        PAY_CHANNEL_PAYNICORN = enumArray;
        enumArray = new EnumPayChannel("PAY_CHANNEL_GP", 1, "gp");
        PAY_CHANNEL_GP = enumArray;
        enumArray = EnumPayChannel.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumPayChannel() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.values = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static EnumPayChannel valueOf(String string2) {
        return Enum.valueOf(EnumPayChannel.class, string2);
    }

    public static EnumPayChannel[] values() {
        return (EnumPayChannel[])$VALUES.clone();
    }

    public final String getValues() {
        return this.values;
    }
}

