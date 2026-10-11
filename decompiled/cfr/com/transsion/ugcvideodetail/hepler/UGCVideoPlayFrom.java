/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class UGCVideoPlayFrom
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UGCVideoPlayFrom[] $VALUES;
    public static final /* enum */ UGCVideoPlayFrom LOCAL_VIDEO;
    public static final /* enum */ UGCVideoPlayFrom ON_LINE_VIDEO;
    private final int value;

    private static final /* synthetic */ UGCVideoPlayFrom[] $values() {
        UGCVideoPlayFrom uGCVideoPlayFrom = ON_LINE_VIDEO;
        uGCVideoPlayFrom = LOCAL_VIDEO;
        UGCVideoPlayFrom[] uGCVideoPlayFromArray = new UGCVideoPlayFrom[]{uGCVideoPlayFrom, uGCVideoPlayFrom};
        return uGCVideoPlayFromArray;
    }

    static {
        Enum[] enumArray = new UGCVideoPlayFrom("ON_LINE_VIDEO", 0, 0);
        ON_LINE_VIDEO = enumArray;
        int n8 = 1;
        enumArray = new UGCVideoPlayFrom("LOCAL_VIDEO", n8, n8);
        LOCAL_VIDEO = enumArray;
        enumArray = UGCVideoPlayFrom.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private UGCVideoPlayFrom() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static UGCVideoPlayFrom valueOf(String string2) {
        return Enum.valueOf(UGCVideoPlayFrom.class, string2);
    }

    public static UGCVideoPlayFrom[] values() {
        return (UGCVideoPlayFrom[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

