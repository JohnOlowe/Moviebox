/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.api.gateway.bean.GatewayTrackData;

public final class GatewayTrackData$1
implements Parcelable.Creator {
    public GatewayTrackData createFromParcel(Parcel parcel) {
        GatewayTrackData gatewayTrackData = new GatewayTrackData(parcel);
        return gatewayTrackData;
    }

    public GatewayTrackData[] newArray(int n8) {
        return new GatewayTrackData[n8];
    }
}

