/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import com.transsion.memberapi.MembershipDuration$a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class MembershipDuration
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MembershipDuration[] $VALUES;
    public static final MembershipDuration$a Companion;
    public static final /* enum */ MembershipDuration DAY;
    public static final /* enum */ MembershipDuration HALF_YEAR;
    public static final /* enum */ MembershipDuration MONTH;
    public static final /* enum */ MembershipDuration QUARTER;
    public static final /* enum */ MembershipDuration WEEK;
    public static final /* enum */ MembershipDuration YEAR;
    private final int value;

    private static final /* synthetic */ MembershipDuration[] $values() {
        MembershipDuration membershipDuration = DAY;
        membershipDuration = WEEK;
        membershipDuration = MONTH;
        membershipDuration = QUARTER;
        membershipDuration = HALF_YEAR;
        membershipDuration = YEAR;
        MembershipDuration[] membershipDurationArray = new MembershipDuration[]{membershipDuration, membershipDuration, membershipDuration, membershipDuration, membershipDuration, membershipDuration};
        return membershipDurationArray;
    }

    static {
        int n8 = 1;
        Object object = new MembershipDuration("DAY", 0, n8);
        DAY = object;
        int n9 = 2;
        object = new MembershipDuration("WEEK", n8, n9);
        WEEK = object;
        n8 = 3;
        object = new MembershipDuration("MONTH", n9, n8);
        MONTH = object;
        n9 = 4;
        object = new MembershipDuration("QUARTER", n8, n9);
        QUARTER = object;
        n8 = 5;
        object = new MembershipDuration("HALF_YEAR", n9, n8);
        HALF_YEAR = object;
        object = new MembershipDuration("YEAR", n8, 6);
        YEAR = object;
        object = MembershipDuration.$values();
        $VALUES = object;
        $ENTRIES = EnumEntriesKt.a(object);
        Companion = object = new MembershipDuration$a(null);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MembershipDuration() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MembershipDuration valueOf(String string2) {
        return Enum.valueOf(MembershipDuration.class, string2);
    }

    public static MembershipDuration[] values() {
        return (MembershipDuration[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

