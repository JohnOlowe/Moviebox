/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.Pager;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.bean.TvChannelListDataBean$a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class TvChannelListDataBean
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private transient boolean isRefresh;
    private List items;
    private Pager pager;

    static {
        TvChannelListDataBean$a tvChannelListDataBean$a = new TvChannelListDataBean$a();
        CREATOR = tvChannelListDataBean$a;
        $stable = 8;
    }

    public TvChannelListDataBean(Pager pager, List list2) {
        this.pager = pager;
        this.items = list2;
    }

    public static /* synthetic */ TvChannelListDataBean copy$default(TvChannelListDataBean tvChannelListDataBean, Pager pager, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            pager = tvChannelListDataBean.pager;
        }
        if ((n8 &= 2) != 0) {
            list2 = tvChannelListDataBean.items;
        }
        return tvChannelListDataBean.copy(pager, list2);
    }

    public static /* synthetic */ void isRefresh$annotations() {
    }

    public final Pager component1() {
        return this.pager;
    }

    public final List component2() {
        return this.items;
    }

    public final TvChannelListDataBean copy(Pager pager, List list2) {
        TvChannelListDataBean tvChannelListDataBean = new TvChannelListDataBean(pager, list2);
        return tvChannelListDataBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TvChannelListDataBean;
        if (!bl2) {
            return false;
        }
        object = (TvChannelListDataBean)object;
        Object object2 = this.pager;
        Pager pager = ((TvChannelListDataBean)object).pager;
        bl2 = Intrinsics.c(object2, pager);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object = ((TvChannelListDataBean)object).items;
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
        int n9 = 0;
        if (pager == null) {
            n8 = 0;
            pager = null;
        } else {
            n8 = pager.hashCode();
        }
        n8 *= 31;
        List list2 = this.items;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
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
        Pager pager = this.pager;
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TvChannelListDataBean(pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.pager;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((Pager)((Object)iterator)).writeToParcel(parcel, n8);
        }
        iterator = this.items;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                TvChannelItem tvChannelItem = (TvChannelItem)iterator.next();
                tvChannelItem.writeToParcel(parcel, n8);
            }
        }
    }
}

