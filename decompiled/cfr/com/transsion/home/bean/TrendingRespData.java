/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.TrendingRespData$a;
import com.transsion.home.bean.TrendingRespItem;
import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingRespData
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private List items;
    private Pager pager;
    private Integer perRow;
    private List transferData;

    static {
        TrendingRespData$a trendingRespData$a = new TrendingRespData$a();
        CREATOR = trendingRespData$a;
        $stable = 8;
    }

    public TrendingRespData() {
        this(null, null, null, null, 15, null);
    }

    public TrendingRespData(List list2, Pager pager, List list3, Integer n8) {
        this.items = list2;
        this.pager = pager;
        this.transferData = list3;
        this.perRow = n8;
    }

    public /* synthetic */ TrendingRespData(List list2, Pager pager, List list3, Integer n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            list2 = null;
        }
        if ((n10 = n9 & 2) != 0) {
            pager = null;
        }
        if ((n10 = n9 & 4) != 0) {
            list3 = null;
        }
        if ((n9 &= 8) != 0) {
            int n11 = 1;
            n8 = n11;
        }
        this(list2, pager, list3, n8);
    }

    public static /* synthetic */ TrendingRespData copy$default(TrendingRespData trendingRespData, List list2, Pager pager, List list3, Integer n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            list2 = trendingRespData.items;
        }
        if ((n10 = n9 & 2) != 0) {
            pager = trendingRespData.pager;
        }
        if ((n10 = n9 & 4) != 0) {
            list3 = trendingRespData.transferData;
        }
        if ((n9 &= 8) != 0) {
            n8 = trendingRespData.perRow;
        }
        return trendingRespData.copy(list2, pager, list3, n8);
    }

    public final List component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final List component3() {
        return this.transferData;
    }

    public final Integer component4() {
        return this.perRow;
    }

    public final TrendingRespData copy(List list2, Pager pager, List list3, Integer n8) {
        TrendingRespData trendingRespData = new TrendingRespData(list2, pager, list3, n8);
        return trendingRespData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TrendingRespData;
        if (!bl2) {
            return false;
        }
        object = (TrendingRespData)object;
        Object object2 = this.items;
        Object object3 = ((TrendingRespData)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object3 = ((TrendingRespData)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.transferData;
        object3 = ((TrendingRespData)object).transferData;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.perRow;
        object = ((TrendingRespData)object).perRow;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final Integer getPerRow() {
        return this.perRow;
    }

    public final List getTransferData() {
        return this.transferData;
    }

    public int hashCode() {
        int n8;
        int n9;
        List list2 = this.items;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        Object object = this.pager;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Pager)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.transferData;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.perRow;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public final void setPerRow(Integer n8) {
        this.perRow = n8;
    }

    public final void setTransferData(List list2) {
        this.transferData = list2;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        List list3 = this.transferData;
        Integer n8 = this.perRow;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrendingRespData(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", transferData=");
        stringBuilder.append(list3);
        stringBuilder.append(", perRow=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Parcelable parcelable;
        int n9;
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.items;
        int n10 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                parcelable = (TrendingRespItem)iterator.next();
                ((TrendingRespItem)parcelable).writeToParcel(parcel, n8);
            }
        }
        iterator = this.pager;
        parcel.writeSerializable((Serializable)((Object)iterator));
        iterator = this.transferData;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                parcelable = (OperateItem)iterator.next();
                ((OperateItem)parcelable).writeToParcel(parcel, n8);
            }
        }
        Integer n11 = this.perRow;
        if (n11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n8 = n11;
            parcel.writeInt(n8);
        }
    }
}

