/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.member.bean.PointsHistoryItem;
import kotlin.jvm.internal.Intrinsics;

public final class PointsHistoryItem$a
implements Parcelable.Creator {
    public final PointsHistoryItem a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        PointsHistoryItem pointsHistoryItem = new PointsHistoryItem(string2, string3, string4, string5, string6, string7, string8, string9);
        return pointsHistoryItem;
    }

    public final PointsHistoryItem[] b(int n8) {
        return new PointsHistoryItem[n8];
    }
}

