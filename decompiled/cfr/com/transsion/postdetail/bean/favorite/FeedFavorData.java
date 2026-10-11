/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean.favorite;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.postdetail.bean.favorite.FeedFavorData$a;
import com.transsion.postdetail.bean.favorite.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FeedFavorData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List items;
    private Pager pager;

    static {
        FeedFavorData$a feedFavorData$a = new FeedFavorData$a();
        CREATOR = feedFavorData$a;
    }

    public FeedFavorData(Pager pager, List list2) {
        Intrinsics.h(pager, "pager");
        this.pager = pager;
        this.items = list2;
    }

    public /* synthetic */ FeedFavorData(Pager pager, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            int n9 = 31;
            pager = new Pager(false, null, null, 0, 0, n9, null);
        }
        this(pager, list2);
    }

    public static /* synthetic */ FeedFavorData copy$default(FeedFavorData feedFavorData, Pager pager, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            pager = feedFavorData.pager;
        }
        if ((n8 &= 2) != 0) {
            list2 = feedFavorData.items;
        }
        return feedFavorData.copy(pager, list2);
    }

    public final Pager component1() {
        return this.pager;
    }

    public final List component2() {
        return this.items;
    }

    public final FeedFavorData copy(Pager pager, List list2) {
        Intrinsics.h(pager, "pager");
        FeedFavorData feedFavorData = new FeedFavorData(pager, list2);
        return feedFavorData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof FeedFavorData;
        if (!bl2) {
            return false;
        }
        object = (FeedFavorData)object;
        Object object2 = this.pager;
        Pager pager = ((FeedFavorData)object).pager;
        bl2 = Intrinsics.c(object2, pager);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object = ((FeedFavorData)object).items;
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
        Pager pager = this.pager;
        int n9 = pager.hashCode() * 31;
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

    public final void setPager(Pager pager) {
        Intrinsics.h(pager, "<set-?>");
        this.pager = pager;
    }

    public String toString() {
        Pager pager = this.pager;
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FeedFavorData(pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.pager;
        ((Pager)object).writeToParcel(parcel, n8);
        Object object2 = this.items;
        if (object2 == null) {
            n8 = 0;
            object2 = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object2.size();
            parcel.writeInt(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object = (Serializable)object2.next();
                parcel.writeSerializable((Serializable)object);
            }
        }
    }
}

