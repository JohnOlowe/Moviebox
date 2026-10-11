/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ScaleMode
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ScaleMode[] $VALUES;
    public static final /* enum */ ScaleMode SCALE_ASPECT_FILL;
    public static final /* enum */ ScaleMode SCALE_ASPECT_FIT;
    public static final /* enum */ ScaleMode SCALE_TO_FILL;
    private final int value;

    private static final /* synthetic */ ScaleMode[] $values() {
        ScaleMode scaleMode = SCALE_ASPECT_FIT;
        scaleMode = SCALE_ASPECT_FILL;
        scaleMode = SCALE_TO_FILL;
        ScaleMode[] scaleModeArray = new ScaleMode[]{scaleMode, scaleMode, scaleMode};
        return scaleModeArray;
    }

    static {
        Enum[] enumArray = new ScaleMode("SCALE_ASPECT_FIT", 0, 0);
        SCALE_ASPECT_FIT = enumArray;
        int n8 = 1;
        enumArray = new ScaleMode("SCALE_ASPECT_FILL", n8, n8);
        SCALE_ASPECT_FILL = enumArray;
        n8 = 2;
        enumArray = new ScaleMode("SCALE_TO_FILL", n8, n8);
        SCALE_TO_FILL = enumArray;
        enumArray = ScaleMode.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ScaleMode() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ScaleMode valueOf(String string2) {
        return Enum.valueOf(ScaleMode.class, string2);
    }

    public static ScaleMode[] values() {
        return (ScaleMode[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

