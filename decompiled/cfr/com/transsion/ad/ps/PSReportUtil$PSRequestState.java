/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PSReportUtil$PSRequestState
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PSReportUtil$PSRequestState[] $VALUES;
    public static final /* enum */ PSReportUtil$PSRequestState REQUEST_FAIL;
    public static final /* enum */ PSReportUtil$PSRequestState REQUEST_SUCCESS;
    public static final /* enum */ PSReportUtil$PSRequestState REQUEST_TRIGGER;
    private final String value;

    private static final /* synthetic */ PSReportUtil$PSRequestState[] $values() {
        PSReportUtil$PSRequestState pSReportUtil$PSRequestState = REQUEST_TRIGGER;
        pSReportUtil$PSRequestState = REQUEST_SUCCESS;
        pSReportUtil$PSRequestState = REQUEST_FAIL;
        PSReportUtil$PSRequestState[] pSReportUtil$PSRequestStateArray = new PSReportUtil$PSRequestState[]{pSReportUtil$PSRequestState, pSReportUtil$PSRequestState, pSReportUtil$PSRequestState};
        return pSReportUtil$PSRequestStateArray;
    }

    static {
        Enum[] enumArray = new PSReportUtil$PSRequestState("REQUEST_TRIGGER", 0, "trigger");
        REQUEST_TRIGGER = enumArray;
        enumArray = new PSReportUtil$PSRequestState("REQUEST_SUCCESS", 1, "success");
        REQUEST_SUCCESS = enumArray;
        enumArray = new PSReportUtil$PSRequestState("REQUEST_FAIL", 2, "fail");
        REQUEST_FAIL = enumArray;
        enumArray = PSReportUtil$PSRequestState.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PSReportUtil$PSRequestState() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PSReportUtil$PSRequestState valueOf(String string2) {
        return Enum.valueOf(PSReportUtil$PSRequestState.class, string2);
    }

    public static PSReportUtil$PSRequestState[] values() {
        return (PSReportUtil$PSRequestState[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

