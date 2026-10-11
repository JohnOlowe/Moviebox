/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MembershipDetailType;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class MembershipDetailType$a {
    private MembershipDetailType$a() {
    }

    public /* synthetic */ MembershipDetailType$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final MembershipDetailType a(MemberInfo object) {
        int n8;
        int n9;
        int n10;
        if (object != null && (n10 = object.isActive()) == (n9 = 1)) {
            n10 = object.getMemberType();
            if (n10 == n9) {
                return MembershipDetailType.TRIAL;
            }
            boolean bl = object.isAutoRenew();
            if (bl) {
                return MembershipDetailType.SUBSCRIPTION_MEMBER;
            }
            return MembershipDetailType.FINANCIAL_MEMBER;
        }
        object = object != null && (n8 = object.getMemberType()) == 0 ? MembershipDetailType.GUEST : MembershipDetailType.EXPIRED;
        return object;
    }
}

