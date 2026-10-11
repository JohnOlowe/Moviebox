/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean.request;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MemberInviteUserShareInfo
implements Serializable {
    public static final int $stable;
    private final String coverUrl;
    private final String desc;
    private final String downUrl;
    private final String title;
    private final String url;

    public MemberInviteUserShareInfo(String string2, String string3, String string4, String string5, String string6) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "title");
        Intrinsics.h(string4, "desc");
        Intrinsics.h(string5, "coverUrl");
        Intrinsics.h(string6, "downUrl");
        this.url = string2;
        this.title = string3;
        this.desc = string4;
        this.coverUrl = string5;
        this.downUrl = string6;
    }

    public static /* synthetic */ MemberInviteUserShareInfo copy$default(MemberInviteUserShareInfo memberInviteUserShareInfo, String string2, String object, String string3, String object2, String string4, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = memberInviteUserShareInfo.url;
        }
        if ((n9 = n8 & 2) != 0) {
            object = memberInviteUserShareInfo.title;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = memberInviteUserShareInfo.desc;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = memberInviteUserShareInfo.coverUrl;
        }
        String string6 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = memberInviteUserShareInfo.downUrl;
        }
        String string7 = string4;
        object = memberInviteUserShareInfo;
        string3 = string2;
        object2 = object3;
        string4 = string5;
        object3 = string7;
        return memberInviteUserShareInfo.copy(string2, (String)object2, string5, string6, string7);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.desc;
    }

    public final String component4() {
        return this.coverUrl;
    }

    public final String component5() {
        return this.downUrl;
    }

    public final MemberInviteUserShareInfo copy(String string2, String string3, String string4, String string5, String string6) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "title");
        Intrinsics.h(string4, "desc");
        Intrinsics.h(string5, "coverUrl");
        Intrinsics.h(string6, "downUrl");
        MemberInviteUserShareInfo memberInviteUserShareInfo = new MemberInviteUserShareInfo(string2, string3, string4, string5, string6);
        return memberInviteUserShareInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberInviteUserShareInfo;
        if (!bl2) {
            return false;
        }
        object = (MemberInviteUserShareInfo)object;
        String string2 = this.url;
        String string3 = ((MemberInviteUserShareInfo)object).url;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.title;
        string3 = ((MemberInviteUserShareInfo)object).title;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.desc;
        string3 = ((MemberInviteUserShareInfo)object).desc;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.coverUrl;
        string3 = ((MemberInviteUserShareInfo)object).coverUrl;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.downUrl;
        object = ((MemberInviteUserShareInfo)object).downUrl;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDownUrl() {
        return this.downUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8 = this.url.hashCode() * 31;
        int n9 = this.title.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.desc.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.coverUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.downUrl.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.url;
        String string3 = this.title;
        String string4 = this.desc;
        String string5 = this.coverUrl;
        String string6 = this.downUrl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberInviteUserShareInfo(url=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", desc=");
        stringBuilder.append(string4);
        stringBuilder.append(", coverUrl=");
        stringBuilder.append(string5);
        stringBuilder.append(", downUrl=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

