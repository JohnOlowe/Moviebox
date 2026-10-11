/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

public final class MethodType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MethodType[] $VALUES;
    public static final /* enum */ MethodType ALLOW;
    public static final /* enum */ MethodType DENY;
    public static final /* enum */ MethodType DOWNLOAD;
    public static final /* enum */ MethodType JS;
    private String value;

    private static final /* synthetic */ MethodType[] $values() {
        MethodType methodType = DENY;
        methodType = DOWNLOAD;
        methodType = JS;
        methodType = ALLOW;
        MethodType[] methodTypeArray = new MethodType[]{methodType, methodType, methodType, methodType};
        return methodTypeArray;
    }

    static {
        String string2 = "DENY";
        Enum[] enumArray = new MethodType(string2, 0, string2);
        DENY = enumArray;
        string2 = "DOWNLOAD";
        enumArray = new MethodType(string2, 1, string2);
        DOWNLOAD = enumArray;
        string2 = "JS";
        enumArray = new MethodType(string2, 2, string2);
        JS = enumArray;
        string2 = "ALLOW";
        enumArray = new MethodType(string2, 3, string2);
        ALLOW = enumArray;
        enumArray = MethodType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MethodType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MethodType valueOf(String string2) {
        return Enum.valueOf(MethodType.class, string2);
    }

    public static MethodType[] values() {
        return (MethodType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }

    public final void setValue(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.value = string2;
    }
}

