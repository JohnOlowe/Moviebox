/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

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
    public static final /* enum */ SubjectType SHORT_TV;
    public static final /* enum */ SubjectType TV;
    public static final /* enum */ SubjectType VSHOW;
    private final int value;

    private static final /* synthetic */ SubjectType[] $values() {
        SubjectType subjectType = MOVIE;
        subjectType = TV;
        subjectType = VSHOW;
        subjectType = AUDIO;
        subjectType = EDUCATION;
        subjectType = MUSIC;
        subjectType = SHORT_TV;
        SubjectType[] subjectTypeArray = new SubjectType[]{subjectType, subjectType, subjectType, subjectType, subjectType, subjectType, subjectType};
        return subjectTypeArray;
    }

    static {
        int n8 = 1;
        Enum[] enumArray = new SubjectType("MOVIE", 0, n8);
        MOVIE = enumArray;
        int n9 = 2;
        enumArray = new SubjectType("TV", n8, n9);
        TV = enumArray;
        n8 = 3;
        enumArray = new SubjectType("VSHOW", n9, n8);
        VSHOW = enumArray;
        n9 = 4;
        enumArray = new SubjectType("AUDIO", n8, n9);
        AUDIO = enumArray;
        n8 = 5;
        enumArray = new SubjectType("EDUCATION", n9, n8);
        EDUCATION = enumArray;
        n9 = 6;
        enumArray = new SubjectType("MUSIC", n8, n9);
        MUSIC = enumArray;
        enumArray = new SubjectType("SHORT_TV", n9, 7);
        SHORT_TV = enumArray;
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

