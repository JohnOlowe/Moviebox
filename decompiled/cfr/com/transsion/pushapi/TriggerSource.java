/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.pushapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class TriggerSource
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TriggerSource[] $VALUES;
    public static final /* enum */ TriggerSource APP_INNER;
    public static final /* enum */ TriggerSource NETWORK_CONNECTED;
    public static final /* enum */ TriggerSource SCREEN_ON;
    public static final /* enum */ TriggerSource UNLOCK;

    private static final /* synthetic */ TriggerSource[] $values() {
        TriggerSource triggerSource = APP_INNER;
        triggerSource = SCREEN_ON;
        triggerSource = UNLOCK;
        triggerSource = NETWORK_CONNECTED;
        TriggerSource[] triggerSourceArray = new TriggerSource[]{triggerSource, triggerSource, triggerSource, triggerSource};
        return triggerSourceArray;
    }

    static {
        Enum[] enumArray = new TriggerSource("APP_INNER", 0);
        APP_INNER = enumArray;
        enumArray = new TriggerSource("SCREEN_ON", 1);
        SCREEN_ON = enumArray;
        enumArray = new TriggerSource("UNLOCK", 2);
        UNLOCK = enumArray;
        enumArray = new TriggerSource("NETWORK_CONNECTED", 3);
        NETWORK_CONNECTED = enumArray;
        enumArray = TriggerSource.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TriggerSource() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TriggerSource valueOf(String string2) {
        return Enum.valueOf(TriggerSource.class, string2);
    }

    public static TriggerSource[] values() {
        return (TriggerSource[])$VALUES.clone();
    }
}

