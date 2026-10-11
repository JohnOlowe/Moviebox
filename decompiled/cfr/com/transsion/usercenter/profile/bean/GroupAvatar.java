/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class GroupAvatar
implements Serializable {
    private final String avatar;
    private final int count;

    public GroupAvatar(int n8, String string2) {
        Intrinsics.h(string2, "avatar");
        this.count = n8;
        this.avatar = string2;
    }

    public static /* synthetic */ GroupAvatar copy$default(GroupAvatar groupAvatar, int n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = groupAvatar.count;
        }
        if ((n9 &= 2) != 0) {
            string2 = groupAvatar.avatar;
        }
        return groupAvatar.copy(n8, string2);
    }

    public final int component1() {
        return this.count;
    }

    public final String component2() {
        return this.avatar;
    }

    public final GroupAvatar copy(int n8, String string2) {
        Intrinsics.h(string2, "avatar");
        GroupAvatar groupAvatar = new GroupAvatar(n8, string2);
        return groupAvatar;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof GroupAvatar;
        if (n8 == 0) {
            return false;
        }
        object = (GroupAvatar)object;
        n8 = this.count;
        int n9 = ((GroupAvatar)object).count;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.avatar;
        object = ((GroupAvatar)object).avatar;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final int getCount() {
        return this.count;
    }

    public int hashCode() {
        int n8 = this.count * 31;
        int n9 = this.avatar.hashCode();
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.count;
        String string2 = this.avatar;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GroupAvatar(count=");
        stringBuilder.append(n8);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

