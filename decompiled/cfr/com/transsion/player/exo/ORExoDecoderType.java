/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.exo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ORExoDecoderType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ORExoDecoderType[] $VALUES;
    public static final /* enum */ ORExoDecoderType AV1;
    public static final /* enum */ ORExoDecoderType FFMPEG;
    public static final /* enum */ ORExoDecoderType HARDWARE;

    private static final /* synthetic */ ORExoDecoderType[] $values() {
        ORExoDecoderType oRExoDecoderType = HARDWARE;
        oRExoDecoderType = FFMPEG;
        oRExoDecoderType = AV1;
        ORExoDecoderType[] oRExoDecoderTypeArray = new ORExoDecoderType[]{oRExoDecoderType, oRExoDecoderType, oRExoDecoderType};
        return oRExoDecoderTypeArray;
    }

    static {
        Enum[] enumArray = new ORExoDecoderType("HARDWARE", 0);
        HARDWARE = enumArray;
        enumArray = new ORExoDecoderType("FFMPEG", 1);
        FFMPEG = enumArray;
        enumArray = new ORExoDecoderType("AV1", 2);
        AV1 = enumArray;
        enumArray = ORExoDecoderType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ORExoDecoderType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ORExoDecoderType valueOf(String string2) {
        return Enum.valueOf(ORExoDecoderType.class, string2);
    }

    public static ORExoDecoderType[] values() {
        return (ORExoDecoderType[])$VALUES.clone();
    }
}

