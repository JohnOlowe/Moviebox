/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import androidx.compose.foundation.e;
import com.transsion.member.bean.request.MemberPromoCodeRes;
import kotlin.jvm.internal.Intrinsics;

public final class y0 {
    private final boolean a;
    private final String b;
    private final String c;
    private final MemberPromoCodeRes d;

    public y0(boolean bl, String string2, String string3, MemberPromoCodeRes memberPromoCodeRes) {
        this.a = bl;
        this.b = string2;
        this.c = string3;
        this.d = memberPromoCodeRes;
    }

    public final String a() {
        return this.b;
    }

    public final MemberPromoCodeRes b() {
        return this.d;
    }

    public final boolean c() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof y0;
        if (!bl2) {
            return false;
        }
        object = (y0)object;
        bl2 = this.a;
        boolean bl3 = ((y0)object).a;
        if (bl2 != bl3) {
            return false;
        }
        Object object2 = this.b;
        String string2 = ((y0)object).b;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.c;
        string2 = ((y0)object).c;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.d;
        object = ((y0)object).d;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8;
        int n9 = e.a(this.a) * 31;
        Object object = this.b;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.c;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.d;
        if (object != null) {
            n10 = ((MemberPromoCodeRes)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        boolean bl = this.a;
        String string2 = this.b;
        String string3 = this.c;
        MemberPromoCodeRes memberPromoCodeRes = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PromoCodeRes(res=");
        stringBuilder.append(bl);
        stringBuilder.append(", code=");
        stringBuilder.append(string2);
        stringBuilder.append(", message=");
        stringBuilder.append(string3);
        stringBuilder.append(", data=");
        stringBuilder.append(memberPromoCodeRes);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

