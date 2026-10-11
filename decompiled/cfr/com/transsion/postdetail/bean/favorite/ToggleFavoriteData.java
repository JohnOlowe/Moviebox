/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean.favorite;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.postdetail.bean.favorite.ToggleFavoriteData$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ToggleFavoriteData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final boolean isAffected;

    static {
        ToggleFavoriteData$a toggleFavoriteData$a = new ToggleFavoriteData$a();
        CREATOR = toggleFavoriteData$a;
    }

    public ToggleFavoriteData() {
        this(false, 1, null);
    }

    public ToggleFavoriteData(boolean bl) {
        this.isAffected = bl;
    }

    public /* synthetic */ ToggleFavoriteData(boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        this(bl);
    }

    public static /* synthetic */ ToggleFavoriteData copy$default(ToggleFavoriteData toggleFavoriteData, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = toggleFavoriteData.isAffected;
        }
        return toggleFavoriteData.copy(bl);
    }

    public final boolean component1() {
        return this.isAffected;
    }

    public final ToggleFavoriteData copy(boolean bl) {
        ToggleFavoriteData toggleFavoriteData = new ToggleFavoriteData(bl);
        return toggleFavoriteData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ToggleFavoriteData;
        if (!bl2) {
            return false;
        }
        object = (ToggleFavoriteData)object;
        bl2 = this.isAffected;
        boolean bl3 = ((ToggleFavoriteData)object).isAffected;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return e.a(this.isAffected);
    }

    public final boolean isAffected() {
        return this.isAffected;
    }

    public String toString() {
        boolean bl = this.isAffected;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ToggleFavoriteData(isAffected=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.isAffected ? 1 : 0;
        parcel.writeInt(n8);
    }
}

