/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.AllMemberRightsData$a;
import com.transsion.memberapi.RightsMapData;
import kotlin.jvm.internal.Intrinsics;

public final class AllMemberRightsData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final RightsMapData rightsMap;

    static {
        AllMemberRightsData$a allMemberRightsData$a = new AllMemberRightsData$a();
        CREATOR = allMemberRightsData$a;
    }

    public AllMemberRightsData(RightsMapData rightsMapData) {
        this.rightsMap = rightsMapData;
    }

    public static /* synthetic */ AllMemberRightsData copy$default(AllMemberRightsData allMemberRightsData, RightsMapData rightsMapData, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            rightsMapData = allMemberRightsData.rightsMap;
        }
        return allMemberRightsData.copy(rightsMapData);
    }

    public final RightsMapData component1() {
        return this.rightsMap;
    }

    public final AllMemberRightsData copy(RightsMapData rightsMapData) {
        AllMemberRightsData allMemberRightsData = new AllMemberRightsData(rightsMapData);
        return allMemberRightsData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AllMemberRightsData;
        if (!bl2) {
            return false;
        }
        object = (AllMemberRightsData)object;
        RightsMapData rightsMapData = this.rightsMap;
        object = ((AllMemberRightsData)object).rightsMap;
        boolean bl3 = Intrinsics.c(rightsMapData, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final RightsMapData getRightsMap() {
        return this.rightsMap;
    }

    public int hashCode() {
        int n8;
        RightsMapData rightsMapData = this.rightsMap;
        if (rightsMapData == null) {
            n8 = 0;
            rightsMapData = null;
        } else {
            n8 = rightsMapData.hashCode();
        }
        return n8;
    }

    public String toString() {
        RightsMapData rightsMapData = this.rightsMap;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AllMemberRightsData(rightsMap=");
        stringBuilder.append(rightsMapData);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        RightsMapData rightsMapData = this.rightsMap;
        if (rightsMapData == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            rightsMapData.writeToParcel(parcel, n8);
        }
    }
}

