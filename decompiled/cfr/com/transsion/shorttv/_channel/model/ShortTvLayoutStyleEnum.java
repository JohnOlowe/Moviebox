/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ShortTvLayoutStyleEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShortTvLayoutStyleEnum[] $VALUES;
    public static final /* enum */ ShortTvLayoutStyleEnum Horizontal;
    public static final /* enum */ ShortTvLayoutStyleEnum Square;
    public static final /* enum */ ShortTvLayoutStyleEnum Vertical;
    private final String value;

    private static final /* synthetic */ ShortTvLayoutStyleEnum[] $values() {
        ShortTvLayoutStyleEnum shortTvLayoutStyleEnum = Vertical;
        shortTvLayoutStyleEnum = Horizontal;
        shortTvLayoutStyleEnum = Square;
        ShortTvLayoutStyleEnum[] shortTvLayoutStyleEnumArray = new ShortTvLayoutStyleEnum[]{shortTvLayoutStyleEnum, shortTvLayoutStyleEnum, shortTvLayoutStyleEnum};
        return shortTvLayoutStyleEnumArray;
    }

    static {
        String string2 = "Vertical";
        Enum[] enumArray = new ShortTvLayoutStyleEnum(string2, 0, string2);
        Vertical = enumArray;
        string2 = "Horizontal";
        enumArray = new ShortTvLayoutStyleEnum(string2, 1, string2);
        Horizontal = enumArray;
        string2 = "Square";
        enumArray = new ShortTvLayoutStyleEnum(string2, 2, string2);
        Square = enumArray;
        enumArray = ShortTvLayoutStyleEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ShortTvLayoutStyleEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ShortTvLayoutStyleEnum valueOf(String string2) {
        return Enum.valueOf(ShortTvLayoutStyleEnum.class, string2);
    }

    public static ShortTvLayoutStyleEnum[] values() {
        return (ShortTvLayoutStyleEnum[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

