/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class FloatPlayType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FloatPlayType[] $VALUES;
    public static final /* enum */ FloatPlayType LOCAL;
    public static final /* enum */ FloatPlayType SHORT_TV;
    public static final /* enum */ FloatPlayType STREAM;
    public static final /* enum */ FloatPlayType TRAILER;

    private static final /* synthetic */ FloatPlayType[] $values() {
        FloatPlayType floatPlayType = SHORT_TV;
        floatPlayType = STREAM;
        floatPlayType = LOCAL;
        floatPlayType = TRAILER;
        FloatPlayType[] floatPlayTypeArray = new FloatPlayType[]{floatPlayType, floatPlayType, floatPlayType, floatPlayType};
        return floatPlayTypeArray;
    }

    static {
        Enum[] enumArray = new FloatPlayType("SHORT_TV", 0);
        SHORT_TV = enumArray;
        enumArray = new FloatPlayType("STREAM", 1);
        STREAM = enumArray;
        enumArray = new FloatPlayType("LOCAL", 2);
        LOCAL = enumArray;
        enumArray = new FloatPlayType("TRAILER", 3);
        TRAILER = enumArray;
        enumArray = FloatPlayType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FloatPlayType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static FloatPlayType valueOf(String string2) {
        return Enum.valueOf(FloatPlayType.class, string2);
    }

    public static FloatPlayType[] values() {
        return (FloatPlayType[])$VALUES.clone();
    }
}

