/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class LayoutType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LayoutType[] $VALUES;
    public static final /* enum */ LayoutType ALL_EP_BTN;
    public static final /* enum */ LayoutType DONE_LAYOUT;
    public static final /* enum */ LayoutType FOR_YOU;
    public static final /* enum */ LayoutType NO_DONE_LAYOUT;

    private static final /* synthetic */ LayoutType[] $values() {
        LayoutType layoutType = NO_DONE_LAYOUT;
        layoutType = DONE_LAYOUT;
        layoutType = ALL_EP_BTN;
        layoutType = FOR_YOU;
        LayoutType[] layoutTypeArray = new LayoutType[]{layoutType, layoutType, layoutType, layoutType};
        return layoutTypeArray;
    }

    static {
        Enum[] enumArray = new LayoutType("NO_DONE_LAYOUT", 0);
        NO_DONE_LAYOUT = enumArray;
        enumArray = new LayoutType("DONE_LAYOUT", 1);
        DONE_LAYOUT = enumArray;
        enumArray = new LayoutType("ALL_EP_BTN", 2);
        ALL_EP_BTN = enumArray;
        enumArray = new LayoutType("FOR_YOU", 3);
        FOR_YOU = enumArray;
        enumArray = LayoutType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LayoutType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LayoutType valueOf(String string2) {
        return Enum.valueOf(LayoutType.class, string2);
    }

    public static LayoutType[] values() {
        return (LayoutType[])$VALUES.clone();
    }
}

