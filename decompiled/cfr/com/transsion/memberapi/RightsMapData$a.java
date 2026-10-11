/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.FeatureRights;
import com.transsion.memberapi.RightsMapData;
import kotlin.jvm.internal.Intrinsics;

public final class RightsMapData$a
implements Parcelable.Creator {
    public final RightsMapData a(Parcel parcel) {
        FeatureRights featureRights;
        FeatureRights featureRights2;
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        FeatureRights featureRights3 = null;
        if (n8 == 0) {
            n8 = 0;
            featureRights2 = null;
        } else {
            featureRights2 = (FeatureRights)FeatureRights.CREATOR.createFromParcel(parcel);
        }
        featureRights2 = featureRights2;
        int n9 = parcel.readInt();
        if (n9 == 0) {
            n9 = 0;
            featureRights = null;
        } else {
            featureRights = (FeatureRights)FeatureRights.CREATOR.createFromParcel(parcel);
        }
        featureRights = featureRights;
        int n10 = parcel.readInt();
        if (n10 != 0) {
            featureRights3 = FeatureRights.CREATOR.createFromParcel(parcel);
        }
        featureRights3 = featureRights3;
        RightsMapData rightsMapData = new RightsMapData(featureRights2, featureRights, featureRights3);
        return rightsMapData;
    }

    public final RightsMapData[] b(int n8) {
        return new RightsMapData[n8];
    }
}

