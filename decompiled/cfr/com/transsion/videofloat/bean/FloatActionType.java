/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class FloatActionType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FloatActionType[] $VALUES;
    public static final /* enum */ FloatActionType BACK;
    public static final /* enum */ FloatActionType HOME;
    public static final /* enum */ FloatActionType ICON;

    private static final /* synthetic */ FloatActionType[] $values() {
        FloatActionType floatActionType = HOME;
        floatActionType = BACK;
        floatActionType = ICON;
        FloatActionType[] floatActionTypeArray = new FloatActionType[]{floatActionType, floatActionType, floatActionType};
        return floatActionTypeArray;
    }

    static {
        Enum[] enumArray = new FloatActionType("HOME", 0);
        HOME = enumArray;
        enumArray = new FloatActionType("BACK", 1);
        BACK = enumArray;
        enumArray = new FloatActionType("ICON", 2);
        ICON = enumArray;
        enumArray = FloatActionType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FloatActionType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static FloatActionType valueOf(String string2) {
        return Enum.valueOf(FloatActionType.class, string2);
    }

    public static FloatActionType[] values() {
        return (FloatActionType[])$VALUES.clone();
    }
}

