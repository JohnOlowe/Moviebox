/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PlayMimeType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayMimeType[] $VALUES;
    public static final /* enum */ PlayMimeType DASH;
    public static final /* enum */ PlayMimeType DEFAULT;
    public static final /* enum */ PlayMimeType HLS;
    public static final /* enum */ PlayMimeType RTMP;

    private static final /* synthetic */ PlayMimeType[] $values() {
        PlayMimeType playMimeType = DEFAULT;
        playMimeType = DASH;
        playMimeType = HLS;
        playMimeType = RTMP;
        PlayMimeType[] playMimeTypeArray = new PlayMimeType[]{playMimeType, playMimeType, playMimeType, playMimeType};
        return playMimeTypeArray;
    }

    static {
        Enum[] enumArray = new PlayMimeType("DEFAULT", 0);
        DEFAULT = enumArray;
        enumArray = new PlayMimeType("DASH", 1);
        DASH = enumArray;
        enumArray = new PlayMimeType("HLS", 2);
        HLS = enumArray;
        enumArray = new PlayMimeType("RTMP", 3);
        RTMP = enumArray;
        enumArray = PlayMimeType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PlayMimeType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PlayMimeType valueOf(String string2) {
        return Enum.valueOf(PlayMimeType.class, string2);
    }

    public static PlayMimeType[] values() {
        return (PlayMimeType[])$VALUES.clone();
    }
}

