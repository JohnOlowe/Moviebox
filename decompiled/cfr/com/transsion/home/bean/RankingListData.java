/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.RankingListData$a;
import com.transsion.home.bean.RankingListItem;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RankingListData
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private List items;
    private String rankingListId;

    static {
        RankingListData$a rankingListData$a = new RankingListData$a();
        CREATOR = rankingListData$a;
        $stable = 8;
    }

    public RankingListData() {
        this(null, null, 3, null);
    }

    public RankingListData(List list2, String string2) {
        this.items = list2;
        this.rankingListId = string2;
    }

    public /* synthetic */ RankingListData(List list2, String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = null;
        }
        if ((n8 &= 2) != 0) {
            string2 = null;
        }
        this(list2, string2);
    }

    public static /* synthetic */ RankingListData copy$default(RankingListData rankingListData, List list2, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = rankingListData.items;
        }
        if ((n8 &= 2) != 0) {
            string2 = rankingListData.rankingListId;
        }
        return rankingListData.copy(list2, string2);
    }

    public final List component1() {
        return this.items;
    }

    public final String component2() {
        return this.rankingListId;
    }

    public final RankingListData copy(List list2, String string2) {
        RankingListData rankingListData = new RankingListData(list2, string2);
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
        Object object2 = this.items;
        List list2 = ((RankingListData)object).items;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.rankingListId;
        object = ((RankingListData)object).rankingListId;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getRankingListId() {
        return this.rankingListId;
    }

    public int hashCode() {
        int n8;
        List list2 = this.items;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        String string2 = this.rankingListId;
        if (string2 != null) {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setRankingListId(String string2) {
        this.rankingListId = string2;
    }

    public String toString() {
        List list2 = this.items;
        String string2 = this.rankingListId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RankingListData(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", rankingListId=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        String string2;
        Intrinsics.h(parcel, "dest");
        Object object = this.items;
        if (object == null) {
            n8 = 0;
            string2 = null;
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
        string2 = this.rankingListId;
        parcel.writeString(string2);
    }
}

