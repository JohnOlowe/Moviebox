/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.OperatingInfoTrending;
import kotlin.jvm.internal.Intrinsics;

public final class OperatingInfoTrending$a
implements Parcelable.Creator {
    public final OperatingInfoTrending a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        int n8 = parcel.readInt();
        OperatingInfoTrending operatingInfoTrending = new OperatingInfoTrending(string2, string3, n8);
        return operatingInfoTrending;
    }

    public final OperatingInfoTrending[] b(int n8) {
        return new OperatingInfoTrending[n8];
    }
}

