/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.share.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ShareType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShareType[] $VALUES;
    public static final /* enum */ ShareType CHECKOUT;
    public static final /* enum */ ShareType COPY_LINK;
    public static final /* enum */ ShareType DELETE;
    public static final /* enum */ ShareType DOWNLOAD;
    public static final /* enum */ ShareType REPORT;
    public static final /* enum */ ShareType TELEGRAM;
    public static final /* enum */ ShareType WHATSAPP;
    private final int value;

    private static final /* synthetic */ ShareType[] $values() {
        ShareType shareType = DELETE;
        shareType = DOWNLOAD;
        shareType = COPY_LINK;
        shareType = WHATSAPP;
        shareType = CHECKOUT;
        shareType = TELEGRAM;
        shareType = REPORT;
        ShareType[] shareTypeArray = new ShareType[]{shareType, shareType, shareType, shareType, shareType, shareType, shareType};
        return shareTypeArray;
    }

    static {
        Enum[] enumArray = new ShareType("DELETE", 0, -1);
        DELETE = enumArray;
        enumArray = new ShareType("DOWNLOAD", 1, 0);
        DOWNLOAD = enumArray;
        int n8 = 2;
        enumArray = new ShareType("COPY_LINK", n8, n8);
        COPY_LINK = enumArray;
        int n9 = 4;
        enumArray = new ShareType("WHATSAPP", 3, n9);
        WHATSAPP = enumArray;
        n8 = 5;
        enumArray = new ShareType("CHECKOUT", n9, n8);
        CHECKOUT = enumArray;
        enumArray = new ShareType("TELEGRAM", n8, 10);
        TELEGRAM = enumArray;
        enumArray = new ShareType("REPORT", 6, 11);
        REPORT = enumArray;
        enumArray = ShareType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ShareType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ShareType valueOf(String string2) {
        return Enum.valueOf(ShareType.class, string2);
    }

    public static ShareType[] values() {
        return (ShareType[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

