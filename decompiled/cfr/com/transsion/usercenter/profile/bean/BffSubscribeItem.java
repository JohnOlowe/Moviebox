/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import kotlin.jvm.internal.Intrinsics;

public final class BffSubscribeItem {
    private final String avatar;
    private final String nickname;
    private final String uid;

    public BffSubscribeItem(String string2, String string3, String string4) {
        this.uid = string2;
        this.nickname = string3;
        this.avatar = string4;
    }

    public static /* synthetic */ BffSubscribeItem copy$default(BffSubscribeItem bffSubscribeItem, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = bffSubscribeItem.uid;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = bffSubscribeItem.nickname;
        }
        if ((n8 &= 4) != 0) {
            string4 = bffSubscribeItem.avatar;
        }
        return bffSubscribeItem.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.uid;
    }

    public final String component2() {
        return this.nickname;
    }

    public final String component3() {
        return this.avatar;
    }

    public final BffSubscribeItem copy(String string2, String string3, String string4) {
        BffSubscribeItem bffSubscribeItem = new BffSubscribeItem(string2, string3, string4);
        return bffSubscribeItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffSubscribeItem;
        if (!bl2) {
            return false;
        }
        object = (BffSubscribeItem)object;
        String string2 = this.uid;
        String string3 = ((BffSubscribeItem)object).uid;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.nickname;
        string3 = ((BffSubscribeItem)object).nickname;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.avatar;
        object = ((BffSubscribeItem)object).avatar;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.uid;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.nickname;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.avatar;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.uid;
        String string3 = this.nickname;
        String string4 = this.avatar;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffSubscribeItem(uid=");
        stringBuilder.append(string2);
        stringBuilder.append(", nickname=");
        stringBuilder.append(string3);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

