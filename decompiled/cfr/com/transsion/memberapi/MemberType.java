/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import com.transsion.memberapi.MemberType$a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class MemberType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MemberType[] $VALUES;
    public static final MemberType$a Companion;
    public static final /* enum */ MemberType GUEST;
    public static final /* enum */ MemberType PREMIUM;
    public static final /* enum */ MemberType TRIAL;
    private final int value;

    private static final /* synthetic */ MemberType[] $values() {
        MemberType memberType = GUEST;
        memberType = TRIAL;
        memberType = PREMIUM;
        MemberType[] memberTypeArray = new MemberType[]{memberType, memberType, memberType};
        return memberTypeArray;
    }

    static {
        Object object = new MemberType("GUEST", 0, 0);
        GUEST = object;
        int n8 = 1;
        object = new MemberType("TRIAL", n8, n8);
        TRIAL = object;
        n8 = 2;
        object = new MemberType("PREMIUM", n8, n8);
        PREMIUM = object;
        object = MemberType.$values();
        $VALUES = object;
        $ENTRIES = EnumEntriesKt.a(object);
        Companion = object = new MemberType$a(null);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MemberType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MemberType valueOf(String string2) {
        return Enum.valueOf(MemberType.class, string2);
    }

    public static MemberType[] values() {
        return (MemberType[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

