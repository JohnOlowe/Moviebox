/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.wheel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

final class LuckyWheelView$IndicatorState
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LuckyWheelView$IndicatorState[] $VALUES;
    public static final /* enum */ LuckyWheelView$IndicatorState ACCELERATING;
    public static final /* enum */ LuckyWheelView$IndicatorState IDLE;
    public static final /* enum */ LuckyWheelView$IndicatorState SPINNING;
    public static final /* enum */ LuckyWheelView$IndicatorState STOPPING;

    private static final /* synthetic */ LuckyWheelView$IndicatorState[] $values() {
        LuckyWheelView$IndicatorState luckyWheelView$IndicatorState = IDLE;
        luckyWheelView$IndicatorState = ACCELERATING;
        luckyWheelView$IndicatorState = SPINNING;
        luckyWheelView$IndicatorState = STOPPING;
        LuckyWheelView$IndicatorState[] luckyWheelView$IndicatorStateArray = new LuckyWheelView$IndicatorState[]{luckyWheelView$IndicatorState, luckyWheelView$IndicatorState, luckyWheelView$IndicatorState, luckyWheelView$IndicatorState};
        return luckyWheelView$IndicatorStateArray;
    }

    static {
        Enum[] enumArray = new LuckyWheelView$IndicatorState("IDLE", 0);
        IDLE = enumArray;
        enumArray = new LuckyWheelView$IndicatorState("ACCELERATING", 1);
        ACCELERATING = enumArray;
        enumArray = new LuckyWheelView$IndicatorState("SPINNING", 2);
        SPINNING = enumArray;
        enumArray = new LuckyWheelView$IndicatorState("STOPPING", 3);
        STOPPING = enumArray;
        enumArray = LuckyWheelView$IndicatorState.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LuckyWheelView$IndicatorState() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LuckyWheelView$IndicatorState valueOf(String string2) {
        return Enum.valueOf(LuckyWheelView$IndicatorState.class, string2);
    }

    public static LuckyWheelView$IndicatorState[] values() {
        return (LuckyWheelView$IndicatorState[])$VALUES.clone();
    }
}

