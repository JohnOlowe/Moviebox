package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\t\u001a\u00020\nJ\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\nHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/SubscriptionUnsubcriptionData;", "Landroid/os/Parcelable;", "isSubscribed", "", "<init>", "(Z)V", "()Z", "component1", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SubscriptionUnsubcriptionData implements Parcelable {
    public static final Parcelable.Creator<SubscriptionUnsubcriptionData> CREATOR = new a();
    private final boolean isSubscribed;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SubscriptionUnsubcriptionData createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new SubscriptionUnsubcriptionData(z10);
        }

        /* renamed from: b */
        public final SubscriptionUnsubcriptionData[] newArray(int i11) {
            return new SubscriptionUnsubcriptionData[i11];
        }
    }

    public SubscriptionUnsubcriptionData() {
        this(false, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SubscriptionUnsubcriptionData copy$default(SubscriptionUnsubcriptionData subscriptionUnsubcriptionData, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = subscriptionUnsubcriptionData.isSubscribed;
        }
        return subscriptionUnsubcriptionData.copy(z10);
    }

    public final boolean component1() {
        return this.isSubscribed;
    }

    public final SubscriptionUnsubcriptionData copy(boolean z10) {
        return new SubscriptionUnsubcriptionData(z10);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof SubscriptionUnsubcriptionData) && this.isSubscribed == ((SubscriptionUnsubcriptionData) obj).isSubscribed) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return e.a(this.isSubscribed);
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    public String toString() {
        boolean z10 = this.isSubscribed;
        return "SubscriptionUnsubcriptionData(isSubscribed=" + z10 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.isSubscribed ? 1 : 0);
    }

    public SubscriptionUnsubcriptionData(boolean z10) {
        this.isSubscribed = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SubscriptionUnsubcriptionData(boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10);
    }
}
