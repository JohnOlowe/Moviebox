package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/transsion/ad/monopoly/model/AdPlansHitResponse;", "Landroid/os/Parcelable;", "isHit", "", "rejectMsg", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getRejectMsg", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AdPlansHitResponse implements Parcelable {
    public static final Parcelable.Creator<AdPlansHitResponse> CREATOR = new a();
    private final boolean isHit;
    private final String rejectMsg;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final AdPlansHitResponse createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new AdPlansHitResponse(z10, parcel.readString());
        }

        /* renamed from: b */
        public final AdPlansHitResponse[] newArray(int i11) {
            return new AdPlansHitResponse[i11];
        }
    }

    public AdPlansHitResponse(boolean z10, String str) {
        this.isHit = z10;
        this.rejectMsg = str;
    }

    public static /* synthetic */ AdPlansHitResponse copy$default(AdPlansHitResponse adPlansHitResponse, boolean z10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = adPlansHitResponse.isHit;
        }
        if ((i11 & 2) != 0) {
            str = adPlansHitResponse.rejectMsg;
        }
        return adPlansHitResponse.copy(z10, str);
    }

    public final boolean component1() {
        return this.isHit;
    }

    public final String component2() {
        return this.rejectMsg;
    }

    public final AdPlansHitResponse copy(boolean z10, String str) {
        return new AdPlansHitResponse(z10, str);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdPlansHitResponse)) {
            return false;
        }
        AdPlansHitResponse adPlansHitResponse = (AdPlansHitResponse) obj;
        if (this.isHit == adPlansHitResponse.isHit && Intrinsics.c(this.rejectMsg, adPlansHitResponse.rejectMsg)) {
            return true;
        }
        return false;
    }

    public final String getRejectMsg() {
        return this.rejectMsg;
    }

    public int hashCode() {
        int i11;
        int a11 = e.a(this.isHit) * 31;
        String str = this.rejectMsg;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return a11 + i11;
    }

    public final boolean isHit() {
        return this.isHit;
    }

    public String toString() {
        boolean z10 = this.isHit;
        String str = this.rejectMsg;
        return "AdPlansHitResponse(isHit=" + z10 + ", rejectMsg=" + str + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.isHit ? 1 : 0);
        parcel.writeString(this.rejectMsg);
    }
}
