/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web.cct;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class CustomTabsHelper$Companion$Mode
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CustomTabsHelper$Companion$Mode[] $VALUES;
    public static final /* enum */ CustomTabsHelper$Companion$Mode DEFAULT_BROWSER;
    public static final /* enum */ CustomTabsHelper$Companion$Mode PRIORITY_CHROME;

    private static final /* synthetic */ CustomTabsHelper$Companion$Mode[] $values() {
        CustomTabsHelper$Companion$Mode customTabsHelper$Companion$Mode = PRIORITY_CHROME;
        customTabsHelper$Companion$Mode = DEFAULT_BROWSER;
        CustomTabsHelper$Companion$Mode[] customTabsHelper$Companion$ModeArray = new CustomTabsHelper$Companion$Mode[]{customTabsHelper$Companion$Mode, customTabsHelper$Companion$Mode};
        return customTabsHelper$Companion$ModeArray;
    }

    static {
        Enum[] enumArray = new CustomTabsHelper$Companion$Mode("PRIORITY_CHROME", 0);
        PRIORITY_CHROME = enumArray;
        enumArray = new CustomTabsHelper$Companion$Mode("DEFAULT_BROWSER", 1);
        DEFAULT_BROWSER = enumArray;
        enumArray = CustomTabsHelper$Companion$Mode.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private CustomTabsHelper$Companion$Mode() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CustomTabsHelper$Companion$Mode valueOf(String string2) {
        return Enum.valueOf(CustomTabsHelper$Companion$Mode.class, string2);
    }

    public static CustomTabsHelper$Companion$Mode[] values() {
        return (CustomTabsHelper$Companion$Mode[])$VALUES.clone();
    }
}

