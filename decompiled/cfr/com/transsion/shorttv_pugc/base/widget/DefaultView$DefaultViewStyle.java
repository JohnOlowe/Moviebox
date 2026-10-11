/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class DefaultView$DefaultViewStyle
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DefaultView$DefaultViewStyle[] $VALUES;
    public static final /* enum */ DefaultView$DefaultViewStyle STYLE_ALL;
    public static final /* enum */ DefaultView$DefaultViewStyle STYLE_DES;
    public static final /* enum */ DefaultView$DefaultViewStyle STYLE_DESC14SP_TIP;
    public static final /* enum */ DefaultView$DefaultViewStyle STYLE_DESC_TIP;
    public static final /* enum */ DefaultView$DefaultViewStyle STYLE_DES_BTN;
    public static final /* enum */ DefaultView$DefaultViewStyle STYLE_IMAGE_DES;
    public static final /* enum */ DefaultView$DefaultViewStyle STYLE_IMAGE_DESC_BTN;
    public static final /* enum */ DefaultView$DefaultViewStyle STYLE_IMAGE_DESC_TIP;
    public static final /* enum */ DefaultView$DefaultViewStyle STYLE_NO_BTN;
    public static final /* enum */ DefaultView$DefaultViewStyle STYLE_NO_IMAGE;
    public static final /* enum */ DefaultView$DefaultViewStyle STYLE_TIP;
    public static final /* enum */ DefaultView$DefaultViewStyle STYLE_TITLE_DESC_TIP;

    private static final /* synthetic */ DefaultView$DefaultViewStyle[] $values() {
        DefaultView$DefaultViewStyle defaultView$DefaultViewStyle = STYLE_ALL;
        defaultView$DefaultViewStyle = STYLE_NO_BTN;
        defaultView$DefaultViewStyle = STYLE_IMAGE_DESC_TIP;
        defaultView$DefaultViewStyle = STYLE_IMAGE_DESC_BTN;
        defaultView$DefaultViewStyle = STYLE_NO_IMAGE;
        defaultView$DefaultViewStyle = STYLE_TITLE_DESC_TIP;
        defaultView$DefaultViewStyle = STYLE_DESC_TIP;
        defaultView$DefaultViewStyle = STYLE_DESC14SP_TIP;
        defaultView$DefaultViewStyle = STYLE_TIP;
        defaultView$DefaultViewStyle = STYLE_IMAGE_DES;
        defaultView$DefaultViewStyle = STYLE_DES;
        defaultView$DefaultViewStyle = STYLE_DES_BTN;
        DefaultView$DefaultViewStyle[] defaultView$DefaultViewStyleArray = new DefaultView$DefaultViewStyle[]{defaultView$DefaultViewStyle, defaultView$DefaultViewStyle, defaultView$DefaultViewStyle, defaultView$DefaultViewStyle, defaultView$DefaultViewStyle, defaultView$DefaultViewStyle, defaultView$DefaultViewStyle, defaultView$DefaultViewStyle, defaultView$DefaultViewStyle, defaultView$DefaultViewStyle, defaultView$DefaultViewStyle, defaultView$DefaultViewStyle};
        return defaultView$DefaultViewStyleArray;
    }

    static {
        Enum[] enumArray = new DefaultView$DefaultViewStyle("STYLE_ALL", 0);
        STYLE_ALL = enumArray;
        enumArray = new DefaultView$DefaultViewStyle("STYLE_NO_BTN", 1);
        STYLE_NO_BTN = enumArray;
        enumArray = new DefaultView$DefaultViewStyle("STYLE_IMAGE_DESC_TIP", 2);
        STYLE_IMAGE_DESC_TIP = enumArray;
        enumArray = new DefaultView$DefaultViewStyle("STYLE_IMAGE_DESC_BTN", 3);
        STYLE_IMAGE_DESC_BTN = enumArray;
        enumArray = new DefaultView$DefaultViewStyle("STYLE_NO_IMAGE", 4);
        STYLE_NO_IMAGE = enumArray;
        enumArray = new DefaultView$DefaultViewStyle("STYLE_TITLE_DESC_TIP", 5);
        STYLE_TITLE_DESC_TIP = enumArray;
        enumArray = new DefaultView$DefaultViewStyle("STYLE_DESC_TIP", 6);
        STYLE_DESC_TIP = enumArray;
        enumArray = new DefaultView$DefaultViewStyle("STYLE_DESC14SP_TIP", 7);
        STYLE_DESC14SP_TIP = enumArray;
        enumArray = new DefaultView$DefaultViewStyle("STYLE_TIP", 8);
        STYLE_TIP = enumArray;
        enumArray = new DefaultView$DefaultViewStyle("STYLE_IMAGE_DES", 9);
        STYLE_IMAGE_DES = enumArray;
        enumArray = new DefaultView$DefaultViewStyle("STYLE_DES", 10);
        STYLE_DES = enumArray;
        enumArray = new DefaultView$DefaultViewStyle("STYLE_DES_BTN", 11);
        STYLE_DES_BTN = enumArray;
        enumArray = DefaultView$DefaultViewStyle.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DefaultView$DefaultViewStyle() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DefaultView$DefaultViewStyle valueOf(String string2) {
        return Enum.valueOf(DefaultView$DefaultViewStyle.class, string2);
    }

    public static DefaultView$DefaultViewStyle[] values() {
        return (DefaultView$DefaultViewStyle[])$VALUES.clone();
    }
}

