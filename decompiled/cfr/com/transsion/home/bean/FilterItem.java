/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.home.bean.FilterItem$a;
import com.transsion.moviedetailapi.bean.Cover;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FilterItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private boolean builtIn;
    private String deepLink;
    private Cover image;
    private boolean isAll;
    private String title;

    static {
        FilterItem$a filterItem$a = new FilterItem$a();
        CREATOR = filterItem$a;
        $stable = 8;
    }

    public FilterItem(String string2, String string3, Cover cover, boolean bl, boolean bl2) {
        this.title = string2;
        this.deepLink = string3;
        this.image = cover;
        this.isAll = bl;
        this.builtIn = bl2;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ FilterItem(String string2, String string3, Cover cover, boolean bl, boolean bl2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        void var5_6;
        void var6_7;
        int n9 = var6_7 & 8;
        boolean bl3 = n9 != 0 ? false : bl;
        int n10 = var6_7 & 0x10;
        boolean bl4 = n10 != 0 ? false : var5_6;
        this(string2, string3, cover, bl3, bl4);
    }

    public static /* synthetic */ FilterItem copy$default(FilterItem filterItem, String string2, String object, Cover object2, boolean bl, boolean bl2, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = filterItem.title;
        }
        if ((n9 = n8 & 2) != 0) {
            object = filterItem.deepLink;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = filterItem.image;
        }
        Cover cover = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            bl = filterItem.isAll;
        }
        boolean bl3 = bl;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            bl2 = filterItem.builtIn;
        }
        object = filterItem;
        object2 = string2;
        n8 = bl3 ? 1 : 0;
        n9 = bl2 ? 1 : 0;
        return filterItem.copy(string2, (String)object3, cover, bl3, bl2);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.deepLink;
    }

    public final Cover component3() {
        return this.image;
    }

    public final boolean component4() {
        return this.isAll;
    }

    public final boolean component5() {
        return this.builtIn;
    }

    public final FilterItem copy(String string2, String string3, Cover cover, boolean bl, boolean bl2) {
        FilterItem filterItem = new FilterItem(string2, string3, cover, bl, bl2);
        return filterItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof FilterItem;
        if (!bl2) {
            return false;
        }
        object = (FilterItem)object;
        Object object2 = this.title;
        Object object3 = ((FilterItem)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.deepLink;
        object3 = ((FilterItem)object).deepLink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.image;
        object3 = ((FilterItem)object).image;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.isAll;
        boolean bl3 = ((FilterItem)object).isAll;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.builtIn;
        boolean bl4 = ((FilterItem)object).builtIn;
        if (bl2 != bl4) {
            return false;
        }
        return bl;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final Cover getImage() {
        return this.image;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.title;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.deepLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.image;
        if (object != null) {
            n10 = ((Cover)object).hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = e.a(this.isAll);
        n9 = (n9 + n10) * 31;
        n10 = e.a(this.builtIn);
        return n9 + n10;
    }

    public final boolean isAll() {
        return this.isAll;
    }

    public final void setAll(boolean bl) {
        this.isAll = bl;
    }

    public final void setBuiltIn(boolean bl) {
        this.builtIn = bl;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setImage(Cover cover) {
        this.image = cover;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.deepLink;
        Cover cover = this.image;
        boolean bl = this.isAll;
        boolean bl2 = this.builtIn;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilterItem(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", deepLink=");
        stringBuilder.append(string3);
        stringBuilder.append(", image=");
        stringBuilder.append(cover);
        stringBuilder.append(", isAll=");
        stringBuilder.append(bl);
        stringBuilder.append(", builtIn=");
        stringBuilder.append(bl2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.title;
        parcel.writeString((String)object);
        object = this.deepLink;
        parcel.writeString((String)object);
        object = this.image;
        parcel.writeSerializable((Serializable)object);
        n8 = this.isAll ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.builtIn ? 1 : 0;
        parcel.writeInt(n8);
    }
}

