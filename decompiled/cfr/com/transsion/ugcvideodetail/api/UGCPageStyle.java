/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class UGCPageStyle
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UGCPageStyle[] $VALUES;
    public static final /* enum */ UGCPageStyle UGC_PAGE_STYLE_HORIZONTAL_VIDEO;
    public static final /* enum */ UGCPageStyle UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO;
    private final String value;

    private static final /* synthetic */ UGCPageStyle[] $values() {
        UGCPageStyle uGCPageStyle = UGC_PAGE_STYLE_HORIZONTAL_VIDEO;
        uGCPageStyle = UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO;
        UGCPageStyle[] uGCPageStyleArray = new UGCPageStyle[]{uGCPageStyle, uGCPageStyle};
        return uGCPageStyleArray;
    }

    static {
        Enum[] enumArray = new UGCPageStyle("UGC_PAGE_STYLE_HORIZONTAL_VIDEO", 0, "Horizontal");
        UGC_PAGE_STYLE_HORIZONTAL_VIDEO = enumArray;
        enumArray = new UGCPageStyle("UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO", 1, "Vertical");
        UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO = enumArray;
        enumArray = UGCPageStyle.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private UGCPageStyle() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static UGCPageStyle valueOf(String string2) {
        return Enum.valueOf(UGCPageStyle.class, string2);
    }

    public static UGCPageStyle[] values() {
        return (UGCPageStyle[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

