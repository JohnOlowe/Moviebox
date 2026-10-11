/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MemberRight
implements Serializable {
    private String description;
    private String icon;

    public MemberRight(String string2, String string3) {
        Intrinsics.h(string2, "icon");
        Intrinsics.h(string3, "description");
        this.icon = string2;
        this.description = string3;
    }

    public static /* synthetic */ MemberRight copy$default(MemberRight memberRight, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = memberRight.icon;
        }
        if ((n8 &= 2) != 0) {
            string3 = memberRight.description;
        }
        return memberRight.copy(string2, string3);
    }

    public final String component1() {
        return this.icon;
    }

    public final String component2() {
        return this.description;
    }

    public final MemberRight copy(String string2, String string3) {
        Intrinsics.h(string2, "icon");
        Intrinsics.h(string3, "description");
        MemberRight memberRight = new MemberRight(string2, string3);
        return memberRight;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberRight;
        if (!bl2) {
            return false;
        }
        object = (MemberRight)object;
        String string2 = this.icon;
        String string3 = ((MemberRight)object).icon;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.description;
        object = ((MemberRight)object).description;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getIcon() {
        return this.icon;
    }

    public int hashCode() {
        int n8 = this.icon.hashCode() * 31;
        int n9 = this.description.hashCode();
        return n8 + n9;
    }

    public final void setDescription(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.description = string2;
    }

    public final void setIcon(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.icon = string2;
    }

    public String toString() {
        String string2 = this.icon;
        String string3 = this.description;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberRight(icon=");
        stringBuilder.append(string2);
        stringBuilder.append(", description=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

