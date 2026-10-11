/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ScrollDetectFrameLayout$ScrollDirection
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ScrollDetectFrameLayout$ScrollDirection[] $VALUES;
    public static final /* enum */ ScrollDetectFrameLayout$ScrollDirection DOWN;
    public static final /* enum */ ScrollDetectFrameLayout$ScrollDirection UP;

    private static final /* synthetic */ ScrollDetectFrameLayout$ScrollDirection[] $values() {
        ScrollDetectFrameLayout$ScrollDirection scrollDetectFrameLayout$ScrollDirection = UP;
        scrollDetectFrameLayout$ScrollDirection = DOWN;
        ScrollDetectFrameLayout$ScrollDirection[] scrollDetectFrameLayout$ScrollDirectionArray = new ScrollDetectFrameLayout$ScrollDirection[]{scrollDetectFrameLayout$ScrollDirection, scrollDetectFrameLayout$ScrollDirection};
        return scrollDetectFrameLayout$ScrollDirectionArray;
    }

    static {
        Enum[] enumArray = new ScrollDetectFrameLayout$ScrollDirection("UP", 0);
        UP = enumArray;
        enumArray = new ScrollDetectFrameLayout$ScrollDirection("DOWN", 1);
        DOWN = enumArray;
        enumArray = ScrollDetectFrameLayout$ScrollDirection.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ScrollDetectFrameLayout$ScrollDirection() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ScrollDetectFrameLayout$ScrollDirection valueOf(String string2) {
        return Enum.valueOf(ScrollDetectFrameLayout$ScrollDirection.class, string2);
    }

    public static ScrollDetectFrameLayout$ScrollDirection[] values() {
        return (ScrollDetectFrameLayout$ScrollDirection[])$VALUES.clone();
    }
}

