/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ArcEdgeLayout$ArcPosition
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ArcEdgeLayout$ArcPosition[] $VALUES;
    public static final /* enum */ ArcEdgeLayout$ArcPosition BOTTOM;
    public static final /* enum */ ArcEdgeLayout$ArcPosition LEFT;
    public static final /* enum */ ArcEdgeLayout$ArcPosition RIGHT;
    public static final /* enum */ ArcEdgeLayout$ArcPosition TOP;

    private static final /* synthetic */ ArcEdgeLayout$ArcPosition[] $values() {
        ArcEdgeLayout$ArcPosition arcEdgeLayout$ArcPosition = TOP;
        arcEdgeLayout$ArcPosition = RIGHT;
        arcEdgeLayout$ArcPosition = BOTTOM;
        arcEdgeLayout$ArcPosition = LEFT;
        ArcEdgeLayout$ArcPosition[] arcEdgeLayout$ArcPositionArray = new ArcEdgeLayout$ArcPosition[]{arcEdgeLayout$ArcPosition, arcEdgeLayout$ArcPosition, arcEdgeLayout$ArcPosition, arcEdgeLayout$ArcPosition};
        return arcEdgeLayout$ArcPositionArray;
    }

    static {
        Enum[] enumArray = new ArcEdgeLayout$ArcPosition("TOP", 0);
        TOP = enumArray;
        enumArray = new ArcEdgeLayout$ArcPosition("RIGHT", 1);
        RIGHT = enumArray;
        enumArray = new ArcEdgeLayout$ArcPosition("BOTTOM", 2);
        BOTTOM = enumArray;
        enumArray = new ArcEdgeLayout$ArcPosition("LEFT", 3);
        LEFT = enumArray;
        enumArray = ArcEdgeLayout$ArcPosition.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ArcEdgeLayout$ArcPosition() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ArcEdgeLayout$ArcPosition valueOf(String string2) {
        return Enum.valueOf(ArcEdgeLayout$ArcPosition.class, string2);
    }

    public static ArcEdgeLayout$ArcPosition[] values() {
        return (ArcEdgeLayout$ArcPosition[])$VALUES.clone();
    }
}

