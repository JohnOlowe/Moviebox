/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.report.athena;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ClickType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClickType[] $VALUES;
    public static final /* enum */ ClickType CONTENT;
    public static final /* enum */ ClickType DEFAULT;
    public static final /* enum */ ClickType DOWNLOAD;
    public static final /* enum */ ClickType FEATURE;
    public static final /* enum */ ClickType TAB;
    private final String type;

    private static final /* synthetic */ ClickType[] $values() {
        ClickType clickType = DEFAULT;
        clickType = TAB;
        clickType = CONTENT;
        clickType = FEATURE;
        clickType = DOWNLOAD;
        ClickType[] clickTypeArray = new ClickType[]{clickType, clickType, clickType, clickType, clickType};
        return clickTypeArray;
    }

    static {
        Enum[] enumArray = new ClickType("DEFAULT", 0, "click");
        DEFAULT = enumArray;
        enumArray = new ClickType("TAB", 1, "tab_click");
        TAB = enumArray;
        enumArray = new ClickType("CONTENT", 2, "content_click");
        CONTENT = enumArray;
        enumArray = new ClickType("FEATURE", 3, "feature_click");
        FEATURE = enumArray;
        enumArray = new ClickType("DOWNLOAD", 4, "download_click");
        DOWNLOAD = enumArray;
        enumArray = ClickType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ClickType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.type = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ClickType valueOf(String string2) {
        return Enum.valueOf(ClickType.class, string2);
    }

    public static ClickType[] values() {
        return (ClickType[])$VALUES.clone();
    }

    public final String getType() {
        return this.type;
    }
}

