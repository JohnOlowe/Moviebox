/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class LikeListActionEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LikeListActionEnum[] $VALUES;
    public static final /* enum */ LikeListActionEnum ADD;
    public static final /* enum */ LikeListActionEnum REMOVE;
    private final int value;

    private static final /* synthetic */ LikeListActionEnum[] $values() {
        LikeListActionEnum likeListActionEnum = REMOVE;
        likeListActionEnum = ADD;
        LikeListActionEnum[] likeListActionEnumArray = new LikeListActionEnum[]{likeListActionEnum, likeListActionEnum};
        return likeListActionEnumArray;
    }

    static {
        Enum[] enumArray = new LikeListActionEnum("REMOVE", 0, 0);
        REMOVE = enumArray;
        int n8 = 1;
        enumArray = new LikeListActionEnum("ADD", n8, n8);
        ADD = enumArray;
        enumArray = LikeListActionEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LikeListActionEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LikeListActionEnum valueOf(String string2) {
        return Enum.valueOf(LikeListActionEnum.class, string2);
    }

    public static LikeListActionEnum[] values() {
        return (LikeListActionEnum[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

