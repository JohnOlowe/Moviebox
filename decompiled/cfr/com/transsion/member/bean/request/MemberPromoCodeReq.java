/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean.request;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MemberPromoCodeReq
implements Serializable {
    public static final int $stable;
    private final String code;

    public MemberPromoCodeReq(String string2) {
        Intrinsics.h(string2, "code");
        this.code = string2;
    }

    public static /* synthetic */ MemberPromoCodeReq copy$default(MemberPromoCodeReq memberPromoCodeReq, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = memberPromoCodeReq.code;
        }
        return memberPromoCodeReq.copy(string2);
    }

    public final String component1() {
        return this.code;
    }

    public final MemberPromoCodeReq copy(String string2) {
        Intrinsics.h(string2, "code");
        MemberPromoCodeReq memberPromoCodeReq = new MemberPromoCodeReq(string2);
        return memberPromoCodeReq;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberPromoCodeReq;
        if (!bl2) {
            return false;
        }
        object = (MemberPromoCodeReq)object;
        String string2 = this.code;
        object = ((MemberPromoCodeReq)object).code;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCode() {
        return this.code;
    }

    public int hashCode() {
        return this.code.hashCode();
    }

    public String toString() {
        String string2 = this.code;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberPromoCodeReq(code=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

