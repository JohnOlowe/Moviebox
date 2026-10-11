/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class UGCForYouAdapter$ItemType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UGCForYouAdapter$ItemType[] $VALUES;
    public static final /* enum */ UGCForYouAdapter$ItemType UGC_GRID_ITEM;

    private static final /* synthetic */ UGCForYouAdapter$ItemType[] $values() {
        UGCForYouAdapter$ItemType uGCForYouAdapter$ItemType = UGC_GRID_ITEM;
        UGCForYouAdapter$ItemType[] uGCForYouAdapter$ItemTypeArray = new UGCForYouAdapter$ItemType[]{uGCForYouAdapter$ItemType};
        return uGCForYouAdapter$ItemTypeArray;
    }

    static {
        Enum[] enumArray = new UGCForYouAdapter$ItemType("UGC_GRID_ITEM", 0);
        UGC_GRID_ITEM = enumArray;
        enumArray = UGCForYouAdapter$ItemType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private UGCForYouAdapter$ItemType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static UGCForYouAdapter$ItemType valueOf(String string2) {
        return Enum.valueOf(UGCForYouAdapter$ItemType.class, string2);
    }

    public static UGCForYouAdapter$ItemType[] values() {
        return (UGCForYouAdapter$ItemType[])$VALUES.clone();
    }
}

