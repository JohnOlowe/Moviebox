/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperadapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class H5AdStateEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ H5AdStateEnum[] $VALUES;
    public static final /* enum */ H5AdStateEnum MB_H5_AD_STATE_ON_FAIL;
    public static final /* enum */ H5AdStateEnum MB_H5_AD_STATE_ON_REWARDED;
    private final String value;

    private static final /* synthetic */ H5AdStateEnum[] $values() {
        H5AdStateEnum h5AdStateEnum = MB_H5_AD_STATE_ON_FAIL;
        h5AdStateEnum = MB_H5_AD_STATE_ON_REWARDED;
        H5AdStateEnum[] h5AdStateEnumArray = new H5AdStateEnum[]{h5AdStateEnum, h5AdStateEnum};
        return h5AdStateEnumArray;
    }

    static {
        Enum[] enumArray = new H5AdStateEnum("MB_H5_AD_STATE_ON_FAIL", 0, "fail");
        MB_H5_AD_STATE_ON_FAIL = enumArray;
        enumArray = new H5AdStateEnum("MB_H5_AD_STATE_ON_REWARDED", 1, "rewarded");
        MB_H5_AD_STATE_ON_REWARDED = enumArray;
        enumArray = H5AdStateEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private H5AdStateEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static H5AdStateEnum valueOf(String string2) {
        return Enum.valueOf(H5AdStateEnum.class, string2);
    }

    public static H5AdStateEnum[] values() {
        return (H5AdStateEnum[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

