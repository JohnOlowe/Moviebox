/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PSAdTypeEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PSAdTypeEnum[] $VALUES;
    public static final /* enum */ PSAdTypeEnum PS_AD_TYPE_USER_ACQUISITION_0;
    public static final /* enum */ PSAdTypeEnum PS_AD_TYPE_USER_RETENTION_1;
    private final int value;

    private static final /* synthetic */ PSAdTypeEnum[] $values() {
        PSAdTypeEnum pSAdTypeEnum = PS_AD_TYPE_USER_ACQUISITION_0;
        pSAdTypeEnum = PS_AD_TYPE_USER_RETENTION_1;
        PSAdTypeEnum[] pSAdTypeEnumArray = new PSAdTypeEnum[]{pSAdTypeEnum, pSAdTypeEnum};
        return pSAdTypeEnumArray;
    }

    static {
        Enum[] enumArray = new PSAdTypeEnum("PS_AD_TYPE_USER_ACQUISITION_0", 0, 0);
        PS_AD_TYPE_USER_ACQUISITION_0 = enumArray;
        int n8 = 1;
        enumArray = new PSAdTypeEnum("PS_AD_TYPE_USER_RETENTION_1", n8, n8);
        PS_AD_TYPE_USER_RETENTION_1 = enumArray;
        enumArray = PSAdTypeEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PSAdTypeEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PSAdTypeEnum valueOf(String string2) {
        return Enum.valueOf(PSAdTypeEnum.class, string2);
    }

    public static PSAdTypeEnum[] values() {
        return (PSAdTypeEnum[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

