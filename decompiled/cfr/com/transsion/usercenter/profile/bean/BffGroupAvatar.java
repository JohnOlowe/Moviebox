/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import kotlin.jvm.internal.Intrinsics;

public final class BffGroupAvatar {
    private final String avatar;

    public BffGroupAvatar(String string2) {
        this.avatar = string2;
    }

    public static /* synthetic */ BffGroupAvatar copy$default(BffGroupAvatar bffGroupAvatar, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = bffGroupAvatar.avatar;
        }
        return bffGroupAvatar.copy(string2);
    }

    public final String component1() {
        return this.avatar;
    }

    public final BffGroupAvatar copy(String string2) {
        BffGroupAvatar bffGroupAvatar = new BffGroupAvatar(string2);
        return bffGroupAvatar;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffGroupAvatar;
        if (!bl2) {
            return false;
        }
        object = (BffGroupAvatar)object;
        String string2 = this.avatar;
        object = ((BffGroupAvatar)object).avatar;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public int hashCode() {
        int n8;
        String string2 = this.avatar;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n8;
    }

    public String toString() {
        String string2 = this.avatar;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffGroupAvatar(avatar=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

