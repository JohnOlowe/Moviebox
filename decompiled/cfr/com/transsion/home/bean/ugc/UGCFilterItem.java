/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean.ugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.ugc.UGCFilterItem$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCFilterItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String categoryId;
    private String name;
    private String nameDesc;
    private String parentId;
    private Boolean withGrade;

    static {
        UGCFilterItem$a uGCFilterItem$a = new UGCFilterItem$a();
        CREATOR = uGCFilterItem$a;
        $stable = 8;
    }

    public UGCFilterItem() {
        this(null, null, null, null, null, 31, null);
    }

    public UGCFilterItem(String string2, String string3, String string4, String string5, Boolean bl) {
        this.categoryId = string2;
        this.name = string3;
        this.parentId = string4;
        this.nameDesc = string5;
        this.withGrade = bl;
    }

    public /* synthetic */ UGCFilterItem(String object, String object2, String string2, String string3, Boolean object3, int n8, DefaultConstructorMarker object4) {
        int n9 = n8 & 1;
        String string4 = null;
        if (n9 != 0) {
            n9 = 0;
            object4 = null;
        } else {
            object4 = object;
        }
        int n10 = n8 & 2;
        Object object5 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        String string5 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        if (n10 == 0) {
            string4 = string3;
        }
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = Boolean.FALSE;
        }
        Boolean bl = object3;
        object = this;
        object2 = object4;
        string2 = object5;
        string3 = string5;
        object3 = string4;
        this((String)object4, (String)object5, string5, string4, bl);
    }

    public static /* synthetic */ UGCFilterItem copy$default(UGCFilterItem uGCFilterItem, String string2, String object, String string3, String object2, Boolean object3, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = uGCFilterItem.categoryId;
        }
        if ((n9 = n8 & 2) != 0) {
            object = uGCFilterItem.name;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = uGCFilterItem.parentId;
        }
        String string4 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = uGCFilterItem.nameDesc;
        }
        String string5 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = uGCFilterItem.withGrade;
        }
        Boolean bl = object3;
        object = uGCFilterItem;
        string3 = string2;
        object2 = object4;
        object3 = string4;
        object4 = bl;
        return uGCFilterItem.copy(string2, (String)object2, string4, string5, bl);
    }

    public final String component1() {
        return this.categoryId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.parentId;
    }

    public final String component4() {
        return this.nameDesc;
    }

    public final Boolean component5() {
        return this.withGrade;
    }

    public final UGCFilterItem copy(String string2, String string3, String string4, String string5, Boolean bl) {
        UGCFilterItem uGCFilterItem = new UGCFilterItem(string2, string3, string4, string5, bl);
        return uGCFilterItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCFilterItem;
        if (!bl2) {
            return false;
        }
        object = (UGCFilterItem)object;
        Object object2 = this.categoryId;
        String string2 = ((UGCFilterItem)object).categoryId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        string2 = ((UGCFilterItem)object).name;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.parentId;
        string2 = ((UGCFilterItem)object).parentId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.nameDesc;
        string2 = ((UGCFilterItem)object).nameDesc;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.withGrade;
        object = ((UGCFilterItem)object).withGrade;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameDesc() {
        return this.nameDesc;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final Boolean getWithGrade() {
        return this.withGrade;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.categoryId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.name;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.parentId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.nameDesc;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.withGrade;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setCategoryId(String string2) {
        this.categoryId = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setNameDesc(String string2) {
        this.nameDesc = string2;
    }

    public final void setParentId(String string2) {
        this.parentId = string2;
    }

    public final void setWithGrade(Boolean bl) {
        this.withGrade = bl;
    }

    public String toString() {
        String string2 = this.categoryId;
        String string3 = this.name;
        String string4 = this.parentId;
        String string5 = this.nameDesc;
        Boolean bl = this.withGrade;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCFilterItem(categoryId=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", parentId=");
        stringBuilder.append(string4);
        stringBuilder.append(", nameDesc=");
        stringBuilder.append(string5);
        stringBuilder.append(", withGrade=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.categoryId;
        parcel.writeString((String)object);
        object = this.name;
        parcel.writeString((String)object);
        object = this.parentId;
        parcel.writeString((String)object);
        object = this.nameDesc;
        parcel.writeString((String)object);
        object = this.withGrade;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
        }
        parcel.writeInt(n8);
    }
}

