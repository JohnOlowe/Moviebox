/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.HotRank;
import com.transsion.search_pugc.bean.UGCRankSearchData$a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCRankSearchData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List hotRanks;

    static {
        UGCRankSearchData$a uGCRankSearchData$a = new UGCRankSearchData$a();
        CREATOR = uGCRankSearchData$a;
    }

    public UGCRankSearchData() {
        this(null, 1, null);
    }

    public UGCRankSearchData(List list2) {
        Intrinsics.h(list2, "hotRanks");
        this.hotRanks = list2;
    }

    public /* synthetic */ UGCRankSearchData(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = CollectionsKt.l();
        }
        this(list2);
    }

    public static /* synthetic */ UGCRankSearchData copy$default(UGCRankSearchData uGCRankSearchData, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = uGCRankSearchData.hotRanks;
        }
        return uGCRankSearchData.copy(list2);
    }

    public final List component1() {
        return this.hotRanks;
    }

    public final UGCRankSearchData copy(List list2) {
        Intrinsics.h(list2, "hotRanks");
        UGCRankSearchData uGCRankSearchData = new UGCRankSearchData(list2);
        return uGCRankSearchData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCRankSearchData;
        if (!bl2) {
            return false;
        }
        object = (UGCRankSearchData)object;
        List list2 = this.hotRanks;
        object = ((UGCRankSearchData)object).hotRanks;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getHotRanks() {
        return this.hotRanks;
    }

    public int hashCode() {
        return ((Object)this.hotRanks).hashCode();
    }

    public String toString() {
        List list2 = this.hotRanks;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCRankSearchData(hotRanks=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.hotRanks;
        int n9 = object.size();
        parcel.writeInt(n9);
        object = object.iterator();
        while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            HotRank hotRank = (HotRank)object.next();
            hotRank.writeToParcel(parcel, n8);
        }
    }
}

