/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.report;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class BiddingStateEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BiddingStateEnum[] $VALUES;
    public static final /* enum */ BiddingStateEnum BIDDING_REPORT_BIDDING_FAIL;
    public static final /* enum */ BiddingStateEnum BIDDING_REPORT_BIDDING_SUCCESS;
    private final String value;

    private static final /* synthetic */ BiddingStateEnum[] $values() {
        BiddingStateEnum biddingStateEnum = BIDDING_REPORT_BIDDING_FAIL;
        biddingStateEnum = BIDDING_REPORT_BIDDING_SUCCESS;
        BiddingStateEnum[] biddingStateEnumArray = new BiddingStateEnum[]{biddingStateEnum, biddingStateEnum};
        return biddingStateEnumArray;
    }

    static {
        Enum[] enumArray = new BiddingStateEnum("BIDDING_REPORT_BIDDING_FAIL", 0, "\u7ade\u4ef7\u5931\u8d25");
        BIDDING_REPORT_BIDDING_FAIL = enumArray;
        enumArray = new BiddingStateEnum("BIDDING_REPORT_BIDDING_SUCCESS", 1, "\u7ade\u4ef7\u6210\u529f");
        BIDDING_REPORT_BIDDING_SUCCESS = enumArray;
        enumArray = BiddingStateEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BiddingStateEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BiddingStateEnum valueOf(String string2) {
        return Enum.valueOf(BiddingStateEnum.class, string2);
    }

    public static BiddingStateEnum[] values() {
        return (BiddingStateEnum[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

