/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class LocalVideoUiType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LocalVideoUiType[] $VALUES;
    public static final /* enum */ LocalVideoUiType LAND;
    public static final /* enum */ LocalVideoUiType MIDDLE;
    public static final /* enum */ LocalVideoUiType PORTRAIT;

    private static final /* synthetic */ LocalVideoUiType[] $values() {
        LocalVideoUiType localVideoUiType = LAND;
        localVideoUiType = PORTRAIT;
        localVideoUiType = MIDDLE;
        LocalVideoUiType[] localVideoUiTypeArray = new LocalVideoUiType[]{localVideoUiType, localVideoUiType, localVideoUiType};
        return localVideoUiTypeArray;
    }

    static {
        Enum[] enumArray = new LocalVideoUiType("LAND", 0);
        LAND = enumArray;
        enumArray = new LocalVideoUiType("PORTRAIT", 1);
        PORTRAIT = enumArray;
        enumArray = new LocalVideoUiType("MIDDLE", 2);
        MIDDLE = enumArray;
        enumArray = LocalVideoUiType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LocalVideoUiType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LocalVideoUiType valueOf(String string2) {
        return Enum.valueOf(LocalVideoUiType.class, string2);
    }

    public static LocalVideoUiType[] values() {
        return (LocalVideoUiType[])$VALUES.clone();
    }
}

