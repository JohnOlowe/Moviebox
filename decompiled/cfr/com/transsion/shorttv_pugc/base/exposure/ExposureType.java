/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.exposure;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ExposureType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExposureType[] $VALUES;
    public static final /* enum */ ExposureType NEST_HORIZONTAL;
    public static final /* enum */ ExposureType VERTICAL_FEED;

    private static final /* synthetic */ ExposureType[] $values() {
        ExposureType exposureType = VERTICAL_FEED;
        exposureType = NEST_HORIZONTAL;
        ExposureType[] exposureTypeArray = new ExposureType[]{exposureType, exposureType};
        return exposureTypeArray;
    }

    static {
        Enum[] enumArray = new ExposureType("VERTICAL_FEED", 0);
        VERTICAL_FEED = enumArray;
        enumArray = new ExposureType("NEST_HORIZONTAL", 1);
        NEST_HORIZONTAL = enumArray;
        enumArray = ExposureType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ExposureType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ExposureType valueOf(String string2) {
        return Enum.valueOf(ExposureType.class, string2);
    }

    public static ExposureType[] values() {
        return (ExposureType[])$VALUES.clone();
    }
}

