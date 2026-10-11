/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.CustomData$a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class CustomData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Boolean hiddenTitle;
    private List items;
    private int rowCount;

    static {
        CustomData$a customData$a = new CustomData$a();
        CREATOR = customData$a;
    }

    public CustomData(int n8, Boolean bl, List list2) {
        this.rowCount = n8;
        this.hiddenTitle = bl;
        this.items = list2;
    }

    public static /* synthetic */ CustomData copy$default(CustomData customData, int n8, Boolean bl, List list2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = customData.rowCount;
        }
        if ((n10 = n9 & 2) != 0) {
            bl = customData.hiddenTitle;
        }
        if ((n9 &= 4) != 0) {
            list2 = customData.items;
        }
        return customData.copy(n8, bl, list2);
    }

    public final int component1() {
        return this.rowCount;
    }

    public final Boolean component2() {
        return this.hiddenTitle;
    }

    public final List component3() {
        return this.items;
    }

    public final CustomData copy(int n8, Boolean bl, List list2) {
        CustomData customData = new CustomData(n8, bl, list2);
        return customData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof CustomData;
        if (n8 == 0) {
            return false;
        }
        object = (CustomData)object;
        n8 = this.rowCount;
        int n9 = ((CustomData)object).rowCount;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.hiddenTitle;
        Boolean bl2 = ((CustomData)object).hiddenTitle;
        n8 = Intrinsics.c(object2, bl2) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.items;
        object = ((CustomData)object).items;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Boolean getHiddenTitle() {
        return this.hiddenTitle;
    }

    public final List getItems() {
        return this.items;
    }

    public final int getRowCount() {
        return this.rowCount;
    }

    public int hashCode() {
        int n8;
        int n9 = this.rowCount * 31;
        Object object = this.hiddenTitle;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.items;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setHiddenTitle(Boolean bl) {
        this.hiddenTitle = bl;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setRowCount(int n8) {
        this.rowCount = n8;
    }

    public String toString() {
        int n8 = this.rowCount;
        Boolean bl = this.hiddenTitle;
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CustomData(rowCount=");
        stringBuilder.append(n8);
        stringBuilder.append(", hiddenTitle=");
        stringBuilder.append(bl);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        int n9 = this.rowCount;
        parcel.writeInt(n9);
        Iterator iterator = this.hiddenTitle;
        int n10 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = ((Boolean)((Object)iterator)).booleanValue() ? 1 : 0;
            parcel.writeInt(n9);
        }
        iterator = this.items;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                BannerData bannerData = (BannerData)iterator.next();
                bannerData.writeToParcel(parcel, n8);
            }
        }
    }
}

