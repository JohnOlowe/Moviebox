/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.data.SportType$a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class SportType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportType[] $VALUES;
    public static final /* enum */ SportType BASKETBALL;
    public static final /* enum */ SportType CRICKET;
    public static final SportType$a Companion;
    public static final /* enum */ SportType FOOTBALL;

    private static final /* synthetic */ SportType[] $values() {
        SportType sportType = FOOTBALL;
        sportType = CRICKET;
        sportType = BASKETBALL;
        SportType[] sportTypeArray = new SportType[]{sportType, sportType, sportType};
        return sportTypeArray;
    }

    static {
        Object object = new SportType("FOOTBALL", 0);
        FOOTBALL = object;
        object = new SportType("CRICKET", 1);
        CRICKET = object;
        object = new SportType("BASKETBALL", 2);
        BASKETBALL = object;
        object = SportType.$values();
        $VALUES = object;
        $ENTRIES = EnumEntriesKt.a(object);
        Companion = object = new SportType$a(null);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SportType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SportType valueOf(String string2) {
        return Enum.valueOf(SportType.class, string2);
    }

    public static SportType[] values() {
        return (SportType[])$VALUES.clone();
    }
}

