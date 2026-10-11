package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\fHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/SubscribeStatusData;", "Landroid/os/Parcelable;", "isSubscribed", "", "isMutual", "<init>", "(ZZ)V", "()Z", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SubscribeStatusData implements Parcelable {
    public static final Parcelable.Creator<SubscribeStatusData> CREATOR = new a();
    private final boolean isMutual;
    private final boolean isSubscribed;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SubscribeStatusData createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            boolean z11 = false;
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (parcel.readInt() != 0) {
                z11 = true;
            }
            return new SubscribeStatusData(z10, z11);
        }

        /* renamed from: b */
        public final SubscribeStatusData[] newArray(int i11) {
            return new SubscribeStatusData[i11];
        }
    }

    public SubscribeStatusData() {
        this(false, false, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SubscribeStatusData copy$default(SubscribeStatusData subscribeStatusData, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = subscribeStatusData.isSubscribed;
        }
        if ((i11 & 2) != 0) {
            z11 = subscribeStatusData.isMutual;
        }
        return subscribeStatusData.copy(z10, z11);
    }

    public final boolean component1() {
        return this.isSubscribed;
    }

    public final boolean component2() {
        return this.isMutual;
    }

    public final SubscribeStatusData copy(boolean z10, boolean z11) {
        return new SubscribeStatusData(z10, z11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscribeStatusData)) {
            return false;
        }
        SubscribeStatusData subscribeStatusData = (SubscribeStatusData) obj;
        if (this.isSubscribed == subscribeStatusData.isSubscribed && this.isMutual == subscribeStatusData.isMutual) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (e.a(this.isSubscribed) * 31) + e.a(this.isMutual);
    }

    public final boolean isMutual() {
        return this.isMutual;
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    public String toString() {
        boolean z10 = this.isSubscribed;
        boolean z11 = this.isMutual;
        return "SubscribeStatusData(isSubscribed=" + z10 + ", isMutual=" + z11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.isSubscribed ? 1 : 0);
        parcel.writeInt(this.isMutual ? 1 : 0);
    }

    public SubscribeStatusData(boolean z10, boolean z11) {
        this.isSubscribed = z10;
        this.isMutual = z11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SubscribeStatusData(boolean z10, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? false : z11);
    }
}
