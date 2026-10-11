/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.pslink;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class AttributionPoint$AttributionType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AttributionPoint$AttributionType[] $VALUES;
    public static final /* enum */ AttributionPoint$AttributionType CLICK;
    public static final /* enum */ AttributionPoint$AttributionType DISPLAY;
    public static final /* enum */ AttributionPoint$AttributionType GP_CLICK;

    private static final /* synthetic */ AttributionPoint$AttributionType[] $values() {
        AttributionPoint$AttributionType attributionPoint$AttributionType = DISPLAY;
        attributionPoint$AttributionType = CLICK;
        attributionPoint$AttributionType = GP_CLICK;
        AttributionPoint$AttributionType[] attributionPoint$AttributionTypeArray = new AttributionPoint$AttributionType[]{attributionPoint$AttributionType, attributionPoint$AttributionType, attributionPoint$AttributionType};
        return attributionPoint$AttributionTypeArray;
    }

    static {
        Enum[] enumArray = new AttributionPoint$AttributionType("DISPLAY", 0);
        DISPLAY = enumArray;
        enumArray = new AttributionPoint$AttributionType("CLICK", 1);
        CLICK = enumArray;
        enumArray = new AttributionPoint$AttributionType("GP_CLICK", 2);
        GP_CLICK = enumArray;
        enumArray = AttributionPoint$AttributionType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AttributionPoint$AttributionType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AttributionPoint$AttributionType valueOf(String string2) {
        return Enum.valueOf(AttributionPoint$AttributionType.class, string2);
    }

    public static AttributionPoint$AttributionType[] values() {
        return (AttributionPoint$AttributionType[])$VALUES.clone();
    }
}

