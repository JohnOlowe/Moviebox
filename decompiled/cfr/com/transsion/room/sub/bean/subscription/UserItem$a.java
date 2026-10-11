/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.UserItem;
import kotlin.jvm.internal.Intrinsics;

public final class UserItem$a
implements Parcelable.Creator {
    public final UserItem a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        int n8 = parcel.readInt();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        int n9 = parcel.readInt();
        String string6 = parcel.readString();
        int n10 = parcel.readInt();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        String string11 = parcel.readString();
        String string12 = parcel.readString();
        UserItem userItem = new UserItem(string2, n8, string3, string4, string5, n9, string6, n10, string7, string8, string9, string10, string11, string12);
        return userItem;
    }

    public final UserItem[] b(int n8) {
        return new UserItem[n8];
    }
}

