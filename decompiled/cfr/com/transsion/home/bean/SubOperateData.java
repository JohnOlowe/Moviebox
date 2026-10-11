/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.SubOperateData$a;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubOperateData
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private List items;
    private String ops;
    private String trendingTitle;
    private String version;

    static {
        SubOperateData$a subOperateData$a = new SubOperateData$a();
        CREATOR = subOperateData$a;
        $stable = 8;
    }

    public SubOperateData() {
        this(null, null, null, null, 15, null);
    }

    public SubOperateData(List list2, String string2, String string3, String string4) {
        this.items = list2;
        this.version = string2;
        this.trendingTitle = string3;
        this.ops = string4;
    }

    public /* synthetic */ SubOperateData(List list2, String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = null;
        }
        if ((n8 &= 8) != 0) {
            string4 = null;
        }
        this(list2, string2, string3, string4);
    }

    public static /* synthetic */ SubOperateData copy$default(SubOperateData subOperateData, List list2, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = subOperateData.items;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = subOperateData.version;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = subOperateData.trendingTitle;
        }
        if ((n8 &= 8) != 0) {
            string4 = subOperateData.ops;
        }
        return subOperateData.copy(list2, string2, string3, string4);
    }

    public final List component1() {
        return this.items;
    }

    public final String component2() {
        return this.version;
    }

    public final String component3() {
        return this.trendingTitle;
    }

    public final String component4() {
        return this.ops;
    }

    public final SubOperateData copy(List list2, String string2, String string3, String string4) {
        SubOperateData subOperateData = new SubOperateData(list2, string2, string3, string4);
        return subOperateData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubOperateData;
        if (!bl2) {
            return false;
        }
        object = (SubOperateData)object;
        Object object2 = this.items;
        Object object3 = ((SubOperateData)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.version;
        object3 = ((SubOperateData)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.trendingTitle;
        object3 = ((SubOperateData)object).trendingTitle;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((SubOperateData)object).ops;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getTrendingTitle() {
        return this.trendingTitle;
    }

    public final String getVersion() {
        return this.version;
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
        String string2 = this.version;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.trendingTitle;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.ops;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n9 + n10;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setTrendingTitle(String string2) {
        this.trendingTitle = string2;
    }

    public final void setVersion(String string2) {
        this.version = string2;
    }

    public String toString() {
        List list2 = this.items;
        String string2 = this.version;
        String string3 = this.trendingTitle;
        String string4 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubOperateData(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", version=");
        stringBuilder.append(string2);
        stringBuilder.append(", trendingTitle=");
        stringBuilder.append(string3);
        stringBuilder.append(", ops=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        String string2;
        Intrinsics.h(parcel, "dest");
        Object object = this.items;
        if (object == null) {
            n8 = 0;
            string2 = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                OperateItem operateItem = (OperateItem)object.next();
                operateItem.writeToParcel(parcel, n8);
            }
        }
        string2 = this.version;
        parcel.writeString(string2);
        string2 = this.trendingTitle;
        parcel.writeString(string2);
        string2 = this.ops;
        parcel.writeString(string2);
    }
}

