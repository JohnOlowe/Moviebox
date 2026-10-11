/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CoverInfoFeed;
import com.transsion.room.sub.bean.subscription.GifInfoFeed;
import kotlin.jvm.internal.Intrinsics;

public final class CoverInfoFeed$a
implements Parcelable.Creator {
    public final CoverInfoFeed a(Parcel parcel) {
        CoverInfoFeed coverInfoFeed;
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
            parcelable = (Parcelable)GifInfoFeed.CREATOR.createFromParcel(parcel);
        }
        GifInfoFeed gifInfoFeed = parcelable;
        gifInfoFeed = parcelable;
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        parcelable = coverInfoFeed;
        coverInfoFeed = new CoverInfoFeed(string2, n8, n9, n10, string3, string4, gifInfoFeed, string5, string6);
        return coverInfoFeed;
    }

    public final CoverInfoFeed[] b(int n8) {
        return new CoverInfoFeed[n8];
    }
}

