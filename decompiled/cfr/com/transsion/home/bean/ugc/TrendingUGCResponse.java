/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean.ugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.ugc.TrendingUGCItem;
import com.transsion.home.bean.ugc.TrendingUGCResponse$a;
import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingUGCResponse
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private List items;
    private Pager pager;
    private transient List transferData;

    static {
        TrendingUGCResponse$a trendingUGCResponse$a = new TrendingUGCResponse$a();
        CREATOR = trendingUGCResponse$a;
        $stable = 8;
    }

    public TrendingUGCResponse() {
        this(null, null, null, 7, null);
    }

    public TrendingUGCResponse(List list2, Pager pager, List list3) {
        this.items = list2;
        this.pager = pager;
        this.transferData = list3;
    }

    public /* synthetic */ TrendingUGCResponse(List list2, Pager pager, List list3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            pager = null;
        }
        if ((n8 &= 4) != 0) {
            list3 = null;
        }
        this(list2, pager, list3);
    }

    public static /* synthetic */ TrendingUGCResponse copy$default(TrendingUGCResponse trendingUGCResponse, List list2, Pager pager, List list3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = trendingUGCResponse.items;
        }
        if ((n9 = n8 & 2) != 0) {
            pager = trendingUGCResponse.pager;
        }
        if ((n8 &= 4) != 0) {
            list3 = trendingUGCResponse.transferData;
        }
        return trendingUGCResponse.copy(list2, pager, list3);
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

    public final TrendingUGCResponse copy(List list2, Pager pager, List list3) {
        TrendingUGCResponse trendingUGCResponse = new TrendingUGCResponse(list2, pager, list3);
        return trendingUGCResponse;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TrendingUGCResponse;
        if (!bl2) {
            return false;
        }
        object = (TrendingUGCResponse)object;
        Object object2 = this.items;
        Object object3 = ((TrendingUGCResponse)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object3 = ((TrendingUGCResponse)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.transferData;
        object = ((TrendingUGCResponse)object).transferData;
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

    public final void setTransferData(List list2) {
        this.transferData = list2;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        List list3 = this.transferData;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrendingUGCResponse(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", transferData=");
        stringBuilder.append(list3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.items;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                TrendingUGCItem trendingUGCItem = (TrendingUGCItem)iterator.next();
                trendingUGCItem.writeToParcel(parcel, n8);
            }
        }
        iterator = this.pager;
        parcel.writeSerializable((Serializable)((Object)iterator));
        iterator = this.transferData;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                OperateItem operateItem = (OperateItem)iterator.next();
                operateItem.writeToParcel(parcel, n8);
            }
        }
    }
}

