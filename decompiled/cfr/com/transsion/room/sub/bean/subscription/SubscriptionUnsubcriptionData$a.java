/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.SubscriptionUnsubcriptionData;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionUnsubcriptionData$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final SubscriptionUnsubcriptionData a(Parcel parcel) {
        void var3_6;
        Intrinsics.h(parcel, "parcel");
        int bl = parcel.readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            parcel = null;
        }
        SubscriptionUnsubcriptionData subscriptionUnsubcriptionData = new SubscriptionUnsubcriptionData((boolean)var3_6);
        return subscriptionUnsubcriptionData;
    }

    public final SubscriptionUnsubcriptionData[] b(int n8) {
        return new SubscriptionUnsubcriptionData[n8];
    }
}

