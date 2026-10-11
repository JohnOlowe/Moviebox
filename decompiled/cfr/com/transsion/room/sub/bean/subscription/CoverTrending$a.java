/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CoverTrending;
import com.transsion.room.sub.bean.subscription.GifTrending;
import kotlin.jvm.internal.Intrinsics;

public final class CoverTrending$a
implements Parcelable.Creator {
    public final CoverTrending a(Parcel parcel) {
        CoverTrending coverTrending;
        Parcelable parcelable;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        int n8 = parcel.readInt();
        int n9 = parcel.readInt();
        int n10 = parcel.readInt();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        int n11 = parcel.readInt();
        if (n11 == 0) {
            n11 = 0;
            parcelable = null;
        } else {
            parcelable = (Parcelable)GifTrending.CREATOR.createFromParcel(parcel);
        }
        GifTrending gifTrending = parcelable;
        gifTrending = parcelable;
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        parcelable = coverTrending;
        coverTrending = new CoverTrending(string2, n8, n9, n10, string3, string4, gifTrending, string5, string6);
        return coverTrending;
    }

    public final CoverTrending[] b(int n8) {
        return new CoverTrending[n8];
    }
}

