/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class LocalUiType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LocalUiType[] $VALUES;
    public static final /* enum */ LocalUiType LAND;
    public static final /* enum */ LocalUiType MIDDLE;
    public static final /* enum */ LocalUiType PORTRAIT;

    private static final /* synthetic */ LocalUiType[] $values() {
        LocalUiType localUiType = LAND;
        localUiType = PORTRAIT;
        localUiType = MIDDLE;
        LocalUiType[] localUiTypeArray = new LocalUiType[]{localUiType, localUiType, localUiType};
        return localUiTypeArray;
    }

    static {
        Enum[] enumArray = new LocalUiType("LAND", 0);
        LAND = enumArray;
        enumArray = new LocalUiType("PORTRAIT", 1);
        PORTRAIT = enumArray;
        enumArray = new LocalUiType("MIDDLE", 2);
        MIDDLE = enumArray;
        enumArray = LocalUiType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LocalUiType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LocalUiType valueOf(String string2) {
        return Enum.valueOf(LocalUiType.class, string2);
    }

    public static LocalUiType[] values() {
        return (LocalUiType[])$VALUES.clone();
    }
}

