/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.bean.CheckInEntity$a;
import kotlin.jvm.internal.Intrinsics;

public final class CheckInEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String groupId;

    static {
        CheckInEntity$a checkInEntity$a = new CheckInEntity$a();
        CREATOR = checkInEntity$a;
    }

    public CheckInEntity(String string2) {
        Intrinsics.h(string2, "groupId");
        this.groupId = string2;
    }

    public static /* synthetic */ CheckInEntity copy$default(CheckInEntity checkInEntity, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = checkInEntity.groupId;
        }
        return checkInEntity.copy(string2);
    }

    public final String component1() {
        return this.groupId;
    }

    public final CheckInEntity copy(String string2) {
        Intrinsics.h(string2, "groupId");
        CheckInEntity checkInEntity = new CheckInEntity(string2);
        return checkInEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CheckInEntity;
        if (!bl2) {
            return false;
        }
        object = (CheckInEntity)object;
        String string2 = this.groupId;
        object = ((CheckInEntity)object).groupId;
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
        return this.groupId.hashCode();
    }

    public final void setGroupId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.groupId = string2;
    }

    public String toString() {
        String string2 = this.groupId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CheckInEntity(groupId=");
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

