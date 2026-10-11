/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.MainOperateData$a;
import com.transsion.shorttv_pugc.bean.OperateItem;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MainOperateData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Integer groupPos;
    private List items;
    private String ops;
    private transient String sourceFrom;
    private String version;

    static {
        MainOperateData$a mainOperateData$a = new MainOperateData$a();
        CREATOR = mainOperateData$a;
    }

    public MainOperateData() {
        this(null, null, null, null, null, 31, null);
    }

    public MainOperateData(List list2, String string2, String string3, Integer n8, String string4) {
        Intrinsics.h(string4, "sourceFrom");
        this.items = list2;
        this.version = string2;
        this.ops = string3;
        this.groupPos = n8;
        this.sourceFrom = string4;
    }

    public /* synthetic */ MainOperateData(List object, String object2, String string2, Integer object3, String object4, int n8, DefaultConstructorMarker object5) {
        int n9 = n8 & 1;
        Integer n10 = null;
        if (n9 != 0) {
            n9 = 0;
            object5 = null;
        } else {
            object5 = object;
        }
        int n11 = n8 & 2;
        Object object6 = n11 != 0 ? null : object2;
        n11 = n8 & 4;
        String string3 = n11 != 0 ? null : string2;
        n11 = n8 & 8;
        if (n11 == 0) {
            n10 = object3;
        }
        n11 = n8 & 0x10;
        if (n11 != 0) {
            object4 = "";
        }
        String string4 = object4;
        object = this;
        object2 = object5;
        string2 = object6;
        object3 = string3;
        object4 = n10;
        this((List)object5, (String)object6, string3, n10, string4);
    }

    public static /* synthetic */ MainOperateData copy$default(MainOperateData mainOperateData, List list2, String object, String object2, Integer object3, String string2, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = mainOperateData.items;
        }
        if ((n9 = n8 & 2) != 0) {
            object = mainOperateData.version;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = mainOperateData.ops;
        }
        String string3 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = mainOperateData.groupPos;
        }
        Integer n11 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string2 = mainOperateData.sourceFrom;
        }
        String string4 = string2;
        object = mainOperateData;
        object2 = list2;
        object3 = object4;
        string2 = string3;
        object4 = string4;
        return mainOperateData.copy(list2, (String)object3, string3, n11, string4);
    }

    public final List component1() {
        return this.items;
    }

    public final String component2() {
        return this.version;
    }

    public final String component3() {
        return this.ops;
    }

    public final Integer component4() {
        return this.groupPos;
    }

    public final String component5() {
        return this.sourceFrom;
    }

    public final MainOperateData copy(List list2, String string2, String string3, Integer n8, String string4) {
        Intrinsics.h(string4, "sourceFrom");
        MainOperateData mainOperateData = new MainOperateData(list2, string2, string3, n8, string4);
        return mainOperateData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MainOperateData;
        if (!bl2) {
            return false;
        }
        object = (MainOperateData)object;
        Object object2 = this.items;
        Object object3 = ((MainOperateData)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.version;
        object3 = ((MainOperateData)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object3 = ((MainOperateData)object).ops;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.groupPos;
        object3 = ((MainOperateData)object).groupPos;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sourceFrom;
        object = ((MainOperateData)object).sourceFrom;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getGroupPos() {
        return this.groupPos;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getSourceFrom() {
        return this.sourceFrom;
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
        Object object = this.version;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.groupPos;
        if (object != null) {
            n10 = object.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = this.sourceFrom.hashCode();
        return n9 + n10;
    }

    public final void setGroupPos(Integer n8) {
        this.groupPos = n8;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setSourceFrom(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.sourceFrom = string2;
    }

    public final void setVersion(String string2) {
        this.version = string2;
    }

    public String toString() {
        List list2 = this.items;
        String string2 = this.version;
        String string3 = this.ops;
        Integer n8 = this.groupPos;
        String string4 = this.sourceFrom;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MainOperateData(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", version=");
        stringBuilder.append(string2);
        stringBuilder.append(", ops=");
        stringBuilder.append(string3);
        stringBuilder.append(", groupPos=");
        stringBuilder.append(n8);
        stringBuilder.append(", sourceFrom=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.items;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = object.size();
            parcel.writeInt(n10);
            object = object.iterator();
            while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                OperateItem operateItem = (OperateItem)object.next();
                operateItem.writeToParcel(parcel, n8);
            }
        }
        Object object2 = this.version;
        parcel.writeString((String)object2);
        object2 = this.ops;
        parcel.writeString((String)object2);
        object2 = this.groupPos;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object2;
            parcel.writeInt(n8);
        }
        object2 = this.sourceFrom;
        parcel.writeString((String)object2);
    }
}

