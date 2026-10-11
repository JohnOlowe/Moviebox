/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.CategoryItemBean$a;
import com.transsion.moviedetailapi.bean.Subject;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CategoryItemBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String itemType;
    private Integer number;
    private Subject subject;

    static {
        CategoryItemBean$a categoryItemBean$a = new CategoryItemBean$a();
        CREATOR = categoryItemBean$a;
    }

    public CategoryItemBean() {
        this(null, null, null, 7, null);
    }

    public CategoryItemBean(Integer n8, String string2, Subject subject) {
        this.number = n8;
        this.itemType = string2;
        this.subject = subject;
    }

    public /* synthetic */ CategoryItemBean(Integer n8, String string2, Subject subject, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = 0;
        }
        if ((n10 = n9 & 2) != 0) {
            string2 = null;
        }
        if ((n9 &= 4) != 0) {
            subject = null;
        }
        this(n8, string2, subject);
    }

    public static /* synthetic */ CategoryItemBean copy$default(CategoryItemBean categoryItemBean, Integer n8, String string2, Subject subject, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = categoryItemBean.number;
        }
        if ((n10 = n9 & 2) != 0) {
            string2 = categoryItemBean.itemType;
        }
        if ((n9 &= 4) != 0) {
            subject = categoryItemBean.subject;
        }
        return categoryItemBean.copy(n8, string2, subject);
    }

    public final Integer component1() {
        return this.number;
    }

    public final String component2() {
        return this.itemType;
    }

    public final Subject component3() {
        return this.subject;
    }

    public final CategoryItemBean copy(Integer n8, String string2, Subject subject) {
        CategoryItemBean categoryItemBean = new CategoryItemBean(n8, string2, subject);
        return categoryItemBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CategoryItemBean;
        if (!bl2) {
            return false;
        }
        object = (CategoryItemBean)object;
        Object object2 = this.number;
        Object object3 = ((CategoryItemBean)object).number;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.itemType;
        object3 = ((CategoryItemBean)object).itemType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subject;
        object = ((CategoryItemBean)object).subject;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final Integer getNumber() {
        return this.number;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.number;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.itemType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subject;
        if (object != null) {
            n11 = object.hashCode();
        }
        return n9 + n11;
    }

    public final void setItemType(String string2) {
        this.itemType = string2;
    }

    public final void setNumber(Integer n8) {
        this.number = n8;
    }

    public final void setSubject(Subject subject) {
        this.subject = subject;
    }

    public String toString() {
        Integer n8 = this.number;
        String string2 = this.itemType;
        Subject subject = this.subject;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CategoryItemBean(number=");
        stringBuilder.append(n8);
        stringBuilder.append(", itemType=");
        stringBuilder.append(string2);
        stringBuilder.append(", subject=");
        stringBuilder.append(subject);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.number;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = (Integer)object;
        }
        parcel.writeInt(n8);
        object = this.itemType;
        parcel.writeString((String)object);
        object = this.subject;
        parcel.writeSerializable((Serializable)object);
    }
}

