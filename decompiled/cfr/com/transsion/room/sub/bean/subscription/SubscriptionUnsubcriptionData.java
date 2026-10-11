/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.room.sub.bean.subscription.SubscriptionUnsubcriptionData$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionUnsubcriptionData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final boolean isSubscribed;

    static {
        SubscriptionUnsubcriptionData$a subscriptionUnsubcriptionData$a = new SubscriptionUnsubcriptionData$a();
        CREATOR = subscriptionUnsubcriptionData$a;
    }

    public SubscriptionUnsubcriptionData() {
        this(false, 1, null);
    }

    public SubscriptionUnsubcriptionData(boolean bl) {
        this.isSubscribed = bl;
    }

    public /* synthetic */ SubscriptionUnsubcriptionData(boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        this(bl);
    }

    public static /* synthetic */ SubscriptionUnsubcriptionData copy$default(SubscriptionUnsubcriptionData subscriptionUnsubcriptionData, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = subscriptionUnsubcriptionData.isSubscribed;
        }
        return subscriptionUnsubcriptionData.copy(bl);
    }

    public final boolean component1() {
        return this.isSubscribed;
    }

    public final SubscriptionUnsubcriptionData copy(boolean bl) {
        SubscriptionUnsubcriptionData subscriptionUnsubcriptionData = new SubscriptionUnsubcriptionData(bl);
        return subscriptionUnsubcriptionData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubscriptionUnsubcriptionData;
        if (!bl2) {
            return false;
        }
        object = (SubscriptionUnsubcriptionData)object;
        bl2 = this.isSubscribed;
        boolean bl3 = ((SubscriptionUnsubcriptionData)object).isSubscribed;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return e.a(this.isSubscribed);
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    public String toString() {
        boolean bl = this.isSubscribed;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubscriptionUnsubcriptionData(isSubscribed=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.isSubscribed ? 1 : 0;
        parcel.writeInt(n8);
    }
}

