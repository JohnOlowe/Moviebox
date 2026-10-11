/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.hashtag.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class HashTagItemType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HashTagItemType[] $VALUES;
    public static final /* enum */ HashTagItemType HASHTAG_CARD;
    public static final /* enum */ HashTagItemType TAGS;

    private static final /* synthetic */ HashTagItemType[] $values() {
        HashTagItemType hashTagItemType = TAGS;
        hashTagItemType = HASHTAG_CARD;
        HashTagItemType[] hashTagItemTypeArray = new HashTagItemType[]{hashTagItemType, hashTagItemType};
        return hashTagItemTypeArray;
    }

    static {
        Enum[] enumArray = new HashTagItemType("TAGS", 0);
        TAGS = enumArray;
        enumArray = new HashTagItemType("HASHTAG_CARD", 1);
        HASHTAG_CARD = enumArray;
        enumArray = HashTagItemType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private HashTagItemType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static HashTagItemType valueOf(String string2) {
        return Enum.valueOf(HashTagItemType.class, string2);
    }

    public static HashTagItemType[] values() {
        return (HashTagItemType[])$VALUES.clone();
    }
}

