package com.transsion.ad.ps.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/transsion/ad/ps/model/PSAdTypeEnum;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "PS_AD_TYPE_USER_ACQUISITION_0", "PS_AD_TYPE_USER_RETENTION_1", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public enum PSAdTypeEnum {
    PS_AD_TYPE_USER_ACQUISITION_0(0),
    PS_AD_TYPE_USER_RETENTION_1(1);
    
    private final int value;

    static {
        PSAdTypeEnum[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
    }

    private PSAdTypeEnum(int i11) {
        this.value = i11;
    }

    public static EnumEntries<PSAdTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
