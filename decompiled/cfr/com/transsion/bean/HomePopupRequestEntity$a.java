/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.HomePopupRequestEntity;
import kotlin.jvm.internal.Intrinsics;

public final class HomePopupRequestEntity$a
implements Parcelable.Creator {
    public final HomePopupRequestEntity a(Parcel parcel) {
        Long l8;
        Intrinsics.h(parcel, "parcel");
        long l9 = parcel.readLong();
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            l8 = null;
        } else {
            long l10 = parcel.readLong();
            l8 = l10;
        }
        int n9 = parcel.readInt();
        HomePopupRequestEntity homePopupRequestEntity = new HomePopupRequestEntity(l9, l8, n9);
        return homePopupRequestEntity;
    }

    public final HomePopupRequestEntity[] b(int n8) {
        return new HomePopupRequestEntity[n8];
    }
}

