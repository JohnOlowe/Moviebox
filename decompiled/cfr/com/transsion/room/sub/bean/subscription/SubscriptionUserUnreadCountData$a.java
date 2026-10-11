/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.SubscriptionUserUnreadCountData;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionUserUnreadCountData$a
implements Parcelable.Creator {
    public final SubscriptionUserUnreadCountData a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        SubscriptionUserUnreadCountData subscriptionUserUnreadCountData = new SubscriptionUserUnreadCountData(n8);
        return subscriptionUserUnreadCountData;
    }

    public final SubscriptionUserUnreadCountData[] b(int n8) {
        return new SubscriptionUserUnreadCountData[n8];
    }
}

