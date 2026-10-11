/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.SubscriptionStatsBean;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionStatsBean$a
implements Parcelable.Creator {
    public final SubscriptionStatsBean a(Parcel parcel) {
        Integer n8;
        Intrinsics.h(parcel, "parcel");
        int n9 = parcel.readInt();
        int n10 = parcel.readInt();
        int n11 = 0;
        Boolean bl = null;
        if (n10 == 0) {
            n10 = 0;
            n8 = null;
        } else {
            n10 = parcel.readInt();
            n8 = n10;
        }
        int n12 = parcel.readInt();
        if (n12 != 0) {
            n11 = parcel.readInt();
            if (n11) {
                n11 = 1;
            } else {
                n11 = 0;
                bl = null;
            }
            bl = n11 != 0;
        }
        int n13 = parcel.readInt();
        SubscriptionStatsBean subscriptionStatsBean = new SubscriptionStatsBean(n9, n8, bl, n13);
        return subscriptionStatsBean;
    }

    public final SubscriptionStatsBean[] b(int n8) {
        return new SubscriptionStatsBean[n8];
    }
}

