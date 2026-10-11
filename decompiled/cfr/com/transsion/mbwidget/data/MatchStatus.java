/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.data.MatchStatus$a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class MatchStatus
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MatchStatus[] $VALUES;
    public static final MatchStatus$a Companion;
    public static final /* enum */ MatchStatus ENDED;
    public static final /* enum */ MatchStatus ING;
    public static final /* enum */ MatchStatus NOT_START;
    public static final /* enum */ MatchStatus UNKNOWN;

    private static final /* synthetic */ MatchStatus[] $values() {
        MatchStatus matchStatus = NOT_START;
        matchStatus = ING;
        matchStatus = ENDED;
        matchStatus = UNKNOWN;
        MatchStatus[] matchStatusArray = new MatchStatus[]{matchStatus, matchStatus, matchStatus, matchStatus};
        return matchStatusArray;
    }

    static {
        Object object = new MatchStatus("NOT_START", 0);
        NOT_START = object;
        object = new MatchStatus("ING", 1);
        ING = object;
        object = new MatchStatus("ENDED", 2);
        ENDED = object;
        object = new MatchStatus("UNKNOWN", 3);
        UNKNOWN = object;
        object = MatchStatus.$values();
        $VALUES = object;
        $ENTRIES = EnumEntriesKt.a(object);
        Companion = object = new MatchStatus$a(null);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MatchStatus() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MatchStatus valueOf(String string2) {
        return Enum.valueOf(MatchStatus.class, string2);
    }

    public static MatchStatus[] values() {
        return (MatchStatus[])$VALUES.clone();
    }
}

