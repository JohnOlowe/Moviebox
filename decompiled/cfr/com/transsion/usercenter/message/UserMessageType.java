/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class UserMessageType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UserMessageType[] $VALUES;
    public static final /* enum */ UserMessageType ALL;
    public static final /* enum */ UserMessageType COMMENT;
    public static final /* enum */ UserMessageType LIKE;
    public static final /* enum */ UserMessageType LIKE_COMMENT;
    public static final /* enum */ UserMessageType REPLY_COMMENT;
    public static final /* enum */ UserMessageType SYSTEM;
    private final String value;

    private static final /* synthetic */ UserMessageType[] $values() {
        UserMessageType userMessageType = ALL;
        userMessageType = SYSTEM;
        userMessageType = LIKE;
        userMessageType = LIKE_COMMENT;
        userMessageType = COMMENT;
        userMessageType = REPLY_COMMENT;
        UserMessageType[] userMessageTypeArray = new UserMessageType[]{userMessageType, userMessageType, userMessageType, userMessageType, userMessageType, userMessageType};
        return userMessageTypeArray;
    }

    static {
        String string2 = "ALL";
        Enum[] enumArray = new UserMessageType(string2, 0, string2);
        ALL = enumArray;
        string2 = "SYSTEM";
        enumArray = new UserMessageType(string2, 1, string2);
        SYSTEM = enumArray;
        string2 = "LIKE";
        enumArray = new UserMessageType(string2, 2, string2);
        LIKE = enumArray;
        string2 = "LIKE_COMMENT";
        enumArray = new UserMessageType(string2, 3, string2);
        LIKE_COMMENT = enumArray;
        string2 = "COMMENT";
        enumArray = new UserMessageType(string2, 4, string2);
        COMMENT = enumArray;
        string2 = "REPLY_COMMENT";
        enumArray = new UserMessageType(string2, 5, string2);
        REPLY_COMMENT = enumArray;
        enumArray = UserMessageType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private UserMessageType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static UserMessageType valueOf(String string2) {
        return Enum.valueOf(UserMessageType.class, string2);
    }

    public static UserMessageType[] values() {
        return (UserMessageType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

