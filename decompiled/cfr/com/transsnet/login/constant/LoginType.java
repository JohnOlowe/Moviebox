/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class LoginType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LoginType[] $VALUES;
    public static final /* enum */ LoginType EMAIL;
    public static final /* enum */ LoginType PHONE;

    private static final /* synthetic */ LoginType[] $values() {
        LoginType loginType = PHONE;
        loginType = EMAIL;
        LoginType[] loginTypeArray = new LoginType[]{loginType, loginType};
        return loginTypeArray;
    }

    static {
        Enum[] enumArray = new LoginType("PHONE", 0);
        PHONE = enumArray;
        enumArray = new LoginType("EMAIL", 1);
        EMAIL = enumArray;
        enumArray = LoginType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LoginType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LoginType valueOf(String string2) {
        return Enum.valueOf(LoginType.class, string2);
    }

    public static LoginType[] values() {
        return (LoginType[])$VALUES.clone();
    }
}

