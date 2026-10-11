/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.report.athena;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class BrowseType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BrowseType[] $VALUES;
    public static final /* enum */ BrowseType CONTENT;
    public static final /* enum */ BrowseType DEFAULT;
    public static final /* enum */ BrowseType FEATURE;
    public static final /* enum */ BrowseType TAB;
    private final String type;

    private static final /* synthetic */ BrowseType[] $values() {
        BrowseType browseType = DEFAULT;
        browseType = TAB;
        browseType = CONTENT;
        browseType = FEATURE;
        BrowseType[] browseTypeArray = new BrowseType[]{browseType, browseType, browseType, browseType};
        return browseTypeArray;
    }

    static {
        Enum[] enumArray = new BrowseType("DEFAULT", 0, "browse");
        DEFAULT = enumArray;
        enumArray = new BrowseType("TAB", 1, "tab_browse");
        TAB = enumArray;
        enumArray = new BrowseType("CONTENT", 2, "content_browse");
        CONTENT = enumArray;
        enumArray = new BrowseType("FEATURE", 3, "feature_browse");
        FEATURE = enumArray;
        enumArray = BrowseType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BrowseType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.type = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BrowseType valueOf(String string2) {
        return Enum.valueOf(BrowseType.class, string2);
    }

    public static BrowseType[] values() {
        return (BrowseType[])$VALUES.clone();
    }

    public final String getType() {
        return this.type;
    }
}

