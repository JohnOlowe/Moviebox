/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class RenderSource
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RenderSource[] $VALUES;
    public static final /* enum */ RenderSource INNER;
    public static final /* enum */ RenderSource OUTER;
    private final String des;

    private static final /* synthetic */ RenderSource[] $values() {
        RenderSource renderSource = INNER;
        renderSource = OUTER;
        RenderSource[] renderSourceArray = new RenderSource[]{renderSource, renderSource};
        return renderSourceArray;
    }

    static {
        Enum[] enumArray = new RenderSource("INNER", 0, "inner");
        INNER = enumArray;
        enumArray = new RenderSource("OUTER", 1, "outer");
        OUTER = enumArray;
        enumArray = RenderSource.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RenderSource() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.des = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RenderSource valueOf(String string2) {
        return Enum.valueOf(RenderSource.class, string2);
    }

    public static RenderSource[] values() {
        return (RenderSource[])$VALUES.clone();
    }

    public final String getDes() {
        return this.des;
    }
}

