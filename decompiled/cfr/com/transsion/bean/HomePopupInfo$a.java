/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.HomePopupInfo;
import kotlin.jvm.internal.Intrinsics;

public final class HomePopupInfo$a
implements Parcelable.Creator {
    public final HomePopupInfo a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        long l8 = parcel.readLong();
        String string2 = parcel.readString();
        int n8 = parcel.readInt();
        String string3 = parcel.readString();
        int n9 = parcel.readInt();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        HomePopupInfo homePopupInfo = new HomePopupInfo(l8, string2, n8, string3, n9, string4, string5);
        return homePopupInfo;
    }

    public final HomePopupInfo[] b(int n8) {
        return new HomePopupInfo[n8];
    }
}

