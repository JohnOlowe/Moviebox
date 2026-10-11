/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PostAdapterFrom
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PostAdapterFrom[] $VALUES;
    public static final /* enum */ PostAdapterFrom DEFAULT;
    public static final /* enum */ PostAdapterFrom DETAIL;
    public static final /* enum */ PostAdapterFrom NEARBY;
    public static final /* enum */ PostAdapterFrom STAGGERED;

    private static final /* synthetic */ PostAdapterFrom[] $values() {
        PostAdapterFrom postAdapterFrom = NEARBY;
        postAdapterFrom = DEFAULT;
        postAdapterFrom = STAGGERED;
        postAdapterFrom = DETAIL;
        PostAdapterFrom[] postAdapterFromArray = new PostAdapterFrom[]{postAdapterFrom, postAdapterFrom, postAdapterFrom, postAdapterFrom};
        return postAdapterFromArray;
    }

    static {
        Enum[] enumArray = new PostAdapterFrom("NEARBY", 0);
        NEARBY = enumArray;
        enumArray = new PostAdapterFrom("DEFAULT", 1);
        DEFAULT = enumArray;
        enumArray = new PostAdapterFrom("STAGGERED", 2);
        STAGGERED = enumArray;
        enumArray = new PostAdapterFrom("DETAIL", 3);
        DETAIL = enumArray;
        enumArray = PostAdapterFrom.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PostAdapterFrom() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PostAdapterFrom valueOf(String string2) {
        return Enum.valueOf(PostAdapterFrom.class, string2);
    }

    public static PostAdapterFrom[] values() {
        return (PostAdapterFrom[])$VALUES.clone();
    }
}

