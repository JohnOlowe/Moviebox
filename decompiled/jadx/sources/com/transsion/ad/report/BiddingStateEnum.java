package com.transsion.ad.report;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/transsion/ad/report/BiddingStateEnum;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "BIDDING_REPORT_BIDDING_FAIL", "BIDDING_REPORT_BIDDING_SUCCESS", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public enum BiddingStateEnum {
    BIDDING_REPORT_BIDDING_FAIL("竞价失败"),
    BIDDING_REPORT_BIDDING_SUCCESS("竞价成功");
    
    private final String value;

    static {
        BiddingStateEnum[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
    }

    private BiddingStateEnum(String str) {
        this.value = str;
    }

    public static EnumEntries<BiddingStateEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
