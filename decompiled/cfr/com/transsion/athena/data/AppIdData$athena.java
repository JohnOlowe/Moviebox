/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.athena.data.AppIdData;

class AppIdData$athena
implements Parcelable.Creator {
    AppIdData$athena() {
    }

    public Object createFromParcel(Parcel parcel) {
        AppIdData appIdData = new AppIdData(parcel);
        return appIdData;
    }

    public Object[] newArray(int n8) {
        return new AppIdData[n8];
    }
}

