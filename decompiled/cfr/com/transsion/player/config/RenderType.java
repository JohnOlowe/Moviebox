/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class RenderType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RenderType[] $VALUES;
    public static final /* enum */ RenderType SURFACE_VIEW;
    public static final /* enum */ RenderType TEXTURE_VIEW;

    private static final /* synthetic */ RenderType[] $values() {
        RenderType renderType = SURFACE_VIEW;
        renderType = TEXTURE_VIEW;
        RenderType[] renderTypeArray = new RenderType[]{renderType, renderType};
        return renderTypeArray;
    }

    static {
        Enum[] enumArray = new RenderType("SURFACE_VIEW", 0);
        SURFACE_VIEW = enumArray;
        enumArray = new RenderType("TEXTURE_VIEW", 1);
        TEXTURE_VIEW = enumArray;
        enumArray = RenderType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RenderType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RenderType valueOf(String string2) {
        return Enum.valueOf(RenderType.class, string2);
    }

    public static RenderType[] values() {
        return (RenderType[])$VALUES.clone();
    }
}

