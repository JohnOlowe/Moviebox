/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.RankingListData$a;
import com.transsion.shorttv_pugc.bean.RankingListItem;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RankingListData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List items;

    static {
        RankingListData$a rankingListData$a = new RankingListData$a();
        CREATOR = rankingListData$a;
    }

    public RankingListData() {
        this(null, 1, null);
    }

    public RankingListData(List list2) {
        this.items = list2;
    }

    public /* synthetic */ RankingListData(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = null;
        }
        this(list2);
    }

    public static /* synthetic */ RankingListData copy$default(RankingListData rankingListData, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = rankingListData.items;
        }
        return rankingListData.copy(list2);
    }

    public final List component1() {
        return this.items;
    }

    public final RankingListData copy(List list2) {
        RankingListData rankingListData = new RankingListData(list2);
        return rankingListData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RankingListData;
        if (!bl2) {
            return false;
        }
        object = (RankingListData)object;
        List list2 = this.items;
        object = ((RankingListData)object).items;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public int hashCode() {
        int n8;
        List list2 = this.items;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public String toString() {
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RankingListData(items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.items;
        if (object == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                RankingListItem rankingListItem = (RankingListItem)object.next();
                rankingListItem.writeToParcel(parcel, n8);
            }
        }
    }
}

