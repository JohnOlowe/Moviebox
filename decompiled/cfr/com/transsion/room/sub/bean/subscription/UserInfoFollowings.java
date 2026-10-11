/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.room.sub.bean.subscription.UserInfoFollowings$a;
import com.transsion.room.sub.bean.subscription.UserItemFollowings;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UserInfoFollowings
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private boolean hasUnread;
    private UserItemFollowings userInfo;

    static {
        UserInfoFollowings$a userInfoFollowings$a = new UserInfoFollowings$a();
        CREATOR = userInfoFollowings$a;
    }

    public UserInfoFollowings() {
        this(null, false, 3, null);
    }

    public UserInfoFollowings(UserItemFollowings userItemFollowings, boolean bl) {
        this.userInfo = userItemFollowings;
        this.hasUnread = bl;
    }

    public /* synthetic */ UserInfoFollowings(UserItemFollowings userItemFollowings, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            userItemFollowings = null;
        }
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        this(userItemFollowings, bl);
    }

    public static /* synthetic */ UserInfoFollowings copy$default(UserInfoFollowings userInfoFollowings, UserItemFollowings userItemFollowings, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            userItemFollowings = userInfoFollowings.userInfo;
        }
        if ((n8 &= 2) != 0) {
            bl = userInfoFollowings.hasUnread;
        }
        return userInfoFollowings.copy(userItemFollowings, bl);
    }

    public final UserItemFollowings component1() {
        return this.userInfo;
    }

    public final boolean component2() {
        return this.hasUnread;
    }

    public final UserInfoFollowings copy(UserItemFollowings userItemFollowings, boolean bl) {
        UserInfoFollowings userInfoFollowings = new UserInfoFollowings(userItemFollowings, bl);
        return userInfoFollowings;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UserInfoFollowings;
        if (!bl2) {
            return false;
        }
        object = (UserInfoFollowings)object;
        UserItemFollowings userItemFollowings = this.userInfo;
        UserItemFollowings userItemFollowings2 = ((UserInfoFollowings)object).userInfo;
        bl2 = Intrinsics.c(userItemFollowings, userItemFollowings2);
        if (!bl2) {
            return false;
        }
        bl2 = this.hasUnread;
        boolean bl3 = ((UserInfoFollowings)object).hasUnread;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final boolean getHasUnread() {
        return this.hasUnread;
    }

    public final UserItemFollowings getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        int n8;
        UserItemFollowings userItemFollowings = this.userInfo;
        if (userItemFollowings == null) {
            n8 = 0;
            userItemFollowings = null;
        } else {
            n8 = userItemFollowings.hashCode();
        }
        int n9 = e.a(this.hasUnread);
        return (n8 *= 31) + n9;
    }

    public final void setHasUnread(boolean bl) {
        this.hasUnread = bl;
    }

    public final void setUserInfo(UserItemFollowings userItemFollowings) {
        this.userInfo = userItemFollowings;
    }

    public String toString() {
        UserItemFollowings userItemFollowings = this.userInfo;
        boolean bl = this.hasUnread;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UserInfoFollowings(userInfo=");
        stringBuilder.append(userItemFollowings);
        stringBuilder.append(", hasUnread=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        UserItemFollowings userItemFollowings = this.userInfo;
        if (userItemFollowings == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            userItemFollowings.writeToParcel(parcel, n8);
        }
        n8 = this.hasUnread ? 1 : 0;
        parcel.writeInt(n8);
    }
}

