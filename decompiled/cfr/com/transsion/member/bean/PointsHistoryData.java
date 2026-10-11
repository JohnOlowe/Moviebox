/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.member.bean.Pager;
import com.transsion.member.bean.PointsHistoryData$a;
import com.transsion.member.bean.PointsHistoryItem;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class PointsHistoryData
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private final String coinBalance;
    private final List list;
    private final Pager page;

    static {
        PointsHistoryData$a pointsHistoryData$a = new PointsHistoryData$a();
        CREATOR = pointsHistoryData$a;
        $stable = 8;
    }

    public PointsHistoryData(List list2, Pager pager, String string2) {
        Intrinsics.h(pager, "page");
        this.list = list2;
        this.page = pager;
        this.coinBalance = string2;
    }

    public static /* synthetic */ PointsHistoryData copy$default(PointsHistoryData pointsHistoryData, List list2, Pager pager, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = pointsHistoryData.list;
        }
        if ((n9 = n8 & 2) != 0) {
            pager = pointsHistoryData.page;
        }
        if ((n8 &= 4) != 0) {
            string2 = pointsHistoryData.coinBalance;
        }
        return pointsHistoryData.copy(list2, pager, string2);
    }

    public final List component1() {
        return this.list;
    }

    public final Pager component2() {
        return this.page;
    }

    public final String component3() {
        return this.coinBalance;
    }

    public final PointsHistoryData copy(List list2, Pager pager, String string2) {
        Intrinsics.h(pager, "page");
        PointsHistoryData pointsHistoryData = new PointsHistoryData(list2, pager, string2);
        return pointsHistoryData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PointsHistoryData;
        if (!bl2) {
            return false;
        }
        object = (PointsHistoryData)object;
        Object object2 = this.list;
        Object object3 = ((PointsHistoryData)object).list;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.page;
        object3 = ((PointsHistoryData)object).page;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.coinBalance;
        object = ((PointsHistoryData)object).coinBalance;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCoinBalance() {
        return this.coinBalance;
    }

    public final List getList() {
        return this.list;
    }

    public final Pager getPage() {
        return this.page;
    }

    public int hashCode() {
        int n8;
        List list2 = this.list;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        int n10 = this.page.hashCode();
        n8 = (n8 + n10) * 31;
        String string2 = this.coinBalance;
        if (string2 != null) {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.list;
        Pager pager = this.page;
        String string2 = this.coinBalance;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PointsHistoryData(list=");
        stringBuilder.append(list2);
        stringBuilder.append(", page=");
        stringBuilder.append(pager);
        stringBuilder.append(", coinBalance=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Object object;
        Intrinsics.h(parcel, "dest");
        Object object2 = this.list;
        if (object2 == null) {
            n8 = 0;
            object = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object2.size();
            parcel.writeInt(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                PointsHistoryItem pointsHistoryItem = (PointsHistoryItem)object2.next();
                pointsHistoryItem.writeToParcel(parcel, n8);
            }
        }
        object = this.page;
        parcel.writeSerializable((Serializable)object);
        object = this.coinBalance;
        parcel.writeString((String)object);
    }
}

