/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.RoomBean$a;
import com.transsion.moviedetailapi.bean.RoomItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class RoomBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private transient boolean isRefresh;
    private List items;
    private Pager pager;

    static {
        RoomBean$a roomBean$a = new RoomBean$a();
        CREATOR = roomBean$a;
    }

    public RoomBean(List list2, Pager pager) {
        this.items = list2;
        this.pager = pager;
    }

    public static /* synthetic */ RoomBean copy$default(RoomBean roomBean, List list2, Pager pager, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = roomBean.items;
        }
        if ((n8 &= 2) != 0) {
            pager = roomBean.pager;
        }
        return roomBean.copy(list2, pager);
    }

    public static /* synthetic */ void isRefresh$annotations() {
    }

    public final List component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final RoomBean copy(List list2, Pager pager) {
        RoomBean roomBean = new RoomBean(list2, pager);
        return roomBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RoomBean;
        if (!bl2) {
            return false;
        }
        object = (RoomBean)object;
        Object object2 = this.items;
        List list2 = ((RoomBean)object).items;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object = ((RoomBean)object).pager;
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
        Pager pager = this.pager;
        if (pager != null) {
            n9 = pager.hashCode();
        }
        return n8 + n9;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public final void setRefresh(boolean bl) {
        this.isRefresh = bl;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomBean(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Pager pager;
        Intrinsics.h(parcel, "dest");
        Object object = this.items;
        if (object == null) {
            n8 = 0;
            pager = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                RoomItem roomItem = (RoomItem)object.next();
                roomItem.writeToParcel(parcel, n8);
            }
        }
        pager = this.pager;
        parcel.writeSerializable(pager);
    }
}

