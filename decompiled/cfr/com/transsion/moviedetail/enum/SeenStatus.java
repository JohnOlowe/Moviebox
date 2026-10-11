/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class SeenStatus
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SeenStatus[] $VALUES;
    public static final /* enum */ SeenStatus HAVE_SEEN;
    public static final /* enum */ SeenStatus NOT_SEEN;
    public static final /* enum */ SeenStatus WANT_TO_SEE;

    private static final /* synthetic */ SeenStatus[] $values() {
        SeenStatus seenStatus = NOT_SEEN;
        seenStatus = WANT_TO_SEE;
        seenStatus = HAVE_SEEN;
        SeenStatus[] seenStatusArray = new SeenStatus[]{seenStatus, seenStatus, seenStatus};
        return seenStatusArray;
    }

    static {
        Enum[] enumArray = new SeenStatus("NOT_SEEN", 0);
        NOT_SEEN = enumArray;
        enumArray = new SeenStatus("WANT_TO_SEE", 1);
        WANT_TO_SEE = enumArray;
        enumArray = new SeenStatus("HAVE_SEEN", 2);
        HAVE_SEEN = enumArray;
        enumArray = SeenStatus.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SeenStatus() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SeenStatus valueOf(String string2) {
        return Enum.valueOf(SeenStatus.class, string2);
    }

    public static SeenStatus[] values() {
        return (SeenStatus[])$VALUES.clone();
    }
}

