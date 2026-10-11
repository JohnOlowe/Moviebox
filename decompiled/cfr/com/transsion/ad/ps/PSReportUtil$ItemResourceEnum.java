/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PSReportUtil$ItemResourceEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PSReportUtil$ItemResourceEnum[] $VALUES;
    public static final /* enum */ PSReportUtil$ItemResourceEnum ITEM_RES_HI;
    public static final /* enum */ PSReportUtil$ItemResourceEnum ITEM_RES_PS;
    private final String value;

    private static final /* synthetic */ PSReportUtil$ItemResourceEnum[] $values() {
        PSReportUtil$ItemResourceEnum pSReportUtil$ItemResourceEnum = ITEM_RES_HI;
        pSReportUtil$ItemResourceEnum = ITEM_RES_PS;
        PSReportUtil$ItemResourceEnum[] pSReportUtil$ItemResourceEnumArray = new PSReportUtil$ItemResourceEnum[]{pSReportUtil$ItemResourceEnum, pSReportUtil$ItemResourceEnum};
        return pSReportUtil$ItemResourceEnumArray;
    }

    static {
        Enum[] enumArray = new PSReportUtil$ItemResourceEnum("ITEM_RES_HI", 0, "hi");
        ITEM_RES_HI = enumArray;
        enumArray = new PSReportUtil$ItemResourceEnum("ITEM_RES_PS", 1, "ps");
        ITEM_RES_PS = enumArray;
        enumArray = PSReportUtil$ItemResourceEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PSReportUtil$ItemResourceEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PSReportUtil$ItemResourceEnum valueOf(String string2) {
        return Enum.valueOf(PSReportUtil$ItemResourceEnum.class, string2);
    }

    public static PSReportUtil$ItemResourceEnum[] values() {
        return (PSReportUtil$ItemResourceEnum[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

