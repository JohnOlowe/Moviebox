/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.FeatureRights$a;
import com.transsion.memberapi.MemberFeatureData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class FeatureRights
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List rights;

    static {
        FeatureRights$a featureRights$a = new FeatureRights$a();
        CREATOR = featureRights$a;
    }

    public FeatureRights(List list2) {
        this.rights = list2;
    }

    public static /* synthetic */ FeatureRights copy$default(FeatureRights featureRights, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = featureRights.rights;
        }
        return featureRights.copy(list2);
    }

    public final List component1() {
        return this.rights;
    }

    public final FeatureRights copy(List list2) {
        FeatureRights featureRights = new FeatureRights(list2);
        return featureRights;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof FeatureRights;
        if (!bl2) {
            return false;
        }
        object = (FeatureRights)object;
        List list2 = this.rights;
        object = ((FeatureRights)object).rights;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getRights() {
        return this.rights;
    }

    public int hashCode() {
        int n8;
        List list2 = this.rights;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public String toString() {
        List list2 = this.rights;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FeatureRights(rights=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.rights;
        if (object == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                MemberFeatureData memberFeatureData = (MemberFeatureData)object.next();
                memberFeatureData.writeToParcel(parcel, n8);
            }
        }
    }
}

