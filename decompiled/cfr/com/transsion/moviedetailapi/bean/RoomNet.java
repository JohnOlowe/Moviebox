/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.RoomNet$a;
import kotlin.jvm.internal.Intrinsics;

public final class RoomNet
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String groupId;

    static {
        RoomNet$a roomNet$a = new RoomNet$a();
        CREATOR = roomNet$a;
    }

    public RoomNet(String string2) {
        this.groupId = string2;
    }

    public static /* synthetic */ RoomNet copy$default(RoomNet roomNet, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = roomNet.groupId;
        }
        return roomNet.copy(string2);
    }

    public final String component1() {
        return this.groupId;
    }

    public final RoomNet copy(String string2) {
        RoomNet roomNet = new RoomNet(string2);
        return roomNet;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RoomNet;
        if (!bl2) {
            return false;
        }
        object = (RoomNet)object;
        String string2 = this.groupId;
        object = ((RoomNet)object).groupId;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public int hashCode() {
        int n8;
        String string2 = this.groupId;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n8;
    }

    public final void setGroupId(String string2) {
        this.groupId = string2;
    }

    public String toString() {
        String string2 = this.groupId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomNet(groupId=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.groupId;
        parcel.writeString(string2);
    }
}

