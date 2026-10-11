/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import com.transsion.memberapi.MembershipDetailType$a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class MembershipDetailType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MembershipDetailType[] $VALUES;
    public static final MembershipDetailType$a Companion;
    public static final /* enum */ MembershipDetailType EXPIRED;
    public static final /* enum */ MembershipDetailType FINANCIAL_MEMBER;
    public static final /* enum */ MembershipDetailType GUEST;
    public static final /* enum */ MembershipDetailType SUBSCRIPTION_MEMBER;
    public static final /* enum */ MembershipDetailType TRIAL;

    private static final /* synthetic */ MembershipDetailType[] $values() {
        MembershipDetailType membershipDetailType = GUEST;
        membershipDetailType = TRIAL;
        membershipDetailType = SUBSCRIPTION_MEMBER;
        membershipDetailType = FINANCIAL_MEMBER;
        membershipDetailType = EXPIRED;
        MembershipDetailType[] membershipDetailTypeArray = new MembershipDetailType[]{membershipDetailType, membershipDetailType, membershipDetailType, membershipDetailType, membershipDetailType};
        return membershipDetailTypeArray;
    }

    static {
        Object object = new MembershipDetailType("GUEST", 0);
        GUEST = object;
        object = new MembershipDetailType("TRIAL", 1);
        TRIAL = object;
        object = new MembershipDetailType("SUBSCRIPTION_MEMBER", 2);
        SUBSCRIPTION_MEMBER = object;
        object = new MembershipDetailType("FINANCIAL_MEMBER", 3);
        FINANCIAL_MEMBER = object;
        object = new MembershipDetailType("EXPIRED", 4);
        EXPIRED = object;
        object = MembershipDetailType.$values();
        $VALUES = object;
        $ENTRIES = EnumEntriesKt.a(object);
        Companion = object = new MembershipDetailType$a(null);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MembershipDetailType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MembershipDetailType valueOf(String string2) {
        return Enum.valueOf(MembershipDetailType.class, string2);
    }

    public static MembershipDetailType[] values() {
        return (MembershipDetailType[])$VALUES.clone();
    }
}

