/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.FeatureRights;
import com.transsion.memberapi.RightsMapData$a;
import kotlin.jvm.internal.Intrinsics;

public final class RightsMapData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final FeatureRights basic;
    private final FeatureRights features;
    private final FeatureRights pro;

    static {
        RightsMapData$a rightsMapData$a = new RightsMapData$a();
        CREATOR = rightsMapData$a;
    }

    public RightsMapData(FeatureRights featureRights, FeatureRights featureRights2, FeatureRights featureRights3) {
        this.basic = featureRights;
        this.pro = featureRights2;
        this.features = featureRights3;
    }

    public static /* synthetic */ RightsMapData copy$default(RightsMapData rightsMapData, FeatureRights featureRights, FeatureRights featureRights2, FeatureRights featureRights3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            featureRights = rightsMapData.basic;
        }
        if ((n9 = n8 & 2) != 0) {
            featureRights2 = rightsMapData.pro;
        }
        if ((n8 &= 4) != 0) {
            featureRights3 = rightsMapData.features;
        }
        return rightsMapData.copy(featureRights, featureRights2, featureRights3);
    }

    public final FeatureRights component1() {
        return this.basic;
    }

    public final FeatureRights component2() {
        return this.pro;
    }

    public final FeatureRights component3() {
        return this.features;
    }

    public final RightsMapData copy(FeatureRights featureRights, FeatureRights featureRights2, FeatureRights featureRights3) {
        RightsMapData rightsMapData = new RightsMapData(featureRights, featureRights2, featureRights3);
        return rightsMapData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RightsMapData;
        if (!bl2) {
            return false;
        }
        object = (RightsMapData)object;
        FeatureRights featureRights = this.basic;
        FeatureRights featureRights2 = ((RightsMapData)object).basic;
        bl2 = Intrinsics.c(featureRights, featureRights2);
        if (!bl2) {
            return false;
        }
        featureRights = this.pro;
        featureRights2 = ((RightsMapData)object).pro;
        bl2 = Intrinsics.c(featureRights, featureRights2);
        if (!bl2) {
            return false;
        }
        featureRights = this.features;
        object = ((RightsMapData)object).features;
        boolean bl3 = Intrinsics.c(featureRights, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final FeatureRights getBasic() {
        return this.basic;
    }

    public final FeatureRights getFeatures() {
        return this.features;
    }

    public final FeatureRights getPro() {
        return this.pro;
    }

    public int hashCode() {
        int n8;
        int n9;
        FeatureRights featureRights = this.basic;
        int n10 = 0;
        if (featureRights == null) {
            n9 = 0;
            featureRights = null;
        } else {
            n9 = featureRights.hashCode();
        }
        n9 *= 31;
        FeatureRights featureRights2 = this.pro;
        if (featureRights2 == null) {
            n8 = 0;
            featureRights2 = null;
        } else {
            n8 = featureRights2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        featureRights2 = this.features;
        if (featureRights2 != null) {
            n10 = featureRights2.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        FeatureRights featureRights = this.basic;
        FeatureRights featureRights2 = this.pro;
        FeatureRights featureRights3 = this.features;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RightsMapData(basic=");
        stringBuilder.append(featureRights);
        stringBuilder.append(", pro=");
        stringBuilder.append(featureRights2);
        stringBuilder.append(", features=");
        stringBuilder.append(featureRights3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        FeatureRights featureRights = this.basic;
        int n9 = 1;
        if (featureRights == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            featureRights.writeToParcel(parcel, n8);
        }
        featureRights = this.pro;
        if (featureRights == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            featureRights.writeToParcel(parcel, n8);
        }
        featureRights = this.features;
        if (featureRights == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            featureRights.writeToParcel(parcel, n8);
        }
    }
}

