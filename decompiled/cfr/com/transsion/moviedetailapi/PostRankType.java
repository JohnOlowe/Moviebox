/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

public final class PostRankType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PostRankType[] $VALUES;
    public static final /* enum */ PostRankType POST_RANK_TYPE_DEFAULT;
    public static final /* enum */ PostRankType POST_RANK_TYPE_HOT;
    public static final /* enum */ PostRankType POST_RANK_TYPE_NEW;
    private String value;

    private static final /* synthetic */ PostRankType[] $values() {
        PostRankType postRankType = POST_RANK_TYPE_DEFAULT;
        postRankType = POST_RANK_TYPE_HOT;
        postRankType = POST_RANK_TYPE_NEW;
        PostRankType[] postRankTypeArray = new PostRankType[]{postRankType, postRankType, postRankType};
        return postRankTypeArray;
    }

    static {
        Enum[] enumArray = new PostRankType("POST_RANK_TYPE_DEFAULT", 0, "PostRankTypeDefault");
        POST_RANK_TYPE_DEFAULT = enumArray;
        enumArray = new PostRankType("POST_RANK_TYPE_HOT", 1, "PostRankTypeHot");
        POST_RANK_TYPE_HOT = enumArray;
        enumArray = new PostRankType("POST_RANK_TYPE_NEW", 2, "PostRankTypeNew");
        POST_RANK_TYPE_NEW = enumArray;
        enumArray = PostRankType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PostRankType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PostRankType valueOf(String string2) {
        return Enum.valueOf(PostRankType.class, string2);
    }

    public static PostRankType[] values() {
        return (PostRankType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }

    public final void setValue(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.value = string2;
    }
}

