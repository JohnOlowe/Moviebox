/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class SubjectType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SubjectType[] $VALUES;
    public static final /* enum */ SubjectType AUDIO;
    public static final /* enum */ SubjectType EDUCATION;
    public static final /* enum */ SubjectType MOVIE;
    public static final /* enum */ SubjectType MUSIC;
    public static final /* enum */ SubjectType OUTSIDE_FILE;
    public static final /* enum */ SubjectType SHORT_TV;
    public static final /* enum */ SubjectType SPORT;
    public static final /* enum */ SubjectType TV;
    public static final /* enum */ SubjectType VSHOW;
    private final int value;

    private static final /* synthetic */ SubjectType[] $values() {
        SubjectType subjectType = OUTSIDE_FILE;
        subjectType = MOVIE;
        subjectType = TV;
        subjectType = VSHOW;
        subjectType = AUDIO;
        subjectType = EDUCATION;
        subjectType = MUSIC;
        subjectType = SHORT_TV;
        subjectType = SPORT;
        SubjectType[] subjectTypeArray = new SubjectType[]{subjectType, subjectType, subjectType, subjectType, subjectType, subjectType, subjectType, subjectType, subjectType};
        return subjectTypeArray;
    }

    static {
        Enum[] enumArray = new SubjectType("OUTSIDE_FILE", 0, -123);
        OUTSIDE_FILE = enumArray;
        int n8 = 1;
        enumArray = new SubjectType("MOVIE", n8, n8);
        MOVIE = enumArray;
        n8 = 2;
        enumArray = new SubjectType("TV", n8, n8);
        TV = enumArray;
        n8 = 3;
        enumArray = new SubjectType("VSHOW", n8, n8);
        VSHOW = enumArray;
        n8 = 4;
        enumArray = new SubjectType("AUDIO", n8, n8);
        AUDIO = enumArray;
        n8 = 5;
        enumArray = new SubjectType("EDUCATION", n8, n8);
        EDUCATION = enumArray;
        n8 = 6;
        enumArray = new SubjectType("MUSIC", n8, n8);
        MUSIC = enumArray;
        n8 = 7;
        enumArray = new SubjectType("SHORT_TV", n8, n8);
        SHORT_TV = enumArray;
        enumArray = new SubjectType("SPORT", 8, 9);
        SPORT = enumArray;
        enumArray = SubjectType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SubjectType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SubjectType valueOf(String string2) {
        return Enum.valueOf(SubjectType.class, string2);
    }

    public static SubjectType[] values() {
        return (SubjectType[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

