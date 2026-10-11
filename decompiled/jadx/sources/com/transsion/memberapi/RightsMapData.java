package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/transsion/memberapi/RightsMapData;", "Landroid/os/Parcelable;", "basic", "Lcom/transsion/memberapi/FeatureRights;", "pro", "features", "<init>", "(Lcom/transsion/memberapi/FeatureRights;Lcom/transsion/memberapi/FeatureRights;Lcom/transsion/memberapi/FeatureRights;)V", "getBasic", "()Lcom/transsion/memberapi/FeatureRights;", "getPro", "getFeatures", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RightsMapData implements Parcelable {
    public static final Parcelable.Creator<RightsMapData> CREATOR = new a();
    private final FeatureRights basic;
    private final FeatureRights features;
    private final FeatureRights pro;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final RightsMapData createFromParcel(Parcel parcel) {
            FeatureRights featureRights;
            FeatureRights featureRights2;
            Intrinsics.h(parcel, "parcel");
            FeatureRights featureRights3 = null;
            if (parcel.readInt() == 0) {
                featureRights = null;
            } else {
                featureRights = FeatureRights.CREATOR.createFromParcel(parcel);
            }
            FeatureRights featureRights4 = featureRights;
            if (parcel.readInt() == 0) {
                featureRights2 = null;
            } else {
                featureRights2 = FeatureRights.CREATOR.createFromParcel(parcel);
            }
            FeatureRights featureRights5 = featureRights2;
            if (parcel.readInt() != 0) {
                featureRights3 = FeatureRights.CREATOR.createFromParcel(parcel);
            }
            return new RightsMapData(featureRights4, featureRights5, featureRights3);
        }

        /* renamed from: b */
        public final RightsMapData[] newArray(int i11) {
            return new RightsMapData[i11];
        }
    }

    public RightsMapData(FeatureRights featureRights, FeatureRights featureRights2, FeatureRights featureRights3) {
        this.basic = featureRights;
        this.pro = featureRights2;
        this.features = featureRights3;
    }

    public static /* synthetic */ RightsMapData copy$default(RightsMapData rightsMapData, FeatureRights featureRights, FeatureRights featureRights2, FeatureRights featureRights3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            featureRights = rightsMapData.basic;
        }
        if ((i11 & 2) != 0) {
            featureRights2 = rightsMapData.pro;
        }
        if ((i11 & 4) != 0) {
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
        return new RightsMapData(featureRights, featureRights2, featureRights3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RightsMapData)) {
            return false;
        }
        RightsMapData rightsMapData = (RightsMapData) obj;
        if (Intrinsics.c(this.basic, rightsMapData.basic) && Intrinsics.c(this.pro, rightsMapData.pro) && Intrinsics.c(this.features, rightsMapData.features)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        FeatureRights featureRights = this.basic;
        int i13 = 0;
        if (featureRights == null) {
            i11 = 0;
        } else {
            i11 = featureRights.hashCode();
        }
        int i14 = i11 * 31;
        FeatureRights featureRights2 = this.pro;
        if (featureRights2 == null) {
            i12 = 0;
        } else {
            i12 = featureRights2.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        FeatureRights featureRights3 = this.features;
        if (featureRights3 != null) {
            i13 = featureRights3.hashCode();
        }
        return i15 + i13;
    }

    public String toString() {
        FeatureRights featureRights = this.basic;
        FeatureRights featureRights2 = this.pro;
        FeatureRights featureRights3 = this.features;
        return "RightsMapData(basic=" + featureRights + ", pro=" + featureRights2 + ", features=" + featureRights3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        FeatureRights featureRights = this.basic;
        if (featureRights == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            featureRights.writeToParcel(parcel, i11);
        }
        FeatureRights featureRights2 = this.pro;
        if (featureRights2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            featureRights2.writeToParcel(parcel, i11);
        }
        FeatureRights featureRights3 = this.features;
        if (featureRights3 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        featureRights3.writeToParcel(parcel, i11);
    }
}
