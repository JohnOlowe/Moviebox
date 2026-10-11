/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.SubscriptionUnReadData;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionUnReadData$a
implements Parcelable.Creator {
    public final SubscriptionUnReadData a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        SubscriptionUnReadData subscriptionUnReadData = new SubscriptionUnReadData(n8);
        return subscriptionUnReadData;
    }

    public final SubscriptionUnReadData[] b(int n8) {
        return new SubscriptionUnReadData[n8];
    }
}

