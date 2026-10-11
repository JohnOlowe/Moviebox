/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean.request;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MemberPromoCodeRes
implements Serializable {
    public static final int $stable;
    private final String code;
    private final String userId;
    private final int vipDurationDays;

    public MemberPromoCodeRes(String string2, String string3, int n8) {
        Intrinsics.h(string2, "userId");
        Intrinsics.h(string3, "code");
        this.userId = string2;
        this.code = string3;
        this.vipDurationDays = n8;
    }

    public static /* synthetic */ MemberPromoCodeRes copy$default(MemberPromoCodeRes memberPromoCodeRes, String string2, String string3, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = memberPromoCodeRes.userId;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = memberPromoCodeRes.code;
        }
        if ((n9 &= 4) != 0) {
            n8 = memberPromoCodeRes.vipDurationDays;
        }
        return memberPromoCodeRes.copy(string2, string3, n8);
    }

    public final String component1() {
        return this.userId;
    }

    public final String component2() {
        return this.code;
    }

    public final int component3() {
        return this.vipDurationDays;
    }

    public final MemberPromoCodeRes copy(String string2, String string3, int n8) {
        Intrinsics.h(string2, "userId");
        Intrinsics.h(string3, "code");
        MemberPromoCodeRes memberPromoCodeRes = new MemberPromoCodeRes(string2, string3, n8);
        return memberPromoCodeRes;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MemberPromoCodeRes;
        if (n8 == 0) {
            return false;
        }
        object = (MemberPromoCodeRes)object;
        String string2 = this.userId;
        String string3 = ((MemberPromoCodeRes)object).userId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.code;
        string3 = ((MemberPromoCodeRes)object).code;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.vipDurationDays;
        int n9 = ((MemberPromoCodeRes)object).vipDurationDays;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final int getVipDurationDays() {
        return this.vipDurationDays;
    }

    public int hashCode() {
        int n8 = this.userId.hashCode() * 31;
        int n9 = this.code.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.vipDurationDays;
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.userId;
        String string3 = this.code;
        int n8 = this.vipDurationDays;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberPromoCodeRes(userId=");
        stringBuilder.append(string2);
        stringBuilder.append(", code=");
        stringBuilder.append(string3);
        stringBuilder.append(", vipDurationDays=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

