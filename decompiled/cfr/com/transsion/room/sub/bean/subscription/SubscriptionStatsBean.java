/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.SubscriptionStatsBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionStatsBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int followerCount;
    private Integer followingCount;
    private Boolean isSubscribed;
    private int publishCount;

    static {
        SubscriptionStatsBean$a subscriptionStatsBean$a = new SubscriptionStatsBean$a();
        CREATOR = subscriptionStatsBean$a;
    }

    public SubscriptionStatsBean() {
        this(0, null, null, 0, 15, null);
    }

    public SubscriptionStatsBean(int n8, Integer n9, Boolean bl, int n10) {
        this.followerCount = n8;
        this.followingCount = n9;
        this.isSubscribed = bl;
        this.publishCount = n10;
    }

    public /* synthetic */ SubscriptionStatsBean(int n8, Integer n9, Boolean bl, int n10, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        int n12 = n11 & 1;
        if (n12 != 0) {
            n8 = 0;
        }
        if ((n12 = n11 & 2) != 0) {
            n9 = 0;
        }
        if ((n12 = n11 & 4) != 0) {
            bl = Boolean.FALSE;
        }
        if ((n11 &= 8) != 0) {
            n10 = 0;
        }
        this(n8, n9, bl, n10);
    }

    public static /* synthetic */ SubscriptionStatsBean copy$default(SubscriptionStatsBean subscriptionStatsBean, int n8, Integer n9, Boolean bl, int n10, int n11, Object object) {
        int n12 = n11 & 1;
        if (n12 != 0) {
            n8 = subscriptionStatsBean.followerCount;
        }
        if ((n12 = n11 & 2) != 0) {
            n9 = subscriptionStatsBean.followingCount;
        }
        if ((n12 = n11 & 4) != 0) {
            bl = subscriptionStatsBean.isSubscribed;
        }
        if ((n11 &= 8) != 0) {
            n10 = subscriptionStatsBean.publishCount;
        }
        return subscriptionStatsBean.copy(n8, n9, bl, n10);
    }

    public final int component1() {
        return this.followerCount;
    }

    public final Integer component2() {
        return this.followingCount;
    }

    public final Boolean component3() {
        return this.isSubscribed;
    }

    public final int component4() {
        return this.publishCount;
    }

    public final SubscriptionStatsBean copy(int n8, Integer n9, Boolean bl, int n10) {
        SubscriptionStatsBean subscriptionStatsBean = new SubscriptionStatsBean(n8, n9, bl, n10);
        return subscriptionStatsBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof SubscriptionStatsBean;
        if (n8 == 0) {
            return false;
        }
        object = (SubscriptionStatsBean)object;
        n8 = this.followerCount;
        int n9 = ((SubscriptionStatsBean)object).followerCount;
        if (n8 != n9) {
            return false;
        }
        Comparable<Integer> comparable = this.followingCount;
        Comparable<Integer> comparable2 = ((SubscriptionStatsBean)object).followingCount;
        n8 = Intrinsics.c(comparable, comparable2) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        comparable = this.isSubscribed;
        comparable2 = ((SubscriptionStatsBean)object).isSubscribed;
        n8 = Intrinsics.c(comparable, comparable2) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.publishCount;
        int n10 = ((SubscriptionStatsBean)object).publishCount;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getFollowerCount() {
        return this.followerCount;
    }

    public final Integer getFollowingCount() {
        return this.followingCount;
    }

    public final int getPublishCount() {
        return this.publishCount;
    }

    public int hashCode() {
        int n8;
        int n9 = this.followerCount * 31;
        Comparable<Integer> comparable = this.followingCount;
        int n10 = 0;
        if (comparable == null) {
            n8 = 0;
            comparable = null;
        } else {
            n8 = comparable.hashCode();
        }
        n9 = (n9 + n8) * 31;
        comparable = this.isSubscribed;
        if (comparable != null) {
            n10 = comparable.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = this.publishCount;
        return n9 + n8;
    }

    public final Boolean isSubscribed() {
        return this.isSubscribed;
    }

    public final void setFollowerCount(int n8) {
        this.followerCount = n8;
    }

    public final void setFollowingCount(Integer n8) {
        this.followingCount = n8;
    }

    public final void setPublishCount(int n8) {
        this.publishCount = n8;
    }

    public final void setSubscribed(Boolean bl) {
        this.isSubscribed = bl;
    }

    public String toString() {
        int n8 = this.followerCount;
        Integer n9 = this.followingCount;
        Boolean bl = this.isSubscribed;
        int n10 = this.publishCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubscriptionStatsBean(followerCount=");
        stringBuilder.append(n8);
        stringBuilder.append(", followingCount=");
        stringBuilder.append(n9);
        stringBuilder.append(", isSubscribed=");
        stringBuilder.append(bl);
        stringBuilder.append(", publishCount=");
        stringBuilder.append(n10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.followerCount;
        parcel.writeInt(n8);
        Comparable<Integer> comparable = this.followingCount;
        int n9 = 1;
        if (comparable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)comparable;
            parcel.writeInt(n8);
        }
        comparable = this.isSubscribed;
        if (comparable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)comparable).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        n8 = this.publishCount;
        parcel.writeInt(n8);
    }
}

