/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class LayoutStyleEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LayoutStyleEnum[] $VALUES;
    public static final /* enum */ LayoutStyleEnum Horizontal;
    public static final /* enum */ LayoutStyleEnum Square;
    public static final /* enum */ LayoutStyleEnum Vertical;
    private final String value;

    private static final /* synthetic */ LayoutStyleEnum[] $values() {
        LayoutStyleEnum layoutStyleEnum = Vertical;
        layoutStyleEnum = Horizontal;
        layoutStyleEnum = Square;
        LayoutStyleEnum[] layoutStyleEnumArray = new LayoutStyleEnum[]{layoutStyleEnum, layoutStyleEnum, layoutStyleEnum};
        return layoutStyleEnumArray;
    }

    static {
        String string2 = "Vertical";
        Enum[] enumArray = new LayoutStyleEnum(string2, 0, string2);
        Vertical = enumArray;
        string2 = "Horizontal";
        enumArray = new LayoutStyleEnum(string2, 1, string2);
        Horizontal = enumArray;
        string2 = "Square";
        enumArray = new LayoutStyleEnum(string2, 2, string2);
        Square = enumArray;
        enumArray = LayoutStyleEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LayoutStyleEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LayoutStyleEnum valueOf(String string2) {
        return Enum.valueOf(LayoutStyleEnum.class, string2);
    }

    public static LayoutStyleEnum[] values() {
        return (LayoutStyleEnum[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

