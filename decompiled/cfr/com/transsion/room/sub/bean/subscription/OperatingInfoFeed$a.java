/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.OperatingInfoFeed;
import kotlin.jvm.internal.Intrinsics;

public final class OperatingInfoFeed$a
implements Parcelable.Creator {
    public final OperatingInfoFeed a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        int n8 = parcel.readInt();
        OperatingInfoFeed operatingInfoFeed = new OperatingInfoFeed(string2, string3, n8);
        return operatingInfoFeed;
    }

    public final OperatingInfoFeed[] b(int n8) {
        return new OperatingInfoFeed[n8];
    }
}

