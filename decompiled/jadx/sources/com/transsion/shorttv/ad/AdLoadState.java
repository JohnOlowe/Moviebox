package com.transsion.shorttv.ad;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/transsion/shorttv/ad/AdLoadState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "LOADING", "SUCCEED", "FAILED", "CLOSED", "DESTROYED", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public enum AdLoadState {
    IDLE,
    LOADING,
    SUCCEED,
    FAILED,
    CLOSED,
    DESTROYED;

    static {
        AdLoadState[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
    }

    public static EnumEntries<AdLoadState> getEntries() {
        return $ENTRIES;
    }
}
