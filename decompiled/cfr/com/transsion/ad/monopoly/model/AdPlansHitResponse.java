/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.ad.monopoly.model.AdPlansHitResponse$a;
import kotlin.jvm.internal.Intrinsics;

public final class AdPlansHitResponse
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final boolean isHit;
    private final String rejectMsg;

    static {
        AdPlansHitResponse$a adPlansHitResponse$a = new AdPlansHitResponse$a();
        CREATOR = adPlansHitResponse$a;
    }

    public AdPlansHitResponse(boolean bl, String string2) {
        this.isHit = bl;
        this.rejectMsg = string2;
    }

    public static /* synthetic */ AdPlansHitResponse copy$default(AdPlansHitResponse adPlansHitResponse, boolean bl, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = adPlansHitResponse.isHit;
        }
        if ((n8 &= 2) != 0) {
            string2 = adPlansHitResponse.rejectMsg;
        }
        return adPlansHitResponse.copy(bl, string2);
    }

    public final boolean component1() {
        return this.isHit;
    }

    public final String component2() {
        return this.rejectMsg;
    }

    public final AdPlansHitResponse copy(boolean bl, String string2) {
        AdPlansHitResponse adPlansHitResponse = new AdPlansHitResponse(bl, string2);
        return adPlansHitResponse;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AdPlansHitResponse;
        if (!bl2) {
            return false;
        }
        object = (AdPlansHitResponse)object;
        bl2 = this.isHit;
        boolean bl3 = ((AdPlansHitResponse)object).isHit;
        if (bl2 != bl3) {
            return false;
        }
        String string2 = this.rejectMsg;
        object = ((AdPlansHitResponse)object).rejectMsg;
        boolean bl4 = Intrinsics.c(string2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final String getRejectMsg() {
        return this.rejectMsg;
    }

    public int hashCode() {
        int n8;
        int n9 = e.a(this.isHit) * 31;
        String string2 = this.rejectMsg;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n9 + n8;
    }

    public final boolean isHit() {
        return this.isHit;
    }

    public String toString() {
        boolean bl = this.isHit;
        String string2 = this.rejectMsg;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdPlansHitResponse(isHit=");
        stringBuilder.append(bl);
        stringBuilder.append(", rejectMsg=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.isHit ? 1 : 0;
        parcel.writeInt(n8);
        String string2 = this.rejectMsg;
        parcel.writeString(string2);
    }
}

