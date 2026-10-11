/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ResultType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ResultType[] $VALUES;
    public static final /* enum */ ResultType GROUP;
    public static final /* enum */ ResultType MORE;
    public static final /* enum */ ResultType STAFF;
    public static final /* enum */ ResultType SUBJECT;
    public static final /* enum */ ResultType TITLE;
    public static final /* enum */ ResultType VERTICAL_RANK;

    private static final /* synthetic */ ResultType[] $values() {
        ResultType resultType = SUBJECT;
        resultType = STAFF;
        resultType = GROUP;
        resultType = VERTICAL_RANK;
        resultType = TITLE;
        resultType = MORE;
        ResultType[] resultTypeArray = new ResultType[]{resultType, resultType, resultType, resultType, resultType, resultType};
        return resultTypeArray;
    }

    static {
        Enum[] enumArray = new ResultType("SUBJECT", 0);
        SUBJECT = enumArray;
        enumArray = new ResultType("STAFF", 1);
        STAFF = enumArray;
        enumArray = new ResultType("GROUP", 2);
        GROUP = enumArray;
        enumArray = new ResultType("VERTICAL_RANK", 3);
        VERTICAL_RANK = enumArray;
        enumArray = new ResultType("TITLE", 4);
        TITLE = enumArray;
        enumArray = new ResultType("MORE", 5);
        MORE = enumArray;
        enumArray = ResultType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ResultType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ResultType valueOf(String string2) {
        return Enum.valueOf(ResultType.class, string2);
    }

    public static ResultType[] values() {
        return (ResultType[])$VALUES.clone();
    }
}

