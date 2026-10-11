/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.fragment.dialog.CategoryDiscoverDialog$CategorySelectEvent$a;
import kotlin.jvm.internal.Intrinsics;

public final class CategoryDiscoverDialog$CategorySelectEvent
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private final String categoryName;

    static {
        CategoryDiscoverDialog$CategorySelectEvent$a categoryDiscoverDialog$CategorySelectEvent$a = new CategoryDiscoverDialog$CategorySelectEvent$a();
        CREATOR = categoryDiscoverDialog$CategorySelectEvent$a;
        $stable = 8;
    }

    public CategoryDiscoverDialog$CategorySelectEvent(String string2) {
        Intrinsics.h(string2, "categoryName");
        this.categoryName = string2;
    }

    public static /* synthetic */ CategoryDiscoverDialog$CategorySelectEvent copy$default(CategoryDiscoverDialog$CategorySelectEvent categoryDiscoverDialog$CategorySelectEvent, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = categoryDiscoverDialog$CategorySelectEvent.categoryName;
        }
        return categoryDiscoverDialog$CategorySelectEvent.copy(string2);
    }

    public final String component1() {
        return this.categoryName;
    }

    public final CategoryDiscoverDialog$CategorySelectEvent copy(String string2) {
        Intrinsics.h(string2, "categoryName");
        CategoryDiscoverDialog$CategorySelectEvent categoryDiscoverDialog$CategorySelectEvent = new CategoryDiscoverDialog$CategorySelectEvent(string2);
        return categoryDiscoverDialog$CategorySelectEvent;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CategoryDiscoverDialog$CategorySelectEvent;
        if (!bl2) {
            return false;
        }
        object = (CategoryDiscoverDialog$CategorySelectEvent)object;
        String string2 = this.categoryName;
        object = ((CategoryDiscoverDialog$CategorySelectEvent)object).categoryName;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public int hashCode() {
        return this.categoryName.hashCode();
    }

    public String toString() {
        String string2 = this.categoryName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CategorySelectEvent(categoryName=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.categoryName;
        parcel.writeString(string2);
    }
}

