package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J:\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020\u0003J\u0013\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0005\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000b\"\u0004\b\u0018\u0010\r¨\u0006+"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/SubscriptionStatsBean;", "Landroid/os/Parcelable;", "followerCount", "", "followingCount", "isSubscribed", "", "publishCount", "<init>", "(ILjava/lang/Integer;Ljava/lang/Boolean;I)V", "getFollowerCount", "()I", "setFollowerCount", "(I)V", "getFollowingCount", "()Ljava/lang/Integer;", "setFollowingCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "setSubscribed", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getPublishCount", "setPublishCount", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/Integer;Ljava/lang/Boolean;I)Lcom/transsion/room/sub/bean/subscription/SubscriptionStatsBean;", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SubscriptionStatsBean implements Parcelable {
    public static final Parcelable.Creator<SubscriptionStatsBean> CREATOR = new a();
    private int followerCount;
    private Integer followingCount;
    private Boolean isSubscribed;
    private int publishCount;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SubscriptionStatsBean createFromParcel(Parcel parcel) {
            Integer num;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            int readInt = parcel.readInt();
            Boolean bool = null;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
            return new SubscriptionStatsBean(readInt, num, bool, parcel.readInt());
        }

        /* renamed from: b */
        public final SubscriptionStatsBean[] newArray(int i11) {
            return new SubscriptionStatsBean[i11];
        }
    }

    public SubscriptionStatsBean() {
        this(0, (Integer) null, (Boolean) null, 0, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SubscriptionStatsBean copy$default(SubscriptionStatsBean subscriptionStatsBean, int i11, Integer num, Boolean bool, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = subscriptionStatsBean.followerCount;
        }
        if ((i13 & 2) != 0) {
            num = subscriptionStatsBean.followingCount;
        }
        if ((i13 & 4) != 0) {
            bool = subscriptionStatsBean.isSubscribed;
        }
        if ((i13 & 8) != 0) {
            i12 = subscriptionStatsBean.publishCount;
        }
        return subscriptionStatsBean.copy(i11, num, bool, i12);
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

    public final SubscriptionStatsBean copy(int i11, Integer num, Boolean bool, int i12) {
        return new SubscriptionStatsBean(i11, num, bool, i12);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscriptionStatsBean)) {
            return false;
        }
        SubscriptionStatsBean subscriptionStatsBean = (SubscriptionStatsBean) obj;
        if (this.followerCount == subscriptionStatsBean.followerCount && Intrinsics.c(this.followingCount, subscriptionStatsBean.followingCount) && Intrinsics.c(this.isSubscribed, subscriptionStatsBean.isSubscribed) && this.publishCount == subscriptionStatsBean.publishCount) {
            return true;
        }
        return false;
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
        int i11;
        int i12 = this.followerCount * 31;
        Integer num = this.followingCount;
        int i13 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i14 = (i12 + i11) * 31;
        Boolean bool = this.isSubscribed;
        if (bool != null) {
            i13 = bool.hashCode();
        }
        return ((i14 + i13) * 31) + this.publishCount;
    }

    public final Boolean isSubscribed() {
        return this.isSubscribed;
    }

    public final void setFollowerCount(int i11) {
        this.followerCount = i11;
    }

    public final void setFollowingCount(Integer num) {
        this.followingCount = num;
    }

    public final void setPublishCount(int i11) {
        this.publishCount = i11;
    }

    public final void setSubscribed(Boolean bool) {
        this.isSubscribed = bool;
    }

    public String toString() {
        int i11 = this.followerCount;
        Integer num = this.followingCount;
        Boolean bool = this.isSubscribed;
        int i12 = this.publishCount;
        return "SubscriptionStatsBean(followerCount=" + i11 + ", followingCount=" + num + ", isSubscribed=" + bool + ", publishCount=" + i12 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.followerCount);
        Integer num = this.followingCount;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Boolean bool = this.isSubscribed;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeInt(this.publishCount);
    }

    public SubscriptionStatsBean(int i11, Integer num, Boolean bool, int i12) {
        this.followerCount = i11;
        this.followingCount = num;
        this.isSubscribed = bool;
        this.publishCount = i12;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SubscriptionStatsBean(int i11, Integer num, Boolean bool, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : num, (i13 & 4) != 0 ? Boolean.FALSE : bool, (i13 & 8) != 0 ? 0 : i12);
    }
}
