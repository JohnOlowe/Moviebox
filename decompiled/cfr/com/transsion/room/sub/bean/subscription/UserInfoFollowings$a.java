/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.UserInfoFollowings;
import com.transsion.room.sub.bean.subscription.UserItemFollowings;
import kotlin.jvm.internal.Intrinsics;

public final class UserInfoFollowings$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final UserInfoFollowings a(Parcel parcel) {
        void var5_8;
        UserItemFollowings userItemFollowings;
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            userItemFollowings = null;
        } else {
            userItemFollowings = (UserItemFollowings)UserItemFollowings.CREATOR.createFromParcel(parcel);
        }
        userItemFollowings = userItemFollowings;
        int bl = parcel.readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            parcel = null;
        }
        UserInfoFollowings userInfoFollowings = new UserInfoFollowings(userItemFollowings, (boolean)var5_8);
        return userInfoFollowings;
    }

    public final UserInfoFollowings[] b(int n8) {
        return new UserInfoFollowings[n8];
    }
}

