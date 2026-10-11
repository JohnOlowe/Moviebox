/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

final class UGCFilterFragment$TabType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UGCFilterFragment$TabType[] $VALUES;
    public static final /* enum */ UGCFilterFragment$TabType FOR_U;
    public static final /* enum */ UGCFilterFragment$TabType HOTTEST;
    public static final /* enum */ UGCFilterFragment$TabType LATEST;
    private final String apiValue;

    private static final /* synthetic */ UGCFilterFragment$TabType[] $values() {
        UGCFilterFragment$TabType uGCFilterFragment$TabType = FOR_U;
        uGCFilterFragment$TabType = LATEST;
        uGCFilterFragment$TabType = HOTTEST;
        UGCFilterFragment$TabType[] uGCFilterFragment$TabTypeArray = new UGCFilterFragment$TabType[]{uGCFilterFragment$TabType, uGCFilterFragment$TabType, uGCFilterFragment$TabType};
        return uGCFilterFragment$TabTypeArray;
    }

    static {
        Enum[] enumArray = new UGCFilterFragment$TabType("FOR_U", 0, "ForYou");
        FOR_U = enumArray;
        enumArray = new UGCFilterFragment$TabType("LATEST", 1, "Latest");
        LATEST = enumArray;
        enumArray = new UGCFilterFragment$TabType("HOTTEST", 2, "New");
        HOTTEST = enumArray;
        enumArray = UGCFilterFragment$TabType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private UGCFilterFragment$TabType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.apiValue = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static UGCFilterFragment$TabType valueOf(String string2) {
        return Enum.valueOf(UGCFilterFragment$TabType.class, string2);
    }

    public static UGCFilterFragment$TabType[] values() {
        return (UGCFilterFragment$TabType[])$VALUES.clone();
    }

    public final String getApiValue() {
        return this.apiValue;
    }
}

