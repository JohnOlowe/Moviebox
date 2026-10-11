/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ProfileSubSource
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProfileSubSource[] $VALUES;
    public static final /* enum */ ProfileSubSource COMMENTS;
    public static final /* enum */ ProfileSubSource LIKES;
    public static final /* enum */ ProfileSubSource POSTS;
    private final String value;

    private static final /* synthetic */ ProfileSubSource[] $values() {
        ProfileSubSource profileSubSource = POSTS;
        profileSubSource = LIKES;
        profileSubSource = COMMENTS;
        ProfileSubSource[] profileSubSourceArray = new ProfileSubSource[]{profileSubSource, profileSubSource, profileSubSource};
        return profileSubSourceArray;
    }

    static {
        Enum[] enumArray = new ProfileSubSource("POSTS", 0, "profile_posts");
        POSTS = enumArray;
        enumArray = new ProfileSubSource("LIKES", 1, "profile_likes");
        LIKES = enumArray;
        enumArray = new ProfileSubSource("COMMENTS", 2, "subject_detail_comments");
        COMMENTS = enumArray;
        enumArray = ProfileSubSource.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ProfileSubSource() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ProfileSubSource valueOf(String string2) {
        return Enum.valueOf(ProfileSubSource.class, string2);
    }

    public static ProfileSubSource[] values() {
        return (ProfileSubSource[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

