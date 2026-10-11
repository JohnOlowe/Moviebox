/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ResultCollectItemWrapper$Type
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ResultCollectItemWrapper$Type[] $VALUES;
    public static final /* enum */ ResultCollectItemWrapper$Type DATA;
    public static final /* enum */ ResultCollectItemWrapper$Type FOOTER;

    private static final /* synthetic */ ResultCollectItemWrapper$Type[] $values() {
        ResultCollectItemWrapper$Type resultCollectItemWrapper$Type = DATA;
        resultCollectItemWrapper$Type = FOOTER;
        ResultCollectItemWrapper$Type[] resultCollectItemWrapper$TypeArray = new ResultCollectItemWrapper$Type[]{resultCollectItemWrapper$Type, resultCollectItemWrapper$Type};
        return resultCollectItemWrapper$TypeArray;
    }

    static {
        Enum[] enumArray = new ResultCollectItemWrapper$Type("DATA", 0);
        DATA = enumArray;
        enumArray = new ResultCollectItemWrapper$Type("FOOTER", 1);
        FOOTER = enumArray;
        enumArray = ResultCollectItemWrapper$Type.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ResultCollectItemWrapper$Type() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ResultCollectItemWrapper$Type valueOf(String string2) {
        return Enum.valueOf(ResultCollectItemWrapper$Type.class, string2);
    }

    public static ResultCollectItemWrapper$Type[] values() {
        return (ResultCollectItemWrapper$Type[])$VALUES.clone();
    }
}

