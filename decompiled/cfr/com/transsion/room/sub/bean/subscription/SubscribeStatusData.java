/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.room.sub.bean.subscription.SubscribeStatusData$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubscribeStatusData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final boolean isMutual;
    private final boolean isSubscribed;

    static {
        SubscribeStatusData$a subscribeStatusData$a = new SubscribeStatusData$a();
        CREATOR = subscribeStatusData$a;
    }

    public SubscribeStatusData() {
        this(false, false, 3, null);
    }

    public SubscribeStatusData(boolean bl, boolean bl2) {
        this.isSubscribed = bl;
        this.isMutual = bl2;
    }

    public /* synthetic */ SubscribeStatusData(boolean bl, boolean bl2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = false;
        }
        if ((n8 &= 2) != 0) {
            bl2 = false;
        }
        this(bl, bl2);
    }

    public static /* synthetic */ SubscribeStatusData copy$default(SubscribeStatusData subscribeStatusData, boolean bl, boolean bl2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = subscribeStatusData.isSubscribed;
        }
        if ((n8 &= 2) != 0) {
            bl2 = subscribeStatusData.isMutual;
        }
        return subscribeStatusData.copy(bl, bl2);
    }

    public final boolean component1() {
        return this.isSubscribed;
    }

    public final boolean component2() {
        return this.isMutual;
    }

    public final SubscribeStatusData copy(boolean bl, boolean bl2) {
        SubscribeStatusData subscribeStatusData = new SubscribeStatusData(bl, bl2);
        return subscribeStatusData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubscribeStatusData;
        if (!bl2) {
            return false;
        }
        object = (SubscribeStatusData)object;
        bl2 = this.isSubscribed;
        boolean bl3 = ((SubscribeStatusData)object).isSubscribed;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.isMutual;
        boolean bl4 = ((SubscribeStatusData)object).isMutual;
        if (bl2 != bl4) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = e.a(this.isSubscribed) * 31;
        int n9 = e.a(this.isMutual);
        return n8 + n9;
    }

    public final boolean isMutual() {
        return this.isMutual;
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    public String toString() {
        boolean bl = this.isSubscribed;
        boolean bl2 = this.isMutual;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubscribeStatusData(isSubscribed=");
        stringBuilder.append(bl);
        stringBuilder.append(", isMutual=");
        stringBuilder.append(bl2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.isSubscribed ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.isMutual ? 1 : 0;
        parcel.writeInt(n8);
    }
}

