/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData$a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CustomData
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private Boolean hiddenTitle;
    private List items;
    private int rowCount;
    private Integer showLine;

    static {
        CustomData$a customData$a = new CustomData$a();
        CREATOR = customData$a;
        $stable = 8;
    }

    public CustomData(int n8, Boolean bl, List list2, Integer n9) {
        this.rowCount = n8;
        this.hiddenTitle = bl;
        this.items = list2;
        this.showLine = n9;
    }

    public /* synthetic */ CustomData(int n8, Boolean bl, List list2, Integer n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 8) != 0) {
            n9 = 0;
        }
        this(n8, bl, list2, n9);
    }

    public static /* synthetic */ CustomData copy$default(CustomData customData, int n8, Boolean bl, List list2, Integer n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = customData.rowCount;
        }
        if ((n11 = n10 & 2) != 0) {
            bl = customData.hiddenTitle;
        }
        if ((n11 = n10 & 4) != 0) {
            list2 = customData.items;
        }
        if ((n10 &= 8) != 0) {
            n9 = customData.showLine;
        }
        return customData.copy(n8, bl, list2, n9);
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

    public final Integer component4() {
        return this.showLine;
    }

    public final CustomData copy(int n8, Boolean bl, List list2, Integer n9) {
        CustomData customData = new CustomData(n8, bl, list2, n9);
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
        Object object3 = ((CustomData)object).hiddenTitle;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.items;
        object3 = ((CustomData)object).items;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.showLine;
        object = ((CustomData)object).showLine;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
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

    public final Integer getShowLine() {
        return this.showLine;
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
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.showLine;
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

    public final void setShowLine(Integer n8) {
        this.showLine = n8;
    }

    public String toString() {
        int n8 = this.rowCount;
        Boolean bl = this.hiddenTitle;
        List list2 = this.items;
        Integer n9 = this.showLine;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CustomData(rowCount=");
        stringBuilder.append(n8);
        stringBuilder.append(", hiddenTitle=");
        stringBuilder.append(bl);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(", showLine=");
        stringBuilder.append(n9);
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
            int n11 = iterator.size();
            parcel.writeInt(n11);
            iterator = iterator.iterator();
            while ((n11 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                BannerData bannerData = (BannerData)iterator.next();
                bannerData.writeToParcel(parcel, n8);
            }
        }
        Integer n12 = this.showLine;
        if (n12 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n8 = n12;
            parcel.writeInt(n8);
        }
    }
}

