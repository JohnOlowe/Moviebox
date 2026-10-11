/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PostListSource
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PostListSource[] $VALUES;
    public static final /* enum */ PostListSource POSTLIST;
    public static final /* enum */ PostListSource PROFILE;
    public static final /* enum */ PostListSource ROOM;
    public static final /* enum */ PostListSource SUBJECT;

    private static final /* synthetic */ PostListSource[] $values() {
        PostListSource postListSource = SUBJECT;
        postListSource = ROOM;
        postListSource = PROFILE;
        postListSource = POSTLIST;
        PostListSource[] postListSourceArray = new PostListSource[]{postListSource, postListSource, postListSource, postListSource};
        return postListSourceArray;
    }

    static {
        Enum[] enumArray = new PostListSource("SUBJECT", 0);
        SUBJECT = enumArray;
        enumArray = new PostListSource("ROOM", 1);
        ROOM = enumArray;
        enumArray = new PostListSource("PROFILE", 2);
        PROFILE = enumArray;
        enumArray = new PostListSource("POSTLIST", 3);
        POSTLIST = enumArray;
        enumArray = PostListSource.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PostListSource() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PostListSource valueOf(String string2) {
        return Enum.valueOf(PostListSource.class, string2);
    }

    public static PostListSource[] values() {
        return (PostListSource[])$VALUES.clone();
    }
}

