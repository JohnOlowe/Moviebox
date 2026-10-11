/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ArcConstraintLayout$ArcSide
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ArcConstraintLayout$ArcSide[] $VALUES;
    public static final /* enum */ ArcConstraintLayout$ArcSide BOTTOM;
    public static final /* enum */ ArcConstraintLayout$ArcSide LEFT;
    public static final /* enum */ ArcConstraintLayout$ArcSide NONE;
    public static final /* enum */ ArcConstraintLayout$ArcSide RIGHT;
    public static final /* enum */ ArcConstraintLayout$ArcSide TOP;

    private static final /* synthetic */ ArcConstraintLayout$ArcSide[] $values() {
        ArcConstraintLayout$ArcSide arcConstraintLayout$ArcSide = NONE;
        arcConstraintLayout$ArcSide = TOP;
        arcConstraintLayout$ArcSide = BOTTOM;
        arcConstraintLayout$ArcSide = LEFT;
        arcConstraintLayout$ArcSide = RIGHT;
        ArcConstraintLayout$ArcSide[] arcConstraintLayout$ArcSideArray = new ArcConstraintLayout$ArcSide[]{arcConstraintLayout$ArcSide, arcConstraintLayout$ArcSide, arcConstraintLayout$ArcSide, arcConstraintLayout$ArcSide, arcConstraintLayout$ArcSide};
        return arcConstraintLayout$ArcSideArray;
    }

    static {
        Enum[] enumArray = new ArcConstraintLayout$ArcSide("NONE", 0);
        NONE = enumArray;
        enumArray = new ArcConstraintLayout$ArcSide("TOP", 1);
        TOP = enumArray;
        enumArray = new ArcConstraintLayout$ArcSide("BOTTOM", 2);
        BOTTOM = enumArray;
        enumArray = new ArcConstraintLayout$ArcSide("LEFT", 3);
        LEFT = enumArray;
        enumArray = new ArcConstraintLayout$ArcSide("RIGHT", 4);
        RIGHT = enumArray;
        enumArray = ArcConstraintLayout$ArcSide.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ArcConstraintLayout$ArcSide() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ArcConstraintLayout$ArcSide valueOf(String string2) {
        return Enum.valueOf(ArcConstraintLayout$ArcSide.class, string2);
    }

    public static ArcConstraintLayout$ArcSide[] values() {
        return (ArcConstraintLayout$ArcSide[])$VALUES.clone();
    }
}

