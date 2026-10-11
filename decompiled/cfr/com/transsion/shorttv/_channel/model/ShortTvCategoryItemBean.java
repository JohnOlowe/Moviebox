/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv._channel.model.ShortTvCategoryItemBean$a;
import com.transsion.shorttv.bean.Subject;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvCategoryItemBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String itemType;
    private Integer number;
    private Subject subject;

    static {
        ShortTvCategoryItemBean$a shortTvCategoryItemBean$a = new ShortTvCategoryItemBean$a();
        CREATOR = shortTvCategoryItemBean$a;
    }

    public ShortTvCategoryItemBean() {
        this(null, null, null, 7, null);
    }

    public ShortTvCategoryItemBean(Integer n8, String string2, Subject subject) {
        this.number = n8;
        this.itemType = string2;
        this.subject = subject;
    }

    public /* synthetic */ ShortTvCategoryItemBean(Integer n8, String string2, Subject subject, int n9, DefaultConstructorMarker defaultConstructorMarker) {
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

    public static /* synthetic */ ShortTvCategoryItemBean copy$default(ShortTvCategoryItemBean shortTvCategoryItemBean, Integer n8, String string2, Subject subject, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = shortTvCategoryItemBean.number;
        }
        if ((n10 = n9 & 2) != 0) {
            string2 = shortTvCategoryItemBean.itemType;
        }
        if ((n9 &= 4) != 0) {
            subject = shortTvCategoryItemBean.subject;
        }
        return shortTvCategoryItemBean.copy(n8, string2, subject);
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

    public final ShortTvCategoryItemBean copy(Integer n8, String string2, Subject subject) {
        ShortTvCategoryItemBean shortTvCategoryItemBean = new ShortTvCategoryItemBean(n8, string2, subject);
        return shortTvCategoryItemBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShortTvCategoryItemBean;
        if (!bl2) {
            return false;
        }
        object = (ShortTvCategoryItemBean)object;
        Object object2 = this.number;
        Object object3 = ((ShortTvCategoryItemBean)object).number;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.itemType;
        object3 = ((ShortTvCategoryItemBean)object).itemType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subject;
        object = ((ShortTvCategoryItemBean)object).subject;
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
        stringBuilder.append("ShortTvCategoryItemBean(number=");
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

