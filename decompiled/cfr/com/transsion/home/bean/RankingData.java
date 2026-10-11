/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.home.bean.RankingData$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RankingData
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private Integer perRow;
    private transient boolean rankingHorizontal;

    static {
        RankingData$a rankingData$a = new RankingData$a();
        CREATOR = rankingData$a;
        $stable = 8;
    }

    public RankingData() {
        this(null, false, 3, null);
    }

    public RankingData(Integer n8, boolean bl) {
        this.perRow = n8;
        this.rankingHorizontal = bl;
    }

    public /* synthetic */ RankingData(Integer n8, boolean bl, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            int n11 = 3;
            n8 = n11;
        }
        if ((n9 &= 2) != 0) {
            bl = false;
        }
        this(n8, bl);
    }

    public static /* synthetic */ RankingData copy$default(RankingData rankingData, Integer n8, boolean bl, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = rankingData.perRow;
        }
        if ((n9 &= 2) != 0) {
            bl = rankingData.rankingHorizontal;
        }
        return rankingData.copy(n8, bl);
    }

    public final Integer component1() {
        return this.perRow;
    }

    public final boolean component2() {
        return this.rankingHorizontal;
    }

    public final RankingData copy(Integer n8, boolean bl) {
        RankingData rankingData = new RankingData(n8, bl);
        return rankingData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RankingData;
        if (!bl2) {
            return false;
        }
        object = (RankingData)object;
        Integer n8 = this.perRow;
        Integer n9 = ((RankingData)object).perRow;
        bl2 = Intrinsics.c(n8, n9);
        if (!bl2) {
            return false;
        }
        bl2 = this.rankingHorizontal;
        boolean bl3 = ((RankingData)object).rankingHorizontal;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getPerRow() {
        return this.perRow;
    }

    public final boolean getRankingHorizontal() {
        return this.rankingHorizontal;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.perRow;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        int n10 = e.a(this.rankingHorizontal);
        return (n8 *= 31) + n10;
    }

    public final void setPerRow(Integer n8) {
        this.perRow = n8;
    }

    public final void setRankingHorizontal(boolean bl) {
        this.rankingHorizontal = bl;
    }

    public String toString() {
        Integer n8 = this.perRow;
        boolean bl = this.rankingHorizontal;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RankingData(perRow=");
        stringBuilder.append(n8);
        stringBuilder.append(", rankingHorizontal=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Integer n9 = this.perRow;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            int n10 = 1;
            parcel.writeInt(n10);
            n8 = n9;
        }
        parcel.writeInt(n8);
        n8 = this.rankingHorizontal ? 1 : 0;
        parcel.writeInt(n8);
    }
}

