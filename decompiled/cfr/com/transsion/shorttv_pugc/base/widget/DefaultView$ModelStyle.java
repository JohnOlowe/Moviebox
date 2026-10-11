/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class DefaultView$ModelStyle
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DefaultView$ModelStyle[] $VALUES;
    public static final /* enum */ DefaultView$ModelStyle MODEL_STYLE_NIGHT;
    public static final /* enum */ DefaultView$ModelStyle MODEL_STYLE_WHITE;

    private static final /* synthetic */ DefaultView$ModelStyle[] $values() {
        DefaultView$ModelStyle defaultView$ModelStyle = MODEL_STYLE_NIGHT;
        defaultView$ModelStyle = MODEL_STYLE_WHITE;
        DefaultView$ModelStyle[] defaultView$ModelStyleArray = new DefaultView$ModelStyle[]{defaultView$ModelStyle, defaultView$ModelStyle};
        return defaultView$ModelStyleArray;
    }

    static {
        Enum[] enumArray = new DefaultView$ModelStyle("MODEL_STYLE_NIGHT", 0);
        MODEL_STYLE_NIGHT = enumArray;
        enumArray = new DefaultView$ModelStyle("MODEL_STYLE_WHITE", 1);
        MODEL_STYLE_WHITE = enumArray;
        enumArray = DefaultView$ModelStyle.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DefaultView$ModelStyle() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DefaultView$ModelStyle valueOf(String string2) {
        return Enum.valueOf(DefaultView$ModelStyle.class, string2);
    }

    public static DefaultView$ModelStyle[] values() {
        return (DefaultView$ModelStyle[])$VALUES.clone();
    }
}

