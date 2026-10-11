/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PushMsgType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PushMsgType[] $VALUES;
    public static final /* enum */ PushMsgType DOWNLOAD_PUSH;
    public static final /* enum */ PushMsgType FIREBASE_PUSH;
    public static final /* enum */ PushMsgType LOCAL_PUSH;
    public static final /* enum */ PushMsgType ONLINE_JSON_PUSH;
    public static final /* enum */ PushMsgType PERMANENT;
    public static final /* enum */ PushMsgType SUBJECT_SEEKING;
    public static final /* enum */ PushMsgType TOP10_PUSH;
    private final String type;

    private static final /* synthetic */ PushMsgType[] $values() {
        PushMsgType pushMsgType = LOCAL_PUSH;
        pushMsgType = DOWNLOAD_PUSH;
        pushMsgType = PERMANENT;
        pushMsgType = TOP10_PUSH;
        pushMsgType = SUBJECT_SEEKING;
        pushMsgType = ONLINE_JSON_PUSH;
        pushMsgType = FIREBASE_PUSH;
        PushMsgType[] pushMsgTypeArray = new PushMsgType[]{pushMsgType, pushMsgType, pushMsgType, pushMsgType, pushMsgType, pushMsgType, pushMsgType};
        return pushMsgTypeArray;
    }

    static {
        Enum[] enumArray = new PushMsgType("LOCAL_PUSH", 0, "1");
        LOCAL_PUSH = enumArray;
        enumArray = new PushMsgType("DOWNLOAD_PUSH", 1, "4");
        DOWNLOAD_PUSH = enumArray;
        enumArray = new PushMsgType("PERMANENT", 2, "5");
        PERMANENT = enumArray;
        enumArray = new PushMsgType("TOP10_PUSH", 3, "6");
        TOP10_PUSH = enumArray;
        enumArray = new PushMsgType("SUBJECT_SEEKING", 4, "10");
        SUBJECT_SEEKING = enumArray;
        enumArray = new PushMsgType("ONLINE_JSON_PUSH", 5, "11");
        ONLINE_JSON_PUSH = enumArray;
        enumArray = new PushMsgType("FIREBASE_PUSH", 6, "101");
        FIREBASE_PUSH = enumArray;
        enumArray = PushMsgType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PushMsgType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.type = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PushMsgType valueOf(String string2) {
        return Enum.valueOf(PushMsgType.class, string2);
    }

    public static PushMsgType[] values() {
        return (PushMsgType[])$VALUES.clone();
    }

    public final String getType() {
        return this.type;
    }
}

