/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class User
implements Serializable {
    private String avatar;
    private String nickname;
    private String userId;
    private String username;

    public User(String string2, String string3, String string4, String string5) {
        this.avatar = string2;
        this.nickname = string3;
        this.userId = string4;
        this.username = string5;
    }

    public static /* synthetic */ User copy$default(User user, String string2, String string3, String string4, String string5, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = user.avatar;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = user.nickname;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = user.userId;
        }
        if ((n8 &= 8) != 0) {
            string5 = user.username;
        }
        return user.copy(string2, string3, string4, string5);
    }

    public final String component1() {
        return this.avatar;
    }

    public final String component2() {
        return this.nickname;
    }

    public final String component3() {
        return this.userId;
    }

    public final String component4() {
        return this.username;
    }

    public final User copy(String string2, String string3, String string4, String string5) {
        User user = new User(string2, string3, string4, string5);
        return user;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof User;
        if (!bl2) {
            return false;
        }
        object = (User)object;
        String string2 = this.avatar;
        String string3 = ((User)object).avatar;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.nickname;
        string3 = ((User)object).nickname;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.userId;
        string3 = ((User)object).userId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.username;
        object = ((User)object).username;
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

    public final String getUserId() {
        return this.userId;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.avatar;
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
        string3 = this.userId;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.username;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setAvatar(String string2) {
        this.avatar = string2;
    }

    public final void setNickname(String string2) {
        this.nickname = string2;
    }

    public final void setUserId(String string2) {
        this.userId = string2;
    }

    public final void setUsername(String string2) {
        this.username = string2;
    }

    public String toString() {
        String string2 = this.avatar;
        String string3 = this.nickname;
        String string4 = this.userId;
        String string5 = this.username;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("User(avatar=");
        stringBuilder.append(string2);
        stringBuilder.append(", nickname=");
        stringBuilder.append(string3);
        stringBuilder.append(", userId=");
        stringBuilder.append(string4);
        stringBuilder.append(", username=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

