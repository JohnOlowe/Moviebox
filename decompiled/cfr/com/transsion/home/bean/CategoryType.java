/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.CategoryType$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CategoryType
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private final String name;
    private final String type;

    static {
        CategoryType$a categoryType$a = new CategoryType$a();
        CREATOR = categoryType$a;
        $stable = 8;
    }

    public CategoryType() {
        this(null, null, 3, null);
    }

    public CategoryType(String string2, String string3) {
        this.name = string2;
        this.type = string3;
    }

    public /* synthetic */ CategoryType(String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        this(string2, string3);
    }

    public static /* synthetic */ CategoryType copy$default(CategoryType categoryType, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = categoryType.name;
        }
        if ((n8 &= 2) != 0) {
            string3 = categoryType.type;
        }
        return categoryType.copy(string2, string3);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.type;
    }

    public final CategoryType copy(String string2, String string3) {
        CategoryType categoryType = new CategoryType(string2, string3);
        return categoryType;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CategoryType;
        if (!bl2) {
            return false;
        }
        object = (CategoryType)object;
        String string2 = this.name;
        String string3 = ((CategoryType)object).name;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.type;
        object = ((CategoryType)object).type;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        String string2 = this.name;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.type;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.name;
        String string3 = this.type;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CategoryType(name=");
        stringBuilder.append(string2);
        stringBuilder.append(", type=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.name;
        parcel.writeString(string2);
        string2 = this.type;
        parcel.writeString(string2);
    }
}

