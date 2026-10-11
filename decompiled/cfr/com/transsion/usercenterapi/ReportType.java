/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenterapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ReportType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReportType[] $VALUES;
    public static final /* enum */ ReportType COMMENT;
    public static final /* enum */ ReportType GROUP;
    public static final /* enum */ ReportType POST;
    public static final /* enum */ ReportType STAFF;
    public static final /* enum */ ReportType SUBJECT;
    public static final /* enum */ ReportType UFC_VIDEO;
    public static final /* enum */ ReportType UNKNOWN;
    public static final /* enum */ ReportType USER;
    private final String value;

    private static final /* synthetic */ ReportType[] $values() {
        ReportType reportType = UNKNOWN;
        reportType = USER;
        reportType = POST;
        reportType = GROUP;
        reportType = SUBJECT;
        reportType = COMMENT;
        reportType = STAFF;
        reportType = UFC_VIDEO;
        ReportType[] reportTypeArray = new ReportType[]{reportType, reportType, reportType, reportType, reportType, reportType, reportType, reportType};
        return reportTypeArray;
    }

    static {
        Enum[] enumArray = new ReportType("UNKNOWN", 0, "TYPE_UNKNOWN");
        UNKNOWN = enumArray;
        enumArray = new ReportType("USER", 1, "TYPE_USER");
        USER = enumArray;
        enumArray = new ReportType("POST", 2, "TYPE_POST");
        POST = enumArray;
        enumArray = new ReportType("GROUP", 3, "TYPE_GROUP");
        GROUP = enumArray;
        enumArray = new ReportType("SUBJECT", 4, "TYPE_SUBJECT");
        SUBJECT = enumArray;
        enumArray = new ReportType("COMMENT", 5, "TYPE_COMMENT");
        COMMENT = enumArray;
        enumArray = new ReportType("STAFF", 6, "TYPE_STAFF");
        STAFF = enumArray;
        enumArray = new ReportType("UFC_VIDEO", 7, "TYPE_UGC_VIDEO");
        UFC_VIDEO = enumArray;
        enumArray = ReportType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ReportType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ReportType valueOf(String string2) {
        return Enum.valueOf(ReportType.class, string2);
    }

    public static ReportType[] values() {
        return (ReportType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

