/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.SubscriptionUserUnreadCountData$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionUserUnreadCountData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final int unreadCount;

    static {
        SubscriptionUserUnreadCountData$a subscriptionUserUnreadCountData$a = new SubscriptionUserUnreadCountData$a();
        CREATOR = subscriptionUserUnreadCountData$a;
    }

    public SubscriptionUserUnreadCountData() {
        this(0, 1, null);
    }

    public SubscriptionUserUnreadCountData(int n8) {
        this.unreadCount = n8;
    }

    public /* synthetic */ SubscriptionUserUnreadCountData(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        this(n8);
    }

    public static /* synthetic */ SubscriptionUserUnreadCountData copy$default(SubscriptionUserUnreadCountData subscriptionUserUnreadCountData, int n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = subscriptionUserUnreadCountData.unreadCount;
        }
        return subscriptionUserUnreadCountData.copy(n8);
    }

    public final int component1() {
        return this.unreadCount;
    }

    public final SubscriptionUserUnreadCountData copy(int n8) {
        SubscriptionUserUnreadCountData subscriptionUserUnreadCountData = new SubscriptionUserUnreadCountData(n8);
        return subscriptionUserUnreadCountData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof SubscriptionUserUnreadCountData;
        if (n8 == 0) {
            return false;
        }
        object = (SubscriptionUserUnreadCountData)object;
        n8 = this.unreadCount;
        int n9 = ((SubscriptionUserUnreadCountData)object).unreadCount;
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
        stringBuilder.append("SubscriptionUserUnreadCountData(unreadCount=");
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

