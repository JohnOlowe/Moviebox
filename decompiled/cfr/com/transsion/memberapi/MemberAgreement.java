/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MemberAgreement
implements Serializable {
    private String content;
    private String title;
    private String type;

    public MemberAgreement(String string2, String string3, String string4) {
        Intrinsics.h(string2, "title");
        Intrinsics.h(string3, "type");
        Intrinsics.h(string4, "content");
        this.title = string2;
        this.type = string3;
        this.content = string4;
    }

    public static /* synthetic */ MemberAgreement copy$default(MemberAgreement memberAgreement, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = memberAgreement.title;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = memberAgreement.type;
        }
        if ((n8 &= 4) != 0) {
            string4 = memberAgreement.content;
        }
        return memberAgreement.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.content;
    }

    public final MemberAgreement copy(String string2, String string3, String string4) {
        Intrinsics.h(string2, "title");
        Intrinsics.h(string3, "type");
        Intrinsics.h(string4, "content");
        MemberAgreement memberAgreement = new MemberAgreement(string2, string3, string4);
        return memberAgreement;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberAgreement;
        if (!bl2) {
            return false;
        }
        object = (MemberAgreement)object;
        String string2 = this.title;
        String string3 = ((MemberAgreement)object).title;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.type;
        string3 = ((MemberAgreement)object).type;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.content;
        object = ((MemberAgreement)object).content;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8 = this.title.hashCode() * 31;
        int n9 = this.type.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.content.hashCode();
        return n8 + n9;
    }

    public final void setContent(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.content = string2;
    }

    public final void setTitle(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.title = string2;
    }

    public final void setType(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.type = string2;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.type;
        String string4 = this.content;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberAgreement(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", type=");
        stringBuilder.append(string3);
        stringBuilder.append(", content=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

