/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class CacheType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CacheType[] $VALUES;
    public static final /* enum */ CacheType ALL;
    public static final /* enum */ CacheType PAGE;
    private final String des;

    private static final /* synthetic */ CacheType[] $values() {
        CacheType cacheType = PAGE;
        cacheType = ALL;
        CacheType[] cacheTypeArray = new CacheType[]{cacheType, cacheType};
        return cacheTypeArray;
    }

    static {
        Enum[] enumArray = new CacheType("PAGE", 0, "page");
        PAGE = enumArray;
        enumArray = new CacheType("ALL", 1, "all");
        ALL = enumArray;
        enumArray = CacheType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private CacheType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.des = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CacheType valueOf(String string2) {
        return Enum.valueOf(CacheType.class, string2);
    }

    public static CacheType[] values() {
        return (CacheType[])$VALUES.clone();
    }

    public final String getDes() {
        return this.des;
    }
}

