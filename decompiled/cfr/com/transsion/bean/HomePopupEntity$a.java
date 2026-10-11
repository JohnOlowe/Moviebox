/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.HomePopupEntity;
import com.transsion.bean.HomePopupInfo;
import kotlin.jvm.internal.Intrinsics;

public final class HomePopupEntity$a
implements Parcelable.Creator {
    public final HomePopupEntity a(Parcel parcel) {
        HomePopupEntity homePopupEntity;
        Intrinsics.h(parcel, "parcel");
        Object object = HomePopupInfo.CREATOR;
        HomePopupInfo homePopupInfo = (HomePopupInfo)object.createFromParcel(parcel);
        Object object2 = object = object.createFromParcel(parcel);
        object2 = (HomePopupInfo)object;
        int n8 = parcel.readInt();
        long l8 = parcel.readLong();
        object = homePopupEntity;
        homePopupEntity = new HomePopupEntity(homePopupInfo, (HomePopupInfo)object2, n8, l8);
        return homePopupEntity;
    }

    public final HomePopupEntity[] b(int n8) {
        return new HomePopupEntity[n8];
    }
}

