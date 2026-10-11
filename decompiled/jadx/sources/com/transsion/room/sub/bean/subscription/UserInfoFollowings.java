package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/transsion/room/sub/bean/subscription/UserInfoFollowings;", "Landroid/os/Parcelable;", "userInfo", "Lcom/transsion/room/sub/bean/subscription/UserItemFollowings;", "hasUnread", "", "<init>", "(Lcom/transsion/room/sub/bean/subscription/UserItemFollowings;Z)V", "getUserInfo", "()Lcom/transsion/room/sub/bean/subscription/UserItemFollowings;", "setUserInfo", "(Lcom/transsion/room/sub/bean/subscription/UserItemFollowings;)V", "getHasUnread", "()Z", "setHasUnread", "(Z)V", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UserInfoFollowings implements Parcelable {
    public static final Parcelable.Creator<UserInfoFollowings> CREATOR = new a();
    private boolean hasUnread;
    private UserItemFollowings userInfo;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UserInfoFollowings createFromParcel(Parcel parcel) {
            UserItemFollowings userItemFollowings;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                userItemFollowings = null;
            } else {
                userItemFollowings = UserItemFollowings.CREATOR.createFromParcel(parcel);
            }
            UserItemFollowings userItemFollowings2 = userItemFollowings;
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new UserInfoFollowings(userItemFollowings2, z10);
        }

        /* renamed from: b */
        public final UserInfoFollowings[] newArray(int i11) {
            return new UserInfoFollowings[i11];
        }
    }

    public UserInfoFollowings() {
        this((UserItemFollowings) null, false, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UserInfoFollowings copy$default(UserInfoFollowings userInfoFollowings, UserItemFollowings userItemFollowings, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            userItemFollowings = userInfoFollowings.userInfo;
        }
        if ((i11 & 2) != 0) {
            z10 = userInfoFollowings.hasUnread;
        }
        return userInfoFollowings.copy(userItemFollowings, z10);
    }

    public final UserItemFollowings component1() {
        return this.userInfo;
    }

    public final boolean component2() {
        return this.hasUnread;
    }

    public final UserInfoFollowings copy(UserItemFollowings userItemFollowings, boolean z10) {
        return new UserInfoFollowings(userItemFollowings, z10);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserInfoFollowings)) {
            return false;
        }
        UserInfoFollowings userInfoFollowings = (UserInfoFollowings) obj;
        if (Intrinsics.c(this.userInfo, userInfoFollowings.userInfo) && this.hasUnread == userInfoFollowings.hasUnread) {
            return true;
        }
        return false;
    }

    public final boolean getHasUnread() {
        return this.hasUnread;
    }

    public final UserItemFollowings getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        int i11;
        UserItemFollowings userItemFollowings = this.userInfo;
        if (userItemFollowings == null) {
            i11 = 0;
        } else {
            i11 = userItemFollowings.hashCode();
        }
        return (i11 * 31) + e.a(this.hasUnread);
    }

    public final void setHasUnread(boolean z10) {
        this.hasUnread = z10;
    }

    public final void setUserInfo(UserItemFollowings userItemFollowings) {
        this.userInfo = userItemFollowings;
    }

    public String toString() {
        UserItemFollowings userItemFollowings = this.userInfo;
        boolean z10 = this.hasUnread;
        return "UserInfoFollowings(userInfo=" + userItemFollowings + ", hasUnread=" + z10 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        UserItemFollowings userItemFollowings = this.userInfo;
        if (userItemFollowings == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            userItemFollowings.writeToParcel(parcel, i11);
        }
        parcel.writeInt(this.hasUnread ? 1 : 0);
    }

    public UserInfoFollowings(UserItemFollowings userItemFollowings, boolean z10) {
        this.userInfo = userItemFollowings;
        this.hasUnread = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UserInfoFollowings(UserItemFollowings userItemFollowings, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : userItemFollowings, (i11 & 2) != 0 ? false : z10);
    }
}
