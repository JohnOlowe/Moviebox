/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberPremiumFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class MemberPremiumFragment$a {
    private MemberPremiumFragment$a() {
    }

    public /* synthetic */ MemberPremiumFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ MemberPremiumFragment b(MemberPremiumFragment$a memberPremiumFragment$a, String string2, String string3, String string4, String string5, int n8, Object object) {
        if ((n8 &= 8) != 0) {
            string5 = null;
        }
        return memberPremiumFragment$a.a(string2, string3, string4, string5);
    }

    public final MemberPremiumFragment a(String string2, String string3, String string4, String string5) {
        int n8;
        MemberPremiumFragment memberPremiumFragment = new MemberPremiumFragment();
        memberPremiumFragment.K0(string2);
        memberPremiumFragment.J0(string3);
        memberPremiumFragment.M0(string4);
        if (string5 != null && (n8 = string5.length()) != 0) {
            memberPremiumFragment.L0(string5);
        }
        return memberPremiumFragment;
    }
}

