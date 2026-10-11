/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.pslink;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.db.pslink.AttributionPoint;
import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import kotlin.jvm.internal.Intrinsics;

public final class AttributionPoint$a
implements Parcelable.Creator {
    public final AttributionPoint a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        String string2 = parcel.readString();
        int n9 = parcel.readInt();
        String string3 = parcel.readString();
        AttributionPoint$AttributionType attributionPoint$AttributionType = AttributionPoint$AttributionType.valueOf(parcel.readString());
        long l8 = parcel.readLong();
        AttributionPoint attributionPoint = new AttributionPoint(n8, string2, n9, string3, attributionPoint$AttributionType, l8);
        return attributionPoint;
    }

    public final AttributionPoint[] b(int n8) {
        return new AttributionPoint[n8];
    }
}

