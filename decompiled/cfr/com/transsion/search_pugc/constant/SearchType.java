/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class SearchType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SearchType[] $VALUES;
    public static final /* enum */ SearchType HASH_TAG;
    public static final /* enum */ SearchType UGC_COLLECTION;
    public static final /* enum */ SearchType UGC_VIDEO;
    public static final /* enum */ SearchType UNKNOW;
    public static final /* enum */ SearchType VERTICAL_RANK;
    public static final /* enum */ SearchType VERTICAL_RANK_TYPE2;

    private static final /* synthetic */ SearchType[] $values() {
        SearchType searchType = UGC_COLLECTION;
        searchType = VERTICAL_RANK;
        searchType = VERTICAL_RANK_TYPE2;
        searchType = HASH_TAG;
        searchType = UGC_VIDEO;
        searchType = UNKNOW;
        SearchType[] searchTypeArray = new SearchType[]{searchType, searchType, searchType, searchType, searchType, searchType};
        return searchTypeArray;
    }

    static {
        Enum[] enumArray = new SearchType("UGC_COLLECTION", 0);
        UGC_COLLECTION = enumArray;
        enumArray = new SearchType("VERTICAL_RANK", 1);
        VERTICAL_RANK = enumArray;
        enumArray = new SearchType("VERTICAL_RANK_TYPE2", 2);
        VERTICAL_RANK_TYPE2 = enumArray;
        enumArray = new SearchType("HASH_TAG", 3);
        HASH_TAG = enumArray;
        enumArray = new SearchType("UGC_VIDEO", 4);
        UGC_VIDEO = enumArray;
        enumArray = new SearchType("UNKNOW", 5);
        UNKNOW = enumArray;
        enumArray = SearchType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SearchType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SearchType valueOf(String string2) {
        return Enum.valueOf(SearchType.class, string2);
    }

    public static SearchType[] values() {
        return (SearchType[])$VALUES.clone();
    }
}

