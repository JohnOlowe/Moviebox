/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class User
implements Serializable {
    private String avatar;
    private boolean isLogin;
    private String nickname;
    private int point;

    public User() {
        this(0, null, null, false, 15, null);
    }

    public User(int n8, String string2, String string3, boolean bl) {
        this.point = n8;
        this.nickname = string2;
        this.avatar = string3;
        this.isLogin = bl;
    }

    public /* synthetic */ User(int n8, String string2, String string3, boolean bl, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = 0;
        }
        if ((n10 = n9 & 2) != 0) {
            string2 = null;
        }
        if ((n10 = n9 & 4) != 0) {
            string3 = null;
        }
        if ((n9 &= 8) != 0) {
            bl = false;
        }
        this(n8, string2, string3, bl);
    }

    public static /* synthetic */ User copy$default(User user, int n8, String string2, String string3, boolean bl, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = user.point;
        }
        if ((n10 = n9 & 2) != 0) {
            string2 = user.nickname;
        }
        if ((n10 = n9 & 4) != 0) {
            string3 = user.avatar;
        }
        if ((n9 &= 8) != 0) {
            bl = user.isLogin;
        }
        return user.copy(n8, string2, string3, bl);
    }

    public final int component1() {
        return this.point;
    }

    public final String component2() {
        return this.nickname;
    }

    public final String component3() {
        return this.avatar;
    }

    public final boolean component4() {
        return this.isLogin;
    }

    public final User copy(int n8, String string2, String string3, boolean bl) {
        User user = new User(n8, string2, string3, bl);
        return user;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof User;
        if (n8 == 0) {
            return false;
        }
        object = (User)object;
        n8 = this.point;
        int n9 = ((User)object).point;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.nickname;
        String string3 = ((User)object).nickname;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.avatar;
        string3 = ((User)object).avatar;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.isLogin ? 1 : 0;
        int n10 = ((User)object).isLogin;
        if (n8 != n10) {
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

    public final int getPoint() {
        return this.point;
    }

    public int hashCode() {
        int n8;
        int n9 = this.point * 31;
        String string2 = this.nickname;
        int n10 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.avatar;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = e.a(this.isLogin);
        return n9 + n8;
    }

    public final boolean isLogin() {
        return this.isLogin;
    }

    public final void setAvatar(String string2) {
        this.avatar = string2;
    }

    public final void setLogin(boolean bl) {
        this.isLogin = bl;
    }

    public final void setNickname(String string2) {
        this.nickname = string2;
    }

    public final void setPoint(int n8) {
        this.point = n8;
    }

    public String toString() {
        int n8 = this.point;
        String string2 = this.nickname;
        String string3 = this.avatar;
        boolean bl = this.isLogin;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("User(point=");
        stringBuilder.append(n8);
        stringBuilder.append(", nickname=");
        stringBuilder.append(string2);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string3);
        stringBuilder.append(", isLogin=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

