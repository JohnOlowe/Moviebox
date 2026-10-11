package com.transsion.home.hashtag.model;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/transsion/home/hashtag/model/HashTagItemType;", "", "<init>", "(Ljava/lang/String;I)V", "TAGS", "HASHTAG_CARD", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public enum HashTagItemType {
    TAGS,
    HASHTAG_CARD;

    static {
        HashTagItemType[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
    }

    public static EnumEntries<HashTagItemType> getEntries() {
        return $ENTRIES;
    }
}
