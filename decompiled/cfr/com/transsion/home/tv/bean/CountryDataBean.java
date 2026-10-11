/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.CountryDataBean$a;
import com.transsion.home.tv.bean.CountryItem;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class CountryDataBean
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private CountryItem currentCountry;
    private transient boolean isRefresh;
    private List items;

    static {
        CountryDataBean$a countryDataBean$a = new CountryDataBean$a();
        CREATOR = countryDataBean$a;
        $stable = 8;
    }

    public CountryDataBean(CountryItem countryItem, List list2) {
        this.currentCountry = countryItem;
        this.items = list2;
    }

    public static /* synthetic */ CountryDataBean copy$default(CountryDataBean countryDataBean, CountryItem countryItem, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            countryItem = countryDataBean.currentCountry;
        }
        if ((n8 &= 2) != 0) {
            list2 = countryDataBean.items;
        }
        return countryDataBean.copy(countryItem, list2);
    }

    public static /* synthetic */ void isRefresh$annotations() {
    }

    public final CountryItem component1() {
        return this.currentCountry;
    }

    public final List component2() {
        return this.items;
    }

    public final CountryDataBean copy(CountryItem countryItem, List list2) {
        CountryDataBean countryDataBean = new CountryDataBean(countryItem, list2);
        return countryDataBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CountryDataBean;
        if (!bl2) {
            return false;
        }
        object = (CountryDataBean)object;
        Object object2 = this.currentCountry;
        CountryItem countryItem = ((CountryDataBean)object).currentCountry;
        bl2 = Intrinsics.c(object2, countryItem);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object = ((CountryDataBean)object).items;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final CountryItem getCurrentCountry() {
        return this.currentCountry;
    }

    public final List getItems() {
        return this.items;
    }

    public int hashCode() {
        int n8;
        CountryItem countryItem = this.currentCountry;
        int n9 = 0;
        if (countryItem == null) {
            n8 = 0;
            countryItem = null;
        } else {
            n8 = countryItem.hashCode();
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

    public final void setCurrentCountry(CountryItem countryItem) {
        this.currentCountry = countryItem;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setRefresh(boolean bl) {
        this.isRefresh = bl;
    }

    public String toString() {
        CountryItem countryItem = this.currentCountry;
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CountryDataBean(currentCountry=");
        stringBuilder.append(countryItem);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.currentCountry;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((CountryItem)((Object)iterator)).writeToParcel(parcel, n8);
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
                CountryItem countryItem = (CountryItem)iterator.next();
                countryItem.writeToParcel(parcel, n8);
            }
        }
    }
}

