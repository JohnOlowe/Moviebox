/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.athena.data.TrackData;

class TrackData$athena
implements Parcelable.Creator {
    TrackData$athena() {
    }

    public Object createFromParcel(Parcel parcel) {
        TrackData trackData = new TrackData(parcel);
        return trackData;
    }

    public Object[] newArray(int n8) {
        return new TrackData[n8];
    }
}

