package com.transsion.player.p008enum;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/transsion/player/enum/PlayMimeType;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "DASH", "HLS", "RTMP", "LibPlayer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* renamed from: com.transsion.player.enum.PlayMimeType  reason: invalid package */
/* compiled from: source */
public enum PlayMimeType {
    DEFAULT,
    DASH,
    HLS,
    RTMP;

    static {
        PlayMimeType[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
    }

    public static EnumEntries<PlayMimeType> getEntries() {
        return $ENTRIES;
    }
}
