/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.memberapi.MembershipDetailType;

public abstract class MemberPremiumFragment$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        MembershipDetailType membershipDetailType;
        int n10 = MembershipDetailType.values().length;
        int[] nArray = new int[n10];
        try {
            membershipDetailType = MembershipDetailType.TRIAL;
            n9 = membershipDetailType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            membershipDetailType = MembershipDetailType.FINANCIAL_MEMBER;
            n9 = membershipDetailType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            membershipDetailType = MembershipDetailType.SUBSCRIPTION_MEMBER;
            n9 = membershipDetailType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            membershipDetailType = MembershipDetailType.EXPIRED;
            n9 = membershipDetailType.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            membershipDetailType = MembershipDetailType.GUEST;
            n9 = membershipDetailType.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

