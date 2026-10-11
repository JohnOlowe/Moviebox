/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.SubscriptionUnReadData$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionUnReadData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final int unreadCount;

    static {
        SubscriptionUnReadData$a subscriptionUnReadData$a = new SubscriptionUnReadData$a();
        CREATOR = subscriptionUnReadData$a;
    }

    public SubscriptionUnReadData() {
        this(0, 1, null);
    }

    public SubscriptionUnReadData(int n8) {
        this.unreadCount = n8;
    }

    public /* synthetic */ SubscriptionUnReadData(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        this(n8);
    }

    public static /* synthetic */ SubscriptionUnReadData copy$default(SubscriptionUnReadData subscriptionUnReadData, int n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = subscriptionUnReadData.unreadCount;
        }
        return subscriptionUnReadData.copy(n8);
    }

    public final int component1() {
        return this.unreadCount;
    }

    public final SubscriptionUnReadData copy(int n8) {
        SubscriptionUnReadData subscriptionUnReadData = new SubscriptionUnReadData(n8);
        return subscriptionUnReadData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof SubscriptionUnReadData;
        if (n8 == 0) {
            return false;
        }
        object = (SubscriptionUnReadData)object;
        n8 = this.unreadCount;
        int n9 = ((SubscriptionUnReadData)object).unreadCount;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final int getUnreadCount() {
        return this.unreadCount;
    }

    public int hashCode() {
        return this.unreadCount;
    }

    public String toString() {
        int n8 = this.unreadCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubscriptionUnReadData(unreadCount=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.unreadCount;
        parcel.writeInt(n8);
    }
}

