/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.CountryItem;
import com.transsion.home.tv.bean.ImageInfo;
import kotlin.jvm.internal.Intrinsics;

public final class CountryItem$a
implements Parcelable.Creator {
    public final CountryItem a(Parcel parcel) {
        CountryItem countryItem;
        Parcelable parcelable;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            parcelable = null;
        } else {
            parcelable = (Parcelable)ImageInfo.CREATOR.createFromParcel(parcel);
        }
        ImageInfo imageInfo = parcelable;
        imageInfo = parcelable;
        String string5 = parcel.readString();
        parcelable = countryItem;
        countryItem = new CountryItem(string2, string3, string4, imageInfo, string5);
        return countryItem;
    }

    public final CountryItem[] b(int n8) {
        return new CountryItem[n8];
    }
}

