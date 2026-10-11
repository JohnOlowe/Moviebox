/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class SubjectLayoutStyle
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SubjectLayoutStyle[] $VALUES;
    public static final /* enum */ SubjectLayoutStyle Horizontal;
    public static final /* enum */ SubjectLayoutStyle Square;
    public static final /* enum */ SubjectLayoutStyle Vertical;
    private final String value;

    private static final /* synthetic */ SubjectLayoutStyle[] $values() {
        SubjectLayoutStyle subjectLayoutStyle = Vertical;
        subjectLayoutStyle = Horizontal;
        subjectLayoutStyle = Square;
        SubjectLayoutStyle[] subjectLayoutStyleArray = new SubjectLayoutStyle[]{subjectLayoutStyle, subjectLayoutStyle, subjectLayoutStyle};
        return subjectLayoutStyleArray;
    }

    static {
        String string2 = "Vertical";
        Enum[] enumArray = new SubjectLayoutStyle(string2, 0, string2);
        Vertical = enumArray;
        string2 = "Horizontal";
        enumArray = new SubjectLayoutStyle(string2, 1, string2);
        Horizontal = enumArray;
        string2 = "Square";
        enumArray = new SubjectLayoutStyle(string2, 2, string2);
        Square = enumArray;
        enumArray = SubjectLayoutStyle.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SubjectLayoutStyle() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SubjectLayoutStyle valueOf(String string2) {
        return Enum.valueOf(SubjectLayoutStyle.class, string2);
    }

    public static SubjectLayoutStyle[] values() {
        return (SubjectLayoutStyle[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

