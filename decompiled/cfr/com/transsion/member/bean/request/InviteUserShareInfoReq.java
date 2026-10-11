/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean.request;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class InviteUserShareInfoReq
implements Serializable {
    public static final int $stable;
    private final String scene;
    private final String type;
    private final String utmSource;

    public InviteUserShareInfoReq(String string2, String string3, String string4) {
        Intrinsics.h(string2, "type");
        Intrinsics.h(string3, "scene");
        Intrinsics.h(string4, "utmSource");
        this.type = string2;
        this.scene = string3;
        this.utmSource = string4;
    }

    public /* synthetic */ InviteUserShareInfoReq(String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = "fissionInvite";
        }
        if ((n8 &= 4) != 0) {
            string4 = string3;
        }
        this(string2, string3, string4);
    }

    public static /* synthetic */ InviteUserShareInfoReq copy$default(InviteUserShareInfoReq inviteUserShareInfoReq, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = inviteUserShareInfoReq.type;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = inviteUserShareInfoReq.scene;
        }
        if ((n8 &= 4) != 0) {
            string4 = inviteUserShareInfoReq.utmSource;
        }
        return inviteUserShareInfoReq.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.scene;
    }

    public final String component3() {
        return this.utmSource;
    }

    public final InviteUserShareInfoReq copy(String string2, String string3, String string4) {
        Intrinsics.h(string2, "type");
        Intrinsics.h(string3, "scene");
        Intrinsics.h(string4, "utmSource");
        InviteUserShareInfoReq inviteUserShareInfoReq = new InviteUserShareInfoReq(string2, string3, string4);
        return inviteUserShareInfoReq;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof InviteUserShareInfoReq;
        if (!bl2) {
            return false;
        }
        object = (InviteUserShareInfoReq)object;
        String string2 = this.type;
        String string3 = ((InviteUserShareInfoReq)object).type;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.scene;
        string3 = ((InviteUserShareInfoReq)object).scene;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.utmSource;
        object = ((InviteUserShareInfoReq)object).utmSource;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUtmSource() {
        return this.utmSource;
    }

    public int hashCode() {
        int n8 = this.type.hashCode() * 31;
        int n9 = this.scene.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.utmSource.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.type;
        String string3 = this.scene;
        String string4 = this.utmSource;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("InviteUserShareInfoReq(type=");
        stringBuilder.append(string2);
        stringBuilder.append(", scene=");
        stringBuilder.append(string3);
        stringBuilder.append(", utmSource=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

