/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.ui.render;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class RenderScaleMode
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RenderScaleMode[] $VALUES;
    public static final /* enum */ RenderScaleMode SCREEN_SCALE_16_9;
    public static final /* enum */ RenderScaleMode SCREEN_SCALE_4_3;
    public static final /* enum */ RenderScaleMode SCREEN_SCALE_CENTER_CROP;
    public static final /* enum */ RenderScaleMode SCREEN_SCALE_DEFAULT;
    public static final /* enum */ RenderScaleMode SCREEN_SCALE_MATCH_PARENT;
    public static final /* enum */ RenderScaleMode SCREEN_SCALE_ORIGINAL;

    private static final /* synthetic */ RenderScaleMode[] $values() {
        RenderScaleMode renderScaleMode = SCREEN_SCALE_DEFAULT;
        renderScaleMode = SCREEN_SCALE_ORIGINAL;
        renderScaleMode = SCREEN_SCALE_16_9;
        renderScaleMode = SCREEN_SCALE_4_3;
        renderScaleMode = SCREEN_SCALE_MATCH_PARENT;
        renderScaleMode = SCREEN_SCALE_CENTER_CROP;
        RenderScaleMode[] renderScaleModeArray = new RenderScaleMode[]{renderScaleMode, renderScaleMode, renderScaleMode, renderScaleMode, renderScaleMode, renderScaleMode};
        return renderScaleModeArray;
    }

    static {
        Enum[] enumArray = new RenderScaleMode("SCREEN_SCALE_DEFAULT", 0);
        SCREEN_SCALE_DEFAULT = enumArray;
        enumArray = new RenderScaleMode("SCREEN_SCALE_ORIGINAL", 1);
        SCREEN_SCALE_ORIGINAL = enumArray;
        enumArray = new RenderScaleMode("SCREEN_SCALE_16_9", 2);
        SCREEN_SCALE_16_9 = enumArray;
        enumArray = new RenderScaleMode("SCREEN_SCALE_4_3", 3);
        SCREEN_SCALE_4_3 = enumArray;
        enumArray = new RenderScaleMode("SCREEN_SCALE_MATCH_PARENT", 4);
        SCREEN_SCALE_MATCH_PARENT = enumArray;
        enumArray = new RenderScaleMode("SCREEN_SCALE_CENTER_CROP", 5);
        SCREEN_SCALE_CENTER_CROP = enumArray;
        enumArray = RenderScaleMode.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RenderScaleMode() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RenderScaleMode valueOf(String string2) {
        return Enum.valueOf(RenderScaleMode.class, string2);
    }

    public static RenderScaleMode[] values() {
        return (RenderScaleMode[])$VALUES.clone();
    }
}

