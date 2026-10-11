/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class AdLoadState
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdLoadState[] $VALUES;
    public static final /* enum */ AdLoadState CLOSED;
    public static final /* enum */ AdLoadState DESTROYED;
    public static final /* enum */ AdLoadState FAILED;
    public static final /* enum */ AdLoadState IDLE;
    public static final /* enum */ AdLoadState LOADING;
    public static final /* enum */ AdLoadState SUCCEED;

    private static final /* synthetic */ AdLoadState[] $values() {
        AdLoadState adLoadState = IDLE;
        adLoadState = LOADING;
        adLoadState = SUCCEED;
        adLoadState = FAILED;
        adLoadState = CLOSED;
        adLoadState = DESTROYED;
        AdLoadState[] adLoadStateArray = new AdLoadState[]{adLoadState, adLoadState, adLoadState, adLoadState, adLoadState, adLoadState};
        return adLoadStateArray;
    }

    static {
        Enum[] enumArray = new AdLoadState("IDLE", 0);
        IDLE = enumArray;
        enumArray = new AdLoadState("LOADING", 1);
        LOADING = enumArray;
        enumArray = new AdLoadState("SUCCEED", 2);
        SUCCEED = enumArray;
        enumArray = new AdLoadState("FAILED", 3);
        FAILED = enumArray;
        enumArray = new AdLoadState("CLOSED", 4);
        CLOSED = enumArray;
        enumArray = new AdLoadState("DESTROYED", 5);
        DESTROYED = enumArray;
        enumArray = AdLoadState.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AdLoadState() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AdLoadState valueOf(String string2) {
        return Enum.valueOf(AdLoadState.class, string2);
    }

    public static AdLoadState[] values() {
        return (AdLoadState[])$VALUES.clone();
    }
}

