/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.athena.data.TrackDataWrapper;

class TrackDataWrapper$athena
implements Parcelable.Creator {
    TrackDataWrapper$athena() {
    }

    public Object createFromParcel(Parcel parcel) {
        TrackDataWrapper trackDataWrapper = new TrackDataWrapper(parcel);
        return trackDataWrapper;
    }

    public Object[] newArray(int n8) {
        return new TrackDataWrapper[n8];
    }
}

