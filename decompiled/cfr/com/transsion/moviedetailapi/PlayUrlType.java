/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PlayUrlType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayUrlType[] $VALUES;
    public static final /* enum */ PlayUrlType ANDROID;
    public static final /* enum */ PlayUrlType WEB;
    private final String value;

    private static final /* synthetic */ PlayUrlType[] $values() {
        PlayUrlType playUrlType = ANDROID;
        playUrlType = WEB;
        PlayUrlType[] playUrlTypeArray = new PlayUrlType[]{playUrlType, playUrlType};
        return playUrlTypeArray;
    }

    static {
        Enum[] enumArray = new PlayUrlType("ANDROID", 0, "PLAY_URL_ANDROID");
        ANDROID = enumArray;
        enumArray = new PlayUrlType("WEB", 1, "PLAY_URL_WEB");
        WEB = enumArray;
        enumArray = PlayUrlType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PlayUrlType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PlayUrlType valueOf(String string2) {
        return Enum.valueOf(PlayUrlType.class, string2);
    }

    public static PlayUrlType[] values() {
        return (PlayUrlType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

