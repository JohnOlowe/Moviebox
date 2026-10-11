/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetailapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class CommentTopicType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CommentTopicType[] $VALUES;
    public static final /* enum */ CommentTopicType POST;
    public static final /* enum */ CommentTopicType UGC_VIDEO;
    private final String value;

    private static final /* synthetic */ CommentTopicType[] $values() {
        CommentTopicType commentTopicType = POST;
        commentTopicType = UGC_VIDEO;
        CommentTopicType[] commentTopicTypeArray = new CommentTopicType[]{commentTopicType, commentTopicType};
        return commentTopicTypeArray;
    }

    static {
        String string2 = "POST";
        Enum[] enumArray = new CommentTopicType(string2, 0, string2);
        POST = enumArray;
        string2 = "UGC_VIDEO";
        enumArray = new CommentTopicType(string2, 1, string2);
        UGC_VIDEO = enumArray;
        enumArray = CommentTopicType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private CommentTopicType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CommentTopicType valueOf(String string2) {
        return Enum.valueOf(CommentTopicType.class, string2);
    }

    public static CommentTopicType[] values() {
        return (CommentTopicType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

