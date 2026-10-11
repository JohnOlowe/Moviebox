/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import com.transsion.room.sub.bean.subscription.PagerTrending;
import com.transsion.room.sub.bean.subscription.UgcTrendingHomeBean$a;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UgcTrendingHomeBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List items;
    private PagerTrending pager;

    static {
        UgcTrendingHomeBean$a ugcTrendingHomeBean$a = new UgcTrendingHomeBean$a();
        CREATOR = ugcTrendingHomeBean$a;
    }

    public UgcTrendingHomeBean(PagerTrending pagerTrending, List list2) {
        Intrinsics.h(pagerTrending, "pager");
        this.pager = pagerTrending;
        this.items = list2;
    }

    public /* synthetic */ UgcTrendingHomeBean(PagerTrending pagerTrending, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            int n9 = 31;
            pagerTrending = new PagerTrending(false, null, null, 0, 0, n9, null);
        }
        this(pagerTrending, list2);
    }

    public static /* synthetic */ UgcTrendingHomeBean copy$default(UgcTrendingHomeBean ugcTrendingHomeBean, PagerTrending pagerTrending, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            pagerTrending = ugcTrendingHomeBean.pager;
        }
        if ((n8 &= 2) != 0) {
            list2 = ugcTrendingHomeBean.items;
        }
        return ugcTrendingHomeBean.copy(pagerTrending, list2);
    }

    public final PagerTrending component1() {
        return this.pager;
    }

    public final List component2() {
        return this.items;
    }

    public final UgcTrendingHomeBean copy(PagerTrending pagerTrending, List list2) {
        Intrinsics.h(pagerTrending, "pager");
        UgcTrendingHomeBean ugcTrendingHomeBean = new UgcTrendingHomeBean(pagerTrending, list2);
        return ugcTrendingHomeBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UgcTrendingHomeBean;
        if (!bl2) {
            return false;
        }
        object = (UgcTrendingHomeBean)object;
        Object object2 = this.pager;
        PagerTrending pagerTrending = ((UgcTrendingHomeBean)object).pager;
        bl2 = Intrinsics.c(object2, pagerTrending);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object = ((UgcTrendingHomeBean)object).items;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public final PagerTrending getPager() {
        return this.pager;
    }

    public int hashCode() {
        int n8;
        PagerTrending pagerTrending = this.pager;
        int n9 = pagerTrending.hashCode() * 31;
        List list2 = this.items;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n9 + n8;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(PagerTrending pagerTrending) {
        Intrinsics.h(pagerTrending, "<set-?>");
        this.pager = pagerTrending;
    }

    public String toString() {
        PagerTrending pagerTrending = this.pager;
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UgcTrendingHomeBean(pager=");
        stringBuilder.append(pagerTrending);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        this.pager.writeToParcel(parcel, n8);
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
                ItemTrending itemTrending = (ItemTrending)object.next();
                itemTrending.writeToParcel(parcel, n8);
            }
        }
    }
}

