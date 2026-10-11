/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.share.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PostType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PostType[] $VALUES;
    public static final /* enum */ PostType GROUP_TYPE;
    public static final /* enum */ PostType LIVE_TYPE;
    public static final /* enum */ PostType POST_TYPE;
    public static final /* enum */ PostType SHORT_TV_TYPE;
    public static final /* enum */ PostType STAFF_TYPE;
    public static final /* enum */ PostType SUBJECT_TYPE;
    public static final /* enum */ PostType UGC_SHORT_TV;
    public static final /* enum */ PostType UGC_VIDEO;
    public static final /* enum */ PostType UNKNOWN_TYPE;
    private final String value;

    private static final /* synthetic */ PostType[] $values() {
        PostType postType = UNKNOWN_TYPE;
        postType = SUBJECT_TYPE;
        postType = GROUP_TYPE;
        postType = POST_TYPE;
        postType = STAFF_TYPE;
        postType = SHORT_TV_TYPE;
        postType = LIVE_TYPE;
        postType = UGC_VIDEO;
        postType = UGC_SHORT_TV;
        PostType[] postTypeArray = new PostType[]{postType, postType, postType, postType, postType, postType, postType, postType, postType};
        return postTypeArray;
    }

    static {
        Enum[] enumArray = new PostType("UNKNOWN_TYPE", 0, "UnknownType");
        UNKNOWN_TYPE = enumArray;
        enumArray = new PostType("SUBJECT_TYPE", 1, "SubjectType");
        SUBJECT_TYPE = enumArray;
        enumArray = new PostType("GROUP_TYPE", 2, "GroupType");
        GROUP_TYPE = enumArray;
        enumArray = new PostType("POST_TYPE", 3, "PostType");
        POST_TYPE = enumArray;
        enumArray = new PostType("STAFF_TYPE", 4, "StaffType");
        STAFF_TYPE = enumArray;
        enumArray = new PostType("SHORT_TV_TYPE", 5, "ShortTVType");
        SHORT_TV_TYPE = enumArray;
        enumArray = new PostType("LIVE_TYPE", 6, "Live");
        LIVE_TYPE = enumArray;
        enumArray = new PostType("UGC_VIDEO", 7, "UGCVideo");
        UGC_VIDEO = enumArray;
        enumArray = new PostType("UGC_SHORT_TV", 8, "UGCShortTV");
        UGC_SHORT_TV = enumArray;
        enumArray = PostType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PostType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PostType valueOf(String string2) {
        return Enum.valueOf(PostType.class, string2);
    }

    public static PostType[] values() {
        return (PostType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

